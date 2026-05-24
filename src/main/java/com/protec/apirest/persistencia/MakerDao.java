package com.protec.apirest.persistencia;

import com.protec.apirest.entitys.Maker;

import java.util.List;
import java.util.Optional;

public interface MakerDao {

    Optional<Maker> findById(Long id);

    List<Maker>findAll();

    void save(Maker maker);

    void deleteById(Long id);
}
