package br.com.aquagestao.dominio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void retornaNomeDoProjeto() {
        assertEquals("AquaGestao", Main.saudacao());
    }
}
