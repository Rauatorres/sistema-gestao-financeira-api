package com.api.gerenciamento_financeiro;

import org.springframework.boot.SpringApplication;

public class TestGerenciamentoFinanceiroApplication {

	public static void main(String[] args) {
		SpringApplication.from(GerenciamentoFinanceiroApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
