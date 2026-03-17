package br.com.mesttra.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.mesttra.model.CategoriaModel;
import br.com.mesttra.service.CategoriaService;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public List<CategoriaModel> listar() {
        return service.listarTodasAsCategorias();
    }

    // BUSCAR POR ID
    // Anotação para mapear requisições HTTP GET para o método buscar(), ou seja
    // quando alguém fizer um GET nessa URL seguida de um número (ex: /categoria/id/1), execute este método
    @GetMapping("/id/{id}")
    public ResponseEntity<CategoriaModel> buscar(@PathVariable("id") Integer id) {

        CategoriaModel categoria = service.buscarPorId(id);

        if (categoria == null) {
            // Retorna status 404 Not Found se a categoria não for encontrada
            return ResponseEntity.notFound().build();
        }

        // Retorna a categoria encontrada com status 200 OK
        return ResponseEntity.ok(categoria);
    }

    // BUSCAR POR CATEGORIA
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<CategoriaModel> buscar(@PathVariable("categoria") String categoriaNome) {

        CategoriaModel categoria = service.buscarPorCategoria(categoriaNome);

        if (categoria == null) {
            // Retorna status 404 Not Found se a categoria não for encontrada
            return ResponseEntity.notFound().build();
        }

        // Retorna a categoria encontrada com status 200 OK
        return ResponseEntity.ok(categoria);
    }

    // CRIAR
    // Anotação para mapear requisições HTTP POST (/categoria/) para o método criar(), ou seja
    // quando alguém fizer um POST nessa URL, execute este método
    @PostMapping("/criar")
    public ResponseEntity<CategoriaModel> criar(@RequestBody CategoriaModel categoria) {
        CategoriaModel criarCategoria = service.salvar(categoria);
        if (criarCategoria == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(criarCategoria);
    }

    // ATUALIZAR
    // Anotação para mapear requisições HTTP PUT para o método atualizar(), ou seja
    // quando alguém fizer um PUT nessa URL seguida de um número (ex: /categoria/id/1), execute este método
    @PutMapping("/id/{id}")
    public ResponseEntity<CategoriaModel> atualizar(@PathVariable("id") Integer id,
            @RequestBody CategoriaModel categoria) {

        CategoriaModel atualizado = service.atualizar(id, categoria);

        if (atualizado == null) {
            // Retorna status 404 Not Found se a categoria não for encontrada
            return ResponseEntity.notFound().build();
        }

        // Retorna a categoria atualizada com status 200 OK
        return ResponseEntity.ok(atualizado);
    }

    // REMOVER
    // Anotação para mapear requisições HTTP DELETE para o método remover(), ou seja
    // quando alguém fizer um DELETE nessa URL seguida de um número (ex: /categoria/id/1), execute este método
    @DeleteMapping("/id/{id}")
    public ResponseEntity<?> remover(@PathVariable("id") Integer id) {
        try {
            boolean removido = service.remover(id);

            if (!removido) {
                // Retorna status 404 Not Found se a categoria não for encontrada
                return ResponseEntity.notFound().build();
            }

            // Retorna status 204 No Content se a remoção for bem-sucedida
            return ResponseEntity.noContent().build();

        } catch (RuntimeException ex) {
            String msg = ex.getMessage();
            // Como aqui pode ocorrer um erro de SQL, retornamos http status 409 Conflict que é o status
            // mais adequado para indicar que houve um conflito no servidor (no caso, um erro de banco de dados)
            // e também retornamos uma mensagem de erro no corpo da resposta.
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of("erro", msg));
        }
    }
}
