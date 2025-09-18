package gui;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gui.dao.ClienteDAOMock;
import gui.domain.Cliente;
import gui.exceptions.TipoChaveNaoEncontradoException;
import gui.services.ClienteService;
import gui.services.IClienteService;
import gui.dao.IClienteDAO;

public class ClienteServiceTest {
	
	private IClienteService clienteService;
	private Cliente cliente;
	
	public ClienteServiceTest() {
		IClienteDAO dao = new ClienteDAOMock();
		clienteService = new ClienteService(dao);
	}
	
	@Before
	public void init () {
		cliente = new Cliente();
		cliente.setCpf(12345678910L);
		cliente.setNome("Guilherme");
		cliente.setCidade("São Paulo");
		cliente.setEnd("End");
		cliente.setEstado("SP");
		cliente.setNumero(123);
		cliente.setTel(11986539150L);
		
	}
	
	@Test
	public void pesquisarCliente() {
		Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
		Assert.assertNotNull(clienteConsultado);
	}
	
	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradoException {
		Boolean retorno = clienteService.cadastrar(cliente);
		
		Assert.assertTrue(retorno);
	}
	
	@Test
	public void excluirCliente() {
		clienteService.excluir(cliente.getCpf());
	}
	
	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradoException {
		cliente.setNome("Guilherme");
		clienteService.alterar(cliente);
		
		Assert.assertEquals("Guilherme", cliente.getNome());
	}
}
