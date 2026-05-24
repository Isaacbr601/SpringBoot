package fatecfranca.apada.service;

import fatecfranca.apada.model.Aluno;
import fatecfranca.apada.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Transactional(readOnly = true)
    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id).orElse(null);
    }

    @Transactional
    public Aluno salvar(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @Transactional
    public Aluno atualizar(Long id, Aluno dadosAtualizados) {
        Aluno alunoExistente = buscarPorId(id);
        if (alunoExistente != null) {
            alunoExistente.setNome(dadosAtualizados.getNome());
            alunoExistente.setEmail(dadosAtualizados.getEmail());
            alunoExistente.setTelefone(dadosAtualizados.getTelefone());
            alunoExistente.setCondicaoAuditiva(dadosAtualizados.getCondicaoAuditiva());
            return alunoRepository.save(alunoExistente);
        }
        return null;
    }

    @Transactional
    public boolean deletar(Long id) {
        if (alunoRepository.existsById(id)) {
            alunoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}