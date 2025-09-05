package br.com.alura.codechella.infra.controller;

import br.com.alura.codechella.application.usecases.CadastrarUsuario;
import br.com.alura.codechella.application.usecases.ListarUsuarios;
import br.com.alura.codechella.domain.entities.usuario.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {


    private final CadastrarUsuario cadastrarUsuario;
    private final ListarUsuarios listarUsuarios;

    public UsuarioController (CadastrarUsuario cadastrarUsuario, ListarUsuarios listarUsuarios) {
        this.cadastrarUsuario = cadastrarUsuario;
        this.listarUsuarios = listarUsuarios;
    }

    @PostMapping
    public ResponseEntity<UsuarioDto> criarUsuario(@RequestBody UsuarioDto dto) {
        Usuario salvo = cadastrarUsuario.cadastrarUsuario(new Usuario(dto.cpf(), dto.nome(), dto.nascimento(), dto.email()));

        return ResponseEntity.ok().body(new UsuarioDto(salvo.getCpf(), salvo.getNome(), salvo.getNascimento(), salvo.getEmail()));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDto>> obterUsuarios() {
        return ResponseEntity.ok().body(
                listarUsuarios.obterTodosUsuarios().stream()
                        .map(u -> new UsuarioDto(u.getCpf(), u.getNome(), u.getNascimento(), u.getEmail()))
                        .collect(Collectors.toList())
        );
    }

}
