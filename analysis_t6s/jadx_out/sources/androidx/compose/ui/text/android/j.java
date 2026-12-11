package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final void a(Paint paint, CharSequence charSequence, int i3, int i10, Rect rect) {
        paint.getTextBounds(charSequence, i3, i10, rect);
    }
}
