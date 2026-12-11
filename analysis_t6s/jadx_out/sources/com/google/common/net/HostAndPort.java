package com.google.common.net;

import com.google.common.base.C1158b;
import com.google.common.base.y;
import java.io.Serializable;
import java.util.Arrays;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HostAndPort implements Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    private HostAndPort(String str, int i3, boolean z10) {
        this.host = str;
        this.port = i3;
        this.hasBracketlessColons = z10;
    }

    public static HostAndPort fromHost(String str) {
        HostAndPort hostAndPortFromString = fromString(str);
        y.i(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return hostAndPortFromString;
    }

    public static HostAndPort fromParts(String str, int i3) {
        y.e(i3, "Port out of range: %s", isValidPort(i3));
        HostAndPort hostAndPortFromString = fromString(str);
        y.i(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return new HostAndPort(hostAndPortFromString.host, i3, hostAndPortFromString.hasBracketlessColons);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[LOOP:0: B:22:0x0057->B:26:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[EDGE_INSN: B:27:0x0067->B:28:0x0068 BREAK  A[LOOP:0: B:22:0x0057->B:26:0x0064]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0067 A[SYNTHETIC] */
    public static HostAndPort fromString(String str) {
        boolean z10;
        String strSubstring;
        String str2;
        String strSubstring2;
        C1158b c1158b;
        int length;
        str.getClass();
        int i3 = -1;
        boolean z11 = true;
        if (!str.startsWith("[")) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                int i10 = iIndexOf + 1;
                if (str.indexOf(58, i10) == -1) {
                    strSubstring2 = str.substring(0, iIndexOf);
                    strSubstring = str.substring(i10);
                }
                if (strSubstring != null && !strSubstring.isEmpty()) {
                    if (strSubstring.startsWith(MqttTopic.SINGLE_LEVEL_WILDCARD)) {
                        z11 = false;
                        break;
                    }
                    c1158b = C1158b.c;
                    c1158b.getClass();
                    for (length = strSubstring.length() - 1; length >= 0; length--) {
                        if (!c1158b.c(strSubstring.charAt(length))) {
                            z11 = false;
                            break;
                        }
                    }
                    y.i(z11, "Unparseable port number: %s", str);
                    try {
                        i3 = Integer.parseInt(strSubstring);
                        y.i(isValidPort(i3), "Port number out of range: %s", str);
                    } catch (NumberFormatException unused) {
                        throw new IllegalArgumentException("Unparseable port number: ".concat(str));
                    }
                }
                return new HostAndPort(str2, i3, z10);
            }
            z10 = iIndexOf >= 0;
            strSubstring = null;
            str2 = str;
            if (strSubstring != null) {
                if (strSubstring.startsWith(MqttTopic.SINGLE_LEVEL_WILDCARD)) {
                    z11 = false;
                    break;
                }
                c1158b = C1158b.c;
                c1158b.getClass();
                while (length >= 0) {
                    if (!c1158b.c(strSubstring.charAt(length))) {
                        z11 = false;
                        break;
                    }
                }
                y.i(z11, "Unparseable port number: %s", str);
                i3 = Integer.parseInt(strSubstring);
                y.i(isValidPort(i3), "Port number out of range: %s", str);
            }
            return new HostAndPort(str2, i3, z10);
        }
        String[] hostAndPortFromBracketedHost = getHostAndPortFromBracketedHost(str);
        strSubstring2 = hostAndPortFromBracketedHost[0];
        strSubstring = hostAndPortFromBracketedHost[1];
        str2 = strSubstring2;
        z10 = false;
        if (strSubstring != null) {
            if (strSubstring.startsWith(MqttTopic.SINGLE_LEVEL_WILDCARD)) {
                z11 = false;
                break;
            }
            c1158b = C1158b.c;
            c1158b.getClass();
            while (length >= 0) {
                if (!c1158b.c(strSubstring.charAt(length))) {
                    z11 = false;
                    break;
                }
            }
            y.i(z11, "Unparseable port number: %s", str);
            i3 = Integer.parseInt(strSubstring);
            y.i(isValidPort(i3), "Port number out of range: %s", str);
        }
        return new HostAndPort(str2, i3, z10);
    }

    private static String[] getHostAndPortFromBracketedHost(String str) {
        y.i(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        y.i(iIndexOf > -1 && iLastIndexOf > iIndexOf, "Invalid bracketed host/port: %s", str);
        String strSubstring = str.substring(1, iLastIndexOf);
        int i3 = iLastIndexOf + 1;
        if (i3 == str.length()) {
            return new String[]{strSubstring, ""};
        }
        y.i(str.charAt(i3) == ':', "Only a colon may follow a close bracket: %s", str);
        int i10 = iLastIndexOf + 2;
        for (int i11 = i10; i11 < str.length(); i11++) {
            y.i(Character.isDigit(str.charAt(i11)), "Port must be numeric: %s", str);
        }
        return new String[]{strSubstring, str.substring(i10)};
    }

    private static boolean isValidPort(int i3) {
        return i3 >= 0 && i3 <= 65535;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostAndPort) {
            HostAndPort hostAndPort = (HostAndPort) obj;
            if (y.u(this.host, hostAndPort.host) && this.port == hostAndPort.port) {
                return true;
            }
        }
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        y.r(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i3) {
        return hasPort() ? this.port : i3;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.host, Integer.valueOf(this.port)});
    }

    public HostAndPort requireBracketsForIPv6() {
        y.i(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb2.append('[');
            sb2.append(this.host);
            sb2.append(']');
        } else {
            sb2.append(this.host);
        }
        if (hasPort()) {
            sb2.append(':');
            sb2.append(this.port);
        }
        return sb2.toString();
    }

    public HostAndPort withDefaultPort(int i3) {
        y.f(isValidPort(i3));
        return hasPort() ? this : new HostAndPort(this.host, i3, this.hasBracketlessColons);
    }
}
