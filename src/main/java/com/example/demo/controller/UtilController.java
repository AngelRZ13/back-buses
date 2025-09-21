package com.example.demo.controller;

import com.example.demo.entity.Bus;
import com.example.demo.entity.Marca;
import com.example.demo.service.BusService;
import com.example.demo.service.MarcaService;
import com.example.demo.util.AppSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/utils")
@RestController
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class UtilController {

    @Autowired
    private MarcaService marcaService;

    @GetMapping("/marca")
    @ResponseBody
    public List<Marca> getAllMarcas() {
       return marcaService.listaMarcas();
    }

}
