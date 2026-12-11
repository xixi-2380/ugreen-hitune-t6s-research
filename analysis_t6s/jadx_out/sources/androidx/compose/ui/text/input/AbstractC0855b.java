package androidx.compose.ui.text.input;

import android.graphics.RectF;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0855b {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, F.d dVar) {
        EditorBoundsInfo.Builder builder2 = new EditorBoundsInfo.Builder();
        float f10 = dVar.f1555a;
        float f11 = dVar.f1556b;
        float f12 = dVar.c;
        float f13 = dVar.f1557d;
        return builder.setEditorBoundsInfo(builder2.setEditorBounds(new RectF(f10, f11, f12, f13)).setHandwritingBounds(new RectF(dVar.f1555a, f11, f12, f13)).build());
    }
}
