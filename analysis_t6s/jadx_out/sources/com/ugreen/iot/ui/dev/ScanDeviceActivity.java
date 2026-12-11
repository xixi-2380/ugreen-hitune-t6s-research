package com.ugreen.iot.ui.dev;

import F9.C0219w;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C0910d0;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.commonui.view.ScanLoadingView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1557v;
import com.ugreen.iot.adapter.P;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.iot.viewModel.E0;
import com.ugreen.iot.viewModel.InterfaceC1618g;
import com.ugreen.iot.viewModel.y0;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dev/ScanDeviceActivity;", "Lcom/ugreen/iot/base/k;", "LF9/w;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanDeviceActivity extends com.ugreen.iot.base.k {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Eb.f f28507n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Eb.b f28508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f28509p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final I2.b f28510q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final I2.b f28511r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final P f28512s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final P f28513t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Lazy f28514u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.ugreen.common.utils.a f28515v;

    public ScanDeviceActivity() {
        super(0);
        this.f28509p = new ArrayList();
        E9.a aVar = new E9.a(25);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.f28510q = new I2.b(lVar.b(E0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28511r = new I2.b(lVar.b(y0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28512s = new P(this, new x(this, 2));
        this.f28513t = new P(this, new x(this, 3), (byte) 0);
        this.f28514u = kotlin.d.b(new C1566e(this, 1));
        registerForActivityResult(new C0910d0(3), new com.reactnativecommunity.webview.i(5));
    }

    public static void J(ScanDeviceActivity scanDeviceActivity, boolean z10, String str, int i3) {
        scanDeviceActivity.getClass();
        ((C0219w) scanDeviceActivity.B()).f2038d.setVisibility(z10 ? 0 : 8);
        ((C0219w) scanDeviceActivity.B()).f2045m.setText(str + "（" + i3 + "）");
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        r(H());
        com.ugreen.iot.base.f.h(this, H().f29202f, new ScanDeviceActivity$initObserver$1(this, null));
        g(H().f29202f, new com.facebook.react.bridge.b(13), new ScanDeviceActivity$initObserver$3(this, null));
        g(H().f29202f, new com.facebook.react.bridge.b(12), new ScanDeviceActivity$initObserver$5(this, null));
        com.ugreen.iot.base.f.h(this, H().f29204h, new ScanDeviceActivity$initObserver$6(this, null));
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        z().f1925b.setBackgroundColor(-1);
        ((C0219w) B()).c.setOnClickListener(new A(this, 2));
        ((C0219w) B()).f2044l.setOnInflateListener(new ViewStubOnInflateListenerC1573l(this, 3));
        ((C0219w) B()).f2043i.setLayoutManager(new LinearLayoutManager(0, false));
        ((C0219w) B()).f2043i.addItemDecoration(new com.google.android.material.datepicker.j(this));
        ((C0219w) B()).f2043i.setAdapter(this.f28513t);
        ((C0219w) B()).f2042h.setLayoutManager(new GridLayoutManager(3));
        ((C0219w) B()).f2042h.addItemDecoration(new com.ugreen.common.utils.h(k(16), k(16), 0));
        ((C0219w) B()).f2042h.setAdapter(this.f28512s);
        ((C0219w) B()).j.setLayoutManager(new LinearLayoutManager(1, false));
        com.ugreen.common.utils.g.j(((C0219w) B()).j, k(16), 4);
        ((C0219w) B()).j.setAdapter((C1557v) this.f28514u.getValue());
        ((C0219w) B()).f2046n.setOnClickListener(new A(this, 3));
        ((TextView) ((C0219w) B()).f2039e.c).setOnClickListener(new A(this, 4));
        if (bundle == null) {
            ((C0219w) B()).f2041g.h();
        }
    }

    public final E0 H() {
        return (E0) this.f28510q.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final void I(p008a9.c cVar) {
        ?? r3 = com.ugreen.common.a.f27543d;
        p022b9.g gVarF = cVar.f();
        if (r3.containsKey(gVarF != null ? gVarF.getName() : null)) {
            E0 e0H = H();
            C0.d dVar = E0.f29116n;
            e0H.t(cVar, null);
            return;
        }
        String string = getString(R.string.tip);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = getString(R.string.toast_nouuid);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String string3 = getString(R.string.go_upgrade);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String string4 = getString(R.string.cancel);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        com.ugreen.iot.ui.dialog.g gVar = new com.ugreen.iot.ui.dialog.g(this, string, string2, string3, string4);
        gVar.f28611h = new Y5.f(6, gVar, this);
        gVar.show();
    }

    public final void K() {
        com.ugreen.iot.base.t.d(((C0219w) B()).f2044l, false);
        Boolean bool = (Boolean) ((y0) this.f28511r.getValue()).f29290b.b("key_is_expand");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        ArrayList arrayList = new ArrayList();
        if (zBooleanValue) {
            arrayList.addAll(this.f28509p);
        } else {
            arrayList.addAll(kotlin.collections.s.Z0(this.f28509p, 3));
        }
        if (arrayList.isEmpty()) {
            com.ugreen.iot.base.t.d(((C0219w) B()).k, true);
            ((C0219w) B()).f2037b.setVisibility(8);
            return;
        }
        com.ugreen.iot.base.t.d(((C0219w) B()).k, false);
        boolean z10 = arrayList.size() < 3;
        ((C0219w) B()).f2037b.setVisibility(0);
        ((C0219w) B()).c.setVisibility(this.f28509p.size() > 3 ? 0 : 8);
        if (z10) {
            ((C0219w) B()).f2043i.setVisibility(0);
            ((C0219w) B()).f2042h.setVisibility(8);
            this.f28513t.a(arrayList, null);
        } else {
            ((C0219w) B()).f2043i.setVisibility(8);
            ((C0219w) B()).f2042h.setVisibility(0);
            this.f28512s.a(arrayList, null);
        }
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        J5.e eVar;
        super.onCreate(bundle);
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), null, null, new ScanDeviceActivity$requestBluetoothPermission$1(this, null), 3);
        E0 e0H = H();
        J5.e eVar2 = J5.d.f2913a;
        boolean zC = eVar2.c();
        Lifecycle$State lifecycleState = getLifecycle().b();
        kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
        if (zC == ((C0) e0H.l()).f29104b) {
            eVar = eVar2;
        } else {
            if (e0H.f29205i) {
                eVar = eVar2;
            } else {
                U0 u3 = e0H.f29201e;
                while (true) {
                    Object value = u3.getValue();
                    C0 setState = (C0) ((InterfaceC1618g) value);
                    kotlin.jvm.internal.h.g(setState, "$this$setState");
                    U0 u5 = u3;
                    eVar = eVar2;
                    if (u5.j(value, C0.a(setState, false, zC, false, false, false, false, false, null, null, null, 1021))) {
                        break;
                    }
                    u3 = u5;
                    eVar2 = eVar;
                }
            }
            e0H.u(lifecycleState);
        }
        H().p(eVar.b(), getLifecycle().b());
        com.ugreen.common.utils.a aVar = new com.ugreen.common.utils.a(this, new x(this, 1));
        this.f28515v = aVar;
        aVar.c = new B6.a(aVar);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        registerReceiver(aVar.c, intentFilter);
        setTitle(getString(R.string.add_device));
        ((C0219w) B()).f2041g.f25912W = new w7.d() { // from class: com.ugreen.iot.ui.dev.y
            @Override // w7.d
            public final void a(p245t7.d dVar) {
                int i3 = ScanDeviceActivity.w;
                this.f28563a.H().q();
            }
        };
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        com.ugreen.common.utils.a aVar = this.f28515v;
        if (aVar == null) {
            kotlin.jvm.internal.h.n("bluetoothChangedObserver");
            throw null;
        }
        try {
            aVar.f27679a.unregisterReceiver(aVar.c);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        J5.e eVar;
        String str;
        String str2;
        super.onResume();
        E0 e0H = H();
        J5.e eVar2 = J5.d.f2913a;
        boolean zC = eVar2.c();
        Lifecycle$State lifecycleState = getLifecycle().b();
        String str3 = "lifecycleState";
        kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
        String str4 = "$this$setState";
        if (zC == ((C0) e0H.l()).f29104b) {
            eVar = eVar2;
            str = "$this$setState";
            str2 = "lifecycleState";
        } else {
            if (e0H.f29205i) {
                eVar = eVar2;
                str = "$this$setState";
                str2 = "lifecycleState";
            } else {
                U0 u3 = e0H.f29201e;
                while (true) {
                    Object value = u3.getValue();
                    C0 c10 = (C0) ((InterfaceC1618g) value);
                    kotlin.jvm.internal.h.g(c10, str4);
                    U0 u5 = u3;
                    eVar = eVar2;
                    str = str4;
                    str2 = str3;
                    if (u5.j(value, C0.a(c10, false, zC, false, false, false, false, false, null, null, null, 1021))) {
                        break;
                    }
                    u3 = u5;
                    str3 = str2;
                    eVar2 = eVar;
                    str4 = str;
                }
            }
            e0H.u(lifecycleState);
        }
        H().p(eVar.b(), getLifecycle().b());
        E0 e0H2 = H();
        boolean zA = com.ugreen.common.utils.n.a(this);
        Lifecycle$State lifecycle$StateB = getLifecycle().b();
        kotlin.jvm.internal.h.g(lifecycle$StateB, str2);
        if (zA != ((C0) e0H2.l()).f29103a) {
            if (!e0H2.f29205i) {
                U0 u9 = e0H2.f29201e;
                while (true) {
                    Object value2 = u9.getValue();
                    C0 c11 = (C0) ((InterfaceC1618g) value2);
                    String str5 = str;
                    kotlin.jvm.internal.h.g(c11, str5);
                    boolean z10 = zA;
                    if (u9.j(value2, C0.a(c11, zA, false, false, false, false, false, false, null, null, null, 1022))) {
                        break;
                    }
                    zA = z10;
                    str = str5;
                }
            }
            e0H2.u(lifecycle$StateB);
        }
        E0 e0H3 = H();
        e0H3.f29118m = true;
        e0H3.r();
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onStop() {
        super.onStop();
        E0 e0H = H();
        e0H.f29118m = false;
        e0H.s();
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_scan_device, (ViewGroup) null, false);
        int i3 = R.id.bottomSpace;
        if (((Space) p095h3.d.t(R.id.bottomSpace, viewInflate)) != null) {
            i3 = R.id.clDeviceList;
            ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.clDeviceList, viewInflate);
            if (constraintLayout != null) {
                i3 = R.id.contentContainer;
                if (((LinearLayoutCompat) p095h3.d.t(R.id.contentContainer, viewInflate)) != null) {
                    i3 = R.id.ivExpand;
                    ImageView imageView = (ImageView) p095h3.d.t(R.id.ivExpand, viewInflate);
                    if (imageView != null) {
                        i3 = R.id.ivLoading;
                        ScanLoadingView scanLoadingView = (ScanLoadingView) p095h3.d.t(R.id.ivLoading, viewInflate);
                        if (scanLoadingView != null) {
                            i3 = R.id.layoutAcquireEmpty;
                            View viewT = p095h3.d.t(R.id.layoutAcquireEmpty, viewInflate);
                            if (viewT != null) {
                                int i10 = R.id.btnRetry;
                                TextView textView = (TextView) p095h3.d.t(R.id.btnRetry, viewT);
                                if (textView != null) {
                                    i10 = R.id.flowRetry;
                                    Flow flow = (Flow) p095h3.d.t(R.id.flowRetry, viewT);
                                    if (flow != null) {
                                        i10 = R.id.iv;
                                        if (((ImageView) p095h3.d.t(R.id.iv, viewT)) != null) {
                                            i10 = R.id.tv;
                                            TextView textView2 = (TextView) p095h3.d.t(R.id.tv, viewT);
                                            if (textView2 != null) {
                                                Eb.a aVar = new Eb.a((ConstraintLayout) viewT, textView, flow, textView2, 5);
                                                i3 = R.id.llCollapsedGroup;
                                                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) p095h3.d.t(R.id.llCollapsedGroup, viewInflate);
                                                if (linearLayoutCompat != null) {
                                                    i3 = R.id.refreshLayout;
                                                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) p095h3.d.t(R.id.refreshLayout, viewInflate);
                                                    if (smartRefreshLayout != null) {
                                                        i3 = R.id.rvGridScanDevice;
                                                        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvGridScanDevice, viewInflate);
                                                        if (recyclerView != null) {
                                                            i3 = R.id.rvHorizontalScanDevice;
                                                            RecyclerView recyclerView2 = (RecyclerView) p095h3.d.t(R.id.rvHorizontalScanDevice, viewInflate);
                                                            if (recyclerView2 != null) {
                                                                i3 = R.id.rvProductItemList;
                                                                RecyclerView recyclerView3 = (RecyclerView) p095h3.d.t(R.id.rvProductItemList, viewInflate);
                                                                if (recyclerView3 != null) {
                                                                    i3 = R.id.stubNotPermission;
                                                                    ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.stubNotPermission, viewInflate);
                                                                    if (viewStub != null) {
                                                                        i3 = R.id.stubTip;
                                                                        ViewStub viewStub2 = (ViewStub) p095h3.d.t(R.id.stubTip, viewInflate);
                                                                        if (viewStub2 != null) {
                                                                            i3 = R.id.topBarGuideLine;
                                                                            if (((Space) p095h3.d.t(R.id.topBarGuideLine, viewInflate)) != null) {
                                                                                i3 = R.id.tvCollapsedTitle;
                                                                                TextView textView3 = (TextView) p095h3.d.t(R.id.tvCollapsedTitle, viewInflate);
                                                                                if (textView3 != null) {
                                                                                    i3 = R.id.tvResetSearch;
                                                                                    TextView textView4 = (TextView) p095h3.d.t(R.id.tvResetSearch, viewInflate);
                                                                                    if (textView4 != null) {
                                                                                        i3 = R.id.viewBottom;
                                                                                        View viewT2 = p095h3.d.t(R.id.viewBottom, viewInflate);
                                                                                        if (viewT2 != null) {
                                                                                            return new C0219w((ConstraintLayout) viewInflate, constraintLayout, imageView, scanLoadingView, aVar, linearLayoutCompat, smartRefreshLayout, recyclerView, recyclerView2, recyclerView3, viewStub, viewStub2, textView3, textView4, viewT2);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(i10)));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
