import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {

    private BigDecimal salario;
    private String funcao;

    public Funcionario() {
       super();
    }

    public Funcionario(String nome, BigDecimal salario, String funcao, LocalDate dataNascimento) {
        this.salario = salario;
        this.funcao = funcao;
        super.setNome(nome);
        super.setDataNascimento(dataNascimento);
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    @Override
    public String toString() {
        return "Funcionario{" + "nome=" + getNome()+" " +
                ",salario=" + salario +
                ", funcao='" + funcao + ", Data de Nascimento=" + getDataNascimento() + '\'' +
                '}';
    }
}
