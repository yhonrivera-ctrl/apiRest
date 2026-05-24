package com.protec.apirest.repository;

import com.protec.apirest.entitys.Maker;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MakerRepository extends CrudRepository<Maker,Long> {

}
