package com.ugreen.iot.ui.fragment.deviceSetup;

import F9.J;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/deviceSetup/h;", "Lcom/ugreen/iot/ui/fragment/c;", "LF9/J;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends com.ugreen.iot.ui.fragment.c<J> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U0 f28725f = AbstractC2086k.c(new g());

    public static final J q(h hVar) {
        p015b1.a aVar = hVar.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        return (J) aVar;
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_fail, viewGroup, false);
        int i3 = R.id.btnNext;
        AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.btnNext, viewInflate);
        if (appCompatTextView != null) {
            i3 = R.id.ivTip;
            AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivTip, viewInflate);
            if (appCompatImageView != null) {
                i3 = R.id.tvContent;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) p095h3.d.t(R.id.tvContent, viewInflate);
                if (appCompatTextView2 != null) {
                    i3 = R.id.tvTitle;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                    if (appCompatTextView3 != null) {
                        return new J((ConstraintLayout) viewInflate, appCompatTextView, appCompatImageView, appCompatTextView2, appCompatTextView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        com.ugreen.iot.ui.fragment.c.i(this, this.f28725f, new FailFragment$initObserver$1(this, null));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void n() {
    }
}
