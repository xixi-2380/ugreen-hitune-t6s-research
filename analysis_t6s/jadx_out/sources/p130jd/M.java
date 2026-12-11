package p130jd;

import B5.b;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class M extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33636b = true;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1909d f33637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f33638e;

    public M(b bVar) {
        this.f33635a = bVar;
    }

    public final InterfaceC1909d a() throws IOException {
        b bVar = this.f33635a;
        int i3 = ((u0) bVar.f320b).read();
        InterfaceC1912g interfaceC1912gR = i3 < 0 ? null : bVar.r(i3);
        if (interfaceC1912gR == null) {
            return null;
        }
        if (interfaceC1912gR instanceof InterfaceC1909d) {
            if (this.c == 0) {
                return (InterfaceC1909d) interfaceC1912gR;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + interfaceC1912gR.getClass());
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f33638e == null) {
            if (this.f33636b) {
                InterfaceC1909d interfaceC1909dA = a();
                this.f33637d = interfaceC1909dA;
                if (interfaceC1909dA != null) {
                    this.f33636b = false;
                    this.f33638e = interfaceC1909dA.f();
                }
            }
            return -1;
        }
        while (true) {
            int i3 = this.f33638e.read();
            if (i3 >= 0) {
                return i3;
            }
            this.c = this.f33637d.b();
            InterfaceC1909d interfaceC1909dA2 = a();
            this.f33637d = interfaceC1909dA2;
            if (interfaceC1909dA2 == null) {
                this.f33638e = null;
                return -1;
            }
            this.f33638e = interfaceC1909dA2.f();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11 = 0;
        if (this.f33638e == null) {
            if (!this.f33636b) {
                return -1;
            }
            InterfaceC1909d interfaceC1909dA = a();
            this.f33637d = interfaceC1909dA;
            if (interfaceC1909dA == null) {
                return -1;
            }
            this.f33636b = false;
            this.f33638e = interfaceC1909dA.f();
        }
        while (true) {
            int i12 = this.f33638e.read(bArr, i3 + i11, i10 - i11);
            if (i12 >= 0) {
                i11 += i12;
                if (i11 == i10) {
                    return i11;
                }
            } else {
                this.c = this.f33637d.b();
                InterfaceC1909d interfaceC1909dA2 = a();
                this.f33637d = interfaceC1909dA2;
                if (interfaceC1909dA2 == null) {
                    this.f33638e = null;
                    if (i11 < 1) {
                        return -1;
                    }
                    return i11;
                }
                this.f33638e = interfaceC1909dA2.f();
            }
        }
    }
}
