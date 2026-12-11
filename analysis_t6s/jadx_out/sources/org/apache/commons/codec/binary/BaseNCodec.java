package org.apache.commons.codec.binary;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.Arrays;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseNCodec implements BinaryEncoder, BinaryDecoder {
    private static final int DEFAULT_BUFFER_RESIZE_FACTOR = 2;
    private static final int DEFAULT_BUFFER_SIZE = 8192;
    static final int EOF = -1;
    protected static final int MASK_8BITS = 255;
    public static final int MIME_CHUNK_SIZE = 76;
    protected static final byte PAD_DEFAULT = 61;
    public static final int PEM_CHUNK_SIZE = 64;

    @Deprecated
    protected final byte PAD;
    private final int chunkSeparatorLength;
    private final int encodedBlockSize;
    protected final int lineLength;
    protected final byte pad;
    private final int unencodedBlockSize;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Context {
        byte[] buffer;
        int currentLinePos;
        boolean eof;
        int ibitWorkArea;
        long lbitWorkArea;
        int modulus;
        int pos;
        int readPos;

        public String toString() {
            String simpleName = getClass().getSimpleName();
            String string = Arrays.toString(this.buffer);
            int i3 = this.currentLinePos;
            boolean z10 = this.eof;
            int i10 = this.ibitWorkArea;
            long j = this.lbitWorkArea;
            int i11 = this.modulus;
            int i12 = this.pos;
            int i13 = this.readPos;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(simpleName);
            sb2.append("[buffer=");
            sb2.append(string);
            sb2.append(", currentLinePos=");
            sb2.append(i3);
            sb2.append(", eof=");
            sb2.append(z10);
            sb2.append(", ibitWorkArea=");
            sb2.append(i10);
            d1.C(sb2, ", lbitWorkArea=", j, ", modulus=");
            d.B(sb2, i11, ", pos=", i12, ", readPos=");
            return o.p(sb2, i13, "]");
        }
    }

    public BaseNCodec(int i3, int i10, int i11, int i12) {
        this(i3, i10, i11, i12, (byte) 61);
    }

    public static boolean isWhiteSpace(byte b10) {
        return b10 == 9 || b10 == 10 || b10 == 13 || b10 == 32;
    }

    private byte[] resizeBuffer(Context context) {
        byte[] bArr = context.buffer;
        if (bArr == null) {
            context.buffer = new byte[getDefaultBufferSize()];
            context.pos = 0;
            context.readPos = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            context.buffer = bArr2;
        }
        return context.buffer;
    }

    public int available(Context context) {
        if (context.buffer != null) {
            return context.pos - context.readPos;
        }
        return 0;
    }

    public boolean containsAlphabetOrPad(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b10 : bArr) {
            if (this.pad == b10 || isInAlphabet(b10)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.codec.Decoder
    public Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return decode((String) obj);
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    public abstract void decode(byte[] bArr, int i3, int i10, Context context);

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    public abstract void encode(byte[] bArr, int i3, int i10, Context context);

    public String encodeAsString(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    public String encodeToString(byte[] bArr) {
        return StringUtils.newStringUtf8(encode(bArr));
    }

    public byte[] ensureBufferSize(int i3, Context context) {
        byte[] bArr = context.buffer;
        return (bArr == null || bArr.length < context.pos + i3) ? resizeBuffer(context) : bArr;
    }

    public int getDefaultBufferSize() {
        return 8192;
    }

    public long getEncodedLength(byte[] bArr) {
        int length = bArr.length;
        int i3 = this.unencodedBlockSize;
        long j = ((long) (((length + i3) - 1) / i3)) * ((long) this.encodedBlockSize);
        int i10 = this.lineLength;
        return i10 > 0 ? ((((((long) i10) + j) - 1) / ((long) i10)) * ((long) this.chunkSeparatorLength)) + j : j;
    }

    public boolean hasData(Context context) {
        return context.buffer != null;
    }

    public abstract boolean isInAlphabet(byte b10);

    public boolean isInAlphabet(byte[] bArr, boolean z10) {
        for (byte b10 : bArr) {
            if (!isInAlphabet(b10) && (!z10 || (b10 != this.pad && !isWhiteSpace(b10)))) {
                return false;
            }
        }
        return true;
    }

    public int readResults(byte[] bArr, int i3, int i10, Context context) {
        if (context.buffer == null) {
            return context.eof ? -1 : 0;
        }
        int iMin = Math.min(available(context), i10);
        System.arraycopy(context.buffer, context.readPos, bArr, i3, iMin);
        int i11 = context.readPos + iMin;
        context.readPos = i11;
        if (i11 >= context.pos) {
            context.buffer = null;
        }
        return iMin;
    }

    public BaseNCodec(int i3, int i10, int i11, int i12, byte b10) {
        this.PAD = (byte) 61;
        this.unencodedBlockSize = i3;
        this.encodedBlockSize = i10;
        this.lineLength = (i11 <= 0 || i12 <= 0) ? 0 : (i11 / i10) * i10;
        this.chunkSeparatorLength = i12;
        this.pad = b10;
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public byte[] encode(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : encode(bArr, 0, bArr.length);
    }

    public boolean isInAlphabet(String str) {
        return isInAlphabet(StringUtils.getBytesUtf8(str), true);
    }

    public byte[] decode(String str) {
        return decode(StringUtils.getBytesUtf8(str));
    }

    public byte[] encode(byte[] bArr, int i3, int i10) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        encode(bArr, i3, i10, context);
        encode(bArr, i3, -1, context);
        int i11 = context.pos - context.readPos;
        byte[] bArr2 = new byte[i11];
        readResults(bArr2, 0, i11, context);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public byte[] decode(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        decode(bArr, 0, bArr.length, context);
        decode(bArr, 0, -1, context);
        int i3 = context.pos;
        byte[] bArr2 = new byte[i3];
        readResults(bArr2, 0, i3, context);
        return bArr2;
    }
}
