package com.ugreen.iot.ui.fragment;

import F9.D;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000:\u0001\u0001¨\u0006\u0002"}, d2 = {"Lcom/ugreen/iot/ui/fragment/f;", "com/ugreen/iot/ui/fragment/d", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G0 f28729f = new G0(AbstractC2086k.c(new d()));

    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_common_tip, viewGroup, false);
        int i3 = R.id.btnPrimary;
        AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.btnPrimary, viewInflate);
        if (appCompatTextView != null) {
            i3 = R.id.btnSecondary;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) p095h3.d.t(R.id.btnSecondary, viewInflate);
            if (appCompatTextView2 != null) {
                i3 = R.id.guideBottom;
                if (((Guideline) p095h3.d.t(R.id.guideBottom, viewInflate)) != null) {
                    i3 = R.id.ivTip;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivTip, viewInflate);
                    if (appCompatImageView != null) {
                        i3 = R.id.tvDesc;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) p095h3.d.t(R.id.tvDesc, viewInflate);
                        if (appCompatTextView3 != null) {
                            i3 = R.id.tvTip;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) p095h3.d.t(R.id.tvTip, viewInflate);
                            if (appCompatTextView4 != null) {
                                i3 = R.id.tvTitle;
                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                                if (appCompatTextView5 != null) {
                                    return new D((ConstraintLayout) viewInflate, appCompatTextView, appCompatTextView2, appCompatImageView, appCompatTextView3, appCompatTextView4, appCompatTextView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        c.i(this, this.f28729f, new CommonTipFragment$initObserver$1(this, null));
    }
}
