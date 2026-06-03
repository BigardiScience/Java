public class gerente extends funcionario{
  private double bonus;
  
  public gerente(int c, String n, double s, double b){
    super(c, n, (s+b));
    bonus = b;
  }
  
  public void mostrarDados(){
    super.mostrarDados();
    System.out.println("Bônus = " + bonus);
  }
  
}