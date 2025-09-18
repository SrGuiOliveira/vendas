package gui.services;

import gui.domain.Cliente;
import gui.exceptions.TipoChaveNaoEncontradoException;

public interface IClienteService {

	Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradoException;

	Cliente buscarPorCPF(Long cpf);

	void excluir(Long cpf);

	void alterar(Cliente cliente) throws TipoChaveNaoEncontradoException;

}