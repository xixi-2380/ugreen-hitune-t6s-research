package p130jd;

import androidx.compose.foundation.text.o;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.full.a;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f33688e = new byte[0];
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33689d;

    public p0(InputStream inputStream, int i3, int i10) {
        super(inputStream, i10);
        if (i3 <= 0) {
            if (i3 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            a();
        }
        this.c = i3;
        this.f33689d = i3;
    }

    public final byte[] c() {
        int i3 = this.f33689d;
        if (i3 == 0) {
            return f33688e;
        }
        int i10 = this.f33703b;
        if (i3 >= i10) {
            throw new IOException(o.h(this.f33689d, i10, " >= ", new StringBuilder("corrupted stream - out of bounds length found: ")));
        }
        byte[] bArr = new byte[i3];
        int iR = i3 - a.R(this.f33702a, bArr, i3);
        this.f33689d = iR;
        if (iR == 0) {
            a();
            return bArr;
        }
        throw new EOFException("DEF length " + this.c + " object truncated by " + this.f33689d);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f33689d == 0) {
            return -1;
        }
        int i3 = this.f33702a.read();
        if (i3 >= 0) {
            int i10 = this.f33689d - 1;
            this.f33689d = i10;
            if (i10 == 0) {
                a();
            }
            return i3;
        }
        throw new EOFException("DEF length " + this.c + " object truncated by " + this.f33689d);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = this.f33689d;
        if (i11 == 0) {
            return -1;
        }
        int i12 = this.f33702a.read(bArr, i3, Math.min(i10, i11));
        if (i12 >= 0) {
            int i13 = this.f33689d - i12;
            this.f33689d = i13;
            if (i13 == 0) {
                a();
            }
            return i12;
        }
        throw new EOFException("DEF length " + this.c + " object truncated by " + this.f33689d);
    }
}
