package br.uni9.rotasul.parceiro;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "parceiro")
    public DefaultWsdl11Definition parceiroWsdl(XsdSchema parceiroSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("ParceiroPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://rotasul.uni9.br/parceiro");
        wsdl.setSchema(parceiroSchema);
        return wsdl;
    }

    @Bean
    public XsdSchema parceiroSchema() {
        return new SimpleXsdSchema(new ClassPathResource("parceiro.xsd"));
    }
}