package com.pattern.singleton.email;

public class DisparadorEmail {

    public String montarCabecalhoConexao() {
        ConfiguracaoEmail config = ConfiguracaoEmail.getInstance();
        return "Conectando ao servidor " + config.getServidorSmtp() + " na porta " + config.getPorta();
    }
}