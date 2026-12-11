package io.mimi.sdk.testflow.shared;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/testflow/shared/ThumbColorableSeekBar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/m;", "setThumbAttributeColors", "(Landroid/util/AttributeSet;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ThumbColorableSeekBar extends AppCompatSeekBar {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThumbColorableSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.h.g(context, "context");
    }

    private final void setThumbAttributeColors(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, Bb.a.f405a);
        kotlin.jvm.internal.h.f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…imiThumbColorableSeekBar)");
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (color != 0) {
            arrayList.add(new int[]{R.attr.state_enabled});
            arrayList2.add(Integer.valueOf(color));
        }
        if (color2 != 0) {
            arrayList.add(new int[]{-16842910});
            arrayList2.add(Integer.valueOf(color2));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        setThumbTintList(new ColorStateList((int[][]) arrayList.toArray(new int[0][]), s.d1(arrayList2)));
    }

    public final void a(boolean z10) {
        Context context = getContext();
        kotlin.jvm.internal.h.f(context, "context");
        int iA = io.mimi.sdk.ux.util.f.a(com.ugreen.iot.R.attr.mimiSecondaryTintColorNormal, context);
        Context context2 = getContext();
        kotlin.jvm.internal.h.f(context2, "context");
        int iA2 = io.mimi.sdk.ux.util.f.a(com.ugreen.iot.R.attr.mimiSecondaryTintColorNormal, context2);
        Context context3 = getContext();
        kotlin.jvm.internal.h.f(context3, "context");
        int iA3 = io.mimi.sdk.ux.util.f.a(com.ugreen.iot.R.attr.mimiErrorColor, context3);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (iA != 0) {
            arrayList.add(new int[]{R.attr.state_enabled});
            if (!z10) {
                iA = iA3;
            }
            arrayList2.add(Integer.valueOf(iA));
        }
        if (iA2 != 0) {
            arrayList.add(new int[]{-16842910});
            arrayList2.add(Integer.valueOf(iA2));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        setThumbTintList(new ColorStateList((int[][]) arrayList.toArray(new int[0][]), s.d1(arrayList2)));
    }

    public ThumbColorableSeekBar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, 0);
        if (attributeSet != null) {
            setThumbAttributeColors(attributeSet);
        }
        Resources resources = getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = p081g0.k.f30444a;
        setProgressDrawable(resources.getDrawable(com.ugreen.iot.R.drawable.mimi_seekbar_progress_drawable, theme));
    }
}
