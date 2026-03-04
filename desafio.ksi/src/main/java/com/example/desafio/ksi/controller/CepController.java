package com.example.desafio.ksi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.desafio.ksi.model.CepEntity;
import com.example.desafio.ksi.services.CepServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cep")
public class CepController {

	private final CepServices cepService;

	public CepController(CepServices cepService) {
		this.cepService = cepService;
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<CepEntity> buscarPorId(@PathVariable Long id) {
		CepEntity cepEntity = cepService.buscarPorId(id);
		return new ResponseEntity<>(cepEntity, HttpStatus.OK);
	}

	@GetMapping("/{cep}")
	public ResponseEntity<CepEntity> consultarPorCep(@PathVariable String cep) {
	    CepEntity resultado = cepService.consultarPorCep(cep);
	    return ResponseEntity.ok(resultado);
	}

	@GetMapping
	public ResponseEntity<List<CepEntity>> listarTodos() {
		return ResponseEntity.ok(cepService.listarTodos());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CepEntity> atualizar(@PathVariable Long id, @Valid @RequestBody CepEntity cepEntity){
		return ResponseEntity.ok(cepService.atualizar(id, cepEntity));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<CepEntity> deletar(@PathVariable Long id){
		cepService.deletar(id);
        return ResponseEntity.noContent().build();
	}
}
