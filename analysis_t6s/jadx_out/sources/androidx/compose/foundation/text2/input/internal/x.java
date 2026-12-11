package androidx.compose.foundation.text2.input.internal;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.Q0;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Q0, androidx.compose.runtime.snapshots.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0682i0 f9699a = C0663c.J(null, w.f9695e);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f9700b = C0663c.J(null, v.f9689g);
    public t c = new t();

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.c = (t) a2;
    }

    public final androidx.compose.ui.text.z d(w wVar, v vVar) {
        CharSequence charSequence;
        androidx.compose.ui.text.B b10;
        androidx.compose.foundation.text2.input.i iVarC = wVar.f9696a.c();
        t tVar = (t) androidx.compose.runtime.snapshots.l.i(this.c);
        androidx.compose.ui.text.z zVar = tVar.f9687l;
        if (zVar != null && (charSequence = tVar.c) != null && kotlin.text.x.l0(charSequence, iVarC) && tVar.f9682e == wVar.c && tVar.f9683f == wVar.f9698d && tVar.f9686i == vVar.f9691b && tVar.f9684g == vVar.f9690a.b() && tVar.f9685h == vVar.f9690a.i0() && T.a.c(tVar.k, vVar.f9692d) && kotlin.jvm.internal.h.b(tVar.j, vVar.c)) {
            if (kotlin.jvm.internal.h.b(tVar.f9681d, wVar.f9697b)) {
                return zVar;
            }
            androidx.compose.ui.text.B b11 = tVar.f9681d;
            if (b11 != null && (b11 == (b10 = wVar.f9697b) || b11.f12170a.b(b10.f12170a))) {
                androidx.compose.ui.text.y yVar = zVar.f12468a;
                return new androidx.compose.ui.text.z(new androidx.compose.ui.text.y(yVar.f12460a, wVar.f9697b, yVar.c, yVar.f12462d, yVar.f12463e, yVar.f12464f, yVar.f12465g, yVar.f12466h, yVar.f12467i, yVar.j), zVar.f12469b, zVar.c);
            }
        }
        androidx.compose.ui.text.z zVarA = new androidx.compose.foundation.text.y(new androidx.compose.ui.text.f(6, ((androidx.compose.foundation.text2.input.j) iVarC).f9708a.toString(), null), wVar.f9697b, wVar.f9698d, vVar.f9690a, vVar.c, EmptyList.INSTANCE, 44).a(vVar.f9692d, vVar.f9691b, zVar);
        if (!zVarA.equals(zVar)) {
            androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
            if (!gVarK.g()) {
                t tVar2 = this.c;
                synchronized (androidx.compose.runtime.snapshots.l.c) {
                    t tVar3 = (t) androidx.compose.runtime.snapshots.l.w(tVar2, this, gVarK);
                    tVar3.c = iVarC;
                    tVar3.f9682e = wVar.c;
                    tVar3.f9683f = wVar.f9698d;
                    tVar3.f9681d = wVar.f9697b;
                    tVar3.f9686i = vVar.f9691b;
                    tVar3.f9684g = vVar.f9693e;
                    tVar3.f9685h = vVar.f9694f;
                    tVar3.k = vVar.f9692d;
                    tVar3.j = vVar.c;
                    tVar3.f9687l = zVarA;
                }
                androidx.compose.runtime.snapshots.l.n(gVarK, this);
                return zVarA;
            }
        }
        return zVarA;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.c;
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        v vVar;
        w wVar = (w) this.f9699a.getValue();
        if (wVar == null || (vVar = (v) this.f9700b.getValue()) == null) {
            return null;
        }
        return d(wVar, vVar);
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A g(androidx.compose.runtime.snapshots.A a2, androidx.compose.runtime.snapshots.A a10, androidx.compose.runtime.snapshots.A a11) {
        return a11;
    }
}
