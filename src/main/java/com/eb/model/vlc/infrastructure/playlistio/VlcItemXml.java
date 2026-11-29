package com.eb.model.vlc.infrastructure.playlistio;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class VlcItemXml {

    @JacksonXmlProperty(isAttribute = true, localName = "tid")
    public String tid;
}
