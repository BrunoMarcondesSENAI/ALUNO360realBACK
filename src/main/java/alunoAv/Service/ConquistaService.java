package alunoAv.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import alunoAv.Entity.Conquista;
import alunoAv.Repository.ConquistaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConquistaService {
	
	private final ConquistaRepository repository;
	
	public Conquista cadastrar(Conquista conquista) {
		return repository.save(conquista);
	}
	
	public List<Conquista> listar() {
		return repository.findAll();
	}
	
	public Conquista buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Conquista não encontrada"));
	}
	
	public Conquista atualizar(Long id, Conquista conquista) {
		
		Conquista conquistaExistente = buscarPorId(id);
		
		conquistaExistente.setCategoria(conquista.getCategoria());
		conquistaExistente.setDataConquista(conquista.getDataConquista());
		conquistaExistente.setDescricao(conquista.getDescricao());
		conquistaExistente.setNivel(conquista.getNivel());
		conquistaExistente.setPontuacao(conquista.getPontuacao());
		conquistaExistente.setTitulo(conquista.getTitulo());
		
		return repository.save(conquistaExistente);
	}
	
	public void deletar(Long id) {
		Conquista conquista = buscarPorId(id);
		
		repository.delete(conquista);
	}

}