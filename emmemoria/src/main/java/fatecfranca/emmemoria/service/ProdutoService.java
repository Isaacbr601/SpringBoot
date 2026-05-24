package fatecfranca.emmemoria.service;

import fatecfranca.emmemoria.model.Produto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    // cria a lista de produo
    List<Produto> lista = new ArrayList<Produto>();
    private Long nextInt = 1L;

    //retorna todos os produtos da lista
    public List<Produto> listar(){
        return lista;
    }

    //adiciona um novo produto na lista
    public Produto cria(Produto novo){
        novo.setId(nextInt);
        nextInt++; //prepara a próxima edição
        lista.add(novo);
        return novo;
    }
    //remove um produto da lista
    public boolean remove(Long id){
        //removeIF
        for (Produto p: lista){
            if (p.getId().equals(id)){
                return true;
            }
        }
        return false; //não encontrou
    }


    //atualiza um produto da lista
    public Produto atualizar(Long id, Produto novo) {
     for(int i=0; i< lista.size(); i++){
         if (lista.get(i).getId().equals(id)){
             //achei
             novo.setId(id);
             lista.set(i, novo);
             return novo;
         }
     }
      return null;
    }
}
