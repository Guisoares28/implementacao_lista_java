package listas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MyList implements MyListInterface {

  private Object[] lista;

  private int quantidadeObjetos;

  private int meio = 0;

  private int tamanho = 0;

  private boolean autoDimensionar = false;

  private List<Log> logs = new ArrayList<>();

  public MyList(int capacidade, boolean autoDimensionar){
    this.lista = new Object[capacidade];
    this.tamanho = capacidade;
    this.meio = tamanho / 2;
    this.autoDimensionar = autoDimensionar;
  }
  
  public String visualizarLogs(){
    StringBuilder response = new StringBuilder();
    this.logs.forEach(l -> {
      response.append("Tarefa: " + l.tarefa + "\n");
      response.append("Duração: " + l.duracao + "\n");
      response.append("Status: " + l.status + "\n");
      response.append("----------------- \n");
    });
    return response.toString();
  }

  private boolean estaCheia(){
    long inicio = System.nanoTime();
    long fim = Long.valueOf(0);

    if( lista.length > tamanho && !this.autoDimensionar ){
      fim = System.nanoTime();
      logs.add(new Log("Verificar se a lista está cheia", medirTempo(inicio, fim) , true));
      return true;
    }
    fim = System.nanoTime();
    logs.add(new Log("Verificar se a lista está cheia", medirTempo(inicio, fim) , true));
    return false;
  }

  private double medirTempo(long inicio, long fim){
    long duracao = fim - inicio;
    return duracao / 1_000_000.0;
  }

  @Override
  public void adicionarAoFinal(Object object) {

    long inicio = System.nanoTime();
    

    if(!estaCheia()){
      this.lista[quantidadeObjetos] = object;
      quantidadeObjetos++;
    }
    long fim = System.nanoTime();
    logs.add(new Log("Adicionar objeto", medirTempo(inicio, fim), true));
  }

  @Override
  public void adicionarAoComeco(Object object) {
    long inicio = System.nanoTime();
    for(int i = quantidadeObjetos; i > 0; i--){
      this.lista[i] = this.lista[i - 1];
    }
    this.lista[0] = object;
    long fim = System.nanoTime();
    logs.add(new Log("Adicionar ao começo", medirTempo(inicio, fim), true));
  }

  @Override
  public void adicionarAoMeio(Object object) {
    for(int i = quantidadeObjetos; i >= meio; i--){
      lista[i] = lista[i - 1];
    }
    lista[meio] = object;
  }

  @Override
  public void adicionarPorIndice(Object object, int indice) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'adicionarPorIndice'");
  }

  @Override
  public Object[] buscarTodos(Object object) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'buscarTodos'");
  }

  @Override
  public Object buscarPorIndice(int indice) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'buscarPorIndice'");
  }

  @Override
  public void deletarPorIndice(int indice) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deletarPorIndice'");
  }

  @Override
  public void atualizarPorIndice(Object object, int indice) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'atualizarPorIndice'");
  }

  @Override
  public String toString() {
    return "MyList [lista=" + Arrays.toString(lista) + "]";
  }

  


}
