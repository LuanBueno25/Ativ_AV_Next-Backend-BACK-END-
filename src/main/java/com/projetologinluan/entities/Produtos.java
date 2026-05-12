package com.projetologinluan.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
public class Produtos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@NotBlank(message = "Descrição do produto: ")
	@Column(name = "descricao")
	private String descricao;
	
	@NotBlank(message = "Digite o nome do produto: ")
	@Column(name = "nome")
	private String nome;
	
	@NotNull(message = "Digite o preço do produto: ")
	@Column(name = "preco")
	private String preco;

	@NotBlank(message = "Digite seu nome: ")
	private String url;
	
}
