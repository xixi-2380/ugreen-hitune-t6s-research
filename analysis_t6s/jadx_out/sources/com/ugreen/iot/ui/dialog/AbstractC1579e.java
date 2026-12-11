package com.ugreen.iot.ui.dialog;

import F9.e0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import p015b1.a;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ugreen/iot/ui/dialog/e;", "Lb1/a;", "VB", "Lcom/ugreen/iot/ui/dialog/c;", "LF9/e0;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1579e<VB extends p015b1.a> extends AbstractC1577c<e0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p015b1.a f28601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f28602e = AbstractC2086k.c(null);

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_bottom_dialog_title_close, viewGroup, false);
        int i3 = R.id.container;
        FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.container, viewInflate);
        if (frameLayout != null) {
            i3 = R.id.ivClose;
            AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivClose, viewInflate);
            if (appCompatImageView != null) {
                i3 = R.id.tvTitle;
                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                if (appCompatTextView != null) {
                    return new e0((ConstraintLayout) viewInflate, frameLayout, appCompatImageView, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public void m() {
        AbstractC1577c.k(this, this.f28602e, new BaseBottomTitleCloseDialog$initObserver$1(this, null));
    }

    public abstract F9.A o(LayoutInflater layoutInflater, FrameLayout frameLayout);

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        p015b1.a aVar = this.f28583b;
        kotlin.jvm.internal.h.d(aVar);
        this.f28601d = o(inflater, ((e0) aVar).f1901b);
        p015b1.a aVar2 = this.f28583b;
        kotlin.jvm.internal.h.d(aVar2);
        FrameLayout frameLayout = ((e0) aVar2).f1901b;
        p015b1.a aVar3 = this.f28601d;
        kotlin.jvm.internal.h.d(aVar3);
        frameLayout.addView(aVar3.getRoot());
        return viewOnCreateView;
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c, androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        p015b1.a aVar = this.f28583b;
        kotlin.jvm.internal.h.d(aVar);
        ((e0) aVar).c.setOnClickListener(new J7.b(this, 13));
    }
}
