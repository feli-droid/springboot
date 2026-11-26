package com.taskflow.api.controllers;

import com.taskflow.api.config.ErrorExamples;
import com.taskflow.api.dto.ErrorResponseDTO;
import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
import com.taskflow.api.services.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;   // ← NUEVO
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tareas", description = "Endpoints para la gestión del ciclo de vida de tareas en TaskFlow")
@SecurityRequirement(name = "bearerAuth")   // ← NUEVO: todos los endpoints piden JWT
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(summary = "Listar tareas",
            description = "Retorna todas las tareas. Permite filtrar por estado (completed) o buscar por texto en el título (search).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de tareas obtenida correctamente."),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401)))
    })
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(
            @RequestParam(required = false) Boolean completed,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(taskService.getAllTasks(completed, search));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener tarea por ID", description = "Busca una tarea específica a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea encontrada."),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401))),
            @ApiResponse(responseCode = "404", description = "No existe una tarea con el ID indicado.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_404)))
    })
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva tarea",
            description = "Registra una nueva tarea y retorna el recurso creado con la cabecera Location.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tarea creada exitosamente."),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_400))),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401)))
    })
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO createdTask = taskService.createTask(requestDTO);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdTask.id())
                .toUri();
        return ResponseEntity.created(location).body(createdTask);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea", description = "Reemplaza el título y la descripción de una tarea existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea actualizada correctamente."),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_400))),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401))),
            @ApiResponse(responseCode = "404", description = "No existe una tarea con el ID indicado.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_404)))
    })
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id,
                                                      @Valid @RequestBody TaskRequestDTO requestDTO) {
        return ResponseEntity.ok(taskService.updateTask(id, requestDTO));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "Marcar tarea como completada", description = "Cambia el estado de la tarea a completada (completed = true).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea marcada como completada."),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401))),
            @ApiResponse(responseCode = "404", description = "No existe una tarea con el ID indicado.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_404)))
    })
    public ResponseEntity<TaskResponseDTO> markAsCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.markAsCompleted(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tarea", description = "Elimina permanentemente una tarea a partir de su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tarea eliminada correctamente (sin contenido)."),
            @ApiResponse(responseCode = "401", description = "Token JWT ausente, inválido o vencido.",   // ← NUEVO
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.UNAUTHORIZED_401))),
            @ApiResponse(responseCode = "404", description = "No existe una tarea con el ID indicado.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class),
                            examples = @ExampleObject(value = ErrorExamples.TASK_404)))
    })
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}