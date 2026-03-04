package com.example.desafio.ksi.exception;

public class RegraNegocioException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
	
	public static RegraNegocioException cepJaCadastrado(String cep) {
        return new RegraNegocioException("CEP - " + cep + " já está cadastrado");
    }
	
	public static RegraNegocioException cepInvalido(String cep) {
        return new RegraNegocioException("CEP - " + cep + " não está no formato válido");
    }
	
	public static RegraNegocioException cepInexistente(String cep) {
        return new RegraNegocioException("CEP - " + cep + " não foi encontrado na base de dados");
    }
}
