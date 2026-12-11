package com.ugreen.iot.ui.dev;

import F9.C0220x;
import F9.p0;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.iot.ui.permission.BlePermissionState;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.iot.viewModel.E0;
import com.ugreen.iot.viewModel.InterfaceC1618g;
import com.ugreen.uikit.widget.UButton;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dev/ScanDeviceOldActivity;", "Lcom/ugreen/iot/base/k;", "LF9/x;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanDeviceOldActivity extends com.ugreen.iot.base.k {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Eb.b f28516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p0 f28518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.ugreen.iot.ui.permission.f f28519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f28520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Lazy f28521s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.ugreen.iot.adapter.J f28522t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.ugreen.iot.adapter.J f28523u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.ugreen.iot.adapter.J f28524v;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.dev.ScanDeviceOldActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public AnonymousClass1(Object obj) {
            super(1, obj, ScanDeviceOldActivity.class, "onBlePrerequisiteStateChanged", "onBlePrerequisiteStateChanged(Lcom/ugreen/iot/ui/permission/BlePrerequisiteState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((com.ugreen.iot.ui.permission.g) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(com.ugreen.iot.ui.permission.g p3) {
            Object value;
            C0 setState;
            kotlin.jvm.internal.h.g(p3, "p0");
            ScanDeviceOldActivity scanDeviceOldActivity = (ScanDeviceOldActivity) this.receiver;
            int i3 = ScanDeviceOldActivity.w;
            E0 e0H = scanDeviceOldActivity.H();
            boolean z10 = p3.f28839b == BlePermissionState.GRANTED;
            boolean z11 = p3.f28838a;
            boolean z12 = p3.c;
            boolean z13 = p3.f28840d;
            Lifecycle$State lifecycleState = scanDeviceOldActivity.getLifecycle().b();
            kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
            C0 c10 = (C0) e0H.l();
            if (c10.f29103a == z10 && c10.f29104b == z11 && c10.c == z12 && c10.f29105d == z13) {
                return;
            }
            if (!e0H.f29205i) {
                U0 u3 = e0H.f29201e;
                do {
                    value = u3.getValue();
                    setState = (C0) ((InterfaceC1618g) value);
                    kotlin.jvm.internal.h.g(setState, "$this$setState");
                } while (!u3.j(value, C0.a(setState, z10, z11, z12, z13, false, false, false, null, null, null, 1008)));
            }
            e0H.u(lifecycleState);
        }
    }

    public ScanDeviceOldActivity() {
        super(0);
        final p051dc.a aVar = null;
        this.f28517o = new I2.b(kotlin.jvm.internal.k.f33897a.b(E0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceOldActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new E9.a(26), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanDeviceOldActivity$special$$inlined$viewModels$default$3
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
        this.f28520r = kotlin.d.b(new E(this, 2));
        this.f28521s = kotlin.d.b(new E(this, 3));
        this.f28522t = new com.ugreen.iot.adapter.J(this);
        this.f28523u = new com.ugreen.iot.adapter.J(this, new K(this, 2));
        this.f28524v = new com.ugreen.iot.adapter.J(this, new K(this, 3), (byte) 0);
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        r(H());
        com.ugreen.iot.base.f.h(this, H().f29202f, new ScanDeviceOldActivity$initObserver$1(this, null));
        g(H().f29202f, new com.facebook.react.bridge.b(14), new ScanDeviceOldActivity$initObserver$3(this, null));
        g(H().f29202f, new com.facebook.react.bridge.b(15), new ScanDeviceOldActivity$initObserver$5(this, null));
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), null, null, new ScanDeviceOldActivity$initObserver$6(this, null), 3);
        g(H().f29202f, new com.facebook.react.bridge.b(16), new ScanDeviceOldActivity$initObserver$8(this, null));
        com.ugreen.iot.base.f.h(this, H().f29204h, new ScanDeviceOldActivity$initObserver$9(this, null));
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        z().f1924a.setBackgroundResource(R.drawable.bg_device_page);
        A().setContentScrollEnabled(false);
        A().setLargeTitleShow(false);
        setTitle("");
        A().setTitleBarColorInt(0);
        A().setRightFirstIconRes(R.drawable.ic_uikit_help);
        A().setRightSecondIconRes(0);
        A().setOnRightFirstClickListener(new C(this, 1));
        E(((C0220x) B()).f2049b);
        final int i3 = 0;
        ((C0220x) B()).f2057m.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.ugreen.iot.ui.dev.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ScanDeviceOldActivity f28469b;

            {
                this.f28469b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i10 = i3;
                ScanDeviceOldActivity scanDeviceOldActivity = this.f28469b;
                switch (i10) {
                    case 0:
                        int i11 = ScanDeviceOldActivity.w;
                        p0 p0VarB = p0.b(view);
                        TextView textView = p0VarB.f2000e;
                        ImageFilterView imageFilterView = p0VarB.f1999d;
                        if (Build.VERSION.SDK_INT >= 31) {
                            imageFilterView.setImageResource(R.mipmap.img_ble_permission);
                            textView.setText(R.string.ble_open_permission);
                        } else {
                            imageFilterView.setImageResource(R.mipmap.img_location_permission);
                            textView.setText(R.string.scan_location_permission_tip);
                        }
                        p0VarB.c.setOnClickListener(new C(scanDeviceOldActivity, 4));
                        return;
                    case 1:
                        int i12 = ScanDeviceOldActivity.w;
                        p0 p0VarA = p0.a(view);
                        p0VarA.f1998b.setOnClickListener(new C(scanDeviceOldActivity, 2));
                        p0VarA.c.setOnClickListener(new C(scanDeviceOldActivity, 3));
                        scanDeviceOldActivity.f28518p = p0VarA;
                        return;
                    case 2:
                        int i13 = ScanDeviceOldActivity.w;
                        int i14 = R.id.btn_product_retry;
                        UButton uButton = (UButton) p095h3.d.t(R.id.btn_product_retry, view);
                        if (uButton != null) {
                            i14 = R.id.iv_product_error;
                            if (((ImageView) p095h3.d.t(R.id.iv_product_error, view)) != null) {
                                i14 = R.id.tv_product_error;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_product_error, view);
                                if (textView2 != null) {
                                    Eb.b bVar = new Eb.b((ViewGroup) view, (View) uButton, textView2, 7);
                                    uButton.setOnClickListener(new C(scanDeviceOldActivity, 6));
                                    scanDeviceOldActivity.f28516n = bVar;
                                    return;
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
                    default:
                        int i15 = ScanDeviceOldActivity.w;
                        if (view == null) {
                            throw new NullPointerException("rootView");
                        }
                        ((UButton) view).setOnClickListener(new C(scanDeviceOldActivity, 5));
                        return;
                }
            }
        });
        final int i10 = 1;
        ((C0220x) B()).f2056l.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.ugreen.iot.ui.dev.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ScanDeviceOldActivity f28469b;

            {
                this.f28469b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i11 = i10;
                ScanDeviceOldActivity scanDeviceOldActivity = this.f28469b;
                switch (i11) {
                    case 0:
                        int i12 = ScanDeviceOldActivity.w;
                        p0 p0VarB = p0.b(view);
                        TextView textView = p0VarB.f2000e;
                        ImageFilterView imageFilterView = p0VarB.f1999d;
                        if (Build.VERSION.SDK_INT >= 31) {
                            imageFilterView.setImageResource(R.mipmap.img_ble_permission);
                            textView.setText(R.string.ble_open_permission);
                        } else {
                            imageFilterView.setImageResource(R.mipmap.img_location_permission);
                            textView.setText(R.string.scan_location_permission_tip);
                        }
                        p0VarB.c.setOnClickListener(new C(scanDeviceOldActivity, 4));
                        return;
                    case 1:
                        int i13 = ScanDeviceOldActivity.w;
                        p0 p0VarA = p0.a(view);
                        p0VarA.f1998b.setOnClickListener(new C(scanDeviceOldActivity, 2));
                        p0VarA.c.setOnClickListener(new C(scanDeviceOldActivity, 3));
                        scanDeviceOldActivity.f28518p = p0VarA;
                        return;
                    case 2:
                        int i14 = ScanDeviceOldActivity.w;
                        int i15 = R.id.btn_product_retry;
                        UButton uButton = (UButton) p095h3.d.t(R.id.btn_product_retry, view);
                        if (uButton != null) {
                            i15 = R.id.iv_product_error;
                            if (((ImageView) p095h3.d.t(R.id.iv_product_error, view)) != null) {
                                i15 = R.id.tv_product_error;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_product_error, view);
                                if (textView2 != null) {
                                    Eb.b bVar = new Eb.b((ViewGroup) view, (View) uButton, textView2, 7);
                                    uButton.setOnClickListener(new C(scanDeviceOldActivity, 6));
                                    scanDeviceOldActivity.f28516n = bVar;
                                    return;
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i15)));
                    default:
                        int i16 = ScanDeviceOldActivity.w;
                        if (view == null) {
                            throw new NullPointerException("rootView");
                        }
                        ((UButton) view).setOnClickListener(new C(scanDeviceOldActivity, 5));
                        return;
                }
            }
        });
        final int i11 = 2;
        ((C0220x) B()).f2058n.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.ugreen.iot.ui.dev.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ScanDeviceOldActivity f28469b;

            {
                this.f28469b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i12 = i11;
                ScanDeviceOldActivity scanDeviceOldActivity = this.f28469b;
                switch (i12) {
                    case 0:
                        int i13 = ScanDeviceOldActivity.w;
                        p0 p0VarB = p0.b(view);
                        TextView textView = p0VarB.f2000e;
                        ImageFilterView imageFilterView = p0VarB.f1999d;
                        if (Build.VERSION.SDK_INT >= 31) {
                            imageFilterView.setImageResource(R.mipmap.img_ble_permission);
                            textView.setText(R.string.ble_open_permission);
                        } else {
                            imageFilterView.setImageResource(R.mipmap.img_location_permission);
                            textView.setText(R.string.scan_location_permission_tip);
                        }
                        p0VarB.c.setOnClickListener(new C(scanDeviceOldActivity, 4));
                        return;
                    case 1:
                        int i14 = ScanDeviceOldActivity.w;
                        p0 p0VarA = p0.a(view);
                        p0VarA.f1998b.setOnClickListener(new C(scanDeviceOldActivity, 2));
                        p0VarA.c.setOnClickListener(new C(scanDeviceOldActivity, 3));
                        scanDeviceOldActivity.f28518p = p0VarA;
                        return;
                    case 2:
                        int i15 = ScanDeviceOldActivity.w;
                        int i16 = R.id.btn_product_retry;
                        UButton uButton = (UButton) p095h3.d.t(R.id.btn_product_retry, view);
                        if (uButton != null) {
                            i16 = R.id.iv_product_error;
                            if (((ImageView) p095h3.d.t(R.id.iv_product_error, view)) != null) {
                                i16 = R.id.tv_product_error;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_product_error, view);
                                if (textView2 != null) {
                                    Eb.b bVar = new Eb.b((ViewGroup) view, (View) uButton, textView2, 7);
                                    uButton.setOnClickListener(new C(scanDeviceOldActivity, 6));
                                    scanDeviceOldActivity.f28516n = bVar;
                                    return;
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
                    default:
                        int i17 = ScanDeviceOldActivity.w;
                        if (view == null) {
                            throw new NullPointerException("rootView");
                        }
                        ((UButton) view).setOnClickListener(new C(scanDeviceOldActivity, 5));
                        return;
                }
            }
        });
        final int i12 = 3;
        ((C0220x) B()).f2060p.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.ugreen.iot.ui.dev.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ScanDeviceOldActivity f28469b;

            {
                this.f28469b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i13 = i12;
                ScanDeviceOldActivity scanDeviceOldActivity = this.f28469b;
                switch (i13) {
                    case 0:
                        int i14 = ScanDeviceOldActivity.w;
                        p0 p0VarB = p0.b(view);
                        TextView textView = p0VarB.f2000e;
                        ImageFilterView imageFilterView = p0VarB.f1999d;
                        if (Build.VERSION.SDK_INT >= 31) {
                            imageFilterView.setImageResource(R.mipmap.img_ble_permission);
                            textView.setText(R.string.ble_open_permission);
                        } else {
                            imageFilterView.setImageResource(R.mipmap.img_location_permission);
                            textView.setText(R.string.scan_location_permission_tip);
                        }
                        p0VarB.c.setOnClickListener(new C(scanDeviceOldActivity, 4));
                        return;
                    case 1:
                        int i15 = ScanDeviceOldActivity.w;
                        p0 p0VarA = p0.a(view);
                        p0VarA.f1998b.setOnClickListener(new C(scanDeviceOldActivity, 2));
                        p0VarA.c.setOnClickListener(new C(scanDeviceOldActivity, 3));
                        scanDeviceOldActivity.f28518p = p0VarA;
                        return;
                    case 2:
                        int i16 = ScanDeviceOldActivity.w;
                        int i17 = R.id.btn_product_retry;
                        UButton uButton = (UButton) p095h3.d.t(R.id.btn_product_retry, view);
                        if (uButton != null) {
                            i17 = R.id.iv_product_error;
                            if (((ImageView) p095h3.d.t(R.id.iv_product_error, view)) != null) {
                                i17 = R.id.tv_product_error;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_product_error, view);
                                if (textView2 != null) {
                                    Eb.b bVar = new Eb.b((ViewGroup) view, (View) uButton, textView2, 7);
                                    uButton.setOnClickListener(new C(scanDeviceOldActivity, 6));
                                    scanDeviceOldActivity.f28516n = bVar;
                                    return;
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i17)));
                    default:
                        int i18 = ScanDeviceOldActivity.w;
                        if (view == null) {
                            throw new NullPointerException("rootView");
                        }
                        ((UButton) view).setOnClickListener(new C(scanDeviceOldActivity, 5));
                        return;
                }
            }
        });
        RecyclerView recyclerView = ((C0220x) B()).j;
        recyclerView.setAdapter(this.f28522t);
        ((H9.f) this.f28521s.getValue()).attachToRecyclerView(recyclerView);
        ((C0220x) B()).c.setOnClickListener(new C(this, 0));
        ((C0220x) B()).f2054h.setLayoutManager(new LinearLayoutManager());
        ((C0220x) B()).f2054h.setAdapter(this.f28523u);
        ((C0220x) B()).f2055i.setLayoutManager(new LinearLayoutManager());
        ((C0220x) B()).f2055i.setAdapter(this.f28524v);
        ((C0220x) B()).f2048a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ugreen.iot.ui.dev.F
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
                int i21 = ScanDeviceOldActivity.w;
                int i22 = i16 - i14;
                int i23 = i20 - i18;
                if (i22 <= 0 || i22 == i23) {
                    return;
                }
                int[] iArr = new int[2];
                ScanDeviceOldActivity scanDeviceOldActivity = this.f28478a;
                ((C0220x) scanDeviceOldActivity.B()).f2048a.getLocationOnScreen(iArr);
                int i24 = iArr[1];
                int iM = p195p6.a.m(R.dimen.dp_524, scanDeviceOldActivity) - i24;
                if (iM < 0) {
                    iM = 0;
                }
                int iMin = Math.min(iM, i22 - Math.min(p195p6.a.m(R.dimen.dp_96, scanDeviceOldActivity), i22));
                if (iMin < 0) {
                    iMin = 0;
                }
                int iM2 = p195p6.a.m(R.dimen.dp_178, scanDeviceOldActivity) - i24;
                if (iM2 < 0) {
                    iM2 = 0;
                }
                int iMin2 = Math.min(iM2, iMin);
                LinearLayout linearLayout = ((C0220x) scanDeviceOldActivity.B()).f2049b;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                int i25 = i22 - iMin2;
                layoutParams.height = i25 >= 0 ? i25 : 0;
                linearLayout.setLayoutParams(layoutParams);
                ((BottomSheetBehavior) scanDeviceOldActivity.f28520r.getValue()).M(i22 - iMin);
            }
        });
    }

    @Override // com.ugreen.iot.base.k
    public final boolean G() {
        return false;
    }

    public final E0 H() {
        return (E0) this.f28517o.getValue();
    }

    public final void I(String str) {
        ((C0220x) B()).f2062r.setText(str);
    }

    public final void J(boolean z10, String str, String str2, p051dc.a aVar) {
        ((C0220x) B()).f2052f.setVisibility(z10 ? 0 : 8);
        ((C0220x) B()).f2061q.setMovementMethod(null);
        ((C0220x) B()).f2061q.setText(str);
        ((C0220x) B()).f2061q.setTextColor(getColor(R.color.color_font_secondary));
        ((C0220x) B()).f2053g.setOnClickListener(null);
        if (str2 != null) {
            SpannableString spannableString = new SpannableString(str);
            int color = z10 ? getColor(R.color.color_font_success) : getColor(R.color.color_primary_0);
            int iL0 = kotlin.text.q.L0(str, str2, 0, false, 6);
            if (iL0 >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(color), iL0, str2.length() + iL0, 33);
            }
            ((C0220x) B()).f2061q.setText(spannableString);
            ((C0220x) B()).f2053g.setOnClickListener(new o(aVar, 1));
        }
    }

    public final void L(boolean z10) {
        com.ugreen.iot.base.t.d(((C0220x) B()).f2056l, true);
        p0 p0Var = this.f28518p;
        if (p0Var != null) {
            TextView textView = p0Var.f2000e;
            ImageFilterView imageFilterView = p0Var.f1999d;
            p0Var.f1998b.setClickable(!z10);
            p0Var.c.setVisibility(z10 ? 0 : 8);
            if (z10) {
                imageFilterView.setImageResource(R.mipmap.img_location_permission);
                textView.setText(R.string.scan_location_service_tip);
            } else {
                imageFilterView.setImageResource(R.mipmap.img_ble_enable_guide);
                textView.setText(R.string.open_bluetooth_tip);
            }
        }
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objM708constructorimpl;
        super.onCreate(bundle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        String str = (String) H().f29117l.b("key_last_dialog_reason");
        BleBlockReason bleBlockReason = null;
        if (str != null) {
            try {
                objM708constructorimpl = Result.m708constructorimpl(BleBlockReason.valueOf(str));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            bleBlockReason = (BleBlockReason) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
        }
        this.f28519q = new com.ugreen.iot.ui.permission.f(this, anonymousClass1, bleBlockReason, new K(this, 1));
        String string = getString(R.string.add_device);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        I(string);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        ((H9.f) this.f28521s.getValue()).attachToRecyclerView(null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onPause() {
        E0 e0H = H();
        e0H.f29118m = false;
        e0H.s();
        super.onPause();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        E0 e0H = H();
        e0H.f29118m = true;
        e0H.r();
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_scan_device_old, (ViewGroup) null, false);
        int i3 = R.id.bottomSheet;
        LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.bottomSheet, viewInflate);
        if (linearLayout != null) {
            i3 = R.id.btnConnect;
            UButton uButton = (UButton) p095h3.d.t(R.id.btnConnect, viewInflate);
            if (uButton != null) {
                i3 = R.id.contentContainer;
                LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.contentContainer, viewInflate);
                if (linearLayout2 != null) {
                    i3 = R.id.deviceCarouselContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.deviceCarouselContainer, viewInflate);
                    if (constraintLayout != null) {
                        i3 = R.id.ivStatus;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivStatus, viewInflate);
                        if (appCompatImageView != null) {
                            i3 = R.id.llCollapsedGroup;
                            LinearLayout linearLayout3 = (LinearLayout) p095h3.d.t(R.id.llCollapsedGroup, viewInflate);
                            if (linearLayout3 != null) {
                                i3 = R.id.rvProductGroupList;
                                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvProductGroupList, viewInflate);
                                if (recyclerView != null) {
                                    i3 = R.id.rvProductItemList;
                                    RecyclerView recyclerView2 = (RecyclerView) p095h3.d.t(R.id.rvProductItemList, viewInflate);
                                    if (recyclerView2 != null) {
                                        i3 = R.id.rvScanDevice;
                                        RecyclerView recyclerView3 = (RecyclerView) p095h3.d.t(R.id.rvScanDevice, viewInflate);
                                        if (recyclerView3 != null) {
                                            i3 = R.id.scanContent;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) p095h3.d.t(R.id.scanContent, viewInflate);
                                            if (constraintLayout2 != null) {
                                                i3 = R.id.stubBluetoothOff;
                                                ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.stubBluetoothOff, viewInflate);
                                                if (viewStub != null) {
                                                    i3 = R.id.stubPermission;
                                                    ViewStub viewStub2 = (ViewStub) p095h3.d.t(R.id.stubPermission, viewInflate);
                                                    if (viewStub2 != null) {
                                                        i3 = R.id.stub_product_error;
                                                        ViewStub viewStub3 = (ViewStub) p095h3.d.t(R.id.stub_product_error, viewInflate);
                                                        if (viewStub3 != null) {
                                                            i3 = R.id.stubScanAnim;
                                                            ViewStub viewStub4 = (ViewStub) p095h3.d.t(R.id.stubScanAnim, viewInflate);
                                                            if (viewStub4 != null) {
                                                                i3 = R.id.stubTip;
                                                                ViewStub viewStub5 = (ViewStub) p095h3.d.t(R.id.stubTip, viewInflate);
                                                                if (viewStub5 != null) {
                                                                    i3 = R.id.tvCollapsedTitle;
                                                                    TextView textView = (TextView) p095h3.d.t(R.id.tvCollapsedTitle, viewInflate);
                                                                    if (textView != null) {
                                                                        i3 = R.id.tvPageTitle;
                                                                        TextView textView2 = (TextView) p095h3.d.t(R.id.tvPageTitle, viewInflate);
                                                                        if (textView2 != null) {
                                                                            return new C0220x((ScanNestedScrollCoordinatorLayout) viewInflate, linearLayout, uButton, linearLayout2, constraintLayout, appCompatImageView, linearLayout3, recyclerView, recyclerView2, recyclerView3, constraintLayout2, viewStub, viewStub2, viewStub3, viewStub4, viewStub5, textView, textView2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
