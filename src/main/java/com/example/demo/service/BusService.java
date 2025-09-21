package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Bus;
import com.example.demo.repository.BusRepository;

@Service
public class BusService {
	
	@Autowired
	private BusRepository repo;
	
	public Page<Bus> listarTodos(int page, int size){
		Pageable pageable = PageRequest.of(page, size);
		return repo.listarTodos(pageable);
	}
	
	public List<Bus> listarBusesPorId(int id){
		return repo.listarBusesPorId(id);
	}
}
