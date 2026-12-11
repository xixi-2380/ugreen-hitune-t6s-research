package io.netty.handler.codec.xml;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XmlAttribute {
    private final String name;
    private final String namespace;
    private final String prefix;
    private final String type;
    private final String value;

    public XmlAttribute(String str, String str2, String str3, String str4, String str5) {
        this.type = str;
        this.name = str2;
        this.prefix = str3;
        this.namespace = str4;
        this.value = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        XmlAttribute xmlAttribute = (XmlAttribute) obj;
        if (!this.name.equals(xmlAttribute.name)) {
            return false;
        }
        String str = this.namespace;
        if (str == null ? xmlAttribute.namespace != null : !str.equals(xmlAttribute.namespace)) {
            return false;
        }
        String str2 = this.prefix;
        if (str2 == null ? xmlAttribute.prefix != null : !str2.equals(xmlAttribute.prefix)) {
            return false;
        }
        String str3 = this.type;
        if (str3 == null ? xmlAttribute.type != null : !str3.equals(xmlAttribute.type)) {
            return false;
        }
        String str4 = this.value;
        String str5 = xmlAttribute.value;
        return str4 == null ? str5 == null : str4.equals(str5);
    }

    public int hashCode() {
        String str = this.type;
        int iD = o.d((str != null ? str.hashCode() : 0) * 31, 31, this.name);
        String str2 = this.prefix;
        int iHashCode = (iD + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.namespace;
        int iHashCode2 = (iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.value;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public String name() {
        return this.name;
    }

    public String namespace() {
        return this.namespace;
    }

    public String prefix() {
        return this.prefix;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmlAttribute{type='");
        sb2.append(this.type);
        sb2.append("', name='");
        sb2.append(this.name);
        sb2.append("', prefix='");
        sb2.append(this.prefix);
        sb2.append("', namespace='");
        sb2.append(this.namespace);
        sb2.append("', value='");
        return d1.p(this.value, "'}", sb2);
    }

    public String type() {
        return this.type;
    }

    public String value() {
        return this.value;
    }
}
