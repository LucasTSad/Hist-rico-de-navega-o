package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HistoricoNavegacaoIteratorTest {

    private HistoricoNavegacao historico;
    private Pagina google;
    private Pagina github;
    private Pagina stackoverflow;

    @BeforeEach
    void configurar() {
        historico      = new HistoricoNavegacao();
        google         = new Pagina("https://google.com",         "Google");
        github         = new Pagina("https://github.com",         "GitHub");
        stackoverflow  = new Pagina("https://stackoverflow.com",  "Stack Overflow");

        historico.adicionar(google);
        historico.adicionar(github);
        historico.adicionar(stackoverflow);
    }

    @Test
    void paginaUrlNulaLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pagina(null, "Titulo"));
    }

    @Test
    void paginaTituloVazioLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pagina("https://x.com", "  "));
    }

    @Test
    void historicoConta3Paginas() {
        assertEquals(3, historico.totalPaginas());
    }

    @Test
    void historicoVazioRetornaIsEmptyTrue() {
        assertTrue(new HistoricoNavegacao().isEmpty());
    }

    @Test
    void iteradorIniciaНаPrimeiraPagina() {
        IteradorNavegacao it = historico.criarIterador();
        assertEquals("Google", it.atual().getTitulo());
    }

    @Test
    void iteradorAvancaParaProximaPagina() {
        IteradorNavegacao it = historico.criarIterador();
        it.proxima();
        assertEquals("GitHub", it.atual().getTitulo());
    }

    @Test
    void iteradorAvancaAteUltimaPagina() {
        IteradorNavegacao it = historico.criarIterador();
        it.proxima();
        it.proxima();
        assertEquals("Stack Overflow", it.atual().getTitulo());
    }

    @Test
    void iteradorVoltaParaPaginaAnterior() {
        IteradorNavegacao it = historico.criarIterador();
        it.proxima();
        it.proxima();
        it.anterior();
        assertEquals("GitHub", it.atual().getTitulo());
    }

    @Test
    void iteradorTemProximaRetornaTrueNoInicio() {
        IteradorNavegacao it = historico.criarIterador();
        assertTrue(it.temProxima());
    }

    @Test
    void iteradorTemProximaRetornaFalseNoFim() {
        IteradorNavegacao it = historico.criarIterador();
        it.irParaUltima();
        assertFalse(it.temProxima());
    }

    @Test
    void iteradorTemAnteriorRetornaFalseNoInicio() {
        IteradorNavegacao it = historico.criarIterador();
        assertFalse(it.temAnterior());
    }

    @Test
    void iteradorTemAnteriorRetornaTrueDepoisDeAvancar() {
        IteradorNavegacao it = historico.criarIterador();
        it.proxima();
        assertTrue(it.temAnterior());
    }

    @Test
    void iteradorIrParaPrimeiraVoltaAoInicio() {
        IteradorNavegacao it = historico.criarIterador();
        it.proxima();
        it.proxima();
        it.irParaPrimeira();
        assertEquals("Google", it.atual().getTitulo());
    }

    @Test
    void iteradorIrParaUltimaVaiAoFim() {
        IteradorNavegacao it = historico.criarIterador();
        it.irParaUltima();
        assertEquals("Stack Overflow", it.atual().getTitulo());
    }

    @Test
    void iteradorProximaSemProximaLancaExcecao() {
        IteradorNavegacao it = historico.criarIterador();
        it.irParaUltima();
        assertThrows(IllegalStateException.class, it::proxima);
    }

    @Test
    void iteradorAnteriorSemAnteriorLancaExcecao() {
        IteradorNavegacao it = historico.criarIterador();
        assertThrows(IllegalStateException.class, it::anterior);
    }

    @Test
    void iteradorInversoIniciaНаUltimaPagina() {
        IteradorNavegacao it = historico.criarIteradorInverso();
        assertEquals("Stack Overflow", it.atual().getTitulo());
    }

    @Test
    void iteradorInversoAvancaParaPaginaAnterior() {
        IteradorNavegacao it = historico.criarIteradorInverso();
        it.proxima();
        assertEquals("GitHub", it.atual().getTitulo());
    }

    @Test
    void iteradorInversoPercorreTudoAteOInicio() {
        IteradorNavegacao it = historico.criarIteradorInverso();
        it.proxima();
        it.proxima();
        assertEquals("Google", it.atual().getTitulo());
    }

    @Test
    void iteradorInversoIrParaPrimeiraVaiAoMaisRecente() {
        IteradorNavegacao it = historico.criarIteradorInverso();
        it.proxima();
        it.irParaPrimeira();
        assertEquals("Stack Overflow", it.atual().getTitulo());
    }

    @Test
    void iteradorInversoIrParaUltimaVaiAoMaisAntigo() {
        IteradorNavegacao it = historico.criarIteradorInverso();
        it.irParaUltima();
        assertEquals("Google", it.atual().getTitulo());
    }
}