package org.example;

import java.util.ArrayList;
import java.util.List;

public class HistoricoNavegacao {

    private final List<Pagina> paginas = new ArrayList<>();

    public void adicionar(Pagina pagina) {
        paginas.add(pagina);
    }

    public int totalPaginas() {
        return paginas.size();
    }

    public boolean isEmpty() {
        return paginas.isEmpty();
    }

    public List<Pagina> getPaginas() {
        return new ArrayList<>(paginas);
    }

    public IteradorNavegacao criarIterador() {
        return new IteradorHistorico(paginas);
    }

    public IteradorNavegacao criarIteradorInverso() {
        return new IteradorHistoricoInverso(paginas);
    }
}