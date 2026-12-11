package L1;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f3165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f3166b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3168e;

    public f(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(g.f3169a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f3165a = fileInputStream;
        this.f3166b = charset;
        this.c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() {
        int i3;
        synchronized (this.f3165a) {
            try {
                byte[] bArr = this.c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f3167d >= this.f3168e) {
                    int i10 = this.f3165a.read(bArr, 0, bArr.length);
                    if (i10 == -1) {
                        throw new EOFException();
                    }
                    this.f3167d = 0;
                    this.f3168e = i10;
                }
                for (int i11 = this.f3167d; i11 != this.f3168e; i11++) {
                    byte[] bArr2 = this.c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.f3167d;
                        if (i11 != i12) {
                            i3 = i11 - 1;
                            if (bArr2[i3] != 13) {
                                i3 = i11;
                            }
                        } else {
                            i3 = i11;
                        }
                        String str = new String(bArr2, i12, i3 - i12, this.f3166b.name());
                        this.f3167d = i11 + 1;
                        return str;
                    }
                }
                e eVar = new e(this, (this.f3168e - this.f3167d) + 80);
                while (true) {
                    byte[] bArr3 = this.c;
                    int i13 = this.f3167d;
                    eVar.write(bArr3, i13, this.f3168e - i13);
                    this.f3168e = -1;
                    FileInputStream fileInputStream = this.f3165a;
                    byte[] bArr4 = this.c;
                    int i14 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i14 == -1) {
                        throw new EOFException();
                    }
                    this.f3167d = 0;
                    this.f3168e = i14;
                    for (int i15 = 0; i15 != this.f3168e; i15++) {
                        byte[] bArr5 = this.c;
                        if (bArr5[i15] == 10) {
                            int i16 = this.f3167d;
                            if (i15 != i16) {
                                eVar.write(bArr5, i16, i15 - i16);
                            }
                            this.f3167d = i15 + 1;
                            return eVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f3165a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.f3165a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
