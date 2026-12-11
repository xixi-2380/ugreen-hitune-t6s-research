package io.netty.handler.codec.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class DnsMessageUtil {
    private DnsMessageUtil() {
    }

    private static StringBuilder appendAddresses(StringBuilder sb2, DnsMessage dnsMessage) {
        if (dnsMessage instanceof AddressedEnvelope) {
            AddressedEnvelope addressedEnvelope = (AddressedEnvelope) dnsMessage;
            SocketAddress socketAddressSender = addressedEnvelope.sender();
            if (socketAddressSender != null) {
                sb2.append("from: ");
                sb2.append(socketAddressSender);
                sb2.append(", ");
            }
            SocketAddress socketAddressRecipient = addressedEnvelope.recipient();
            if (socketAddressRecipient != null) {
                sb2.append("to: ");
                sb2.append(socketAddressRecipient);
                sb2.append(", ");
            }
        }
        return sb2;
    }

    private static void appendAllRecords(StringBuilder sb2, DnsMessage dnsMessage) {
        appendRecords(sb2, dnsMessage, DnsSection.QUESTION);
        appendRecords(sb2, dnsMessage, DnsSection.ANSWER);
        appendRecords(sb2, dnsMessage, DnsSection.AUTHORITY);
        appendRecords(sb2, dnsMessage, DnsSection.ADDITIONAL);
    }

    public static StringBuilder appendQuery(StringBuilder sb2, DnsQuery dnsQuery) {
        appendQueryHeader(sb2, dnsQuery);
        appendAllRecords(sb2, dnsQuery);
        return sb2;
    }

    private static void appendQueryHeader(StringBuilder sb2, DnsQuery dnsQuery) {
        sb2.append(StringUtil.simpleClassName(dnsQuery));
        sb2.append('(');
        StringBuilder sbAppendAddresses = appendAddresses(sb2, dnsQuery);
        sbAppendAddresses.append(dnsQuery.id());
        sbAppendAddresses.append(", ");
        sbAppendAddresses.append(dnsQuery.opCode());
        if (dnsQuery.isRecursionDesired()) {
            sb2.append(", RD");
        }
        if (dnsQuery.z() != 0) {
            sb2.append(", Z: ");
            sb2.append(dnsQuery.z());
        }
        sb2.append(')');
    }

    public static StringBuilder appendRecordClass(StringBuilder sb2, int i3) {
        String str;
        int i10 = i3 & 65535;
        if (i10 == 1) {
            str = "IN";
        } else if (i10 == 2) {
            str = "CSNET";
        } else if (i10 == 3) {
            str = "CHAOS";
        } else if (i10 == 4) {
            str = "HESIOD";
        } else if (i10 != 254) {
            str = i10 != 255 ? null : "ANY";
        } else {
            str = "NONE";
        }
        if (str != null) {
            sb2.append(str);
            return sb2;
        }
        sb2.append("UNKNOWN(");
        sb2.append(i10);
        sb2.append(')');
        return sb2;
    }

    private static void appendRecords(StringBuilder sb2, DnsMessage dnsMessage, DnsSection dnsSection) {
        int iCount = dnsMessage.count(dnsSection);
        for (int i3 = 0; i3 < iCount; i3++) {
            sb2.append(StringUtil.NEWLINE);
            sb2.append('\t');
            sb2.append(dnsMessage.recordAt(dnsSection, i3));
        }
    }

    public static StringBuilder appendResponse(StringBuilder sb2, DnsResponse dnsResponse) {
        appendResponseHeader(sb2, dnsResponse);
        appendAllRecords(sb2, dnsResponse);
        return sb2;
    }

    private static void appendResponseHeader(StringBuilder sb2, DnsResponse dnsResponse) {
        boolean z10;
        sb2.append(StringUtil.simpleClassName(dnsResponse));
        sb2.append('(');
        StringBuilder sbAppendAddresses = appendAddresses(sb2, dnsResponse);
        sbAppendAddresses.append(dnsResponse.id());
        sbAppendAddresses.append(", ");
        sbAppendAddresses.append(dnsResponse.opCode());
        sbAppendAddresses.append(", ");
        sbAppendAddresses.append(dnsResponse.code());
        sbAppendAddresses.append(StringUtil.COMMA);
        boolean z11 = false;
        if (dnsResponse.isRecursionDesired()) {
            sb2.append(" RD");
            z10 = false;
        } else {
            z10 = true;
        }
        if (dnsResponse.isAuthoritativeAnswer()) {
            sb2.append(" AA");
            z10 = false;
        }
        if (dnsResponse.isTruncated()) {
            sb2.append(" TC");
            z10 = false;
        }
        if (dnsResponse.isRecursionAvailable()) {
            sb2.append(" RA");
        } else {
            z11 = z10;
        }
        if (dnsResponse.z() != 0) {
            if (!z11) {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(" Z: ");
            sb2.append(dnsResponse.z());
        }
        if (z11) {
            sb2.setCharAt(sb2.length() - 1, ')');
        } else {
            sb2.append(')');
        }
    }
}
