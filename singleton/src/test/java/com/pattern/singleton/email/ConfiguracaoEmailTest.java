package com.pattern.singleton.email;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConfiguracaoEmailTest {

    @Test
    @DisplayName("Garante que apenas uma instancia seja criada")
    public void testSingletonInstanciaUnica() {
        ConfiguracaoEmail config1 = ConfiguracaoEmail.getInstance();
        ConfiguracaoEmail config2 = ConfiguracaoEmail.getInstance();
        assertSame(config1, config2);
    }
}