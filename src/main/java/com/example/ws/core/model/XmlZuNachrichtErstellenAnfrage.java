
package com.example.ws.core.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {

})
@XmlRootElement(name = "XmlZuNachrichtErstellenAnfrage", namespace = "http://example.com/datenaustauschnachricht/typen/v1_4")
public class XmlZuNachrichtErstellenAnfrage {

    @XmlElement(name = "NachrichtID", namespace = "http://example.com/datenaustauschnachricht/typen/v1_4", required = true)
    protected String nachrichtID;
}
