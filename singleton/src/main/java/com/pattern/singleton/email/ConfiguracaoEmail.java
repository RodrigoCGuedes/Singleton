package com.pattern.singleton.email;

public class ConfiguracaoEmail {

    private static ConfiguracaoEmail instancia = new ConfiguracaoEmail();

    private String servidorSmtp = "smtp.padrao.com";
    private int porta = 587;

    private ConfiguracaoEmail() {}

    public static ConfiguracaoEmail getInstance() {
        return ConfiguracaoEmail.instancia;
    }

    public String getServidorSmtp() {
        return servidorSmtp;
    }

    public int getPorta() {
        return porta;
    }

    public void setServidorSmtp(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    public void setPorta(int porta) {
        this.porta = porta;
    }
}