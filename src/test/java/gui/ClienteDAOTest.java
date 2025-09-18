package gui;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import gui.dao.ClienteDAO;
import gui.dao.ClienteDAOMock;
import gui.dao.IClienteDAO;
import gui.domain.Cliente;
import gui.exceptions.TipoChaveNaoEncontradoException;

public class ClienteDAOTest {
	
	private IClienteDAO clienteDao;
	private Cliente cliente;
	
	public ClienteDAOTest() {
		clienteDao = new ClienteDAOMock();
	}
	
	@Before
	public void init () throws TipoChaveNaoEncontradoException {
		cliente = new Cliente();
		cliente.setCpf(12345678910L);
		cliente.setNome("Guilherme");
		cliente.setCidade("São Paulo");
		cliente.setEnd("End");
		cliente.setEstado("SP");
		cliente.setNumero(123);
		cliente.setTel(11986539150L);
		
		clienteDao.cadastrar(cliente);
	}
	
	@Test
	public void pesquisarCliente() {
		Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
		Assert.assertNotNull(clienteConsultado);
	}
	
	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradoException {
		Boolean retorno = clienteDao.cadastrar(cliente);
		
		Assert.assertTrue(retorno);
	}
	
	@Test
	public void excluirCliente() {
		clienteDao.excluir(cliente.getCpf());
	}
	
	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradoException {
		cliente.setNome("Guilherme");
		clienteDao.alterar(cliente);
		
		Assert.assertEquals("Guilherme", cliente.getNome());
	}
}
