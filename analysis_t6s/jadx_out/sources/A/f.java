package A;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f18d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21g;

    public f(e eVar, p[] pVarArr) {
        super(eVar.c, pVarArr);
        this.f18d = eVar;
        this.f21g = eVar.f16e;
    }

    public final void d(int i3, o oVar, Object obj, int i10) {
        int i11 = i10 * 5;
        p[] pVarArr = this.f11a;
        if (i11 <= 30) {
            int iJ = 1 << F0.a.J(i3, i11);
            if (oVar.h(iJ)) {
                pVarArr[i10].a(oVar.f36d, Integer.bitCount(oVar.f34a) * 2, oVar.f(iJ));
                this.f12b = i10;
                return;
            } else {
                int iT = oVar.t(iJ);
                o oVarS = oVar.s(iT);
                pVarArr[i10].a(oVar.f36d, Integer.bitCount(oVar.f34a) * 2, iT);
                d(i3, oVarS, obj, i10 + 1);
                return;
            }
        }
        p pVar = pVarArr[i10];
        Object[] objArr = oVar.f36d;
        pVar.a(objArr, objArr.length, 0);
        while (true) {
            p pVar2 = pVarArr[i10];
            if (kotlin.jvm.internal.h.b(pVar2.f37a[pVar2.c], obj)) {
                this.f12b = i10;
                return;
            } else {
                pVarArr[i10].c += 2;
            }
        }
    }

    @Override // A.d, java.util.Iterator
    public final Object next() {
        if (this.f18d.f16e != this.f21g) {
            throw new ConcurrentModificationException();
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        p pVar = this.f11a[this.f12b];
        this.f19e = pVar.f37a[pVar.c];
        this.f20f = true;
        return super.next();
    }

    @Override // A.d, java.util.Iterator
    public final void remove() {
        if (!this.f20f) {
            throw new IllegalStateException();
        }
        boolean z10 = this.c;
        e eVar = this.f18d;
        if (!z10) {
            kotlin.jvm.internal.n.c(eVar).remove(this.f19e);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            p pVar = this.f11a[this.f12b];
            Object obj = pVar.f37a[pVar.c];
            kotlin.jvm.internal.n.c(eVar).remove(this.f19e);
            d(obj != null ? obj.hashCode() : 0, eVar.c, obj, 0);
        }
        this.f19e = null;
        this.f20f = false;
        this.f21g = eVar.f16e;
    }
}
