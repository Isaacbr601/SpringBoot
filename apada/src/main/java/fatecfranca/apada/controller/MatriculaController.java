package fatecfranca.apada.controller;

import fatecfranca.apada.model.Matricula;
import fatecfranca.apada.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @PostMapping
    public ResponseEntity<Matricula> solicitarMatricula(@RequestBody Matricula matricula) {
        Matricula nova = matriculaService.criarMatricula(matricula);
        return ResponseEntity.status(201).body(nova);
    }

    @PutMapping("/{id}/analisar")
    public ResponseEntity<Matricula> analisar(@PathVariable Long id) {
        Matricula m = matriculaService.analisarPelaSecretaria(id);
        return m != null ? ResponseEntity.ok(m) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/aprovar")
    public ResponseEntity<Matricula> aprovar(@PathVariable Long id) {
        Matricula m = matriculaService.aprovarPelaDiretora(id);
        return m != null ? ResponseEntity.ok(m) : ResponseEntity.badRequest().build();
    }
}