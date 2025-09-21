package com.example.demo.entity;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "Buses")
@Entity
public class Bus {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "numero_bus")
	private int numero;
	
	private String placa;
	
	@Temporal(TemporalType.DATE)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "America/Lima")
	@Column(name = "fecha_creacion")
	private Date fecha;
	
	private String caracteristicas;
	
	@ManyToOne
	@JoinColumn(name = "id_marca", nullable = true)
	private Marca marca;

	private boolean Estado;
}
