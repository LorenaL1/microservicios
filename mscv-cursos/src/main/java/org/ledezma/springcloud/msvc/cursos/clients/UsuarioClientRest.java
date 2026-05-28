package org.ledezma.springcloud.msvc.cursos.clients;

import org.ledezma.springcloud.msvc.cursos.models.Usuario;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "msvc-usuarios", url="localhost:8081")
public interface UsuarioClientRest {
    @GetMapping("/{cursoId}")
    public Usuario detalle(@PathVariable Long cursoId);

    @PostMapping("/")
    Usuario crear(@RequestBody Usuario usuario);

    @GetMapping("/usuarios-por-curso")
    List<Usuario> obtenerAlumnosPorCurso(@RequestParam Iterable<Long> ids);
}
