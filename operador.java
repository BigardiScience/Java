public class operador extends funcionario {
  private double salarioFamilia;
  
  public operador(int c, String n, double s, double sf){
    super(c, n, (s + sf));
    salarioFamilia = sf;
  }

  public void mostrarDados(){
    super.mostrarDados();
    System.out.println("Sal. Família = " + salarioFamilia);
  }
}