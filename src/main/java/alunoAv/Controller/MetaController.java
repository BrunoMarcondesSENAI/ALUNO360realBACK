package alunoAv.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import alunoAv.Entity.Meta;
import alunoAv.Service.MetaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/metas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class MetaController {
	
	private final MetaService service;
	
	@PostMapping
	public Meta cadastrar(@RequestBody Meta meta) {
		return service.cadastrar(meta);
	}
	
	@GetMapping
	public List<Meta> listar() {
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Meta buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public Meta atualizar(
			@PathVariable Long id,
			@RequestBody Meta meta) {	
		return service.atualizar(id, meta);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Meta deletada com sucesso";
	}

}
