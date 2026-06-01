class Cliente {
    String sobrenome;
    String nome;

    /*
    * Encapsulamento de Classe:
    * CPF poderia ser uma string, mas é um conceito
    * abstrato e com regras proprias de negocio, por isso a
    * lógica de negocio está encapsulda no construtor da classe CPF.
    * Um CPF invalido jamais deveria ser instanciado*/
    CPF cpf;

    public Cliente(String nome, String sobrenome, CPF cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
    }

    public String getNome() {
        return this.nome;
    }

    public String getNomeCompleto() {
        return this.nome + " " + this.sobrenome;
    }
}
