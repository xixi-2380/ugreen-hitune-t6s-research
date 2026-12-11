package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.Y;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f6860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1922q f6861b;
    public byte[][] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f6862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[][] f6863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f6864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f6865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p067ee.a[] f6866h;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        p067ee.a[] aVarArr = this.f6866h;
        C1913h c1913h = new C1913h();
        InterfaceC1912g interfaceC1912g = this.f6860a;
        if (interfaceC1912g == null) {
            interfaceC1912g = this.f6861b;
        }
        c1913h.a(interfaceC1912g);
        C1913h c1913h2 = new C1913h();
        int i3 = 0;
        while (true) {
            byte[][] bArr = this.c;
            if (i3 >= bArr.length) {
                break;
            }
            c1913h2.a(new Y(bArr[i3]));
            i3++;
        }
        b0 b0Var = new b0(c1913h2, 0);
        b0Var.f33656d = -1;
        c1913h.a(b0Var);
        C1913h c1913h3 = new C1913h();
        c1913h3.a(new Y(this.f6862d));
        b0 b0Var2 = new b0(c1913h3, 0);
        b0Var2.f33656d = -1;
        c1913h.a(b0Var2);
        C1913h c1913h4 = new C1913h();
        int i10 = 0;
        while (true) {
            byte[][] bArr2 = this.f6863e;
            if (i10 >= bArr2.length) {
                break;
            }
            c1913h4.a(new Y(bArr2[i10]));
            i10++;
        }
        b0 b0Var3 = new b0(c1913h4, 0);
        b0Var3.f33656d = -1;
        c1913h.a(b0Var3);
        C1913h c1913h5 = new C1913h();
        c1913h5.a(new Y(this.f6864f));
        b0 b0Var4 = new b0(c1913h5, 0);
        b0Var4.f33656d = -1;
        c1913h.a(b0Var4);
        C1913h c1913h6 = new C1913h();
        c1913h6.a(new Y(this.f6865g));
        b0 b0Var5 = new b0(c1913h6, 0);
        b0Var5.f33656d = -1;
        c1913h.a(b0Var5);
        C1913h c1913h7 = new C1913h();
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            C1913h c1913h8 = new C1913h();
            byte[][][] bArrV = p000a.b.v(aVarArr[i11].f30281d);
            C1913h c1913h9 = new C1913h();
            for (byte[][] bArr3 : bArrV) {
                C1913h c1913h10 = new C1913h();
                int i12 = 0;
                while (true) {
                    if (i12 < bArr3.length) {
                        c1913h10.a(new Y(bArr3[i12]));
                        i12++;
                    }
                }
                b0 b0Var6 = new b0(c1913h10, 0);
                b0Var6.f33656d = -1;
                c1913h9.a(b0Var6);
            }
            b0 b0Var7 = new b0(c1913h9, 0);
            b0Var7.f33656d = -1;
            c1913h8.a(b0Var7);
            byte[][][] bArrV2 = p000a.b.v(aVarArr[i11].f30282e);
            C1913h c1913h11 = new C1913h();
            for (byte[][] bArr4 : bArrV2) {
                C1913h c1913h12 = new C1913h();
                int i13 = 0;
                while (true) {
                    if (i13 < bArr4.length) {
                        c1913h12.a(new Y(bArr4[i13]));
                        i13++;
                    }
                }
                b0 b0Var8 = new b0(c1913h12, 0);
                b0Var8.f33656d = -1;
                c1913h11.a(b0Var8);
            }
            b0 b0Var9 = new b0(c1913h11, 0);
            b0Var9.f33656d = -1;
            c1913h8.a(b0Var9);
            byte[][] bArrT = p000a.b.t(aVarArr[i11].f30283f);
            C1913h c1913h13 = new C1913h();
            for (byte[] bArr5 : bArrT) {
                c1913h13.a(new Y(bArr5));
            }
            b0 b0Var10 = new b0(c1913h13, 0);
            b0Var10.f33656d = -1;
            c1913h8.a(b0Var10);
            c1913h8.a(new Y(p000a.b.r(aVarArr[i11].f30284g)));
            b0 b0Var11 = new b0(c1913h8, 0);
            b0Var11.f33656d = -1;
            c1913h7.a(b0Var11);
        }
        b0 b0Var12 = new b0(c1913h7, 0);
        b0Var12.f33656d = -1;
        c1913h.a(b0Var12);
        b0 b0Var13 = new b0(c1913h, 0);
        b0Var13.f33656d = -1;
        return b0Var13;
    }
}
