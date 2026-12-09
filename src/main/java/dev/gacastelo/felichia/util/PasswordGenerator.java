package dev.gacastelo.felichia.util;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class PasswordGenerator {

    private static final String MAIUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMEROS = "0123456789";
    private static final String ESPECIAIS = "!@#$%&*()-_=+";

    private static final SecureRandom random = new SecureRandom();

    public static String generatePassword(int length, boolean maiusculas, boolean minusculas, boolean numeros, boolean especiais) {
        List<String> categorias = new ArrayList<>();

        if (maiusculas) categorias.add(MAIUSCULAS);
        if (minusculas) categorias.add(MINUSCULAS);
        if (numeros) categorias.add(NUMEROS);
        if (especiais) categorias.add(ESPECIAIS);

        if (categorias.isEmpty()) {
            throw new IllegalArgumentException("Selecione pelo menos uma categoria!");
        }

        if (length < categorias.size()) {
            throw new IllegalArgumentException("Comprimento insuficiente para as categorias selecionadas!");
        }

        if (length < 8) {
            throw new IllegalArgumentException("Comprimento inferior a 8 caracteres!");
        }

        if (length > 512) {
            throw new IllegalArgumentException("Comprimento inferior a 8 caracteres!");
        }

        StringBuilder caracteres = new StringBuilder();

        for (String categoria : categorias) {
            caracteres.append(categoria);
        }

        List<Character> senha = new ArrayList<>();

        for (String categoria : categorias) {
            senha.add(categoria.charAt(random.nextInt(categoria.length())));
        }

        while (senha.size() < length) {
            senha.add(caracteres.charAt(random.nextInt(caracteres.length())));
        }

        for (int i = senha.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Character temp = senha.get(i);
            senha.set(i, senha.get(j));
            senha.set(j, temp);
        }

        StringBuilder resultado = new StringBuilder();

        for (char c : senha) {
            resultado.append(c);
        }

        return resultado.toString();
    }
}