package org.example;

import java.util.List;

public class IteradorHistoricoInverso implements IteradorNavegacao {

    private final List<Pagina> paginas;
    private int posicaoAtual;

    public IteradorHistoricoInverso(List<Pagina> paginas) {
        this.paginas      = paginas;
        this.posicaoAtual = paginas.isEmpty() ? 0 : paginas.size() - 1;
    }

    @Override
    public boolean temProxima() {
        return posicaoAtual > 0;
    }

    @Override
    public boolean temAnterior() {
        return posicaoAtual < paginas.size() - 1;
    }

    @Override
    public Pagina proxima() {
        if (!temProxima())
            throw new IllegalStateException("Nao ha proxima pagina");
        return paginas.get(--posicaoAtual);
    }

    @Override
    public Pagina anterior() {
        if (!temAnterior())
            throw new IllegalStateException("Nao ha pagina anterior");
        return paginas.get(++posicaoAtual);
    }

    @Override
    public Pagina atual() {
        if (paginas.isEmpty())
            throw new IllegalStateException("Historico vazio");
        return paginas.get(posicaoAtual);
    }

    @Override
    public void irParaPrimeira() {
        if (!paginas.isEmpty())
            posicaoAtual = paginas.size() - 1;
    }

    @Override
    public void irParaUltima() {
        posicaoAtual = 0;
    }

    public int getPosicaoAtual() { return posicaoAtual; }
}