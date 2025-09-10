package com.course.springboot.reactor2.app;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

import com.course.springboot.reactor2.app.model.Categoria;
import com.course.springboot.reactor2.app.model.Producto;
import com.course.springboot.reactor2.app.service.ProductoService;


import reactor.core.publisher.Flux;



@SpringBootApplication
public class SpringBootWebfluxApirestApplication {
	@Autowired
	private ProductoService dao;
	
	@Autowired
	private ReactiveMongoTemplate mongoTemplate;
	
	private static final Logger log= LoggerFactory.getLogger(SpringBootWebfluxApirestApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootWebfluxApirestApplication.class, args);
	}
	public void run(String... args) throws Exception {
		mongoTemplate.dropCollection("productos").subscribe();
		mongoTemplate.dropCollection("categorias").subscribe();
		
		Categoria electronico = new Categoria("Electronico");
		Categoria deporte = new Categoria("Deporte");
		Categoria computacion = new Categoria("Computacion");
		Categoria mueble = new Categoria("Mueble");
		
		
		Flux.just(electronico, deporte, computacion, mueble)
		.flatMap(dao::saveCategoria)
		.doOnNext(c->{
			log.info("Categoria creada: "+c.getNombre() + "id" + c.getId());
		}).thenMany(

				 Flux.just(
				            new Producto("TV Panasonic", 4656.58, electronico),
				            new Producto("Sony Alpha 7", 5678.99, electronico),
				            new Producto("Macbook Pro M2", 3500.00, computacion),
				            new Producto("Bicicleta Eléctrica", 2899.50,deporte )
				        )
				 .flatMap(producto->{ 
					 producto.setCreateAt(new Date());
					return dao.save(producto);
					 })
				
				
				
				
				).subscribe(producto -> log.info("Insert: "+ producto.getId()+"   "+ producto.getNombre()));
		 
	
		
	}

}
