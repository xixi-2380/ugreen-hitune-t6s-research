package io.netty.handler.codec.haproxy;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class HAProxyMessage {
    private static final HAProxyMessage V1_UNKNOWN_MSG;
    private static final HAProxyMessage V2_LOCAL_MSG;
    private static final HAProxyMessage V2_UNKNOWN_MSG;
    private final HAProxyCommand command;
    private final String destinationAddress;
    private final int destinationPort;
    private final HAProxyProtocolVersion protocolVersion;
    private final HAProxyProxiedProtocol proxiedProtocol;
    private final String sourceAddress;
    private final int sourcePort;
    private final List<HAProxyTLV> tlvs;

    /* JADX INFO: renamed from: io.netty.handler.codec.haproxy.HAProxyMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type;

        static {
            int[] iArr = new int[HAProxyProxiedProtocol.AddressFamily.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily = iArr;
            try {
                iArr[HAProxyProxiedProtocol.AddressFamily.AF_UNSPEC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_UNIX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_IPv4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_IPv6.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HAProxyTLV.Type.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type = iArr2;
            try {
                iArr2[HAProxyTLV.Type.PP2_TYPE_SSL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_ALPN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_AUTHORITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_SSL_VERSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_SSL_CN.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_NETNS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    static {
        HAProxyProtocolVersion hAProxyProtocolVersion = HAProxyProtocolVersion.V1;
        HAProxyCommand hAProxyCommand = HAProxyCommand.PROXY;
        HAProxyProxiedProtocol hAProxyProxiedProtocol = HAProxyProxiedProtocol.UNKNOWN;
        V1_UNKNOWN_MSG = new HAProxyMessage(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, (String) null, (String) null, 0, 0);
        HAProxyProtocolVersion hAProxyProtocolVersion2 = HAProxyProtocolVersion.V2;
        V2_UNKNOWN_MSG = new HAProxyMessage(hAProxyProtocolVersion2, hAProxyCommand, hAProxyProxiedProtocol, (String) null, (String) null, 0, 0);
        V2_LOCAL_MSG = new HAProxyMessage(hAProxyProtocolVersion2, HAProxyCommand.LOCAL, hAProxyProxiedProtocol, (String) null, (String) null, 0, 0);
    }

    private HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, String str3, String str4) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, portStringToInt(str3), portStringToInt(str4));
    }

    private static void checkAddress(String str, HAProxyProxiedProtocol.AddressFamily addressFamily) {
        if (addressFamily == null) {
            throw new NullPointerException("addrFamily");
        }
        int[] iArr = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        int i3 = iArr[addressFamily.ordinal()];
        if (i3 == 1) {
            if (str != null) {
                throw new HAProxyProtocolException("unable to validate an AF_UNSPEC address: ".concat(str));
            }
            return;
        }
        if (i3 != 2) {
            if (str == null) {
                throw new NullPointerException("address");
            }
            int i10 = iArr[addressFamily.ordinal()];
            if (i10 == 3) {
                if (!NetUtil.isValidIpV4Address(str)) {
                    throw new HAProxyProtocolException("invalid IPv4 address: ".concat(str));
                }
            } else {
                if (i10 != 4) {
                    throw new Error();
                }
                if (!NetUtil.isValidIpV6Address(str)) {
                    throw new HAProxyProtocolException("invalid IPv6 address: ".concat(str));
                }
            }
        }
    }

    private static void checkPort(int i3) {
        if (i3 < 0 || i3 > 65535) {
            throw new HAProxyProtocolException(d1.m(i3, "invalid port: ", " (expected: 1 ~ 65535)"));
        }
    }

    public static HAProxyMessage decodeHeader(ByteBuf byteBuf) {
        String strIpBytesToString;
        String strIpBytesToString2;
        int unsignedShort;
        int unsignedShort2;
        if (byteBuf == null) {
            throw new NullPointerException("header");
        }
        int i3 = 16;
        if (byteBuf.readableBytes() < 16) {
            throw new HAProxyProtocolException("incomplete header: " + byteBuf.readableBytes() + " bytes (expected: 16+ bytes)");
        }
        byteBuf.skipBytes(12);
        byte b10 = byteBuf.readByte();
        try {
            HAProxyProtocolVersion hAProxyProtocolVersionValueOf = HAProxyProtocolVersion.valueOf(b10);
            if (hAProxyProtocolVersionValueOf != HAProxyProtocolVersion.V2) {
                throw new HAProxyProtocolException("version 1 unsupported: 0x" + Integer.toHexString(b10));
            }
            try {
                HAProxyCommand hAProxyCommandValueOf = HAProxyCommand.valueOf(b10);
                if (hAProxyCommandValueOf == HAProxyCommand.LOCAL) {
                    return V2_LOCAL_MSG;
                }
                try {
                    HAProxyProxiedProtocol hAProxyProxiedProtocolValueOf = HAProxyProxiedProtocol.valueOf(byteBuf.readByte());
                    if (hAProxyProxiedProtocolValueOf == HAProxyProxiedProtocol.UNKNOWN) {
                        return V2_UNKNOWN_MSG;
                    }
                    int unsignedShort3 = byteBuf.readUnsignedShort();
                    HAProxyProxiedProtocol.AddressFamily addressFamily = hAProxyProxiedProtocolValueOf.addressFamily();
                    if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_UNIX) {
                        if (addressFamily == HAProxyProxiedProtocol.AddressFamily.AF_IPv4) {
                            if (unsignedShort3 < 12 || byteBuf.readableBytes() < 12) {
                                throw new HAProxyProtocolException("incomplete IPv4 address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 12+ bytes)");
                            }
                            i3 = 4;
                        } else {
                            if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_IPv6) {
                                throw new HAProxyProtocolException("unable to parse address information (unknown address family: " + addressFamily + ')');
                            }
                            if (unsignedShort3 < 36 || byteBuf.readableBytes() < 36) {
                                throw new HAProxyProtocolException("incomplete IPv6 address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 36+ bytes)");
                            }
                        }
                        strIpBytesToString = ipBytesToString(byteBuf, i3);
                        strIpBytesToString2 = ipBytesToString(byteBuf, i3);
                        unsignedShort = byteBuf.readUnsignedShort();
                        unsignedShort2 = byteBuf.readUnsignedShort();
                    } else {
                        if (unsignedShort3 < 216 || byteBuf.readableBytes() < 216) {
                            throw new HAProxyProtocolException("incomplete UNIX socket address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 216+ bytes)");
                        }
                        int i10 = byteBuf.readerIndex();
                        ByteProcessor byteProcessor = ByteProcessor.FIND_NUL;
                        int i11 = GifError.ERR_D_DATA_TOO_BIG;
                        int iForEachByte = byteBuf.forEachByte(i10, GifError.ERR_D_DATA_TOO_BIG, byteProcessor);
                        int i12 = iForEachByte == -1 ? 108 : iForEachByte - i10;
                        Charset charset = CharsetUtil.US_ASCII;
                        strIpBytesToString = byteBuf.toString(i10, i12, charset);
                        int i13 = i10 + GifError.ERR_D_DATA_TOO_BIG;
                        int iForEachByte2 = byteBuf.forEachByte(i13, GifError.ERR_D_DATA_TOO_BIG, byteProcessor);
                        if (iForEachByte2 != -1) {
                            i11 = iForEachByte2 - i13;
                        }
                        strIpBytesToString2 = byteBuf.toString(i13, i11, charset);
                        byteBuf.readerIndex(i10 + Command.CMD_SET_DEVICE_STORAGE);
                        unsignedShort = 0;
                        unsignedShort2 = 0;
                    }
                    return new HAProxyMessage(hAProxyProtocolVersionValueOf, hAProxyCommandValueOf, hAProxyProxiedProtocolValueOf, strIpBytesToString, strIpBytesToString2, unsignedShort, unsignedShort2, readTlvs(byteBuf));
                } catch (IllegalArgumentException e10) {
                    throw new HAProxyProtocolException(e10);
                }
            } catch (IllegalArgumentException e11) {
                throw new HAProxyProtocolException(e11);
            }
        } catch (IllegalArgumentException e12) {
            throw new HAProxyProtocolException(e12);
        }
    }

    private static String ipBytesToString(ByteBuf byteBuf, int i3) {
        StringBuilder sb2 = new StringBuilder();
        if (i3 == 4) {
            sb2.append(byteBuf.readByte() & 255);
            sb2.append('.');
            sb2.append(byteBuf.readByte() & 255);
            sb2.append('.');
            sb2.append(byteBuf.readByte() & 255);
            sb2.append('.');
            sb2.append(byteBuf.readByte() & 255);
        } else {
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
            sb2.append(':');
            sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
        }
        return sb2.toString();
    }

    private static int portStringToInt(String str) {
        try {
            int i3 = Integer.parseInt(str);
            if (i3 <= 0 || i3 > 65535) {
                throw new HAProxyProtocolException(o.C("invalid port: ", str, " (expected: 1 ~ 65535)"));
            }
            return i3;
        } catch (NumberFormatException e10) {
            throw new HAProxyProtocolException(c.k("invalid port: ", str), e10);
        }
    }

    private static HAProxyTLV readNextTLV(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 4) {
            return null;
        }
        byte b10 = byteBuf.readByte();
        HAProxyTLV.Type typeTypeForByteValue = HAProxyTLV.Type.typeForByteValue(b10);
        int unsignedShort = byteBuf.readUnsignedShort();
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[typeTypeForByteValue.ordinal()]) {
            case 1:
                ByteBuf byteBufRetainedSlice = byteBuf.retainedSlice(byteBuf.readerIndex(), unsignedShort);
                ByteBuf slice = byteBuf.readSlice(unsignedShort);
                byte b11 = slice.readByte();
                int i3 = slice.readInt();
                if (slice.readableBytes() < 4) {
                    return new HAProxySSLTLV(i3, b11, Collections.EMPTY_LIST, byteBufRetainedSlice);
                }
                ArrayList arrayList = new ArrayList(4);
                do {
                    HAProxyTLV nextTLV = readNextTLV(slice);
                    if (nextTLV != null) {
                        arrayList.add(nextTLV);
                    }
                    return new HAProxySSLTLV(i3, b11, arrayList, byteBufRetainedSlice);
                } while (slice.readableBytes() >= 4);
                return new HAProxySSLTLV(i3, b11, arrayList, byteBufRetainedSlice);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return new HAProxyTLV(typeTypeForByteValue, b10, byteBuf.readRetainedSlice(unsignedShort));
            default:
                return null;
        }
    }

    private static List<HAProxyTLV> readTlvs(ByteBuf byteBuf) {
        HAProxyTLV nextTLV = readNextTLV(byteBuf);
        if (nextTLV == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(4);
        do {
            arrayList.add(nextTLV);
            if (nextTLV instanceof HAProxySSLTLV) {
                arrayList.addAll(((HAProxySSLTLV) nextTLV).encapsulatedTLVs());
            }
            nextTLV = readNextTLV(byteBuf);
        } while (nextTLV != null);
        return arrayList;
    }

    public HAProxyCommand command() {
        return this.command;
    }

    public String destinationAddress() {
        return this.destinationAddress;
    }

    public int destinationPort() {
        return this.destinationPort;
    }

    public HAProxyProtocolVersion protocolVersion() {
        return this.protocolVersion;
    }

    public HAProxyProxiedProtocol proxiedProtocol() {
        return this.proxiedProtocol;
    }

    public String sourceAddress() {
        return this.sourceAddress;
    }

    public int sourcePort() {
        return this.sourcePort;
    }

    public List<HAProxyTLV> tlvs() {
        return this.tlvs;
    }

    private HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i3, int i10) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, i3, i10, Collections.EMPTY_LIST);
    }

    private HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i3, int i10, List<HAProxyTLV> list) {
        if (hAProxyProxiedProtocol != null) {
            HAProxyProxiedProtocol.AddressFamily addressFamily = hAProxyProxiedProtocol.addressFamily();
            checkAddress(str, addressFamily);
            checkAddress(str2, addressFamily);
            checkPort(i3);
            checkPort(i10);
            this.protocolVersion = hAProxyProtocolVersion;
            this.command = hAProxyCommand;
            this.proxiedProtocol = hAProxyProxiedProtocol;
            this.sourceAddress = str;
            this.destinationAddress = str2;
            this.sourcePort = i3;
            this.destinationPort = i10;
            this.tlvs = Collections.unmodifiableList(list);
            return;
        }
        throw new NullPointerException("proxiedProtocol");
    }

    public static HAProxyMessage decodeHeader(String str) {
        if (str != null) {
            String[] strArrSplit = str.split(" ");
            int length = strArrSplit.length;
            if (length >= 2) {
                if ("PROXY".equals(strArrSplit[0])) {
                    try {
                        HAProxyProxiedProtocol hAProxyProxiedProtocolValueOf = HAProxyProxiedProtocol.valueOf(strArrSplit[1]);
                        if (hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.TCP4 && hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.TCP6 && hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.UNKNOWN) {
                            throw new HAProxyProtocolException("unsupported v1 proxied protocol: " + strArrSplit[1]);
                        }
                        if (hAProxyProxiedProtocolValueOf == HAProxyProxiedProtocol.UNKNOWN) {
                            return V1_UNKNOWN_MSG;
                        }
                        if (length == 6) {
                            return new HAProxyMessage(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY, hAProxyProxiedProtocolValueOf, strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5]);
                        }
                        throw new HAProxyProtocolException(o.C("invalid TCP4/6 header: ", str, " (expected: 6 parts)"));
                    } catch (IllegalArgumentException e10) {
                        throw new HAProxyProtocolException(e10);
                    }
                }
                throw new HAProxyProtocolException("unknown identifier: " + strArrSplit[0]);
            }
            throw new HAProxyProtocolException(o.C("invalid header: ", str, " (expected: 'PROXY' and proxied protocol values)"));
        }
        throw new HAProxyProtocolException("header");
    }
}
