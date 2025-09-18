package gui.dao.generics;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;

import anotacao.TipoChave;
import gui.domain.Persistente;
import gui.dao.generics.SingletonMap;
import gui.exceptions.TipoChaveNaoEncontradoException;

public abstract class GenericDAO<T extends Persistente> implements IGenericDAO<T> {
	
	private SingletonMap singletonMap;
	
	public abstract Class<T> getTipoClasse();
	
	public abstract void atualizarDados(T entity, T entityCadastrado);
	
	public GenericDAO() {
		this.singletonMap = SingletonMap.getInstance();
	}
	
	public Long getChave(T entity) throws TipoChaveNaoEncontradoException {
	    for (Field field : entity.getClass().getDeclaredFields()) {
	        if (field.isAnnotationPresent(TipoChave.class)) {
	            String nomeMetodo = field.getAnnotation(TipoChave.class).value();
	            try {
	                Method method = entity.getClass().getMethod(nomeMetodo);
	                return (Long) method.invoke(entity);
	            } catch (Exception e) {
	                throw new TipoChaveNaoEncontradoException(
	                    "Erro ao acessar chave do objeto " + entity.getClass().getSimpleName(), e);
	            }
	        }
	    }
	    throw new TipoChaveNaoEncontradoException(
	        "Chave principal do objeto " + entity.getClass().getSimpleName() + " não encontrada");
	}

	@Override
	public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradoException {
		Map<Long, T> mapaInterno = (Map<Long, T>) this.singletonMap.getMap().get(getTipoClasse());
		Long chave = getChave(entity);
		if (mapaInterno.containsKey(chave)) {
			return false;
		}
		
		mapaInterno.put(chave, entity);
		return true;
	}

	@Override
	public void excluir(Long valor) {
		Map<Long, T> mapaInterno = (Map<Long, T>) this.singletonMap.getMap().get(getTipoClasse());
		T objetoCadastrado = mapaInterno.get(valor);
		if (objetoCadastrado != null) {
			mapaInterno.remove(valor, objetoCadastrado);
		}
		
	}

	@Override
	public void alterar(T entity) throws TipoChaveNaoEncontradoException {
		Map<Long, T> mapaInterno = (Map<Long, T>) this.singletonMap.getMap().get(getTipoClasse());
		Long chave = getChave(entity);
		T objetoCadastrado = mapaInterno.get(chave);
		if (objetoCadastrado != null) {
			atualizarDados(entity, objetoCadastrado);
		}
	}

	@Override
	public T consultar(Long valor) {
		Map<Long, T> mapaInterno = (Map<Long, T>) this.singletonMap.getMap().get(getTipoClasse());
		return mapaInterno.get(valor);
	}

	@Override
	public Collection<T> buscarTodos() {
		Map<Long, T> mapaInterno = (Map<Long, T>) this.singletonMap.getMap().get(getTipoClasse());
		return mapaInterno.values();
	}



}
