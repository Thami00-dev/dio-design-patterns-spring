package one.digitalinnovation.gof.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ProjetoController {

    @GetMapping("/projetos")
    public List<String> listarProjetos(){

        return List.of(
                "Apollo - Em andamento",
                "Orion - Concluido",
                "Zeus - Pendente",
                "Hermes - Cancelado"
        );
    }

}