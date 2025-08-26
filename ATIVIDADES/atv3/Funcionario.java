package atv3;

public class Funcionario {
    public String nome;
    public double salario;
    public Departamento departamento;

    public Funcionario(String nome, double salario, Departamento departamento) {
        this.nome = nome;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    @Override
    public String toString() {
        return nome + " - " + salario + " - " + departamento.getNome();
    }
}