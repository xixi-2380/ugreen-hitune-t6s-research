package com.ugreen.iot.ui.fragment.deviceSetup;

import F9.C0222z;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.Z;
import com.ugreen.iot.ui.dialog.AbstractC1577c;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/deviceSetup/e;", "Lcom/ugreen/iot/ui/dialog/c;", "LF9/z;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends AbstractC1577c<C0222z> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U0 f28721d = AbstractC2086k.c(new n(EmptyList.INSTANCE));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z f28722e;

    public static final C0222z o(e eVar) {
        p015b1.a aVar = eVar.f28583b;
        kotlin.jvm.internal.h.d(aVar);
        return (C0222z) aVar;
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bottom_wifi_list, viewGroup, false);
        int i3 = R.id.ivClose;
        AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivClose, viewInflate);
        if (appCompatImageView != null) {
            i3 = R.id.rvWifiList;
            RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvWifiList, viewInflate);
            if (recyclerView != null) {
                i3 = R.id.stubEmpty;
                ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.stubEmpty, viewInflate);
                if (viewStub != null) {
                    i3 = R.id.tvHelp;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvHelp, viewInflate);
                    if (appCompatTextView != null) {
                        i3 = R.id.tvTitle;
                        TextView textView = (TextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                        if (textView != null) {
                            return new C0222z((LinearLayout) viewInflate, appCompatImageView, recyclerView, viewStub, appCompatTextView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public final void m() {
        AbstractC1577c.k(this, this.f28721d, new BottomWifiListDialog$initObserver$1(this, null));
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public final void n() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        this.f28722e = new Z(contextRequireContext, new a(this), new b(this));
        p015b1.a aVar = this.f28583b;
        kotlin.jvm.internal.h.d(aVar);
        ((C0222z) aVar).f2067b.setOnClickListener(new c(this, 0));
        p015b1.a aVar2 = this.f28583b;
        kotlin.jvm.internal.h.d(aVar2);
        ((C0222z) aVar2).f2069e.setOnClickListener(new c(this, 1));
        p015b1.a aVar3 = this.f28583b;
        kotlin.jvm.internal.h.d(aVar3);
        RecyclerView recyclerView = ((C0222z) aVar3).c;
        Z z10 = this.f28722e;
        if (z10 == null) {
            kotlin.jvm.internal.h.n("wifiListAdapter");
            throw null;
        }
        recyclerView.setAdapter(z10);
        requireContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        p015b1.a aVar4 = this.f28583b;
        kotlin.jvm.internal.h.d(aVar4);
        ((C0222z) aVar4).f2068d.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.ugreen.iot.ui.fragment.deviceSetup.d
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvRefresh, view);
                if (appCompatTextView == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.tvRefresh)));
                }
                appCompatTextView.setOnClickListener(new c(this.f28720a, 2));
            }
        });
    }
}
