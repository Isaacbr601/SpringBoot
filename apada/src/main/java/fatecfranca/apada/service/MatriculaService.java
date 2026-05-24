package fatecfranca.apada.service;

import fatecfranca.apada.model.Matricula;
import fatecfranca.apada.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Transactional
    public Matricula criarMatricula(Matricula matricula) {
        matricula.setStatus("PENDENTE");
        return matriculaRepository.save(matricula);
    }

    @Transactional
    public Matricula analisarPelaSecretaria(Long id) {
        Matricula m = matriculaRepository.findById(id).orElse(null);
        if (m != null) {
            m.setStatus("ANALISADA");
            return matriculaRepository.save(m);
        }
        return null;
    }

    @Transactional
    public Matricula aprovarPelaDiretora(Long id) {
        Matricula m = matriculaRepository.findById(id).orElse(null);
        if (m != null && m.getStatus().equals("ANALISADA")) {
            m.setStatus("APROVADA");
            return matriculaRepository.save(m);
        }
        return null;
    }
}