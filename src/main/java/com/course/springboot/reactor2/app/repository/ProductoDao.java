package com.course.springboot.reactor2.app.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.course.springboot.reactor2.app.model.Producto;


//@Repository
public interface ProductoDao extends ReactiveMongoRepository<Producto, String> {

}
