package org.example;

public class Pagina {

    private final String url;
    private final String titulo;

    public Pagina(String url, String titulo) {
        if (url == null || url.isBlank())
            throw new IllegalArgumentException("URL nao pode ser vazia");
        if (titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("Titulo nao pode ser vazio");
        this.url    = url;
        this.titulo = titulo;
    }

    public String getUrl()    { return url; }
    public String getTitulo() { return titulo; }

    @Override
    public String toString() {
        return titulo + " [" + url + "]";
    }
}