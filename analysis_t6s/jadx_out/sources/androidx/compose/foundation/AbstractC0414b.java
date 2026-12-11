package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.AbstractC0779k;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: androidx.compose.foundation.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0414b extends AbstractC0779k implements androidx.compose.ui.node.j0, J.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p051dc.a f8395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0413a f8396s = new C0413a();

    public AbstractC0414b(androidx.compose.foundation.interaction.m mVar, boolean z10, p051dc.a aVar) {
        this.f8393p = mVar;
        this.f8394q = z10;
        this.f8395r = aVar;
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        O0();
    }

    public final void O0() {
        C0413a c0413a = this.f8396s;
        androidx.compose.foundation.interaction.p pVar = c0413a.f8391b;
        LinkedHashMap linkedHashMap = c0413a.f8390a;
        if (pVar != null) {
            ((androidx.compose.foundation.interaction.n) this.f8393p).c(new androidx.compose.foundation.interaction.o(pVar));
        }
        for (androidx.compose.foundation.interaction.p pVar2 : linkedHashMap.values()) {
            ((androidx.compose.foundation.interaction.n) this.f8393p).c(new androidx.compose.foundation.interaction.o(pVar2));
        }
        c0413a.f8391b = null;
        linkedHashMap.clear();
    }

    @Override // J.d
    public final boolean P(KeyEvent keyEvent) {
        return false;
    }

    public abstract AbstractC0415c P0();

    public final void Q0(androidx.compose.foundation.interaction.m mVar, boolean z10, p051dc.a aVar) {
        if (!kotlin.jvm.internal.h.b(this.f8393p, mVar)) {
            O0();
            this.f8393p = mVar;
        }
        if (this.f8394q != z10) {
            if (!z10) {
                O0();
            }
            this.f8394q = z10;
        }
        this.f8395r = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    @Override // J.d
    public final boolean W(KeyEvent keyEvent) {
        int iD;
        androidx.compose.foundation.interaction.p pVar;
        int iD2;
        boolean z10 = this.f8394q;
        C0413a c0413a = this.f8396s;
        if (z10) {
            int i3 = AbstractC0530u.f9717b;
            if (J.c.G(keyEvent) == 2 && ((iD2 = (int) (J.c.D(keyEvent) >> 32)) == 23 || iD2 == 66 || iD2 == 160)) {
                if (!c0413a.f8390a.containsKey(new J.a(p095h3.d.j(keyEvent.getKeyCode())))) {
                    androidx.compose.foundation.interaction.p pVar2 = new androidx.compose.foundation.interaction.p(c0413a.c);
                    c0413a.f8390a.put(new J.a(p095h3.d.j(keyEvent.getKeyCode())), pVar2);
                    kotlinx.coroutines.D.A(B0(), null, null, new AbstractClickableNode$onKeyEvent$1(this, pVar2, null), 3);
                    return true;
                }
            } else if (this.f8394q) {
                int i10 = AbstractC0530u.f9717b;
                if (J.c.G(keyEvent) == 1 && ((iD = (int) (J.c.D(keyEvent) >> 32)) == 23 || iD == 66 || iD == 160)) {
                    pVar = (androidx.compose.foundation.interaction.p) c0413a.f8390a.remove(new J.a(p095h3.d.j(keyEvent.getKeyCode())));
                    if (pVar != null) {
                        kotlinx.coroutines.D.A(B0(), null, null, new AbstractClickableNode$onKeyEvent$2$1(this, pVar, null), 3);
                    }
                    this.f8395r.invoke();
                    return true;
                }
            }
        } else if (this.f8394q) {
            int i11 = AbstractC0530u.f9717b;
            if (J.c.G(keyEvent) == 1) {
                pVar = (androidx.compose.foundation.interaction.p) c0413a.f8390a.remove(new J.a(p095h3.d.j(keyEvent.getKeyCode())));
                if (pVar != null) {
                    kotlinx.coroutines.D.A(B0(), null, null, new AbstractClickableNode$onKeyEvent$2$1(this, pVar, null), 3);
                }
                this.f8395r.invoke();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        P0().Z();
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        P0().x(hVar, pointerEventPass, j);
    }
}
