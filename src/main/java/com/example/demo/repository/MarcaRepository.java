package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Integer>{

	
	@Query("select m from Marca m where m.id = ?1")
	List<Marca> listarMarcasPorId(int id_marca);
}
