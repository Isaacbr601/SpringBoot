package fatecfranca.edu.produtos_db.service;

import fatecfranca.edu.produtos_db.model.Produto;
import fatecfranca.edu.produtos_db.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository repo;
    // injeção de dependência ocorre pelo construtor
    public ProdutoService(ProdutoRepository repo){
        this.repo = repo;
    }
    // listar os produtos
    public List<Produto> listar(){
        return repo.findAll();
    }
    // buscar por id
    public Optional<Produto> buscar(Long id){
        Optional<Produto> result = repo.findById(id);
        if (result.isEmpty()){
            return null;
        }
        return result;
                
    }
    @Transactional
    public Produto salvar(Produto p){
        return repo.save(p);
    }
    @Transactional
    public void remover(Long id){
        repo.deleteById(id);
    }
}
