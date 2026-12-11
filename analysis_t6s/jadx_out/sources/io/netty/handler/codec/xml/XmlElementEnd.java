package io.netty.handler.codec.xml;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XmlElementEnd extends XmlElement {
    public XmlElementEnd(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    @Override // io.netty.handler.codec.xml.XmlElement
    public String toString() {
        return d1.p(super.toString(), "} ", new StringBuilder("XmlElementStart{"));
    }
}
