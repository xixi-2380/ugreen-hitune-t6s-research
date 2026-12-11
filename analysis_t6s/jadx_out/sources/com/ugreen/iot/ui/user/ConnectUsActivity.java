package com.ugreen.iot.ui.user;

import F9.C0203f;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1628l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/ConnectUsActivity;", "Lcom/ugreen/iot/base/k;", "LF9/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectUsActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f28870r = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28872o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f28873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f28874q;

    public ConnectUsActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(7);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28871n = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ConnectUsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ConnectUsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28872o = new I2.b(lVar.b(C1628l.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ConnectUsActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ConnectUsActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ConnectUsActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        Zc.e eVar = kotlinx.coroutines.L.f35054a;
        this.f28874q = kotlinx.coroutines.D.c(kotlinx.coroutines.internal.m.f35302a);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        int i3;
        setTitle(getString(R.string.connect_us));
        MMKV mmkv = this.f28352b;
        this.c = String.valueOf(mmkv.j("countryId", ""));
        this.f28873p = mmkv.j("userId", "");
        o();
        int i10 = 0;
        if (this.c.equals("CN")) {
            ((C0203f) B()).c.setVisibility(0);
        } else {
            ((C0203f) B()).c.setVisibility(8);
        }
        TextView textView = ((C0203f) B()).f1908g;
        MMKV mmkv2 = com.ugreen.common.b.f27550a;
        textView.setText(J.c.m(this.c));
        ((C0203f) B()).f1906e.setText(J.c.l(this.c));
        ((C0203f) B()).f1907f.setText(J.c.n(this.c));
        C1617f0 c1617f0 = (C1617f0) this.f28871n.getValue();
        String str = this.f28873p;
        kotlin.jvm.internal.h.d(str);
        try {
            i3 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i3 = -1;
        }
        String str2 = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        kotlin.jvm.internal.h.d(str2);
        c1617f0.F(i3, str, str2);
        ((C0203f) B()).f1904b.setOnTouchListener(new ViewOnTouchListenerC1581a(this, 1));
        ((C0203f) B()).f1905d.setOnClickListener(new ViewOnClickListenerC1597q(this, i10));
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((C1628l) this.f28872o.getValue()).f29244b.d(Boolean.FALSE, "key_is_share_log");
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_connectus, (ViewGroup) null, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i3 = R.id.ll_about_mail;
        if (((LinearLayout) p095h3.d.t(R.id.ll_about_mail, viewInflate)) != null) {
            i3 = R.id.ll_about_phone;
            LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.ll_about_phone, viewInflate);
            if (linearLayout2 != null) {
                i3 = R.id.ll_about_website;
                LinearLayout linearLayout3 = (LinearLayout) p095h3.d.t(R.id.ll_about_website, viewInflate);
                if (linearLayout3 != null) {
                    i3 = R.id.tv_about_mail;
                    TextView textView = (TextView) p095h3.d.t(R.id.tv_about_mail, viewInflate);
                    if (textView != null) {
                        i3 = R.id.tvAboutPhone;
                        TextView textView2 = (TextView) p095h3.d.t(R.id.tvAboutPhone, viewInflate);
                        if (textView2 != null) {
                            i3 = R.id.tv_about_website;
                            TextView textView3 = (TextView) p095h3.d.t(R.id.tv_about_website, viewInflate);
                            if (textView3 != null) {
                                return new C0203f(linearLayout, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
