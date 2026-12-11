package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.C0528b;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.runtime.snapshots.p;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.internal.h f9713b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X1.b f9712a = new X1.b(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G1.b f9714d = new G1.b(this, 18);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f9715e = new androidx.compose.runtime.collection.d(new m[16]);

    public o(String str, long j) {
        this.f9713b = new androidx.compose.foundation.text2.input.internal.h(str, x.d(str.length(), j));
        this.c = C0663c.J(new j(str, j, null), T.f10671f);
    }

    public static final void a(o oVar, i iVar, e eVar, boolean z10, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        String string = oVar.f9713b.f9593a.toString();
        j jVar = new j(string, oVar.f9713b.e(), oVar.f9713b.d());
        if (eVar == null) {
            i iVarB = oVar.b();
            oVar.f(jVar);
            if (z10) {
                oVar.c(iVarB, jVar);
            }
            oVar.d(iVar, oVar.b(), oVar.f9713b.f9594b, textFieldEditUndoBehavior);
            return;
        }
        i iVarB2 = oVar.b();
        if (kotlin.text.x.l0(string, iVarB2)) {
            if (A.b(jVar.f9709b, ((j) iVarB2).f9709b)) {
                oVar.f(jVar);
                if (z10) {
                    oVar.c(iVarB2, jVar);
                    return;
                }
                return;
            }
        }
        h hVar = new h(jVar, oVar.f9713b.f9594b);
        eVar.f(iVarB2, hVar);
        j jVar2 = new j(hVar.f9548a.toString(), hVar.c, jVar.c);
        if (jVar2.equals(jVar)) {
            oVar.f(jVar2);
            if (z10) {
                oVar.c(iVarB2, jVar);
            }
        } else {
            oVar.e(jVar2);
        }
        oVar.d(iVar, oVar.b(), hVar.a(), textFieldEditUndoBehavior);
    }

    public final i b() {
        return (i) this.c.getValue();
    }

    public final void c(i iVar, j jVar) {
        androidx.compose.runtime.collection.d dVar = this.f9715e;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                ((C0528b) ((m) objArr[i10])).a(iVar, jVar);
                i10++;
            } while (i10 < i3);
        }
    }

    public final void d(i iVar, i iVar2, g gVar, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        int i3 = n.f9711a[textFieldEditUndoBehavior.ordinal()];
        X1.b bVar = this.f9712a;
        if (i3 == 1) {
            ((C0682i0) bVar.c).setValue(null);
            B5.b bVar2 = (B5.b) bVar.f5600b;
            ((p) bVar2.f320b).clear();
            ((p) bVar2.c).clear();
            return;
        }
        if (i3 == 2) {
            com.th3rdwave.safeareacontext.g.O(bVar, iVar, iVar2, gVar, true);
        } else {
            if (i3 != 3) {
                return;
            }
            com.th3rdwave.safeareacontext.g.O(bVar, iVar, iVar2, gVar, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    public final void e(j jVar) {
        long j = jVar.f9709b;
        String string = this.f9713b.f9593a.toString();
        j jVar2 = new j(string, this.f9713b.e(), this.f9713b.d());
        A a2 = jVar.c;
        boolean zB = kotlin.jvm.internal.h.b(a2, this.f9713b.d());
        boolean z10 = true;
        boolean z11 = false;
        if (!kotlin.text.x.l0(string, jVar)) {
            this.f9713b = new androidx.compose.foundation.text2.input.internal.h(jVar.f9708a.toString(), j);
        } else if (A.b(jVar2.f9709b, j)) {
            z10 = false;
        } else {
            this.f9713b.h((int) (j >> 32), (int) (j & 4294967295L));
            z11 = true;
            z10 = false;
        }
        if (a2 != null) {
            long j2 = a2.f12168a;
            if (A.c(j2)) {
                this.f9713b.b();
            } else {
                this.f9713b.g(A.f(j2), A.e(j2));
            }
        } else {
            this.f9713b.b();
        }
        if (z10 || (!z11 && !zB)) {
            this.f9713b.b();
        }
        if (!z10) {
            jVar = jVar2;
        }
        j jVar3 = new j(jVar, this.f9713b.e(), this.f9713b.d());
        f(jVar3);
        c(jVar2, jVar3);
    }

    public final void f(j jVar) {
        this.c.setValue(jVar);
    }

    public final String toString() {
        return "TextFieldState(selectionInChars=" + ((Object) A.h(((j) b()).f9709b)) + ", text=\"" + ((Object) b()) + "\")";
    }
}
