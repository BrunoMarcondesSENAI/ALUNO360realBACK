package alunoAv.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import alunoAv.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	Usuario findByEmail(String email);
}
