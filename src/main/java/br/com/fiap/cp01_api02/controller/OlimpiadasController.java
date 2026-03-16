package br.com.fiap.cp01_api02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
//Responsável por ler as anotações
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/olimpiadas")
public class OlimpiadasController {
    @GetMapping("/2028")
    public String olimpiadas() {
        return "A próxima Olimpiadas será em 2028";
    }
}
