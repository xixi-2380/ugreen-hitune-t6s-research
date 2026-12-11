package io.netty.handler.codec.dns;

import D0.c;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DnsOpCode implements Comparable<DnsOpCode> {
    private final byte byteValue;
    private final String name;
    private String text;
    public static final DnsOpCode QUERY = new DnsOpCode(0, "QUERY");
    public static final DnsOpCode IQUERY = new DnsOpCode(1, "IQUERY");
    public static final DnsOpCode STATUS = new DnsOpCode(2, "STATUS");
    public static final DnsOpCode NOTIFY = new DnsOpCode(4, "NOTIFY");
    public static final DnsOpCode UPDATE = new DnsOpCode(5, "UPDATE");

    private DnsOpCode(int i3) {
        this(i3, "UNKNOWN");
    }

    public static DnsOpCode valueOf(int i3) {
        if (i3 == 0) {
            return QUERY;
        }
        if (i3 == 1) {
            return IQUERY;
        }
        if (i3 == 2) {
            return STATUS;
        }
        if (i3 != 4) {
            return i3 != 5 ? new DnsOpCode(i3) : UPDATE;
        }
        return NOTIFY;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DnsOpCode) && this.byteValue == ((DnsOpCode) obj).byteValue;
    }

    public int hashCode() {
        return this.byteValue;
    }

    public String toString() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append('(');
        String strM = c.m(sb2, this.byteValue & 255, ')');
        this.text = strM;
        return strM;
    }

    public DnsOpCode(int i3, String str) {
        this.byteValue = (byte) i3;
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
    }

    @Override // java.lang.Comparable
    public int compareTo(DnsOpCode dnsOpCode) {
        return this.byteValue - dnsOpCode.byteValue;
    }
}
