package androidx.compose.ui.platform;

import android.R;

/* JADX INFO: renamed from: androidx.compose.ui.platform.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0837w {
    public static final void a(o0.e eVar, androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.semantics.a aVar;
        if (!F.a(pVar) || (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.j.f12110f)) == null) {
            return;
        }
        eVar.b(new o0.d(R.id.accessibilityActionSetProgress, aVar.f12090a));
    }
}
