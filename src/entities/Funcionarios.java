package entities;

public class Funcionarios {

    private Integer id;
    private String nome;
    private Double salario;

    public Funcionarios() {
    }

    public Funcionarios(Integer id, String nome, Double salario) {
        super();
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void aumentarSalario(Double percentual) {
        salario = salario + salario * percentual / 100.0;
    }

    @Override
    public String toString() {
        return id
               + ", " + nome
               + ", " + String.format("%.2f", salario);
    }

}
