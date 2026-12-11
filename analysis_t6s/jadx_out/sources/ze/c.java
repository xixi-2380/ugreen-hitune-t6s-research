package ze;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f39646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f39647b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(b[] bVarArr) {
        this.f39646a = bVarArr;
        this.f39647b = new c[16];
    }

    public c a(int i3) {
        b[] bVarArr = (b[]) this.f39646a;
        int length = bVarArr.length;
        if (i3 >= length) {
            throw new IndexOutOfBoundsException();
        }
        b[] bVarArr2 = new b[length - 1];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != i3) {
                bVarArr2[i10] = bVarArr[i11];
                i10++;
            }
        }
        return new c(bVarArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0010, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0109, code lost:
    
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ze.b b(java.lang.Class r14) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.c.b(java.lang.Class):ze.b");
    }

    public c(Class cls, b bVar) {
        this.f39646a = cls;
        this.f39647b = bVar;
    }
}
