package br.com.alura.codechella;

import br.com.alura.codechella.domain.entities.usuario.Usuario;
import br.com.alura.codechella.infra.gateways.RepositorioDeUsuarioEmArquivo;

import java.time.LocalDate;

public class UtilizaUsuariosComArquivos {

    public static void main(String[] args) {

        RepositorioDeUsuarioEmArquivo repositorio = new RepositorioDeUsuarioEmArquivo();

        repositorio.cadastrarUsuario(new Usuario("123.456.789-10", "Marcelo", LocalDate.parse("2000-10-14"), "marcelo@gamil.com"));
        repositorio.cadastrarUsuario(new Usuario("123.456.789-10", "Fernando", LocalDate.parse("2000-10-14"), "fernando@gamil.com"));
        repositorio.cadastrarUsuario(new Usuario("123.456.789-10", "Julia", LocalDate.parse("2000-10-14"), "julia@gamil.com"));
        repositorio.cadastrarUsuario(new Usuario("123.456.789-10", "Maria", LocalDate.parse("2000-10-14"), "maria@gamil.com"));

        //System.out.println(repositorio.listarTodos());

        repositorio.gravaEmArquivo("usuarios.txt");

    }

}
