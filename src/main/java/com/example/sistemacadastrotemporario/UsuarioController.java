package com.example.sistemacadastrotemporario;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


// a função do restController pelo que entendi e basicamente receber as informaçoes que o usuario da
//internet esta pedindo traduzir isso para o sistema e encaminha o pedido para o local solicitado
// como uma recepcionista
@RestController // aqui estamso cuidando da rota da internet po isso do RestController


public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;

    }

    private String usuarioLogado = null;
    private java.time.LocalDateTime horaDoLogin = null;

    // ^ vai simular o controle de tempo do login

    // ROTA 1: CADASTRO (Salva o usuário enviado pela internet direto no banco)
    @PostMapping("/cadastro")
    public String cadastro(@RequestBody Usuario dadosLogin) {
        usuarioRepository.save(dadosLogin);
        return "Usuário cadastrado com sucesso!";
    }


    // ROTA 2: LOGIN (Esse é o guichê que valida a senha e liga o cronômetro)
    @PostMapping("/login")
    public String fazerLogin(@RequestBody Usuario dadosLogin) {
        Iterable<Usuario> usuarios = usuarioRepository.findAll();

        for (Usuario u : usuarios) {
            if (u.getUsername().equals(dadosLogin.getUsername()) && u.getPassword().equals(dadosLogin.getPassword())) {
                this.usuarioLogado = u.getUsername();
                this.horaDoLogin = java.time.LocalDateTime.now();
                return "Login Realizado com sucesso! Você tem 1 minuto de acesso.";
            }
        }
        return "Usuário e senha incorretos!";
    }

    @GetMapping ("/acesso-garantido")

    public String acessarAreaProtegida(){
        if (this.usuarioLogado == null || this.horaDoLogin == null) {
            return "acesso negado: Você não fez o login !";

        }
        java.time.LocalDateTime agora = java.time.LocalDateTime.now();

        long segundosPassados = java.time.Duration.between(this.horaDoLogin, agora).toSeconds();

        if (segundosPassados>60){
            this.usuarioLogado = null;
            this.horaDoLogin = null;
        return "sessão finalizada  com sucesso";

        }
        return "Parabens, " + this.usuarioLogado;

    }
}
