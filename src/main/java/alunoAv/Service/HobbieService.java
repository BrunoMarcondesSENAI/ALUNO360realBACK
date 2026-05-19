package alunoAv.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import alunoAv.Entity.Hobbie;
import alunoAv.Repository.HobbieRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HobbieService {
	
	private final HobbieRepository repository;
	
	public Hobbie cadastrar(Hobbie hobbie) {
		return repository.save(hobbie);
	}
	
	public List<Hobbie> listar() {
		return repository.findAll();
	}
	
	public Hobbie buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Hobbie não encontrado"));
	}
	
	public Hobbie atualizar(Long id, Hobbie hobbie) {
		
		Hobbie hobbieExistente = buscarPorId(id);
		
		hobbieExistente.setNome(hobbie.getNome());
		hobbieExistente.setCategoria(hobbie.getCategoria());
		hobbieExistente.setNivelHabilidade(hobbie.getNivelHabilidade());
		hobbieExistente.setNome(hobbie.getNivelHabilidade());
		hobbieExistente.setPlataforma(hobbie.getPlataforma());
		hobbieExistente.setStatus(hobbie.getStatus());
		
		return repository.save(hobbieExistente);
	}
	
	public void deletar(Long id) {
		Hobbie hobbie = buscarPorId(id);
		
		repository.delete(hobbie);
	}

}