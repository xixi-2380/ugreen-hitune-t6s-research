package io.mimi.sdk.ux.widget.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.quick.qt.analytics.pro.j;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lio/mimi/sdk/ux/widget/adapter/SnappingCardLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", j.al, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "io/mimi/sdk/ux/widget/adapter/b", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnappingCardLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32620b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnappingCardLayoutManager(Context context, AttributeSet attributeSet, int i3, int i10) {
        super(0, false);
        h.g(context, "context");
        this.f32619a = 1.0f;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(R.dimen.mimi_card_unselected_opacity, typedValue, true);
        this.f32620b = typedValue.getFloat();
    }
}
