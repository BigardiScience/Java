public class folhaPagto {
  private String periodo;
  private double totalFolha;
  
  public folhaPagto(String p){
    periodo = p;
    totalFolha = 0;
  }

  public void somarFolha(funcionario func){
    totalFolha += func.getSalario(); //totalFolha = totalFolha + salario
  }
  
  public void imprimirFolha(){
    System.out.println("Periodo = " + periodo);
    System.out.println("Total Folha = " + totalFolha);
    
  }
  
}