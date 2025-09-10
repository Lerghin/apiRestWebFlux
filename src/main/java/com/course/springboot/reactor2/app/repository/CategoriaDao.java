package com.course.springboot.reactor2.app.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.course.springboot.reactor2.app.model.Categoria;




public interface CategoriaDao extends ReactiveMongoRepository<Categoria, String>{

}