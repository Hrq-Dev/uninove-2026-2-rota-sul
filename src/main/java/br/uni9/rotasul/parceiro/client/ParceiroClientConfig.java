package br.uni9.rotasul.parceiro.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class ParceiroClientConfig {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("br.uni9.rotasul.parceiro.gerado");
        return marshaller;
    }

    @Bean
    public ParceiroClient parceiroClient(Jaxb2Marshaller marshaller,
            @Value("${rotasul.parceiro.uri}") String uriPadrao) {
        ParceiroClient client = new ParceiroClient();
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        client.apontarPara(uriPadrao);
        return client;
    }
}