package com.course.springboot.reactor2.app.handler;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.course.springboot.reactor2.app.model.Producto;
import com.course.springboot.reactor2.app.service.ProductoService;

import reactor.core.publisher.Mono;

@Component
public class ProductoHandler {
	@Autowired
	private ProductoService service;

	public Mono<ServerResponse> listar(ServerRequest request){
		return ServerResponse.ok()
					.contentType(MediaType.APPLICATION_JSON)
					.body(service.findAll(), Producto.class);
		
	}
}
