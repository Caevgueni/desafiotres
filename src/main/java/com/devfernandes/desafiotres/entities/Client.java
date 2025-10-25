package com.devfernandes.desafiotres.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="tb_client")
public class Client {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Size(min = 3, max =80, message="nome precisa ser minimo 3 e maximo 80 caracter")
	@NotBlank(message="campo requerido")
	private String name;
	private String cpf;
	private Double income;
	
	
    @PastOrPresent(message="data de nacimento invalido")
	private LocalDate birthDate;
	
	@Positive(message="o valor deve ser positivo")
	private Integer   children;
	
	
	
	public Client() {
		
	}



	public Client(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer chindren) {
		this.id = id;
		this.name = name;
		this.cpf = cpf;
		this.income = income;
		this.birthDate = birthDate;
		this.children=chindren;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getCpf() {
		return cpf;
	}



	public void setCpf(String cpf) {
		this.cpf = cpf;
	}



	public Double getIncome() {
		return income;
	}



	public void setIncome(Double income) {
		this.income = income;
	}



	public LocalDate getBirthDate() {
		return birthDate;
	}



	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}



	public Integer getChildren() {
		return children;
	}



	public void setChildren(Integer children) {
		this.children = children;
	}
	
	

	
}
