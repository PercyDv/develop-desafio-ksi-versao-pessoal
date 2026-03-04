package com.example.desafio.ksi.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

@Component
public class ViaCepClient {

	private final RestTemplate restTemplate;
	private final String viaCepUrl;

	public ViaCepClient(RestTemplate restTemplate) {
	    this.restTemplate = restTemplate;
	    this.viaCepUrl = "https://viacep.com.br/ws";
	}

	public ViaCepResponse buscarCep(String cep) {
		try {
			String url = viaCepUrl + "/" + cep + "/json/";
			return restTemplate.getForObject(url, ViaCepResponse.class);

		} catch (HttpClientErrorException.NotFound e) {
			ViaCepResponse response = new ViaCepResponse();
			response.setErro(true);
			response.setCep(cep);
			return response;

		} catch (ResourceAccessException e) {
			throw new RuntimeException("Erro de comunicação com ViaCEP: " + e.getMessage(), e);
		}
	}
}