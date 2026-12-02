package com.taskflow.api.config;

// Ejemplos de respuestas de error para mostrar en Swagger (Example Value)
public final class ErrorExamples {

    private ErrorExamples() {}

    // ---------- SEGURIDAD ----------   ← NUEVO
    public static final String UNAUTHORIZED_401 = """
            {
              "status": 401,
              "error": "No Autorizado",
              "message": "Debe enviar un token JWT válido en la cabecera Authorization.",
              "path": "/api/v1/tasks",
              "timestamp": "2026-12-03T19:30:00"
            }
            """;

    public static final String LOGIN_401 = """
            {
              "status": 401,
              "error": "Credenciales Inválidas",
              "message": "El correo o la contraseña son incorrectos.",
              "path": "/api/auth/login",
              "timestamp": "2026-12-03T19:30:00"
            }
            """;

    public static final String REGISTER_409 = """
            {
              "status": 409,
              "error": "Conflicto de Recurso Duplicado",
              "message": "Ya existe un usuario con el correo: juan@taskflow.com",
              "path": "/api/auth/register",
              "timestamp": "2026-12-03T19:30:00"
            }
            """;

    // ---------- TAREAS ----------
    public static final String TASK_400 = """
            {
              "status": 400,
              "error": "Error de Validación",
              "message": "Uno o más campos enviados en la solicitud contienen valores inválidos.",
              "path": "/api/v1/tasks",
              "timestamp": "2026-12-02T19:30:00",
              "validationErrors": {
                "title": "El título de la tarea no puede estar vacío"
              }
            }
            """;

    public static final String TASK_404 = """
            {
              "status": 404,
              "error": "Recurso No Encontrado",
              "message": "No se encontró la tarea con id: 99",
              "path": "/api/v1/tasks/99",
              "timestamp": "2026-12-02T19:30:00"
            }
            """;

    // ---------- CATEGORÍAS ----------
    public static final String CATEGORY_400 = """
            {
              "status": 400,
              "error": "Error de Validación",
              "message": "Uno o más campos enviados en la solicitud contienen valores inválidos.",
              "path": "/api/v1/categories",
              "timestamp": "2026-12-02T19:30:00",
              "validationErrors": {
                "name": "El nombre de la categoría no puede estar vacío"
              }
            }
            """;

    public static final String CATEGORY_404 = """
            {
              "status": 404,
              "error": "Recurso No Encontrado",
              "message": "No se encontró la categoría con id: 99",
              "path": "/api/v1/categories/99",
              "timestamp": "2026-12-02T19:30:00"
            }
            """;

    public static final String CATEGORY_409 = """
            {
              "status": 409,
              "error": "Conflicto de Recurso Duplicado",
              "message": "Ya existe una categoría con el nombre: Trabajo",
              "path": "/api/v1/categories",
              "timestamp": "2026-12-02T19:30:00"
            }
            """;
}