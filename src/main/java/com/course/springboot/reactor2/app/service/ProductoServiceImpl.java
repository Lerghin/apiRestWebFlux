package com.course.springboot.reactor2.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.course.springboot.reactor2.app.model.Categoria;
import com.course.springboot.reactor2.app.model.Producto;
import com.course.springboot.reactor2.app.repository.CategoriaDao;
import com.course.springboot.reactor2.app.repository.ProductoDao;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;



@Service
public class ProductoServiceImpl implements ProductoService {
	@Autowired
	private ProductoDao dao;
	@Autowired
	private CategoriaDao cat;
	
	
	@Override
	public Flux<Producto> findAll() {

		return dao.findAll();
	}

	@Override
	public Mono<Producto> findById(String id) {
		// TODO Auto-generated method stub
		return dao.findById(id);
	}

	@Override
	public Mono<Producto> save(Producto producto) {
		// TODO Auto-generated method stub
		return dao.save(producto);
	}

	@Override
	public Mono<Void> delete(Producto producto) {
		// TODO Auto-generated method stub
		return dao.delete(producto);
	}

	@Override
	public Flux<Producto> findAllConNombreUpperCase() {
		// TODO Auto-generated method stub
		return dao.findAll().map(producto->{
			producto.setNombre(producto.getNombre().toUpperCase());
			return producto;
			
		});
	}

	
	@Override
	public Flux<Producto> findAllConNombreUpperCaseRepeat() {
		return this.findAllConNombreUpperCase().repeat(5000);
	
	}

	@Override
	public Flux<Categoria> findAllCategoria() {
		// TODO Auto-generated method stub
		return cat.findAll();
	}

	@Override
	public Mono<Categoria> findByIdCategoria(String id) {
		// TODO Auto-generated method stub
		return cat.findById(id);
	}

	@Override
	public Mono<Categoria> saveCategoria(Categoria categoria) {
		return cat.save(categoria);
	}

	
}
