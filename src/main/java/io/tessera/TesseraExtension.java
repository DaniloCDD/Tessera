package io.tessera;

import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;
import javax.swing.JPanel;

public class TesseraExtension implements BurpExtension {
    @Override
    public void initialize(MontoyaApi api) {
        api.extension().setName("Tessera - Differential AuthZ");
        api.userInterface().registerSuiteTab("Tessera", new JPanel());
        api.logging().logToOutput("Tessera carregado com sucesso.");
    }
}