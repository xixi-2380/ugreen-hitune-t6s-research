package com.ugreen.iot.ui.fragment.datamanager;

import F9.I;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.activity.F;
import androidx.activity.G;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import com.ugreen.common.view.RotatingImageView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/datamanager/p;", "Lcom/ugreen/iot/ui/fragment/c;", "LF9/I;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p extends com.ugreen.iot.ui.fragment.c<I> {
    /* JADX WARN: Code duplicated, block: B:26:0x009d A[PHI: r0
  0x009d: PHI (r0v5 int) = (r0v4 int), (r0v6 int), (r0v7 int) binds: [B:13:0x004e, B:15:0x0059, B:17:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_migr, viewGroup, false);
        int i3 = R.id.migrating;
        View viewT = p095h3.d.t(R.id.migrating, viewInflate);
        if (viewT != null) {
            int i10 = R.id.loading_progress;
            if (((RotatingImageView) p095h3.d.t(R.id.loading_progress, viewT)) != null) {
                i10 = R.id.loading_text;
                TextView textView = (TextView) p095h3.d.t(R.id.loading_text, viewT);
                if (textView != null) {
                    i10 = R.id.topSpace;
                    if (((Space) p095h3.d.t(R.id.topSpace, viewT)) != null) {
                        Eb.c cVar = new Eb.c((ConstraintLayout) viewT, textView, 6);
                        View viewT2 = p095h3.d.t(R.id.migrating_fail, viewInflate);
                        if (viewT2 != null) {
                            int i11 = R.id.content;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.content, viewT2);
                            if (textView2 != null) {
                                i11 = R.id.iv;
                                if (((ImageView) p095h3.d.t(R.id.iv, viewT2)) != null) {
                                    i11 = R.id.title;
                                    TextView textView3 = (TextView) p095h3.d.t(R.id.title, viewT2);
                                    if (textView3 == null) {
                                        i10 = i11;
                                    } else if (((Space) p095h3.d.t(R.id.topSpace, viewT2)) != null) {
                                        Eb.b bVar = new Eb.b((ViewGroup) viewT2, (View) textView2, (View) textView3, 5);
                                        i3 = R.id.migrating_space_not_enough;
                                        View viewT3 = p095h3.d.t(R.id.migrating_space_not_enough, viewInflate);
                                        if (viewT3 != null) {
                                            Eb.g gVar = new Eb.g((LinearLayout) viewT3, 1);
                                            i3 = R.id.topBar;
                                            View viewT4 = p095h3.d.t(R.id.topBar, viewInflate);
                                            if (viewT4 != null) {
                                                return new I((ConstraintLayout) viewInflate, cVar, bVar, gVar, Eb.b.e(viewT4));
                                            }
                                        }
                                    }
                                } else {
                                    i10 = i11;
                                }
                            } else {
                                i10 = i11;
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewT2.getResources().getResourceName(i10)));
                        }
                        i3 = R.id.migrating_fail;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(i10)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        F onBackPressedDispatcher;
        M activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.a(this, new G(this, 6));
        }
        com.ugreen.iot.ui.fragment.c.i(this, (T0) p162m9.k.f35923d.c.getValue(), new MigrFragment$initObserver$2(this, null));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void n() {
        p015b1.a aVar = this.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        ConstraintLayout constraintLayout = ((I) aVar).f1820a;
        kotlin.jvm.internal.h.f(constraintLayout, "getRoot(...)");
        com.ugreen.common.utils.g.a(constraintLayout, 6);
        p015b1.a aVar2 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar2);
        ((ImageView) ((I) aVar2).f1823e.c).setOnClickListener(new m(this, 2));
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        p162m9.k.f35923d.b(p162m9.i.f35921b);
        super.onDestroy();
    }
}
