package com.deysiparedest1.Service;

import com.deysiparedest1.Model.Bicicleta;

import java.util.List;

public interface IBicicletaService {
    Bicicleta save(Bicicleta bicicleta) throws Exception;
    Bicicleta update(Bicicleta bicicleta, Integer id) throws Exception;
    List<Bicicleta> findAll() throws Exception;
    Bicicleta findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}