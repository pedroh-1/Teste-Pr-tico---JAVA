import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        funcionarios.add(new Funcionario("Pedro", new BigDecimal(3000), "Analista", LocalDate.parse("09/02/2005", formatter) ));
        funcionarios.add(new Funcionario("Maria", new BigDecimal(5000), "BackEnd", LocalDate.parse("10/08/2000", formatter) ));
        funcionarios.add(new Funcionario("João", new BigDecimal(3500), "Analista", LocalDate.parse("05/09/2003", formatter) ));

        System.out.println("Funcionarios forama adicionados com sucesso");
        funcionarios.forEach(System.out::println);

        funcionarios.remove(2);
        System.out.println("Funcionario João Removido com sucesso");
        funcionarios.forEach(System.out::println);

        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.10"));
            f.setSalario(novoSalario);
        }

        // 3.5
        Map<String, List<Funcionario>> mapa = new HashMap<>();
        for (Funcionario f : funcionarios) {
            String cargo = f.getFuncao();
            if (!mapa.containsKey(cargo)) {
                mapa.put(cargo, new ArrayList<>());
            }
            mapa.get(cargo).add(f);
        }

        // 3.6 – Imprimir o Map
        for (String cargo : mapa.keySet()) {
            System.out.println("Cargo: " + cargo);
            for (Funcionario f : mapa.get(cargo)) {
                System.out.println("  - " + f.getNome());
            }
        }

        // 3.8 – Aniversariantes mês 10 e 12
        System.out.println("\nAniversariantes Out/Dez:");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println(f.getNome());
            }
        }

        // 3.11 – Total dos salários (Soma manual)
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            total = total.add(f.getSalario());
        }
        System.out.println("\nTotal da Folha: " + total);

        // 3.12 – Salários Mínimos
        BigDecimal minimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal quantosMinimos = f.getSalario().divide(minimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + quantosMinimos + " mínimos.");
        }

    }
}