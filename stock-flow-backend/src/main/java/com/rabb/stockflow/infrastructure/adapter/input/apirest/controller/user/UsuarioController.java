package com.rabb.stockflow.infrastructure.adapter.input.apirest.controller.user;
import com.rabb.stockflow.application.port.in.usuario.actualizar.*;
import com.rabb.stockflow.application.port.in.usuario.consultar.ConsultarUsuarioUseCase;
import com.rabb.stockflow.application.port.in.usuario.estado.*;
import com.rabb.stockflow.application.port.in.usuario.listar.ListarUsuariosUseCase;
import com.rabb.stockflow.application.port.in.usuario.registrar.RegistrarUsuarioUseCase;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.infrastructure.adapter.input.apirest.mapper.user.UsuarioRestMapper;
import com.rabb.stockflow.infrastructure.adapter.input.dto.request.user.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioIdResponse;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;
    private final ListarUsuariosUseCase listarUsuariosUseCase;
    private final ConsultarUsuarioUseCase consultarUsuarioUseCase;

    private final ActualizarNombreUsuarioUseCase actualizarNombreUsuarioUseCase;
    private final ActualizarEmailUsuarioUseCase actualizarEmailUsuarioUseCase;
    private final ActualizarTelefonoUsuarioUseCase actualizarTelefonoUsuarioUseCase;
    private final ActualizarContrasenaUsuarioUseCase actualizarContrasenaUsuarioUseCase;
    private final CambiarRolUsuarioUseCase cambiarRolUsuarioUseCase;

    private final ActivarUsuarioUseCase activarUsuarioUseCase;
    private final DesactivarUsuarioUseCase desactivarUsuarioUseCase;
    private final BloquearUsuarioUseCase bloquearUsuarioUseCase;

    @PostMapping
    public ResponseEntity<UsuarioIdResponse> registrar(
            @Valid @RequestBody final RegistrarUsuarioRequest request) {

        UUID usuarioId = registrarUsuarioUseCase.registrar(
                UsuarioRestMapper.toRegistrarCommand(request)
        );

        URI location = URI.create("/api/v1/usuarios/" + usuarioId);

        return ResponseEntity
                .created(location)
                .body(UsuarioRestMapper.toUsuarioIdResponse(usuarioId));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarTodos() {

        List<UsuarioModel> usuarios = listarUsuariosUseCase.listarTodos();

        return ResponseEntity.ok(
                UsuarioRestMapper.toUsuarioResponseList(usuarios)
        );
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<UsuarioResponse> consultarPorId(
            @PathVariable final UUID usuarioId) {

        UsuarioModel usuario = consultarUsuarioUseCase
                .consultarPorId(usuarioId)
                .orElseThrow(() ->
                        com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException
                                .becauseUsuarioDoesNotExist()
                );

        return ResponseEntity.ok(
                UsuarioRestMapper.toUsuarioResponse(usuario)
        );
    }

    @PatchMapping("/{usuarioId}/nombre")
    public ResponseEntity<Void> actualizarNombre(
            @PathVariable final UUID usuarioId,
            @Valid @RequestBody final ActualizarNombreUsuarioRequest request) {

        actualizarNombreUsuarioUseCase.actualizarNombre(
                UsuarioRestMapper.toActualizarNombreCommand(usuarioId, request)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/email")
    public ResponseEntity<Void> actualizarEmail(
            @PathVariable final UUID usuarioId,
            @Valid @RequestBody final ActualizarEmailUsuarioRequest request) {

        actualizarEmailUsuarioUseCase.actualizarEmail(
                UsuarioRestMapper.toActualizarEmailCommand(usuarioId, request)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/telefono")
    public ResponseEntity<Void> actualizarTelefono(
            @PathVariable final UUID usuarioId,
            @Valid @RequestBody final ActualizarTelefonoUsuarioRequest request) {

        actualizarTelefonoUsuarioUseCase.actualizarTelefono(
                UsuarioRestMapper.toActualizarTelefonoCommand(usuarioId, request)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/contrasena")
    public ResponseEntity<Void> actualizarContrasena(
            @PathVariable final UUID usuarioId,
            @Valid @RequestBody final ActualizarContrasenaUsuarioRequest request) {

        actualizarContrasenaUsuarioUseCase.actualizarContrasena(
                UsuarioRestMapper.toActualizarContrasenaCommand(usuarioId, request)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/rol")
    public ResponseEntity<Void> cambiarRol(
            @PathVariable final UUID usuarioId,
            @Valid @RequestBody final CambiarRolUsuarioRequest request) {

        cambiarRolUsuarioUseCase.cambiarRol(
                UsuarioRestMapper.toCambiarRolCommand(usuarioId, request)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/activar")
    public ResponseEntity<Void> activar(
            @PathVariable final UUID usuarioId) {

        activarUsuarioUseCase.activar(
                UsuarioRestMapper.toActivarCommand(usuarioId)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable final UUID usuarioId) {

        desactivarUsuarioUseCase.desactivar(
                UsuarioRestMapper.toDesactivarCommand(usuarioId)
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{usuarioId}/bloquear")
    public ResponseEntity<Void> bloquear(
            @PathVariable final UUID usuarioId) {

        bloquearUsuarioUseCase.bloquear(
                UsuarioRestMapper.toBloquearCommand(usuarioId)
        );

        return ResponseEntity.noContent().build();
    }
}
