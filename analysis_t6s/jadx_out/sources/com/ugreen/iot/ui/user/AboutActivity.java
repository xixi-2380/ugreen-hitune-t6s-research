package com.ugreen.iot.ui.user;

import F9.C0198a;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1539c;
import com.ugreen.iot.adapter.C1540d;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.viewModel.C1606a;
import com.ugreen.iot.viewModel.C1617f0;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/AboutActivity;", "Lcom/ugreen/iot/base/k;", "LF9/a;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AboutActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f28843v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C1539c f28844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28845o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I2.b f28846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f28847q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f28848r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f28849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f28850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f28851u;

    public AboutActivity() {
        super(1);
        this.f28844n = new C1539c(0);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(4);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28845o = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.AboutActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.AboutActivity$special$$inlined$viewModels$default$3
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
        this.f28846p = new I2.b(lVar.b(C1606a.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.AboutActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.AboutActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.AboutActivity$special$$inlined$viewModels$default$6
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
        this.f28848r = "";
        this.f28849s = "";
        this.f28850t = "";
        Zc.e eVar = kotlinx.coroutines.L.f35054a;
        this.f28851u = kotlinx.coroutines.D.c(kotlinx.coroutines.internal.m.f35302a);
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        ((C1617f0) this.f28845o.getValue()).f29208C.e(this, new C1571j(new C1582b(this, 2), 11));
        MMKV mmkv = com.ugreen.common.b.f27550a;
        this.f28848r = J.c.m(this.c);
        this.f28849s = J.c.l(this.c);
        this.f28850t = J.c.n(this.c);
        I();
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        int i3;
        setTitle(getString(R.string.about));
        MMKV mmkv = this.f28352b;
        this.c = String.valueOf(mmkv.j("countryId", ""));
        this.f28847q = mmkv.j("userId", "");
        o();
        RecyclerView recyclerView = ((C0198a) B()).f1875d;
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setAdapter(this.f28844n);
        I();
        C1617f0 c1617f0 = (C1617f0) this.f28845o.getValue();
        String str = this.f28847q;
        kotlin.jvm.internal.h.d(str);
        try {
            i3 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i3 = -1;
        }
        String str2 = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        kotlin.jvm.internal.h.d(str2);
        c1617f0.F(i3, str, str2);
        ((C0198a) B()).f1874b.setOnTouchListener(new ViewOnTouchListenerC1581a(this, 0));
    }

    public final C1606a H() {
        return (C1606a) this.f28846p.getValue();
    }

    public final void I() {
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        String string = getString(R.string.app_version);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        if (str == null) {
            str = "";
        }
        Boolean bool = (Boolean) H().f29191b.b("key_is_upgrade");
        listBuilderP.add(new C1540d(string, str, bool != null ? bool.booleanValue() : false, true, new AboutActivity$buildAboutItems$1$1(this)));
        if (this.f28848r.length() > 0) {
            String string2 = getString(R.string.official_website);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            listBuilderP.add(new C1540d(12, new AboutActivity$buildAboutItems$1$2(this), string2, this.f28848r));
        }
        if (this.f28850t.length() > 0) {
            String string3 = getString(R.string.phone);
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            listBuilderP.add(new C1540d(28, null, string3, this.f28850t));
        }
        if (this.f28849s.length() > 0) {
            String string4 = getString(R.string.email);
            kotlin.jvm.internal.h.f(string4, "getString(...)");
            listBuilderP.add(new C1540d(28, null, string4, this.f28849s));
        }
        this.f28844n.a(listBuilderP.build(), null);
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_about, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i3 = R.id.bottom_tip;
        TextView textView = (TextView) p095h3.d.t(R.id.bottom_tip, viewInflate);
        if (textView != null) {
            i3 = R.id.ivAppIcon;
            if (((ImageFilterView) p095h3.d.t(R.id.ivAppIcon, viewInflate)) != null) {
                i3 = R.id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recyclerView, viewInflate);
                if (recyclerView != null) {
                    i3 = R.id.tvAppName;
                    TextView textView2 = (TextView) p095h3.d.t(R.id.tvAppName, viewInflate);
                    if (textView2 != null) {
                        return new C0198a(constraintLayout, constraintLayout, textView, recyclerView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
