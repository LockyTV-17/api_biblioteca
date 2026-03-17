package br.com.mesttra.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.mesttra.dao.AutorDAO;
import br.com.mesttra.model.AutorModel;

@Service
public class AutoreService {

    private  final AutorDAO autorDAO;

    public AutoreService(AutorDAO autorDAO) {
        this.autorDAO = autorDAO;
    }

 // LISTAR TODOS
    public List <AutorModel> listarTodasOsAutores() {
        return autorDAO.buscarTodosAutores();
    }

    // BUSCAR POR ID
    public AutorModel buscarPoId(Integer id) {
        return autorDAO.buscarPorId(id);
    }

    // BUSCAR POR NOME
    public  AutorModel buscarPorAutor(String autor){
        return autorDAO.buscarPorAutor(autor);
    }

    // SALVAR
    public AutorModel salvar(AutorModel autor) {
        return autorDAO.salvar(autor);
    }

    // ATUALIZAR
    public AutorModel atualizar(Integer id, AutorModel autor) {
        return autorDAO.atualizar(id, autor);
    }

    // REMOVER
    public boolean remover(Integer id) {
        return autorDAO.deletar(id);
    }
    
}
