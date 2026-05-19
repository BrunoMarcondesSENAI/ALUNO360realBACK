package alunoAv.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import alunoAv.Entity.Meta;
import alunoAv.Repository.MetaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetaService {
	
	private final MetaRepository repository;
	
	public Meta cadastrar(Meta meta) {
		return repository.save(meta);
	}
	
	public List<Meta> listar() {
		return repository.findAll();
	}
	
	public Meta buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Meta não encontrada"));
	}
	
	public Meta atualizar(Long id, Meta meta) {
		
		Meta metaExistente = buscarPorId(id);
		
		metaExistente.setTitulo(meta.getTitulo());
		metaExistente.setProgresso(meta.getProgresso());
		metaExistente.setPrazo(meta.getPrazo());
		metaExistente.setDescricao(meta.getDescricao());
		metaExistente.setCategoria(meta.getCategoria());
		metaExistente.setStatus(meta.getStatus());
		
		return repository.save(metaExistente);
	}
	
	public void deletar(Long id) {
		Meta meta = buscarPorId(id);
		
		repository.delete(meta);
	}

}