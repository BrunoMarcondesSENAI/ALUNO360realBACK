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

import alunoAv.Entity.Evento;
import alunoAv.Service.EventoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/eventos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EventoController {
	
	private final EventoService service;
	
	@PostMapping
	public Evento cadastrar(@RequestBody Evento evento) {
		return service.cadastrar(evento);
	}
	
	@GetMapping
	public List<Evento> listar() {
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Evento buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public Evento atualizar(
			@PathVariable Long id,
			@RequestBody Evento evento) {	
		return service.atualizar(id, evento);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Evento deletado com sucesso";
	}

}
