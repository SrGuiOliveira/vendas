package gui.services;

import gui.dao.ClienteDAO;
import gui.dao.IClienteDAO;
import gui.domain.Cliente;
import gui.exceptions.TipoChaveNaoEncontradoException;

public class ClienteService implements IClienteService {
	
	private IClienteDAO clienteDAO;

	public ClienteService(IClienteDAO clienteDAO) {
	    this.clienteDAO = clienteDAO;
	}
	


	public Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradoException {
		return clienteDAO.cadastrar(cliente);

	}

	@Override
	public Cliente buscarPorCPF(Long cpf) {
		// TODO Auto-generated method stub
		return clienteDAO.consultar(cpf);
	}



	@Override
	public void excluir(Long cpf) {
		clienteDAO.excluir(cpf);
		
	}



	@Override
	public void alterar(Cliente cliente) throws TipoChaveNaoEncontradoException {
		clienteDAO.alterar(cliente);
		
	}

}
