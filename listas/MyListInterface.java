package listas;

public interface MyListInterface {
  void adicionarAoFinal(Object object);

  void adicionarAoComeco(Object object);

  void adicionarAoMeio(Object object);

  void adicionarPorIndice(Object object, int indice);

  Object[] buscarTodos(Object object);
  
  Object buscarPorIndice(int indice);

  void deletarPorIndice(int indice);

  void atualizarPorIndice(Object object, int indice);
}
