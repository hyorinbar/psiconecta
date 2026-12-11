package br.com.ifba.psiconecta.infrastructure.util;

public final class CpfValidador {

    private CpfValidador() {
    }

    public static String somenteDigitos(String cpf) {
        return cpf == null ? "" : cpf.replaceAll("\\D", "");
    }

    public static boolean valido(String cpf) {
        String d = somenteDigitos(cpf);
        if (d.length() != 11 || d.chars().distinct().count() == 1) {
            return false;
        }
        return calcularDigito(d, 9) == d.charAt(9) - '0'
                && calcularDigito(d, 10) == d.charAt(10) - '0';
    }

    private static int calcularDigito(String d, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += (d.charAt(i) - '0') * (quantidade + 1 - i);
        }
        int resto = (soma * 10) % 11;
        return resto == 10 ? 0 : resto;
    }
}