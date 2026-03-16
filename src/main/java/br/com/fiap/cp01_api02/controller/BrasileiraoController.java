package br.com.fiap.cp01_api02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
//Responsável por ler as anotações
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/campeonatobrasileiro")
public class BrasileiraoController {
    
    @GetMapping("/brasileirao")
    public String brasileirao() {
        return "O campeonato brasileiro de futebol é conhecido como Brasileirão";
    }

    @GetMapping("/maiorcampeao")
    public String maiorcampeao() {
        return "O maior campeão do campeonato brasileiro é o Palmeiras";
    }
}
