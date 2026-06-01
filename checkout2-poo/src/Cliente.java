class Cliente {
    String sobrenome;
    String nome;

    public Cliente(String nome, String sobrenome) {
        this.nome = nome;
        this.sobrenome = sobrenome;
    }

    public String getNome() {
        return this.nome;
    }

    public String getNomeCompleto() {
        return this.nome + " " + this.sobrenome;
    }
}
