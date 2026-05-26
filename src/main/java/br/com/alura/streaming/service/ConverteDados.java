package br.com.alura.streaming.service;

import tools.jackson.databind.ObjectMapper;

public class ConverteDados implements IConverteDados{
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public Object ObterDados(String json, Class classe) {
        return mapper.readValue(json, classe);
    }
}
