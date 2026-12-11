package io.netty.handler.codec.xml;

import androidx.appcompat.widget.d1;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XmlElementStart extends XmlElement {
    private final List<XmlAttribute> attributes;

    public XmlElementStart(String str, String str2, String str3) {
        super(str, str2, str3);
        this.attributes = new LinkedList();
    }

    public List<XmlAttribute> attributes() {
        return this.attributes;
    }

    @Override // io.netty.handler.codec.xml.XmlElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        List<XmlAttribute> list = this.attributes;
        List<XmlAttribute> list2 = ((XmlElementStart) obj).attributes;
        return list == null ? list2 == null : list.equals(list2);
    }

    @Override // io.netty.handler.codec.xml.XmlElement
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        List<XmlAttribute> list = this.attributes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // io.netty.handler.codec.xml.XmlElement
    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmlElementStart{attributes=");
        sb2.append(this.attributes);
        return d1.p(super.toString(), "} ", sb2);
    }
}
