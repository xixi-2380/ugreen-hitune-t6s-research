package org.eclipse.paho.client.mqttv3.internal.websocket;

import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class WebSocketFrame {
    public static final int frameLengthOverhead = 6;
    private boolean closeFlag;
    private boolean fin;
    private byte opcode;
    private byte[] payload;

    public WebSocketFrame(byte b10, boolean z10, byte[] bArr) {
        this.closeFlag = false;
        this.opcode = b10;
        this.fin = z10;
        this.payload = bArr;
    }

    public static void appendFinAndOpCode(ByteBuffer byteBuffer, byte b10, boolean z10) {
        byteBuffer.put((byte) ((b10 & 15) | (z10 ? (byte) 128 : (byte) 0)));
    }

    private static void appendLength(ByteBuffer byteBuffer, int i3, boolean z10) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        int i10 = z10 ? GifError.ERR_UNKNOWN_MODE : 0;
        if (i3 <= 65535) {
            if (i3 < 126) {
                byteBuffer.put((byte) (i3 | i10));
                return;
            }
            byteBuffer.put((byte) (i10 | 126));
            byteBuffer.put((byte) (i3 >> 8));
            byteBuffer.put((byte) (i3 & 255));
            return;
        }
        byteBuffer.put((byte) (i10 | 127));
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) ((i3 >> 24) & 255));
        byteBuffer.put((byte) ((i3 >> 16) & 255));
        byteBuffer.put((byte) ((i3 >> 8) & 255));
        byteBuffer.put((byte) (i3 & 255));
    }

    public static void appendLengthAndMask(ByteBuffer byteBuffer, int i3, byte[] bArr) {
        if (bArr == null) {
            appendLength(byteBuffer, i3, false);
        } else {
            appendLength(byteBuffer, i3, true);
            byteBuffer.put(bArr);
        }
    }

    public static byte[] generateMaskingKey() {
        SecureRandom secureRandom = new SecureRandom();
        return new byte[]{(byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255)};
    }

    private void setFinAndOpCode(byte b10) {
        this.fin = (b10 & 128) != 0;
        this.opcode = (byte) (b10 & 15);
    }

    public byte[] encodeFrame() {
        byte[] bArr = this.payload;
        int length = bArr.length;
        int i3 = length + 6;
        if (bArr.length > 65535) {
            i3 = length + 14;
        } else if (bArr.length >= 126) {
            i3 = length + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        appendFinAndOpCode(byteBufferAllocate, this.opcode, this.fin);
        byte[] bArrGenerateMaskingKey = generateMaskingKey();
        appendLengthAndMask(byteBufferAllocate, this.payload.length, bArrGenerateMaskingKey);
        int i10 = 0;
        while (true) {
            byte[] bArr2 = this.payload;
            if (i10 >= bArr2.length) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.array();
            }
            byte b10 = (byte) (bArr2[i10] ^ bArrGenerateMaskingKey[i10 % 4]);
            bArr2[i10] = b10;
            byteBufferAllocate.put(b10);
            i10++;
        }
    }

    public byte getOpcode() {
        return this.opcode;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public boolean isCloseFlag() {
        return this.closeFlag;
    }

    public boolean isFin() {
        return this.fin;
    }

    public WebSocketFrame(byte[] bArr) {
        byte[] bArr2;
        int i3 = 0;
        this.closeFlag = false;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setFinAndOpCode(byteBufferWrap.get());
        byte b10 = byteBufferWrap.get();
        boolean z10 = (b10 & 128) != 0;
        int i10 = (byte) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
        int i11 = i10 == 127 ? 8 : i10 == 126 ? 2 : 0;
        while (true) {
            i11--;
            if (i11 <= 0) {
                break;
            } else {
                i10 |= (byteBufferWrap.get() & 255) << (i11 * 8);
            }
        }
        if (z10) {
            bArr2 = new byte[4];
            byteBufferWrap.get(bArr2, 0, 4);
        } else {
            bArr2 = null;
        }
        byte[] bArr3 = new byte[i10];
        this.payload = bArr3;
        byteBufferWrap.get(bArr3, 0, i10);
        if (!z10) {
            return;
        }
        while (true) {
            byte[] bArr4 = this.payload;
            if (i3 >= bArr4.length) {
                return;
            }
            bArr4[i3] = (byte) (bArr4[i3] ^ bArr2[i3 % 4]);
            i3++;
        }
    }

    public WebSocketFrame(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i3 = 0;
        this.closeFlag = false;
        setFinAndOpCode((byte) inputStream.read());
        byte b10 = this.opcode;
        int i10 = 8;
        if (b10 != 2) {
            if (b10 == 8) {
                this.closeFlag = true;
                return;
            } else {
                throw new IOException("Invalid Frame: Opcode: " + ((int) this.opcode));
            }
        }
        byte b11 = (byte) inputStream.read();
        boolean z10 = (b11 & 128) != 0;
        int i11 = (byte) (b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
        if (i11 != 127) {
            i10 = i11 == 126 ? 2 : 0;
        }
        i11 = i10 > 0 ? 0 : i11;
        while (true) {
            i10--;
            if (i10 < 0) {
                break;
            } else {
                i11 |= (((byte) inputStream.read()) & 255) << (i10 * 8);
            }
        }
        if (z10) {
            bArr = new byte[4];
            inputStream.read(bArr, 0, 4);
        } else {
            bArr = null;
        }
        this.payload = new byte[i11];
        int i12 = 0;
        int i13 = i11;
        while (i12 != i11) {
            int i14 = inputStream.read(this.payload, i12, i13);
            i12 += i14;
            i13 -= i14;
        }
        if (!z10) {
            return;
        }
        while (true) {
            byte[] bArr2 = this.payload;
            if (i3 >= bArr2.length) {
                return;
            }
            bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i3 % 4]);
            i3++;
        }
    }
}
