import java.util.*;

public class Main {
  public static void main(String[] args){
  //funcionario func1 = new funcionario(1002, "Cu", 21023.32);
  folhaPagto folhaMaio = new folhaPagto("Maio/2026");
  operador oper1 = new operador(222, "Marcos", 3234.43, 453.54);
  gerente ger1 = new gerente(2412, "Pedro", 34234.342, 342.342);
  //func1.mostrarDados();
  oper1.mostrarDados();
  ger1.mostrarDados();
  
  folhaMaio.somarFolha(oper1);
  folhaMaio.somarFolha(ger1);
  folhaMaio.imprimirFolha();
  
  }
}