package com.deysiparedest1.Controlador;

import com.deysiparedest1.Model.Bicicleta;
import com.deysiparedest1.Service.IBicicletaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Bicicleta")
public class BicicletaController {

    private final IBicicletaService service;

    @GetMapping
    public List<Bicicleta> findAll() throws Exception {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Bicicleta findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    @PostMapping
    public Bicicleta save(@RequestBody Bicicleta bicicleta) throws Exception {
        return service.save(bicicleta);
    }

    @PutMapping("/{id}")
    public Bicicleta update(@PathVariable("id") Integer id, @RequestBody Bicicleta bicicleta) throws Exception {
        return service.update(bicicleta, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
    }
}
