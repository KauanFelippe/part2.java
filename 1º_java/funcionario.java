public class Funcionario {
    private int codigo;
    private String nome;
    private String local;
    private double ingresso;
    private int vagas;
    private double horario;

    public Funcionario(int codigo, String nome, String local, double ingresso, int vagas, double horario) {
        this.codigo = codigo;
        this.nome = nome;
        this.local = local;
        this.ingresso = ingresso;
        this.vagas = vagas;
        this.horario = horario;
    }

    public void exibirDados() {
        System.out.println("O codigo e: " + codigo);
        System.out.println("Nome do evento: " + nome);
        System.out.println("Local do evento: " + local);
        System.out.println("Valor do ingresso: " + ingresso);
        System.out.println("Vagas disponiveis: " + vagas);
        System.out.println("Carga horaria: " + horario);
    }

    public boolean temVagasDisponiveis() {
        return vagas > 0;
    }

    public String situacaoVagas() {
        if (vagas == 0) {
            return "Esgotado, nao ha vagas disponiveis.";
        } else if (vagas < 10) {
            return "Ultimas vagas disponiveis!";
        } else if (vagas <= 30) {
            return "Vagas moderadas disponiveis.";
        } else {
            return "Muitas vagas disponiveis.";
        }
    }

    public boolean podeReceberDesconto() {
        return ingresso > 300;
    }

    public double calcularValorComDesconto() {
        if (podeReceberDesconto()) {
            return ingresso * 0.9;
        }
        return ingresso;
    }
}