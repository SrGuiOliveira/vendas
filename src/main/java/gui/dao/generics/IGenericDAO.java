package gui.dao.generics;

import java.util.Collection;

import gui.domain.Persistente;
import gui.exceptions.TipoChaveNaoEncontradoException;

public interface IGenericDAO <T extends Persistente> {
	
	public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradoException;
	
	public void excluir(Long valor);
	
	public void alterar(T entity) throws TipoChaveNaoEncontradoException;
	
	public T consultar(Long valor);
	
	public Collection<T> buscarTodos();


}
