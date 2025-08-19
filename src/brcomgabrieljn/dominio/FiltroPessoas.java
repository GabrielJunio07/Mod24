package brcomgabrieljn.dominio;

import java.util.List;
import java.util.stream.Collectors;

public class FiltroPessoas {

    // Filtra apenas mulheres
    public List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
                .filter(p -> p.getSexo().equalsIgnoreCase("F"))
                .collect(Collectors.toList());
    }

    // Buscar pessoa pelo nome
    public Pessoa buscarPorNome(List<Pessoa> pessoas, String nome) {
        return pessoas.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null); // retorna null se não achar
    }

    // Excluir pessoa pelo nome
    public boolean excluirPorNome(List<Pessoa> pessoas, String nome) {
        return pessoas.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }

    // Atualizar idade de uma pessoa
    public boolean atualizarIdade(List<Pessoa> pessoas, String nome, int novaIdade) {
        for (Pessoa p : pessoas) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                // cria uma "nova pessoa" com idade atualizada
                pessoas.set(pessoas.indexOf(p), new Pessoa(p.getNome(), p.getSexo(), novaIdade));
                return true;
            }
        }
        return false; // não encontrou
    }
}

