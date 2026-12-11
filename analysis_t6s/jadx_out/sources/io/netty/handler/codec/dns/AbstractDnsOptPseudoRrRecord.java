package io.netty.handler.codec.dns;

import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractDnsOptPseudoRrRecord extends AbstractDnsRecord implements DnsOptPseudoRecord {
    public AbstractDnsOptPseudoRrRecord(int i3, int i10, int i11) {
        super("", DnsRecordType.OPT, i3, packIntoLong(i10, i11));
    }

    private static long packIntoLong(int i3, int i10) {
        return ((long) (((i3 & 255) << 24) | ((i10 & 255) << 16))) & 4294967295L;
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int extendedRcode() {
        return (short) ((((int) timeToLive()) >> 24) & 255);
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int flags() {
        return (short) (((short) timeToLive()) & Http2CodecUtil.MAX_UNSIGNED_BYTE);
    }

    @Override // io.netty.handler.codec.dns.AbstractDnsRecord
    public String toString() {
        return toStringBuilder().toString();
    }

    public final StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append("(OPT flags:");
        sb2.append(flags());
        sb2.append(" version:");
        sb2.append(version());
        sb2.append(" extendedRecode:");
        sb2.append(extendedRcode());
        sb2.append(" udp:");
        sb2.append(dnsClass());
        sb2.append(')');
        return sb2;
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int version() {
        return (short) ((((int) timeToLive()) >> 16) & 255);
    }

    public AbstractDnsOptPseudoRrRecord(int i3) {
        super("", DnsRecordType.OPT, i3, 0L);
    }
}
