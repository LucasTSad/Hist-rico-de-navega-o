package org.example;

public interface IteradorNavegacao {
    boolean temProxima();
    boolean temAnterior();
    Pagina proxima();
    Pagina anterior();
    Pagina atual();
    void irParaPrimeira();
    void irParaUltima();
}