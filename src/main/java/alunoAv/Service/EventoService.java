package alunoAv.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import alunoAv.Entity.Evento;
import alunoAv.Repository.EventoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoService {
	
	private final EventoRepository repository;
	
	public Evento cadastrar(Evento evento) {
		return repository.save(evento);
	}
	
	public List<Evento> listar() {
		return repository.findAll();
	}
	
	public Evento buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}
	
	public Evento atualizar(Long id, Evento evento) {
		
		Evento eventoExistente = buscarPorId(id);
		
		eventoExistente.setData(evento.getData());
		eventoExistente.setDescricao(evento.getDescricao());
		eventoExistente.setHorario(evento.getHorario());
		eventoExistente.setLocal(evento.getLocal());
		eventoExistente.setNome(evento.getNome());
		
		return repository.save(eventoExistente);
	}
	
	public void deletar(Long id) {
		Evento evento = buscarPorId(id);
		
		repository.delete(evento);
	}

}