package com.pattern.singleton.email;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DisparadorEmailTest {

    @Test
    @DisplayName("Valida a montagem do cabecalho com parametros do Singleton")
    public void testMontarCabecalho() {
        ConfiguracaoEmail.getInstance().setServidorSmtp("smtp.empresa.com");
        ConfiguracaoEmail.getInstance().setPorta(465);

        DisparadorEmail disparador = new DisparadorEmail();

        assertEquals("Conectando ao servidor smtp.empresa.com na porta 465", disparador.montarCabecalhoConexao());
    }
}