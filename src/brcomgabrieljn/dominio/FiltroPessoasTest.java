package brcomgabrieljn.dominio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Arrays;
import java.util.List;

public class FiltroPessoasTest {

    @Test
    public void deveFiltrarApenasMulheres() {
        Pessoa p1 = new Pessoa("Maria", "F", 25);
        Pessoa p2 = new Pessoa("Ana", "F", 17);
        Pessoa p3 = new Pessoa("João", "M", 30);

        List<Pessoa> pessoas = Arrays.asList(p1, p2, p3);
        FiltroPessoas filtro = new FiltroPessoas();

        List<Pessoa> resultado = filtro.filtrarMulheres(pessoas);

        Assertions.assertEquals(2, resultado.size());
        Assertions.assertTrue(resultado.contains(p1));
        Assertions.assertTrue(resultado.contains(p2));
    }
}
