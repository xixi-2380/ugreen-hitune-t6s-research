package org.conscrypt.ct;

import com.jieli.lib.gif.GifError;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import okio.Utf8;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Serialization {
    private static final int DER_LENGTH_LONG_FORM_FLAG = 128;
    private static final int DER_TAG_MASK = 63;
    private static final int DER_TAG_OCTET_STRING = 4;

    private Serialization() {
    }

    public static byte readByte(InputStream inputStream) throws SerializationException {
        try {
            int i3 = inputStream.read();
            if (i3 != -1) {
                return (byte) i3;
            }
            throw new SerializationException("Premature end of input, could not read byte.");
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public static byte[] readDEROctetString(byte[] bArr) throws SerializationException {
        return readDEROctetString(new ByteArrayInputStream(bArr));
    }

    public static byte[] readFixedBytes(InputStream inputStream, int i3) throws SerializationException {
        try {
            if (i3 < 0) {
                throw new SerializationException("Negative length: " + i3);
            }
            byte[] bArr = new byte[i3];
            int i10 = inputStream.read(bArr);
            if (i10 >= i3) {
                return bArr;
            }
            throw new SerializationException("Premature end of input, expected " + i3 + " bytes, only read " + i10);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public static byte[][] readList(byte[] bArr, int i3, int i10) throws SerializationException {
        return readList(new ByteArrayInputStream(bArr), i3, i10);
    }

    public static long readLong(InputStream inputStream, int i3) throws SerializationException {
        if (i3 > 8 || i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Invalid width: "));
        }
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            j = (j << 8) | ((long) (readByte(inputStream) & 255));
        }
        return j;
    }

    public static int readNumber(InputStream inputStream, int i3) throws SerializationException {
        if (i3 > 4 || i3 < 0) {
            throw new SerializationException(B.b(i3, "Invalid width: "));
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            i10 = (i10 << 8) | (readByte(inputStream) & 255);
        }
        return i10;
    }

    public static byte[] readVariableBytes(InputStream inputStream, int i3) throws SerializationException {
        return readFixedBytes(inputStream, readNumber(inputStream, i3));
    }

    public static void writeFixedBytes(OutputStream outputStream, byte[] bArr) throws SerializationException {
        try {
            outputStream.write(bArr);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public static void writeNumber(OutputStream outputStream, long j, int i3) throws SerializationException {
        if (i3 < 0) {
            throw new SerializationException(B.b(i3, "Negative width: "));
        }
        if (i3 < 8 && j >= (1 << (i3 * 8))) {
            throw new SerializationException("Number too large, " + j + " does not fit in " + i3 + " bytes");
        }
        while (i3 > 0) {
            long j2 = ((long) (i3 - 1)) * 8;
            if (j2 < 64) {
                try {
                    outputStream.write((byte) ((j >> ((int) j2)) & 255));
                } catch (IOException e10) {
                    throw new SerializationException(e10);
                }
            } else {
                outputStream.write(0);
            }
            i3--;
        }
    }

    public static void writeVariableBytes(OutputStream outputStream, byte[] bArr, int i3) throws SerializationException {
        writeNumber(outputStream, bArr.length, i3);
        writeFixedBytes(outputStream, bArr);
    }

    public static byte[] readDEROctetString(InputStream inputStream) throws SerializationException {
        int i3 = readByte(inputStream) & Utf8.REPLACEMENT_BYTE;
        if (i3 != 4) {
            throw new SerializationException(B.b(i3, "Wrong DER tag, expected OCTET STRING, got "));
        }
        int number = readNumber(inputStream, 1);
        if ((number & 128) != 0) {
            number = readNumber(inputStream, number & GifError.ERR_UNKNOWN_CHIP);
        }
        return readFixedBytes(inputStream, number);
    }

    public static byte[][] readList(InputStream inputStream, int i3, int i10) throws SerializationException {
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readVariableBytes(inputStream, i3));
        while (byteArrayInputStream.available() > 0) {
            try {
                arrayList.add(readVariableBytes(byteArrayInputStream, i10));
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }
        return (byte[][]) arrayList.toArray(new byte[arrayList.size()][]);
    }
}
