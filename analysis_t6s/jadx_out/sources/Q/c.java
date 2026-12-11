package Q;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.compose.ui.text.android.s;
import androidx.compose.ui.text.android.u;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i3, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z10, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i14)) != layout.getLineCount() - 1) {
            return;
        }
        s sVar = u.f12220a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fA = com.ugreen.unisdk.h6magic.custom.ota.a.A(layout, lineForOffset, paint) + com.ugreen.unisdk.h6magic.custom.ota.a.z(layout, lineForOffset, paint);
            if (fA == CropImageView.DEFAULT_ASPECT_RATIO) {
                return;
            }
            kotlin.jvm.internal.h.d(canvas);
            canvas.translate(fA, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z10) {
        return 0;
    }
}
