package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.base64.Base64Dialect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;
import org.eclipse.paho.client.mqttv3.MqttException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SslUtils {
    static final String[] DEFAULT_CIPHER_SUITES = {"TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA"};
    static final int NOT_ENCRYPTED = -2;
    static final int NOT_ENOUGH_DATA = -1;
    static final String PROTOCOL_SSL_V2 = "SSLv2";
    static final String PROTOCOL_SSL_V2_HELLO = "SSLv2Hello";
    static final String PROTOCOL_SSL_V3 = "SSLv3";
    static final String PROTOCOL_TLS_V1 = "TLSv1";
    static final String PROTOCOL_TLS_V1_1 = "TLSv1.1";
    static final String PROTOCOL_TLS_V1_2 = "TLSv1.2";
    static final int SSL_CONTENT_TYPE_ALERT = 21;
    static final int SSL_CONTENT_TYPE_APPLICATION_DATA = 23;
    static final int SSL_CONTENT_TYPE_CHANGE_CIPHER_SPEC = 20;
    static final int SSL_CONTENT_TYPE_EXTENSION_HEARTBEAT = 24;
    static final int SSL_CONTENT_TYPE_HANDSHAKE = 22;
    static final int SSL_RECORD_HEADER_LENGTH = 5;

    private SslUtils() {
    }

    public static void addIfSupported(Set<String> set, List<String> list, String... strArr) {
        for (String str : strArr) {
            if (set.contains(str)) {
                list.add(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public static int getEncryptedPacketLength(ByteBuf byteBuf, int i3) {
        boolean z10;
        int iUnsignedShortBE;
        int i10;
        short unsignedByte;
        int iShortBE;
        boolean z11 = false;
        switch (byteBuf.getUnsignedByte(i3)) {
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        if (z10) {
            if (byteBuf.getUnsignedByte(i3 + 1) == 3) {
                iUnsignedShortBE = unsignedShortBE(byteBuf, i3 + 3) + 5;
                if (iUnsignedShortBE > 5) {
                }
            } else {
                iUnsignedShortBE = 0;
            }
            if (!z11) {
                return iUnsignedShortBE;
            }
            if ((byteBuf.getUnsignedByte(i3) & MqttException.REASON_CODE_SUBSCRIBE_FAILED) != 0) {
                i10 = 2;
            } else {
                i10 = 3;
            }
            unsignedByte = byteBuf.getUnsignedByte(i3 + i10 + 1);
            if (unsignedByte == 2 && unsignedByte != 3) {
                return -2;
            }
            if (i10 == 2) {
                iShortBE = (shortBE(byteBuf, i3) & Short.MAX_VALUE) + 2;
            } else {
                iShortBE = (shortBE(byteBuf, i3) & 16383) + 3;
            }
            if (iShortBE <= i10) {
                return -1;
            }
            return iShortBE;
        }
        iUnsignedShortBE = 0;
        z11 = z10;
        if (!z11) {
            return iUnsignedShortBE;
        }
        if ((byteBuf.getUnsignedByte(i3) & MqttException.REASON_CODE_SUBSCRIBE_FAILED) != 0) {
            i10 = 2;
        } else {
            i10 = 3;
        }
        unsignedByte = byteBuf.getUnsignedByte(i3 + i10 + 1);
        if (unsignedByte == 2) {
        }
        if (i10 == 2) {
            iShortBE = (shortBE(byteBuf, i3) & Short.MAX_VALUE) + 2;
        } else {
            iShortBE = (shortBE(byteBuf, i3) & 16383) + 3;
        }
        if (iShortBE <= i10) {
            return -1;
        }
        return iShortBE;
    }

    public static void handleHandshakeFailure(ChannelHandlerContext channelHandlerContext, Throwable th, boolean z10) {
        channelHandlerContext.flush();
        if (z10) {
            channelHandlerContext.fireUserEventTriggered((Object) new SslHandshakeCompletionEvent(th));
        }
        channelHandlerContext.close();
    }

    private static short shortBE(ByteBuf byteBuf, int i3) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.getShort(i3) : byteBuf.getShortLE(i3);
    }

    public static ByteBuf toBase64(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf) {
        ByteBuf byteBufEncode = Base64.encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), true, Base64Dialect.STANDARD, byteBufAllocator);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufEncode;
    }

    public static SSLHandshakeException toSSLHandshakeException(Throwable th) {
        return th instanceof SSLHandshakeException ? (SSLHandshakeException) th : (SSLHandshakeException) new SSLHandshakeException(th.getMessage()).initCause(th);
    }

    private static short unsignedByte(byte b10) {
        return (short) (b10 & 255);
    }

    private static int unsignedShortBE(ByteBuf byteBuf, int i3) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.getUnsignedShort(i3) : byteBuf.getUnsignedShortLE(i3);
    }

    public static void useFallbackCiphersIfDefaultIsEmpty(List<String> list, Iterable<String> iterable) {
        if (list.isEmpty()) {
            for (String str : iterable) {
                if (!str.startsWith("SSL_") && !str.contains("_RC4_")) {
                    list.add(str);
                }
            }
        }
    }

    public static void zeroout(ByteBuf byteBuf) {
        if (byteBuf.isReadOnly()) {
            return;
        }
        byteBuf.setZero(0, byteBuf.capacity());
    }

    public static void zerooutAndRelease(ByteBuf byteBuf) {
        zeroout(byteBuf);
        byteBuf.release();
    }

    private static short shortBE(ByteBuffer byteBuffer, int i3) {
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? byteBuffer.getShort(i3) : ByteBufUtil.swapShort(byteBuffer.getShort(i3));
    }

    private static int unsignedShortBE(ByteBuffer byteBuffer, int i3) {
        return shortBE(byteBuffer, i3) & 65535;
    }

    public static void useFallbackCiphersIfDefaultIsEmpty(List<String> list, String... strArr) {
        useFallbackCiphersIfDefaultIsEmpty(list, Arrays.asList(strArr));
    }

    public static int getEncryptedPacketLength(ByteBuffer[] byteBufferArr, int i3) {
        ByteBuffer byteBuffer = byteBufferArr[i3];
        if (byteBuffer.remaining() >= 5) {
            return getEncryptedPacketLength(byteBuffer);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        while (true) {
            int i10 = i3 + 1;
            ByteBuffer byteBufferDuplicate = byteBufferArr[i3].duplicate();
            if (byteBufferDuplicate.remaining() > byteBufferAllocate.remaining()) {
                byteBufferDuplicate.limit(byteBufferAllocate.remaining() + byteBufferDuplicate.position());
            }
            byteBufferAllocate.put(byteBufferDuplicate);
            if (!byteBufferAllocate.hasRemaining()) {
                byteBufferAllocate.flip();
                return getEncryptedPacketLength(byteBufferAllocate);
            }
            i3 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    private static int getEncryptedPacketLength(ByteBuffer byteBuffer) {
        boolean z10;
        int iUnsignedShortBE;
        int i3;
        short sUnsignedByte;
        int iShortBE;
        int iPosition = byteBuffer.position();
        boolean z11 = false;
        switch (unsignedByte(byteBuffer.get(iPosition))) {
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        if (z10) {
            if (unsignedByte(byteBuffer.get(iPosition + 1)) == 3) {
                iUnsignedShortBE = unsignedShortBE(byteBuffer, iPosition + 3) + 5;
                if (iUnsignedShortBE > 5) {
                }
            } else {
                iUnsignedShortBE = 0;
            }
            if (!z11) {
                return iUnsignedShortBE;
            }
            if ((unsignedByte(byteBuffer.get(iPosition)) & MqttException.REASON_CODE_SUBSCRIBE_FAILED) != 0) {
                i3 = 2;
            } else {
                i3 = 3;
            }
            sUnsignedByte = unsignedByte(byteBuffer.get(iPosition + i3 + 1));
            if (sUnsignedByte == 2 && sUnsignedByte != 3) {
                return -2;
            }
            if (i3 == 2) {
                iShortBE = (shortBE(byteBuffer, iPosition) & Short.MAX_VALUE) + 2;
            } else {
                iShortBE = (shortBE(byteBuffer, iPosition) & 16383) + 3;
            }
            if (iShortBE <= i3) {
                return -1;
            }
            return iShortBE;
        }
        iUnsignedShortBE = 0;
        z11 = z10;
        if (!z11) {
            return iUnsignedShortBE;
        }
        if ((unsignedByte(byteBuffer.get(iPosition)) & MqttException.REASON_CODE_SUBSCRIBE_FAILED) != 0) {
            i3 = 2;
        } else {
            i3 = 3;
        }
        sUnsignedByte = unsignedByte(byteBuffer.get(iPosition + i3 + 1));
        if (sUnsignedByte == 2) {
        }
        if (i3 == 2) {
            iShortBE = (shortBE(byteBuffer, iPosition) & Short.MAX_VALUE) + 2;
        } else {
            iShortBE = (shortBE(byteBuffer, iPosition) & 16383) + 3;
        }
        if (iShortBE <= i3) {
            return -1;
        }
        return iShortBE;
    }
}
