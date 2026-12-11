package p130jd;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends u0 {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33697f;

    public r0(InputStream inputStream, int i3) throws IOException {
        super(inputStream, i3);
        this.f33696e = false;
        this.f33697f = true;
        this.c = inputStream.read();
        int i10 = inputStream.read();
        this.f33695d = i10;
        if (i10 < 0) {
            throw new EOFException();
        }
        c();
    }

    public final boolean c() {
        if (!this.f33696e && this.f33697f && this.c == 0 && this.f33695d == 0) {
            this.f33696e = true;
            a();
        }
        return this.f33696e;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (c()) {
            return -1;
        }
        int i3 = this.f33702a.read();
        if (i3 < 0) {
            throw new EOFException();
        }
        int i10 = this.c;
        this.c = this.f33695d;
        this.f33695d = i3;
        return i10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        if (this.f33697f || i10 < 3) {
            return super.read(bArr, i3, i10);
        }
        if (this.f33696e) {
            return -1;
        }
        InputStream inputStream = this.f33702a;
        int i11 = inputStream.read(bArr, i3 + 2, i10 - 2);
        if (i11 < 0) {
            throw new EOFException();
        }
        bArr[i3] = (byte) this.c;
        bArr[i3 + 1] = (byte) this.f33695d;
        this.c = inputStream.read();
        int i12 = inputStream.read();
        this.f33695d = i12;
        if (i12 >= 0) {
            return i11 + 2;
        }
        throw new EOFException();
    }
}
