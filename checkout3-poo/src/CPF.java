public final class CPF {

    private final String valor;

    public CPF(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser nulo ou vazio.");
        }

        String apenasNumeros = cpf.replaceAll("\\D", "");
        if (apenasNumeros.length() != 11 || apenasNumeros.matches("(\\d)\\1{10}")) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos válidos.");
        }

        this.valor = apenasNumeros;
    }

    public String getValor() {
        return valor;
    }
}