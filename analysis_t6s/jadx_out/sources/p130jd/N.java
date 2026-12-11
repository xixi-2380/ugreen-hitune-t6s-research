package p130jd;

import B5.b;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class N extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33640b = true;
    public InputStream c;

    public N(b bVar) {
        this.f33639a = bVar;
    }

    public final InterfaceC1923s a() throws IOException {
        b bVar = this.f33639a;
        int i3 = ((u0) bVar.f320b).read();
        InterfaceC1912g interfaceC1912gR = i3 < 0 ? null : bVar.r(i3);
        if (interfaceC1912gR == null) {
            return null;
        }
        if (interfaceC1912gR instanceof InterfaceC1923s) {
            return (InterfaceC1923s) interfaceC1912gR;
        }
        throw new IOException("unknown object encountered: " + interfaceC1912gR.getClass());
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        InterfaceC1923s interfaceC1923sA;
        if (this.c == null) {
            if (!this.f33640b || (interfaceC1923sA = a()) == null) {
                return -1;
            }
            this.f33640b = false;
            this.c = interfaceC1923sA.a();
        }
        while (true) {
            int i3 = this.c.read();
            if (i3 >= 0) {
                return i3;
            }
            InterfaceC1923s interfaceC1923sA2 = a();
            if (interfaceC1923sA2 == null) {
                this.c = null;
                return -1;
            }
            this.c = interfaceC1923sA2.a();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        InterfaceC1923s interfaceC1923sA;
        int i11 = 0;
        if (this.c == null) {
            if (!this.f33640b || (interfaceC1923sA = a()) == null) {
                return -1;
            }
            this.f33640b = false;
            this.c = interfaceC1923sA.a();
        }
        while (true) {
            int i12 = this.c.read(bArr, i3 + i11, i10 - i11);
            if (i12 >= 0) {
                i11 += i12;
                if (i11 == i10) {
                    return i11;
                }
            } else {
                InterfaceC1923s interfaceC1923sA2 = a();
                if (interfaceC1923sA2 == null) {
                    this.c = null;
                    if (i11 < 1) {
                        return -1;
                    }
                    return i11;
                }
                this.c = interfaceC1923sA2.a();
            }
        }
    }
}
