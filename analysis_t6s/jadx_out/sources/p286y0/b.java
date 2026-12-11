package p286y0;

import android.util.Log;
import androidx.appcompat.widget.d1;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f39109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39110b;
    public ByteOrder c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f39111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39112e;

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f39112e = bArr.length;
    }

    public final void a(int i3) throws IOException {
        int i10 = 0;
        while (i10 < i3) {
            int i11 = i3 - i10;
            DataInputStream dataInputStream = this.f39109a;
            int iSkip = (int) dataInputStream.skip(i11);
            if (iSkip <= 0) {
                if (this.f39111d == null) {
                    this.f39111d = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f39111d, 0, Math.min(8192, i11));
                if (iSkip == -1) {
                    throw new EOFException(d1.m(i3, "Reached EOF while skipping ", " bytes."));
                }
            }
            i10 += iSkip;
        }
        this.f39110b += i10;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f39109a.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i3) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f39110b++;
        return this.f39109a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f39110b++;
        return this.f39109a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f39110b++;
        int i3 = this.f39109a.read();
        if (i3 >= 0) {
            return (byte) i3;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f39110b += 2;
        return this.f39109a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i3, int i10) throws IOException {
        this.f39110b += i10;
        this.f39109a.readFully(bArr, i3, i10);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f39110b += 4;
        DataInputStream dataInputStream = this.f39109a;
        int i3 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i3 | i10 | i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i12 << 24) + (i11 << 16) + (i10 << 8) + i3;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i3 << 24) + (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.c);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j;
        long j2;
        this.f39110b += 8;
        DataInputStream dataInputStream = this.f39109a;
        int i3 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        int i15 = dataInputStream.read();
        int i16 = dataInputStream.read();
        if ((i3 | i10 | i11 | i12 | i13 | i14 | i15 | i16) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j = (((long) i16) << 56) + (((long) i15) << 48) + (((long) i14) << 40) + (((long) i13) << 32) + (((long) i12) << 24) + (((long) i11) << 16) + (((long) i10) << 8);
            j2 = i3;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.c);
            }
            j = (((long) i3) << 56) + (((long) i10) << 48) + (((long) i11) << 40) + (((long) i12) << 32) + (((long) i13) << 24) + (((long) i14) << 16) + (((long) i15) << 8);
            j2 = i16;
        }
        return j + j2;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f39110b += 2;
        DataInputStream dataInputStream = this.f39109a;
        int i3 = dataInputStream.read();
        int i10 = dataInputStream.read();
        if ((i3 | i10) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i10 << 8) + i3);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i3 << 8) + i10);
        }
        throw new IOException("Invalid byte order: " + this.c);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f39110b += 2;
        return this.f39109a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f39110b++;
        return this.f39109a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f39110b += 2;
        DataInputStream dataInputStream = this.f39109a;
        int i3 = dataInputStream.read();
        int i10 = dataInputStream.read();
        if ((i3 | i10) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i10 << 8) + i3;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i3 << 8) + i10;
        }
        throw new IOException("Invalid byte order: " + this.c);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i3) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = this.f39109a.read(bArr, i3, i10);
        this.f39110b += i11;
        return i11;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f39110b += bArr.length;
        this.f39109a.readFully(bArr);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f39109a = dataInputStream;
        dataInputStream.mark(0);
        this.f39110b = 0;
        this.c = byteOrder;
        this.f39112e = inputStream instanceof b ? ((b) inputStream).f39112e : -1;
    }
}
