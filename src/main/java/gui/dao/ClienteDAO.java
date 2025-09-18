package gui.dao;

import gui.dao.generics.GenericDAO;
import gui.domain.Cliente;
import gui.domain.Persistente;
import gui.exceptions.TipoChaveNaoEncontradoException;

public class ClienteDAO extends GenericDAO<Cliente> implements IClienteDAO {
	
	public ClienteDAO() {
		super();
	}

	@Override
	public Class<Cliente> getTipoClasse() {
		// TODO Auto-generated method stub
		return Cliente.class;
	}

	@Override
	public void atualizarDados(Cliente entity, Cliente entityCadastrado) {
	    entityCadastrado.setNome(entity.getNome());
	    entityCadastrado.setCidade(entity.getCidade());
	    entityCadastrado.setEnd(entity.getEnd());
	    entityCadastrado.setEstado(entity.getEstado());
	    entityCadastrado.setNumero(entity.getNumero());
	    entityCadastrado.setTel(entity.getTel());
	}

}
