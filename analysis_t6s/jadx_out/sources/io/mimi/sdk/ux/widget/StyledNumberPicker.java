package io.mimi.sdk.ux.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;
import android.widget.TextView;
import com.quick.qt.analytics.pro.j;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.f;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/mimi/sdk/ux/widget/StyledNumberPicker;", "Landroid/widget/NumberPicker;", "Landroid/content/Context;", j.al, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StyledNumberPicker extends NumberPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyledNumberPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        h.g(context, "context");
        h.g(attrs, "attrs");
        setWrapSelectorWheel(false);
        setDescendantFocusability(393216);
        try {
            Field[] declaredFields = NumberPicker.class.getDeclaredFields();
            h.f(declaredFields, "NumberPicker::class.java.declaredFields");
            for (Field field : declaredFields) {
                if (h.b(field.getName(), "mSelectionDivider")) {
                    field.setAccessible(true);
                    Object obj = field.get(this);
                    h.e(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                    Drawable drawable = (Drawable) obj;
                    Context context2 = getContext();
                    h.f(context2, "context");
                    drawable.setTint(f.a(R.attr.mimiTertiaryTintColorNormal, context2));
                    field.set(this, drawable);
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i3, ViewGroup.LayoutParams layoutParams) {
        h.g(child, "child");
        TextView textView = child instanceof TextView ? (TextView) child : null;
        if (textView != null) {
            io.mimi.sdk.ux.util.e.d(textView, R.attr.mimiTextAppearanceCompactBodyHighlighted);
        }
        super.addView(child, i3, layoutParams);
    }
}
