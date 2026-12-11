package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0661b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends C {
    public static final o c = new o(0, 3, 1);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        z0 z0Var = (z0) d10.e(1);
        C0661b c0661b = (C0661b) d10.e(0);
        C0667c c0667c = (C0667c) d10.e(2);
        B0 b0E = z0Var.e();
        try {
            if (!c0667c.f10709b.f()) {
                C0663c.u("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0667c.f10708a.d(interfaceC0671d, b0E, rVar);
            b0E.e(true);
            b10.d();
            c0661b.getClass();
            b10.t(z0Var, z0Var.a(c0661b));
            b10.j();
        } catch (Throwable th) {
            b0E.e(false);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        if (i3 == 0) {
            return "anchor";
        }
        if (i3 == 1) {
            return "from";
        }
        return i3 == 2 ? "fixups" : super.c(i3);
    }
}
