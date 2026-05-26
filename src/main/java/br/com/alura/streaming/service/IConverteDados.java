package br.com.alura.streaming.service;

public interface IConverteDados<classe> {
    <T> T  ObterDados(String json, Class<T> classe);
}
