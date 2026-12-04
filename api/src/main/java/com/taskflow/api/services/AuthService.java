package com.taskflow.api.services;

import com.taskflow.api.dto.AuthResponseDTO;
import com.taskflow.api.dto.LoginRequestDTO;
import com.taskflow.api.dto.RegisterRequestDTO;
import com.taskflow.api.exception.DuplicateResourceException;
import com.taskflow.api.exception.ResourceNotFoundException;
import com.taskflow.api.model.User;
import com.taskflow.api.repository.UserRepository;
import com.taskflow.api.security.JwtProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       JwtProvider jwtProvider, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Ya existe el usuario: " + request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Ya existe un usuario con el correo: " + request.email());
        }
        User user = new User(
                request.name(),
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.role()          // el rol elegido: USER, ADMIN o DEV
        );
        userRepository.save(user);

        return buildResponse(user);
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        // Spring Security verifica usuario + contraseña contra MySQL
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + request.username()));

        return buildResponse(user);
    }

    private AuthResponseDTO buildResponse(User user) {
        String token = jwtProvider.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponseDTO(token, "Bearer", user.getUsername(), user.getEmail(), user.getRole().name());
    }
}