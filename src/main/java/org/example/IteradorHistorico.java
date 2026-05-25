package org.example;

import java.util.List;

public class IteradorHistorico implements IteradorNavegacao {

    private final List<Pagina> paginas;
    private int posicaoAtual;

    public IteradorHistorico(List<Pagina> paginas) {
        this.paginas      = paginas;
        this.posicaoAtual = 0;
    }

    @Override
    public boolean temProxima() {
        return posicaoAtual < paginas.size() - 1;
    }

    @Override
    public boolean temAnterior() {
        return posicaoAtual > 0;
    }

    @Override
    public Pagina proxima() {
        if (!temProxima())
            throw new IllegalStateException("Nao ha proxima pagina");
        return paginas.get(++posicaoAtual);
    }

    @Override
    public Pagina anterior() {
        if (!temAnterior())
            throw new IllegalStateException("Nao ha pagina anterior");
        return paginas.get(--posicaoAtual);
    }

    @Override
    public Pagina atual() {
        if (paginas.isEmpty())
            throw new IllegalStateException("Historico vazio");
        return paginas.get(posicaoAtual);
    }

    @Override
    public void irParaPrimeira() {
        posicaoAtual = 0;
    }

    @Override
    public void irParaUltima() {
        if (!paginas.isEmpty())
            posicaoAtual = paginas.size() - 1;
    }

    public int getPosicaoAtual() { return posicaoAtual; }
}