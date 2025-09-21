package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Integer> {
		
	
	@Query("select b from Bus b where b.id =?1 ")
	List<Bus> listarBusesPorId(int id_bus);

	@Query("select b from Bus b ")
	Page<Bus> listarTodos(Pageable pageable);
}
