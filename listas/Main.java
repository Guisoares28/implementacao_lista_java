package listas;

public class Main {
  public static void main(String[] args) {
    MyList lista = new MyList(10, false);
    lista.adicionarAoFinal("Hello");
    lista.adicionarAoFinal("Guilherme");
    lista.adicionarAoComeco("Jorge");
    lista.adicionarAoComeco("Manoel");
    lista.adicionarAoMeio("Josefina");
    lista.adicionarAoMeio("Marcinho");
    System.out.println(lista.visualizarLogs());
    System.out.println(lista.toString());
  }
}
