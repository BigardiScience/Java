public class funcionario {
  private int codigo;
  private String nome;
  private double salario;
  
  public funcionario(int c, String n, double s){
    codigo = c;
    nome = n;
    salario = s;
  }
  
  public void mostrarDados(){
    System.out.println("Código = " + codigo);
    System.out.println("Nome = " + nome);
    System.out.println("Salário = " + salario);
    
  }

  public double getSalario(){
    return salario;
  }

}