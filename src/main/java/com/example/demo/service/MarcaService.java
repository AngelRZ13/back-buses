package com.example.demo.service;

import com.example.demo.entity.Marca;
import com.example.demo.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository repoMarca;

    public List<Marca> listaMarcas(){
        return repoMarca.findAll();
    }

}
