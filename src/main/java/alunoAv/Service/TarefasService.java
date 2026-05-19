package alunoAv.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import alunoAv.Entity.Tarefas;
import alunoAv.Repository.TarefasRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefasService {
	
	private final TarefasRepository repository;
	
	public Tarefas cadastrar (Tarefas tarefas) {
		return repository.save(tarefas);
	}
	
	public List<Tarefas> listar() {
		return repository.findAll();
	}
	
	public Tarefas buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Tarefas não encontradas"));
	}
	
	public Tarefas atualizar(Long id, Tarefas tarefas) {
		
		Tarefas tarefasExistente = buscarPorId(id);
		
		tarefasExistente.setDataEntrega(tarefas.getDataEntrega());
		tarefasExistente.setDescricao(tarefas.getDescricao());
		tarefasExistente.setMateria(tarefas.getMateria());
		tarefasExistente.setPrioridade(tarefas.getPrioridade());
		tarefasExistente.setStatus(tarefas.getStatus());
		tarefasExistente.setTitulo(tarefas.getTitulo());
		
		return repository.save(tarefasExistente);
	}
	
	public void deletar(Long id) {
		Tarefas tarefas = buscarPorId(id);
		
		repository.delete(tarefas);
	}

}
