package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0856c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, androidx.compose.ui.text.z zVar, F.d dVar) {
        int iH;
        int iH2;
        float f10 = dVar.f1555a;
        float f11 = dVar.f1557d;
        if (f10 < dVar.c) {
            float f12 = dVar.f1556b;
            if (f12 < f11 && (iH = zVar.h(f12)) <= (iH2 = zVar.h(f11))) {
                while (true) {
                    builder.addVisibleLineBounds(zVar.i(iH), zVar.l(iH), zVar.j(iH), zVar.e(iH));
                    if (iH == iH2) {
                        break;
                    }
                    iH++;
                }
            }
        }
        return builder;
    }
}
