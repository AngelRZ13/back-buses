package com.example.demo.controller;

import com.example.demo.entity.Bus;
import com.example.demo.service.BusService;
import com.example.demo.util.AppSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/civa")
@RestController
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping("/bus")
    @ResponseBody
    public Page<Bus> getAllBuses(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size) {
        return busService.listarTodos(page, size);
    }

    @GetMapping("/bus/{id}")
    @ResponseBody
    public ResponseEntity<List<Bus>> getBusById(@PathVariable int id)  {
        List<Bus> lstSalida = busService.listarBusesPorId(id);
        return ResponseEntity.ok(lstSalida);

    }
}
