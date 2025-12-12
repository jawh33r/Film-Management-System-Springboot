package com.jawher.filmmanagement.controller;

import com.jawher.filmmanagement.dto.LoginRequest;
import com.jawher.filmmanagement.dto.LoginResponse;
import com.jawher.filmmanagement.dto.ForgotPasswordRequest;
import com.jawher.filmmanagement.dto.ResetPasswordRequest;
import com.jawher.filmmanagement.entity.User;
import com.jawher.filmmanagement.service.UserService;
import com.jawher.filmmanagement.service.PasswordResetService;
import com.jawher.filmmanagement.util.JwtUtil;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Path("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordResetService passwordResetService;

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest loginRequest) {
        try {
            if (loginRequest.getUsername() == null || loginRequest.getPassword() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Username and password are required\"}")
                        .build();
            }

            Optional<User> userOpt = userService.getUserByUsername(loginRequest.getUsername());

            if (userOpt.isEmpty()) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity("{\"error\":\"Invalid credentials\"}")
                        .build();
            }

            User user = userOpt.get();

            if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity("{\"error\":\"Invalid credentials\"}")
                        .build();
            }

            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
            LoginResponse response = new LoginResponse(
                    token,
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole(),
                    user.getId());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Login failed: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(User user) {
        try {
            User createdUser = userService.createUser(user);
            String token = jwtUtil.generateToken(createdUser.getUsername(), createdUser.getRole());
            LoginResponse response = new LoginResponse(
                    token,
                    createdUser.getUsername(),
                    createdUser.getEmail(),
                    createdUser.getRole(),
                    createdUser.getId());
            return Response.ok(response).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Registration failed: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    @POST
    @Path("/forgot-password")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response forgotPassword(ForgotPasswordRequest request) {
        try {
            if (request.getEmail() == null || request.getEmail().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Email is required\"}")
                        .build();
            }

            passwordResetService.createPasswordResetToken(request.getEmail());
            
            return Response.ok()
                    .entity("{\"message\":\"Password reset email sent successfully\"}")
                    .build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Failed to process password reset request\"}")
                    .build();
        }
    }

    @POST
    @Path("/reset-password")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response resetPassword(ResetPasswordRequest request) {
        try {
            if (request.getToken() == null || request.getToken().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Reset token is required\"}")
                        .build();
            }

            if (request.getNewPassword() == null || request.getNewPassword().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"New password is required\"}")
                        .build();
            }

            passwordResetService.resetPassword(request.getToken(), request.getNewPassword());
            
            return Response.ok()
                    .entity("{\"message\":\"Password reset successfully\"}")
                    .build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Failed to reset password\"}")
                    .build();
        }
    }

    @GET
    @Path("/validate-reset-token")
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateResetToken(@QueryParam("token") String token) {
        try {
            if (token == null || token.isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"valid\":false,\"error\":\"Token is required\"}")
                        .build();
            }

            boolean isValid = passwordResetService.validateToken(token);
            
            if (isValid) {
                return Response.ok()
                        .entity("{\"valid\":true}")
                        .build();
            } else {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"valid\":false,\"error\":\"Invalid or expired token\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"valid\":false,\"error\":\"Failed to validate token\"}")
                    .build();
        }
    }
}


