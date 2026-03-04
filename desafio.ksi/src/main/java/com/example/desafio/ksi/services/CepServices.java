package com.example.desafio.ksi.services;

import com.example.desafio.ksi.model.CepEntity;
import com.example.desafio.ksi.model.enums.Status;
import com.example.desafio.ksi.repository.CepRepository;
import com.example.desafio.ksi.exception.RegraNegocioException;
import com.example.desafio.ksi.client.ViaCepClient;
import com.example.desafio.ksi.client.ViaCepResponse;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CepServices {

	private final CepRepository cepRepository;
	private final ViaCepClient viaCepClient;

	public CepServices(CepRepository cepRepository, ViaCepClient viaCepClient) {
		this.cepRepository = cepRepository;
		this.viaCepClient = viaCepClient;
	}

	public CepEntity salvar(CepEntity cepEntity) {
		if (cepRepository.existsByCep(cepEntity.getCep())) {
			throw new RuntimeException("CEP já cadastrado!");
		}
		return cepRepository.save(cepEntity);
	}

	public List<CepEntity> listarTodos() {
		return cepRepository.findAll();
	}

	public CepEntity buscarPorId(Long id) {
		return cepRepository.findById(id).orElseThrow(() -> new RuntimeException("CEP não encontrado com id: " + id));
	}

	public CepEntity atualizar(Long id, CepEntity cepEntity) {
		CepEntity cepExistente = buscarPorId(id);
		cepExistente.setCep(cepEntity.getCep());
		cepExistente.setLogradouro(cepEntity.getLogradouro());
		cepExistente.setBairro(cepEntity.getBairro());
		cepExistente.setLocalidade(cepEntity.getLocalidade());
		cepExistente.setUf(cepEntity.getUf());
		cepExistente.setComplemento(cepEntity.getComplemento());
		cepExistente.setEstado(cepEntity.getEstado());
		return cepRepository.save(cepExistente);
	}

	public void deletar(Long id) {
		if (!cepRepository.existsById(id)) {
			throw new RuntimeException("CEP não encontrado com id: " + id);
		}
		cepRepository.deleteById(id);
	}

	public CepEntity consultarPorCep(String cep) {

		if (cep == null || !cep.matches("\\d{8}")) {
			throw RegraNegocioException.cepInvalido(cep);
		}

		return cepRepository.findByCep(cep).orElseGet(() -> consultarViaCepEPersistir(cep));
	}

	private CepEntity consultarViaCepEPersistir(String cep) {
		CepEntity novoCep = new CepEntity();
		novoCep.setCep(cep);
		novoCep.setCreatedAt(LocalDateTime.now());

		try {
			ViaCepResponse response = viaCepClient.buscarCep(cep);
			if (response.possuiErro()) {
				novoCep.setStatus(Status.NOT_FOUND);
			} else {
				novoCep.setStatus(Status.SUCCESS);
				novoCep.setLogradouro(response.getLogradouro());
				novoCep.setBairro(response.getBairro());
				novoCep.setLocalidade(response.getLocalidade());
				novoCep.setUf(response.getUf());
				novoCep.setComplemento(response.getComplemento() != null ? response.getComplemento() : "");
				novoCep.setEstado(response.getUf());
			}
			novoCep.setUpdatedAt(LocalDateTime.now());
			return cepRepository.save(novoCep);
		} catch (Exception e) {
			novoCep.setStatus(Status.ERROR);
			novoCep.setUpdatedAt(LocalDateTime.now());
			return cepRepository.save(novoCep);
		}
	}
}