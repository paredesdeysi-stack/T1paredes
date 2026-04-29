package com.deysiparedest1.Service.Implementacion;

import com.deysiparedest1.Model.Bicicleta;
import com.deysiparedest1.Repository.IBicicletaRepository;
import com.deysiparedest1.Service.IBicicletaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BicicletaService implements IBicicletaService {

    private final IBicicletaRepository repo;

    @Override
    public Bicicleta save(Bicicleta bicicleta) throws Exception {
        return repo.save(bicicleta);
    }

    @Override
    public Bicicleta update(Bicicleta bicicleta, Integer id) throws Exception {
        bicicleta.setIdBicicleta(id);
        return repo.save(bicicleta);
    }

    @Override
    public List<Bicicleta> findAll() throws Exception {
        return repo.findAll();
    }

    @Override
    public Bicicleta findById(Integer id) throws Exception {
        return repo.findById(id).orElse(new Bicicleta());
    }

    @Override
    public void delete(Integer id) throws Exception {
        repo.deleteById(id);
    }
}
