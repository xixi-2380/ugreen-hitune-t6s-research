package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import androidx.compose.ui.text.B;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text/modifiers/n;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextStringSimpleElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9268b;
    public final androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9272g;

    public TextStringSimpleElement(String str, B b10, androidx.compose.ui.text.font.j jVar, int i3, boolean z10, int i10, int i11) {
        this.f9267a = str;
        this.f9268b = b10;
        this.c = jVar;
        this.f9269d = i3;
        this.f9270e = z10;
        this.f9271f = i10;
        this.f9272g = i11;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new n(this.f9267a, this.f9268b, this.c, this.f9269d, this.f9270e, this.f9271f, this.f9272g);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        boolean z10;
        String str;
        String str2;
        boolean z11;
        boolean z12;
        int i3;
        int i10;
        int i11;
        int i12;
        boolean z13;
        boolean z14;
        androidx.compose.ui.text.font.j jVar;
        androidx.compose.ui.text.font.j jVar2;
        int i13;
        int i14;
        n nVar = (n) oVar;
        nVar.getClass();
        B b10 = nVar.f9348o;
        boolean z15 = true;
        B b11 = this.f9268b;
        if (b11 != b10) {
            if (!b11.f12170a.b(b10.f12170a)) {
                z10 = true;
            }
            str = nVar.f9347n;
            str2 = this.f9267a;
            if (kotlin.jvm.internal.h.b(str, str2)) {
                z11 = false;
            } else {
                nVar.f9347n = str2;
                nVar.x.setValue(null);
                z11 = true;
            }
            z12 = !nVar.f9348o.c(b11);
            nVar.f9348o = b11;
            i3 = nVar.f9353t;
            i10 = this.f9272g;
            if (i3 != i10) {
                nVar.f9353t = i10;
                z12 = true;
            }
            i11 = nVar.f9352s;
            i12 = this.f9271f;
            if (i11 != i12) {
                nVar.f9352s = i12;
                z12 = true;
            }
            z13 = nVar.f9351r;
            z14 = this.f9270e;
            if (z13 != z14) {
                nVar.f9351r = z14;
                z12 = true;
            }
            jVar = nVar.f9349p;
            jVar2 = this.c;
            if (!kotlin.jvm.internal.h.b(jVar, jVar2)) {
                nVar.f9349p = jVar2;
                z12 = true;
            }
            i13 = nVar.f9350q;
            i14 = this.f9269d;
            if (i13 == i14) {
                z15 = z12;
            } else {
                nVar.f9350q = i14;
            }
            if (nVar.f11766m) {
                if (z11 || (z10 && nVar.w != null)) {
                    E.u(nVar);
                }
                if (z11 || z15) {
                    e eVarM0 = nVar.M0();
                    String str3 = nVar.f9347n;
                    B b12 = nVar.f9348o;
                    androidx.compose.ui.text.font.j jVar3 = nVar.f9349p;
                    int i15 = nVar.f9350q;
                    boolean z16 = nVar.f9351r;
                    int i16 = nVar.f9352s;
                    int i17 = nVar.f9353t;
                    eVarM0.f9297a = str3;
                    eVarM0.f9298b = b12;
                    eVarM0.c = jVar3;
                    eVarM0.f9299d = i15;
                    eVarM0.f9300e = z16;
                    eVarM0.f9301f = i16;
                    eVarM0.f9302g = i17;
                    eVarM0.j = null;
                    eVarM0.f9307n = null;
                    eVarM0.f9308o = null;
                    eVarM0.f9310q = -1;
                    eVarM0.f9311r = -1;
                    eVarM0.f9309p = p192p2.d.c(0, 0);
                    eVarM0.f9305l = F0.a.a(0, 0);
                    eVarM0.k = false;
                    E.t(nVar);
                    E.s(nVar);
                }
                if (z10) {
                    E.s(nVar);
                }
            }
            return;
        }
        b11.getClass();
        z10 = false;
        str = nVar.f9347n;
        str2 = this.f9267a;
        if (kotlin.jvm.internal.h.b(str, str2)) {
            z11 = false;
        } else {
            nVar.f9347n = str2;
            nVar.x.setValue(null);
            z11 = true;
        }
        z12 = !nVar.f9348o.c(b11);
        nVar.f9348o = b11;
        i3 = nVar.f9353t;
        i10 = this.f9272g;
        if (i3 != i10) {
            nVar.f9353t = i10;
            z12 = true;
        }
        i11 = nVar.f9352s;
        i12 = this.f9271f;
        if (i11 != i12) {
            nVar.f9352s = i12;
            z12 = true;
        }
        z13 = nVar.f9351r;
        z14 = this.f9270e;
        if (z13 != z14) {
            nVar.f9351r = z14;
            z12 = true;
        }
        jVar = nVar.f9349p;
        jVar2 = this.c;
        if (!kotlin.jvm.internal.h.b(jVar, jVar2)) {
            nVar.f9349p = jVar2;
            z12 = true;
        }
        i13 = nVar.f9350q;
        i14 = this.f9269d;
        if (i13 == i14) {
            z15 = z12;
        } else {
            nVar.f9350q = i14;
        }
        if (nVar.f11766m) {
            return;
        }
        if (z11) {
            E.u(nVar);
        } else {
            E.u(nVar);
        }
        if (z11) {
            e eVarM1 = nVar.M0();
            String str4 = nVar.f9347n;
            B b13 = nVar.f9348o;
            androidx.compose.ui.text.font.j jVar4 = nVar.f9349p;
            int i18 = nVar.f9350q;
            boolean z17 = nVar.f9351r;
            int i19 = nVar.f9352s;
            int i110 = nVar.f9353t;
            eVarM1.f9297a = str4;
            eVarM1.f9298b = b13;
            eVarM1.c = jVar4;
            eVarM1.f9299d = i18;
            eVarM1.f9300e = z17;
            eVarM1.f9301f = i19;
            eVarM1.f9302g = i110;
            eVarM1.j = null;
            eVarM1.f9307n = null;
            eVarM1.f9308o = null;
            eVarM1.f9310q = -1;
            eVarM1.f9311r = -1;
            eVarM1.f9309p = p192p2.d.c(0, 0);
            eVarM1.f9305l = F0.a.a(0, 0);
            eVarM1.k = false;
            E.t(nVar);
            E.s(nVar);
        } else {
            e eVarM2 = nVar.M0();
            String str5 = nVar.f9347n;
            B b14 = nVar.f9348o;
            androidx.compose.ui.text.font.j jVar5 = nVar.f9349p;
            int i111 = nVar.f9350q;
            boolean z18 = nVar.f9351r;
            int i112 = nVar.f9352s;
            int i113 = nVar.f9353t;
            eVarM2.f9297a = str5;
            eVarM2.f9298b = b14;
            eVarM2.c = jVar5;
            eVarM2.f9299d = i111;
            eVarM2.f9300e = z18;
            eVarM2.f9301f = i112;
            eVarM2.f9302g = i113;
            eVarM2.j = null;
            eVarM2.f9307n = null;
            eVarM2.f9308o = null;
            eVarM2.f9310q = -1;
            eVarM2.f9311r = -1;
            eVarM2.f9309p = p192p2.d.c(0, 0);
            eVarM2.f9305l = F0.a.a(0, 0);
            eVarM2.k = false;
            E.t(nVar);
            E.s(nVar);
        }
        if (z10) {
            E.s(nVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return kotlin.jvm.internal.h.b(this.f9267a, textStringSimpleElement.f9267a) && kotlin.jvm.internal.h.b(this.f9268b, textStringSimpleElement.f9268b) && kotlin.jvm.internal.h.b(this.c, textStringSimpleElement.c) && this.f9269d == textStringSimpleElement.f9269d && this.f9270e == textStringSimpleElement.f9270e && this.f9271f == textStringSimpleElement.f9271f && this.f9272g == textStringSimpleElement.f9272g;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return (((d1.e(androidx.compose.foundation.text.o.c(this.f9269d, (this.c.hashCode() + ((this.f9268b.hashCode() + (this.f9267a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f9270e) + this.f9271f) * 31) + this.f9272g) * 31;
    }
}
