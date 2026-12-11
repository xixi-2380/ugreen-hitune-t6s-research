package io.netty.handler.codec.xml;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XmlProcessingInstruction {
    private final String data;
    private final String target;

    public XmlProcessingInstruction(String str, String str2) {
        this.data = str;
        this.target = str2;
    }

    public String data() {
        return this.data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        XmlProcessingInstruction xmlProcessingInstruction = (XmlProcessingInstruction) obj;
        String str = this.data;
        if (str == null ? xmlProcessingInstruction.data != null : !str.equals(xmlProcessingInstruction.data)) {
            return false;
        }
        String str2 = this.target;
        String str3 = xmlProcessingInstruction.target;
        return str2 == null ? str3 == null : str2.equals(str3);
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.target;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String target() {
        return this.target;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("XmlProcessingInstruction{data='");
        sb2.append(this.data);
        sb2.append("', target='");
        return d1.p(this.target, "'}", sb2);
    }
}
