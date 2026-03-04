package com.example.desafio.ksi.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErroResposta {

	@NotNull
	private LocalDateTime timestamp;
	
	@NotNull
	private Integer status;
	
	@NotBlank
	private String titulo;
	
	@NotBlank
	private String mensagem;
	
	@NotBlank
	private String caminho;
	
	@NotEmpty
	private List<ErroValidacao> erros = new ArrayList<>();
	
	public ErroResposta(LocalDateTime timestamp, Integer status, String titulo,
			String mensagem, String caminho) {
		this.timestamp = timestamp;
		this.status = status;
		this.titulo = titulo;
		this.mensagem = mensagem;
		this.caminho = caminho;
	}

	public void adicionarErro(String mensagem, String campo) {
		this.erros.add(new ErroValidacao(mensagem, campo));
	}
	
	@Data
	@NoArgsConstructor
	public static class ErroValidacao {
		
		@NotBlank
		private String mensagem;
		
		@NotBlank
		private String campo;

		public ErroValidacao(String mensagem, String campo) {
			this.mensagem = mensagem;
			this.campo = campo;
		}	
	}
}
