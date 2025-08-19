package br.ifpr.aloMundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.ifpr.aloMundo.controller.aloMundoController;

@RestController
@RequestMapping("/LucasGabrielLindo")
public class LucasLindo {
    
    @GetMapping
    public Integer lucasLindissimo(){
        Integer lucas = 17;
        System.out.println(lucas);
        return lucas;
    }
}
