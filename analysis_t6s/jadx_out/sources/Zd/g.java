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
public final class g extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f6867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1922q f6868b;
    public C1917l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[][] f6869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[][] f6870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f6871f;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        InterfaceC1912g interfaceC1912g = this.f6867a;
        if (interfaceC1912g == null) {
            interfaceC1912g = this.f6868b;
        }
        c1913h.a(interfaceC1912g);
        c1913h.a(this.c);
        C1913h c1913h2 = new C1913h();
        int i3 = 0;
        int i10 = 0;
        while (true) {
            byte[][] bArr = this.f6869d;
            if (i10 >= bArr.length) {
                break;
            }
            c1913h2.a(new Y(bArr[i10]));
            i10++;
        }
        b0 b0Var = new b0(c1913h2, 0);
        b0Var.f33656d = -1;
        c1913h.a(b0Var);
        C1913h c1913h3 = new C1913h();
        while (true) {
            byte[][] bArr2 = this.f6870e;
            if (i3 >= bArr2.length) {
                b0 b0Var2 = new b0(c1913h3, 0);
                b0Var2.f33656d = -1;
                c1913h.a(b0Var2);
                C1913h c1913h4 = new C1913h();
                c1913h4.a(new Y(this.f6871f));
                b0 b0Var3 = new b0(c1913h4, 0);
                b0Var3.f33656d = -1;
                c1913h.a(b0Var3);
                b0 b0Var4 = new b0(c1913h, 0);
                b0Var4.f33656d = -1;
                return b0Var4;
            }
            c1913h3.a(new Y(bArr2[i3]));
            i3++;
        }
    }
}
