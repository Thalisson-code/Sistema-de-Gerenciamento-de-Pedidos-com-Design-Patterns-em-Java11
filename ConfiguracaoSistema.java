public final class ConfiguracaoSistema {
    private static final ConfiguracaoSistema INSTANCIA = new ConfiguracaoSistema();

    private final String nomeLoja = "Loja Exemplo";

    private ConfiguracaoSistema() {
    }

    public static ConfiguracaoSistema getInstancia() {
        return INSTANCIA;
    }

    public String getNomeLoja() {
        return nomeLoja;
    }
}
