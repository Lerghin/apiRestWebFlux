package com.course.springboot.reactor2.app.model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Document(collection="productos")
public class Producto {
	
@Id
 private String id;
@NotEmpty
private String nombre;
@NotNull
private Double precio;

@Valid
@NotNull
private Categoria categoria;

public Categoria getCategoria() {
	return categoria;
}


public void setCategoria(Categoria categoria) {
	this.categoria = categoria;
}

@DateTimeFormat(pattern="yyyy-MM-dd")
private Date createAt;


public String getId() {
	return id;
}


public void setId(String id) {
	this.id = id;
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public Double getPrecio() {
	return precio;
}

public void setPrecio(Double precio) {
	this.precio = precio;
}

public Date getCreateAt() {
	return createAt;
}

public void setCreateAt(Date createAt) {
	this.createAt = createAt;
}



public Producto( String nombre, Double precio) {
	this.nombre = nombre;
	this.precio = precio;
}
public Producto( String nombre, Double precio, Categoria categoria) {
	this.nombre = nombre;
	this.precio = precio;
	this.categoria=categoria;
}

public Producto() {
}

public Producto(String id, String nombre, Double precio, Date createAt) {
	this.id = id;
	this.nombre = nombre;
	this.precio = precio;
	this.createAt = createAt;
}


 
 
	
	
	
}
