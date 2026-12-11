package p097h5;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.appcompat.widget.AppCompatTextView;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AppCompatTextView {
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        if (g.R(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i3, F4.a.f1714y);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iX = -1;
            for (int i10 = 0; i10 < 2 && iX < 0; i10++) {
                iX = com.ugreen.unisdk.h6magic.custom.ota.a.x(context2, typedArrayObtainStyledAttributes, iArr[i10], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iX >= 0) {
                setLineHeight(iX);
            }
        }
    }
}
