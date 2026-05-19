package alunoAv.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import alunoAv.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}
