package sskah.com.github.javacontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping
@RestController
public class PingController {

    @Autowired
    public Environment environment;
    // esse trecho de codigo adiciona o evironment para que possamos consultar informacoes de configuracao

    @GetMapping("/lista-oscar")
    public String oscar() {
        String aux = "";
        aux += "Categoria: Melhor filme\n";
        aux += "\n";
        aux += "O agente secreto\n";
        aux += "Marty Supreme\n";
        aux += "Bugonia\n";
        aux += "Pecadores\n";
        aux += "Hamnet\n";
        aux += "Valor Sentimental\n";

        return aux;
    }

    @GetMapping("/agente-secreto")
    public String agenteSecreto() {
        return "Vencedor do Oscar";
    }

    @GetMapping("/marty-supreme")
    public String martySupreme(){
        return "Timothee Lixo";
    }

    @GetMapping("/bugonia") 
    public String bugonia() {
        return "Emma Stone eu te amo!";
    }
    
    @GetMapping("/pecadores")
    public String pecadores() {
        return "Voces jamais entederiam a grandiosidade deste.";
    }

    @GetMapping("/hamnet")
    public String hamnet() {
        return "PQP TRISTEZA PROFUNDA. Pra mim pode levar melhor filme";
    }

    @GetMapping("valor-sentimental")
    public String valorSentimental() {
        return "Morre. Bomba.";
    }

    @GetMapping("port")
    public String port() {
        String porta = environment.getProperty("local.server.port");
        return porta;
    }

    @GetMapping("name")
    public String name() {
        String name = environment.getProperty("spring.application.name");
        return name;
    }
    
}