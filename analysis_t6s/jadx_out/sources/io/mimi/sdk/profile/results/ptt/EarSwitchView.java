package io.mimi.sdk.profile.results.ptt;

import Eb.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0015\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/profile/results/ptt/EarSwitchView;", "Landroid/widget/FrameLayout;", "", ViewProps.ENABLED, "Lkotlin/m;", "setEnabled", "(Z)V", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", TmpConstant.PROPERTY_VALUE, "k", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "getEarType$libprofile_release", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "setEarType$libprofile_release", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;)V", "earType", "l", "Z", "isChecked$libprofile_release", "()Z", "setChecked$libprofile_release", "isChecked", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EarSwitchView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f31971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31972b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorStateList f31974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f31975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ColorStateList f31976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f31977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f31978i;
    public final ColorStateList j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MimiTestResults.EarType earType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean isChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        h.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.mimi_view_ear_switch, (ViewGroup) this, false);
        addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i3 = R.id.circleIv;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.circleIv, viewInflate);
        if (imageView != null) {
            i3 = R.id.earTypeTv;
            TextView textView = (TextView) p095h3.d.t(R.id.earTypeTv, viewInflate);
            if (textView != null) {
                i3 = R.id.hearingLossTv;
                TextView textView2 = (TextView) p095h3.d.t(R.id.hearingLossTv, viewInflate);
                if (textView2 != null) {
                    this.f31971a = new f((View) constraintLayout, (Object) constraintLayout, (View) imageView, textView, textView2, 12);
                    this.f31972b = R.drawable.mimi_bg_btn_fill;
                    this.c = R.drawable.mimi_bg_btn_border;
                    this.f31973d = R.drawable.mimi_bg_btn_border;
                    this.f31974e = a(R.attr.mimiForegroundColorNormal);
                    MimiTestResults.EarType earType = MimiTestResults.EarType.LEFT;
                    this.f31975f = b(earType);
                    this.f31976g = a(R.attr.mimiTertiaryTintColorNormal);
                    this.f31977h = b(earType);
                    this.f31978i = b(earType);
                    this.j = a(R.attr.mimiTertiaryTintColorNormal);
                    this.earType = earType;
                    this.isChecked = true;
                    d();
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public final ColorStateList a(int i3) {
        Context context = getContext();
        h.f(context, "context");
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(io.mimi.sdk.ux.util.f.a(i3, context));
        h.f(colorStateListValueOf, "valueOf(context.colorForAttribute(res))");
        return colorStateListValueOf;
    }

    public final ColorStateList b(MimiTestResults.EarType earType) {
        ColorStateList colorStateListValueOf;
        int i3 = a.f31993a[earType.ordinal()];
        if (i3 == 1) {
            Context context = getContext();
            h.f(context, "context");
            colorStateListValueOf = ColorStateList.valueOf(io.mimi.sdk.ux.util.f.a(R.attr.mimiEarLeftColor, context));
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new UnsupportedOperationException("EarType.BOTH is not supported yet");
            }
            Context context2 = getContext();
            h.f(context2, "context");
            colorStateListValueOf = ColorStateList.valueOf(io.mimi.sdk.ux.util.f.a(R.attr.mimiEarRightColor, context2));
        }
        h.f(colorStateListValueOf, "when (earType) {\n       …supported yet\")\n        }");
        return colorStateListValueOf;
    }

    public final void c(int i3, ColorStateList colorStateList, ColorStateList colorStateList2) {
        f fVar = this.f31971a;
        ((ConstraintLayout) fVar.c).setBackgroundResource(i3);
        ((ConstraintLayout) fVar.c).setBackgroundTintList(colorStateList);
        ((TextView) fVar.f1380d).setTextColor(colorStateList2);
        ((TextView) fVar.f1381e).setTextColor(colorStateList2);
        ((ImageView) fVar.f1382f).setImageTintList(colorStateList2);
    }

    public final void d() {
        String string;
        String string2;
        f fVar = this.f31971a;
        TextView textView = (TextView) fVar.f1380d;
        MimiTestResults.EarType earType = this.earType;
        int[] iArr = a.f31993a;
        int i3 = iArr[earType.ordinal()];
        if (i3 == 1) {
            string = getContext().getString(R.string.mimi_ear_label_left);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    throw new UnsupportedOperationException("EarType.BOTH is not supported yet");
                }
                throw new NoWhenBranchMatchedException();
            }
            string = getContext().getString(R.string.mimi_ear_label_right);
        }
        h.f(string, "when (earType) {\n       …supported yet\")\n        }");
        textView.setText(string);
        TextView textView2 = (TextView) fVar.f1381e;
        int i10 = iArr[this.earType.ordinal()];
        if (i10 == 1) {
            string2 = getContext().getString(R.string.mimi_flow_results_ptt_chart_left_ear_label);
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    throw new UnsupportedOperationException("EarType.BOTH is not supported");
                }
                throw new NoWhenBranchMatchedException();
            }
            string2 = getContext().getString(R.string.mimi_flow_results_ptt_chart_right_ear_label);
        }
        textView2.setText(string2);
        if (this.isChecked && isEnabled()) {
            c(this.f31972b, this.f31977h, this.f31974e);
        } else if (this.isChecked || !isEnabled()) {
            c(this.f31973d, this.j, this.f31976g);
        } else {
            c(this.c, this.f31978i, this.f31975f);
        }
    }

    /* JADX INFO: renamed from: getEarType$libprofile_release, reason: from getter */
    public final MimiTestResults.EarType getEarType() {
        return this.earType;
    }

    public final void setChecked$libprofile_release(boolean z10) {
        this.isChecked = z10;
        d();
    }

    public final void setEarType$libprofile_release(MimiTestResults.EarType value) {
        h.g(value, "value");
        this.f31977h = b(value);
        this.f31978i = b(value);
        this.f31975f = b(value);
        this.earType = value;
        d();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        d();
    }
}
