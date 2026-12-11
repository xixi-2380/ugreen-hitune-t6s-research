package com.ugreen.iot.ui.dev;

import F9.C0202e;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1555t;
import com.ugreen.iot.data.FeedbackData;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dev/ConnectHelpActivity;", "Lcom/ugreen/iot/base/k;", "LF9/e;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectHelpActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f28472o = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f28473n;

    public ConnectHelpActivity() {
        super(0);
        this.f28473n = kotlin.d.b(new E9.a(22));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        String string = getString(R.string.feedback_reason_1);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = getString(R.string.feedback_reason_desc_1);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string.concat(string2));
        String string3 = getString(R.string.feedback_reason_2);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String string4 = getString(R.string.feedback_reason_desc_2);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string3.concat(string4));
        String string5 = getString(R.string.feedback_reason_3);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        String string6 = getString(R.string.feedback_reason_desc_3);
        kotlin.jvm.internal.h.f(string6, "getString(...)");
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(string5.concat(string6));
        String string7 = getString(R.string.feedback_reason_4);
        kotlin.jvm.internal.h.f(string7, "getString(...)");
        String string8 = getString(R.string.feedback_reason_desc_4);
        kotlin.jvm.internal.h.f(string8, "getString(...)");
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(string7.concat(string8));
        String string9 = getString(R.string.feedback_reason_5);
        kotlin.jvm.internal.h.f(string9, "getString(...)");
        String string10 = getString(R.string.feedback_reason_desc_5);
        kotlin.jvm.internal.h.f(string10, "getString(...)");
        ((C1555t) this.f28473n.getValue()).a(kotlin.collections.t.d0(new FeedbackData(spannableStringBuilder), new FeedbackData(spannableStringBuilder2), new FeedbackData(spannableStringBuilder3), new FeedbackData(spannableStringBuilder4), new FeedbackData(new SpannableStringBuilder(string9.concat(string10))), getString(R.string.feedback_attention_5)), null);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.connect_help_title));
        ((C0202e) B()).f1898b.setAdapter((C1555t) this.f28473n.getValue());
        com.ugreen.common.utils.g.j(((C0202e) B()).f1898b, k(8), 4);
        F0.a.n(((C0202e) B()).f1899d, new C1562a(this, 0));
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_connect_help, (ViewGroup) null, false);
        int i3 = R.id.rvReason;
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvReason, viewInflate);
        if (recyclerView != null) {
            i3 = R.id.tvDesc;
            TextView textView = (TextView) p095h3.d.t(R.id.tvDesc, viewInflate);
            if (textView != null) {
                i3 = R.id.tvFeedback;
                ShapeTextView shapeTextView = (ShapeTextView) p095h3.d.t(R.id.tvFeedback, viewInflate);
                if (shapeTextView != null) {
                    return new C0202e((ConstraintLayout) viewInflate, recyclerView, textView, shapeTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
