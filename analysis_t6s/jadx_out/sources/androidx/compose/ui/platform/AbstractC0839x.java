package androidx.compose.ui.platform;

import android.R;

/* JADX INFO: renamed from: androidx.compose.ui.platform.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0839x {
    public static final void a(o0.e eVar, androidx.compose.ui.semantics.p pVar) {
        boolean zA = F.a(pVar);
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        if (zA) {
            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12124v);
            if (aVar != null) {
                eVar.b(new o0.d(R.id.accessibilityActionPageUp, aVar.f12090a));
            }
            androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.x);
            if (aVar2 != null) {
                eVar.b(new o0.d(R.id.accessibilityActionPageDown, aVar2.f12090a));
            }
            androidx.compose.ui.semantics.a aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.w);
            if (aVar3 != null) {
                eVar.b(new o0.d(R.id.accessibilityActionPageLeft, aVar3.f12090a));
            }
            androidx.compose.ui.semantics.a aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12125y);
            if (aVar4 != null) {
                eVar.b(new o0.d(R.id.accessibilityActionPageRight, aVar4.f12090a));
            }
        }
    }
}
