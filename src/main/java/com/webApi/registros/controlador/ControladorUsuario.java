package com.webApi.registros.controlador;

import com.webApi.registros.model.Usuario;
import com.webApi.registros.model.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/usuarios")
@AllArgsConstructor
@RestController
public class ControladorUsuario {

    private final UsuarioRepository repository;

    @GetMapping("/{id}")
    public ResponseEntity<Usuario>getUsuario(@PathVariable Long id){
        Usuario user = repository.findById(id).orElse(null);
        return (user==null)?ResponseEntity.notFound().build():ResponseEntity.ok(user);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<Usuario>>getUsuarios(){
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<Usuario> guardarUsurio(@RequestBody Usuario user){
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(user));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity eliminarUsuario(@PathVariable Long id){
        repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Usuario>editarUsuario(@RequestBody Usuario u,@PathVariable Long id){

        return ResponseEntity.status(HttpStatus.CREATED).body(
                repository.findById(id).map(user->{
                    user.setEmail(u.getEmail());
                    user.setPassword(u.getPassword());
                    return repository.save(user);
        }).orElse(null)

        );
    }
}
