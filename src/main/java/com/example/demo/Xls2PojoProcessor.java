package com.example.demo;

import com.example.demo.model.Participant;

import io.owenrbee.xls.xls2pojo.Xls2Pojo;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class Xls2PojoProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        InputStream excelInputStream = exchange.getIn().getBody(InputStream.class);
        List<Participant> participants = Xls2Pojo.convert(excelInputStream, Participant.class);
        exchange.getIn().setBody(participants);
    }
}
