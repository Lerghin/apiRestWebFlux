package com.course.springboot.reactor2.app.handler;


import java.net.URI;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.reactive.function.BodyInserters.*;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import org.springframework.web.reactive.function.BodyInserters;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import com.course.springboot.reactor2.app.model.Producto;
import com.course.springboot.reactor2.app.service.ProductoService;


@Component
public class ProductoHandler {
	@Autowired
	private ProductoService service;
	@Autowired
	private Validator validator;

	public Mono<ServerResponse> listar(ServerRequest request){
		return ServerResponse.ok()
					.contentType(MediaType.APPLICATION_JSON)
					.body(service.findAll(), Producto.class);
		
	}
	
	
	
	public Mono<ServerResponse> ver(ServerRequest request) {
	    String id = request.pathVariable("id");
	    return service.findById(id)
	            .flatMap(p -> ServerResponse
	                    .ok()
	                    .contentType(MediaType.APPLICATION_JSON) // Usar APPLICATION_JSON, ya que APPLICATION_JSON_UTF8 está obsoleto.
	                    .body(BodyInserters.fromValue(p))) // Usar BodyInserters.fromValue para el cuerpo de la respuesta.
	            .switchIfEmpty(ServerResponse.notFound().build());
	}
	

public Mono<ServerResponse> crear(ServerRequest request) {
    return request.bodyToMono(Producto.class)
        .flatMap(p -> {
            Errors errors = new BeanPropertyBindingResult(p, Producto.class.getName());
            validator.validate(p, errors);

            // Si hay errores de validación, se construye una respuesta de error más clara.
            if (errors.hasErrors()) {
                // Se recolectan los mensajes de error en una lista de cadenas.
                List<String> errorMessages = errors.getFieldErrors().stream()
                    .map(fieldError -> "El campo '" + fieldError.getField() + "' " + fieldError.getDefaultMessage())
                    .collect(Collectors.toList());
                
                // Se crea un mapa para la respuesta JSON, incluyendo una clave 'errors'.
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
                errorResponse.put("errors", errorMessages);
                
                // Se devuelve una respuesta 400 Bad Request con el objeto JSON de errores.
                return ServerResponse.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(errorResponse);
            } else {
                // Si la validación es exitosa, se procede a guardar el producto.
                if (p.getCreateAt() == null) {
                    p.setCreateAt(new Date());
                }
                
                return service.save(p)
                    .flatMap(pdb -> ServerResponse
                        .created(URI.create("/api/v2/productos/".concat(pdb.getId())))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(pdb))
                    .onErrorResume(e -> ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .bodyValue("Error al crear el producto: " + e.getMessage()));
            }
        });
}
	
	
	public Mono<ServerResponse> editar(ServerRequest request){
		Mono<Producto> producto= request.bodyToMono(Producto.class);
		String id= request.pathVariable("id");
		Mono<Producto> productoDb= service.findById(id);
		return productoDb.zipWith(producto,(db,req)->{
			db.setNombre(req.getNombre());
			db.setPrecio(req.getPrecio());
			db.setCategoria(req.getCategoria());
			return db;
			
		}).flatMap(p->ServerResponse.created(URI.create("/api/v2/productos/".concat(p.getId())))
				.contentType(MediaType.APPLICATION_JSON)
				.body(service.save(p), Producto.class))
				  .switchIfEmpty(ServerResponse.notFound().build());
		
		
	}
	
	public Mono<ServerResponse> delete(ServerRequest request){
		String id= request.pathVariable("id");
		Mono <Producto> productoDb= service.findById(id);
		return productoDb.flatMap(p-> service.delete(p).then(ServerResponse.noContent().build()))
				.switchIfEmpty(ServerResponse.notFound().build());
	}
	
	
}
