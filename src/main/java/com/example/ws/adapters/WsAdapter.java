package com.example.ws.adapters;

import com.example.ws.core.model.XmlZuNachrichtErstellenAnfrage;
import io.micrometer.core.annotation.Timed;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class WsAdapter extends WebServiceGatewaySupport {

    @Timed
    public void leseNachricht() {
        getWebServiceTemplate().marshalSendAndReceive(new XmlZuNachrichtErstellenAnfrage());
    }
}
