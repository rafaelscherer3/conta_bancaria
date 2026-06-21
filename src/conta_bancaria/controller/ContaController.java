package conta_bancaria.controller;

import java.util.ArrayList;

import conta_bancaria.model.Conta;

public class ContaController {

	private ArrayList<Conta> listaContas = new ArrayList<Conta>();

	public void cadastrar(Conta conta) {
		listaContas.add(conta);
	}

	public void listarTodas() {

		for (var conta : listaContas) {
			conta.visualizar();
			if (listaContas.isEmpty()) {
				System.out.println("Nenhuma conta cadastrada.");
				return;
			}
		}

	}
	
	public Conta procurarPorNumero(int numero) {
		for (Conta conta : listaContas) {
			if (conta.getNumero() == numero) {
				return conta;
			}
		}
		return null;
	}
	
	public void atualizar(Conta contaAtualizada) {
		Conta conta = procurarPorNumero(contaAtualizada.getNumero());

		if (conta != null) {
			conta.setAgencia(contaAtualizada.getAgencia());
			conta.setTipo(contaAtualizada.getTipo());
			conta.setTitular(contaAtualizada.getTitular());
			conta.setSaldo(contaAtualizada.getSaldo());

			System.out.println("\nConta atualizada com sucesso!");
		} else {
			System.out.println("\nConta não encontrada!");
		}
	}
	
	public void deletar(int numero) {
		Conta conta = procurarPorNumero(numero);

		if (conta != null) {
			listaContas.remove(conta);
			System.out.println("\nConta deletada com sucesso!");
		} else {
			System.out.println("\nConta não encontrada!");
		}
	}
	public void sacar(int numero, float valor) {
		Conta conta = procurarPorNumero(numero);

		if (conta != null) {
			if (conta.sacar(valor)) {
				System.out.println("\nSaque realizado com sucesso!");
			}
		} else {
			System.out.println("\nConta não encontrada!");
		}
	}
	
	public void depositar(int numero, float valor) {
		Conta conta = procurarPorNumero(numero);

		if (conta != null) {
			conta.depositar(valor);
			System.out.println("\nDepósito realizado com sucesso!");
		} else {
			System.out.println("\nConta não encontrada!");
		}
	}
	
	public void transferir(int numeroOrigem, int numeroDestino, float valor) {

		Conta origem = procurarPorNumero(numeroOrigem);
		Conta destino = procurarPorNumero(numeroDestino);

		if (origem != null && destino != null) {

			if (origem.sacar(valor)) {
				destino.depositar(valor);

				System.out.println("\nTransferência realizada com sucesso!");
			}

		} else {
			System.out.println("\nConta origem ou destino não encontrada!");
		}
	}
	
}