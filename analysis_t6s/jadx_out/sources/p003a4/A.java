package p003a4;

import C4.AbstractC0166a;
import C4.w;
import R3.l;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import java.util.List;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7111b;
    public final v[] c;

    public A(List list, int i3) {
        this.f7110a = i3;
        switch (i3) {
            case 1:
                this.f7111b = list;
                this.c = new v[list.size()];
                break;
            default:
                this.f7111b = list;
                this.c = new v[list.size()];
                break;
        }
    }

    public void a(long j, w wVar) {
        if (wVar.b() < 9) {
            return;
        }
        int iF = wVar.f();
        int iF2 = wVar.f();
        int iQ = wVar.q();
        if (iF == 434 && iF2 == 1195456820 && iQ == 3) {
            a.j(j, wVar, this.c);
        }
    }

    public final void b(l lVar, D d10) {
        switch (this.f7110a) {
            case 0:
                int i3 = 0;
                while (true) {
                    v[] vVarArr = this.c;
                    if (i3 < vVarArr.length) {
                        d10.b();
                        d10.c();
                        v vVarN = lVar.n(d10.c, 3);
                        C1155y c1155y = (C1155y) this.f7111b.get(i3);
                        String str = c1155y.f20969l;
                        boolean z10 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
                        String strValueOf = String.valueOf(str);
                        AbstractC0166a.f(z10, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
                        String str2 = c1155y.f20961a;
                        if (str2 == null) {
                            d10.c();
                            str2 = (String) d10.f7133e;
                        }
                        C1154x c1154x = new C1154x();
                        c1154x.f20934a = str2;
                        c1154x.k = str;
                        c1154x.f20936d = c1155y.f20963d;
                        c1154x.c = c1155y.c;
                        c1154x.f20932C = c1155y.f20958D;
                        c1154x.f20943m = c1155y.f20971n;
                        vVarN.a(new C1155y(c1154x));
                        vVarArr[i3] = vVarN;
                        i3++;
                    }
                    break;
                }
                break;
            default:
                int i10 = 0;
                while (true) {
                    v[] vVarArr2 = this.c;
                    if (i10 < vVarArr2.length) {
                        d10.b();
                        d10.c();
                        v vVarN2 = lVar.n(d10.c, 3);
                        C1155y c1155y2 = (C1155y) this.f7111b.get(i10);
                        String str3 = c1155y2.f20969l;
                        boolean z11 = "application/cea-608".equals(str3) || "application/cea-708".equals(str3);
                        String strValueOf2 = String.valueOf(str3);
                        AbstractC0166a.f(z11, strValueOf2.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf2) : new String("Invalid closed caption mime type provided: "));
                        C1154x c1154x2 = new C1154x();
                        d10.c();
                        c1154x2.f20934a = (String) d10.f7133e;
                        c1154x2.k = str3;
                        c1154x2.f20936d = c1155y2.f20963d;
                        c1154x2.c = c1155y2.c;
                        c1154x2.f20932C = c1155y2.f20958D;
                        c1154x2.f20943m = c1155y2.f20971n;
                        vVarN2.a(new C1155y(c1154x2));
                        vVarArr2[i10] = vVarN2;
                        i10++;
                    }
                    break;
                }
                break;
        }
    }
}
