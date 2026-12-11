package com.ugreen.iot.ui.dev;

import F9.C0212o;
import F9.p0;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C0910d0;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.commonui.view.CommonBtnView;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.N;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.iot.viewModel.C1621h0;
import com.ugreen.iot.viewModel.x0;
import com.ugreen.uikit.widget.UButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/dev/ManualScanDeviceOldActivity;", "Lcom/ugreen/iot/base/k;", "LF9/o;", "<init>", "()V", "com/ugreen/iot/ui/dev/f", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManualScanDeviceOldActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f28493A = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28494n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lazy f28496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final N f28497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f28498r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f28499s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p0 f28500t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.ugreen.iot.ui.permission.g f28501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.ugreen.iot.ui.permission.f f28502v;
    public boolean w;
    public List x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String[] f28503y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String[] f28504z;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public AnonymousClass1(Object obj) {
            super(1, obj, ManualScanDeviceOldActivity.class, "onBlePrerequisiteStateChanged", "onBlePrerequisiteStateChanged(Lcom/ugreen/iot/ui/permission/BlePrerequisiteState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((com.ugreen.iot.ui.permission.g) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(com.ugreen.iot.ui.permission.g p3) {
            kotlin.jvm.internal.h.g(p3, "p0");
            ManualScanDeviceOldActivity manualScanDeviceOldActivity = (ManualScanDeviceOldActivity) this.receiver;
            manualScanDeviceOldActivity.f28501u = p3;
            BleBlockReason bleBlockReasonB = p3.b();
            int i3 = bleBlockReasonB == null ? -1 : p.f28556b[bleBlockReasonB.ordinal()];
            if (i3 == -1) {
                if (manualScanDeviceOldActivity.w || !manualScanDeviceOldActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                    return;
                }
                Boolean bool = (Boolean) manualScanDeviceOldActivity.J().f29238b.b("key_has_started_scan");
                if (bool != null ? bool.booleanValue() : false) {
                    return;
                }
                manualScanDeviceOldActivity.N();
                return;
            }
            int i10 = 1;
            if (i3 == 1) {
                manualScanDeviceOldActivity.S(new t(manualScanDeviceOldActivity, i10));
                return;
            }
            int i11 = 2;
            if (i3 == 2) {
                manualScanDeviceOldActivity.S(new t(manualScanDeviceOldActivity, i11));
                return;
            }
            manualScanDeviceOldActivity.K().l();
            manualScanDeviceOldActivity.J().f29238b.d(Boolean.FALSE, "key_has_started_scan");
            int i12 = ManualScanDeviceOldActivity.f28493A;
            String string = manualScanDeviceOldActivity.getString(R.string.scan_device_bluetooth_permission_missing);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            manualScanDeviceOldActivity.Q(string);
            com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).j, false);
            com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).k, true);
        }
    }

    public ManualScanDeviceOldActivity() {
        super(0);
        p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        };
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.f28494n = new I2.b(lVar.b(C1621h0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$special$$inlined$viewModels$default$3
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
        this.f28495o = new I2.b(lVar.b(x0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new E9.a(24), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity$special$$inlined$viewModels$default$6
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
        this.f28496p = kotlin.d.b(new t(this, 3));
        this.f28497q = new N(this, 1);
        this.f28498r = kotlin.d.b(new t(this, 4));
        this.f28499s = Boolean.FALSE;
        this.x = new ArrayList();
        registerForActivityResult(new C0910d0(3), new com.reactnativecommunity.webview.i(this));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        K().f29282f.e(this, new C1571j(new C1574m(this, 0), 1));
        K().f29285i.e(this, new C1571j(new C1574m(this, 3), 1));
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        I();
        z().f1924a.setBackgroundResource(R.drawable.bg_device_page);
        A().setContentScrollEnabled(false);
        setTitle("");
        A().setTitleBarColorInt(0);
        A().setRightFirstIconRes(R.drawable.ic_uikit_help);
        A().setRightSecondIconRes(0);
        A().setOnRightFirstClickListener(new ViewOnClickListenerC1572k(this, 7));
        int i3 = 0;
        A().setOnBackClickListener(new ViewOnClickListenerC1572k(this, i3));
        ConstraintLayout constraintLayout = ((C0212o) B()).f1977a;
        kotlin.jvm.internal.h.f(constraintLayout, "getRoot(...)");
        E(constraintLayout);
        ((C0212o) B()).k.setOnInflateListener(new ViewStubOnInflateListenerC1573l(this, i3));
        ((C0212o) B()).j.setOnInflateListener(new ViewStubOnInflateListenerC1573l(this, 1));
        ((C0212o) B()).f1985l.setOnInflateListener(new ViewStubOnInflateListenerC1573l(this, 2));
        RecyclerView recyclerView = ((C0212o) B()).f1984i;
        recyclerView.setAdapter(this.f28497q);
        ((H9.f) this.f28498r.getValue()).attachToRecyclerView(recyclerView);
        ((C0212o) B()).f1991r.setOnClickListener(new ViewOnClickListenerC1572k(this, 1));
        F0.a.n(((C0212o) B()).f1986m, new C1574m(this, 4));
        ((C0212o) B()).f1990q.setOnClickListener(new ViewOnClickListenerC1572k(this, 2));
        F0.a.n(((C0212o) B()).f1978b, new C1574m(this, 1));
        getOnBackPressedDispatcher().a(this, new androidx.activity.G(this, 3));
    }

    @Override // com.ugreen.iot.base.k
    public final boolean G() {
        return false;
    }

    public final void H(boolean z10) {
        p0 p0Var = this.f28500t;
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

    public final p022b9.g I() {
        return (p022b9.g) this.f28496p.getValue();
    }

    public final C1621h0 J() {
        return (C1621h0) this.f28494n.getValue();
    }

    public final x0 K() {
        return (x0) this.f28495o.getValue();
    }

    public final void L() {
        ViewStub stubPermission = ((C0212o) B()).k;
        kotlin.jvm.internal.h.f(stubPermission, "stubPermission");
        com.ugreen.iot.base.t.d(stubPermission, false);
        ViewStub stubBluetoothOff = ((C0212o) B()).j;
        kotlin.jvm.internal.h.f(stubBluetoothOff, "stubBluetoothOff");
        com.ugreen.iot.base.t.d(stubBluetoothOff, false);
    }

    public final void M(int i3) {
        String string;
        p022b9.g gVarI = I();
        String name = gVarI != null ? gVarI.getName() : null;
        if (name == null) {
            name = "";
        }
        if (i3 == 0) {
            String string2 = getString(R.string.scan_device_scanning);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            O(string2);
            string = getString(R.string.scan_manual_find_device, name);
        } else {
            String string3 = getString(R.string.scan_device_found_count, Integer.valueOf(i3));
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            O(string3);
            string = getString(R.string.scan_manual_scanning_device, name);
        }
        kotlin.jvm.internal.h.d(string);
        P(string, false, null);
        T(i3);
    }

    public final void N() {
        String image;
        String name;
        com.ugreen.iot.ui.permission.g gVar = this.f28501u;
        if (gVar == null || gVar.b() != null) {
            com.ugreen.iot.ui.permission.f fVar = this.f28502v;
            if (fVar != null) {
                fVar.i();
                return;
            } else {
                kotlin.jvm.internal.h.n("blePermissionController");
                throw null;
            }
        }
        J().f29238b.d(Boolean.TRUE, "key_has_started_scan");
        x0 x0VarK = K();
        x0VarK.k.clear();
        ArrayList arrayList = x0VarK.j;
        arrayList.clear();
        x0VarK.f29284h.h(arrayList);
        x0 x0VarK2 = K();
        kotlin.jvm.internal.h.d(this.f28499s);
        String[] strArr = this.f28503y;
        if (strArr == null) {
            kotlin.jvm.internal.h.n("arrayDevName");
            throw null;
        }
        String[] strArr2 = this.f28504z;
        if (strArr2 == null) {
            kotlin.jvm.internal.h.n("arrayDevImage");
            throw null;
        }
        p022b9.g gVarI = I();
        String str = (gVarI == null || (name = gVarI.getName()) == null) ? "" : name;
        p022b9.g gVarI2 = I();
        String str2 = (gVarI2 == null || (image = gVarI2.getImage()) == null) ? "" : image;
        p022b9.g gVarI3 = I();
        x0VarK2.k(this, strArr, strArr2, str, str2, gVarI3 != null ? gVarI3.getSerialNo() : null, false, false);
    }

    public final void O(String str) {
        ((C0212o) B()).f1989p.setText(str);
    }

    public final void P(String str, boolean z10, p051dc.a aVar) {
        ((C0212o) B()).f1982g.setVisibility(0);
        ((C0212o) B()).f1980e.setVisibility(z10 ? 0 : 8);
        ((C0212o) B()).f1992s.setText(str);
        ((C0212o) B()).f1992s.setTextColor(getColor(z10 ? R.color.color_font_success : R.color.color_font_secondary));
        ((C0212o) B()).f1982g.setClickable(aVar != null);
        ((C0212o) B()).f1982g.setFocusable(aVar != null);
        ((C0212o) B()).f1982g.setOnClickListener(aVar == null ? null : new o(aVar, 0));
    }

    public final void Q(String str) {
        String string = getString(R.string.scan_device_stopped);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        O(string);
        P(str, false, null);
        ((FrameLayout) ((C0212o) B()).f1983h.f1384b).setVisibility(8);
        ((C0212o) B()).c.setVisibility(8);
        com.ugreen.iot.base.t.d(((C0212o) B()).f1985l, false);
        ((C0212o) B()).f1981f.setVisibility(8);
    }

    public final void R() {
        L();
        com.ugreen.iot.base.t.d(((C0212o) B()).f1985l, false);
        ((C0212o) B()).f1981f.setVisibility(8);
        List list = (List) K().f29285i.d();
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        M(list.size());
    }

    public final void S(p051dc.a aVar) {
        K().l();
        J().f29238b.d(Boolean.FALSE, "key_has_started_scan");
        aVar.invoke();
    }

    public final void T(int i3) {
        FrameLayout frameLayout = (FrameLayout) ((C0212o) B()).f1983h.f1384b;
        kotlin.jvm.internal.h.f(frameLayout, "getRoot(...)");
        frameLayout.setVisibility(i3 == 0 ? 0 : 8);
        ConstraintLayout flScanDev = ((C0212o) B()).c;
        kotlin.jvm.internal.h.f(flScanDev, "flScanDev");
        flScanDev.setVisibility(i3 > 0 ? 0 : 8);
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        Object objM708constructorimpl;
        boolean z10;
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        String str = (String) J().f29238b.b("key_last_dialog_reason");
        BleBlockReason bleBlockReason = null;
        if (str != null) {
            try {
                objM708constructorimpl = Result.m708constructorimpl(BleBlockReason.valueOf(str));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            bleBlockReason = (BleBlockReason) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
        }
        this.f28502v = new com.ugreen.iot.ui.permission.f(this, anonymousClass1, bleBlockReason, new C1574m(this, 5));
        String strL = l();
        if (strL != null && strL.length() != 0) {
            Object objFromJson = new Gson().fromJson(new JSONObject(strL).getJSONArray("localDevice").toString(), new q().getType());
            kotlin.jvm.internal.h.f(objFromJson, "fromJson(...)");
            List list = (List) objFromJson;
            this.x = list;
            int size = list.size();
            String[] strArr = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr[i3] = String.valueOf(((ProductsBean) this.x.get(i3)).getProductName());
            }
            this.f28503y = strArr;
            int size2 = this.x.size();
            String[] strArr2 = new String[size2];
            for (int i10 = 0; i10 < size2; i10++) {
                strArr2[i10] = String.valueOf(((ProductsBean) this.x.get(i10)).getImage());
            }
            this.f28504z = strArr2;
        }
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        int i11 = 1;
        if (kotlin.text.x.n0(strJ, "", false) || kotlin.text.x.n0(strJ2, "", false) || kotlin.text.x.n0(strJ3, "", false)) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
            z10 = false;
        } else {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            z10 = true;
        }
        this.f28499s = Boolean.valueOf(z10);
        p022b9.g gVarI = I();
        if (gVarI != null) {
            K().j(false, gVarI, new C1565d(this, i11));
        }
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        ((H9.f) this.f28498r.getValue()).attachToRecyclerView(null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onPause() {
        super.onPause();
        K().l();
        J().f29238b.d(Boolean.FALSE, "key_has_started_scan");
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.w = false;
        com.ugreen.iot.ui.permission.f fVar = this.f28502v;
        if (fVar != null) {
            fVar.start();
        } else {
            kotlin.jvm.internal.h.n("blePermissionController");
            throw null;
        }
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onStop() {
        super.onStop();
        J().f29238b.d(Boolean.FALSE, "key_has_started_scan");
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_manual_scan_device_old, (ViewGroup) null, false);
        int i3 = R.id.btnConnect;
        UButton uButton = (UButton) p095h3.d.t(R.id.btnConnect, viewInflate);
        if (uButton != null) {
            i3 = R.id.flScanDev;
            ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.flScanDev, viewInflate);
            if (constraintLayout != null) {
                i3 = R.id.ivNotFoundDevice;
                ImageView imageView = (ImageView) p095h3.d.t(R.id.ivNotFoundDevice, viewInflate);
                if (imageView != null) {
                    i3 = R.id.ivScanStatus;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivScanStatus, viewInflate);
                    if (appCompatImageView != null) {
                        i3 = R.id.llConfigTimeout;
                        LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.llConfigTimeout, viewInflate);
                        if (linearLayout != null) {
                            i3 = R.id.llScanStatus;
                            LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.llScanStatus, viewInflate);
                            if (linearLayout2 != null) {
                                i3 = R.id.lyScanAnim;
                                View viewT = p095h3.d.t(R.id.lyScanAnim, viewInflate);
                                if (viewT != null) {
                                    if (((LottieAnimationView) p095h3.d.t(R.id.lottieScanDevice, viewT)) == null) {
                                        throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(R.id.lottieScanDevice)));
                                    }
                                    Eb.g gVar = new Eb.g((FrameLayout) viewT, 2);
                                    i3 = R.id.rvScanDev;
                                    RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvScanDev, viewInflate);
                                    if (recyclerView != null) {
                                        i3 = R.id.stubBluetoothOff;
                                        ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.stubBluetoothOff, viewInflate);
                                        if (viewStub != null) {
                                            i3 = R.id.stubPermission;
                                            ViewStub viewStub2 = (ViewStub) p095h3.d.t(R.id.stubPermission, viewInflate);
                                            if (viewStub2 != null) {
                                                i3 = R.id.stubScanEmpty;
                                                ViewStub viewStub3 = (ViewStub) p095h3.d.t(R.id.stubScanEmpty, viewInflate);
                                                if (viewStub3 != null) {
                                                    i3 = R.id.tvFeedback;
                                                    CommonBtnView commonBtnView = (CommonBtnView) p095h3.d.t(R.id.tvFeedback, viewInflate);
                                                    if (commonBtnView != null) {
                                                        i3 = R.id.tvNotFoundDeviceDesc;
                                                        TextView textView = (TextView) p095h3.d.t(R.id.tvNotFoundDeviceDesc, viewInflate);
                                                        if (textView != null) {
                                                            i3 = R.id.tvNotFoundDeviceTitle;
                                                            TextView textView2 = (TextView) p095h3.d.t(R.id.tvNotFoundDeviceTitle, viewInflate);
                                                            if (textView2 != null) {
                                                                i3 = R.id.tvPageTitle;
                                                                TextView textView3 = (TextView) p095h3.d.t(R.id.tvPageTitle, viewInflate);
                                                                if (textView3 != null) {
                                                                    i3 = R.id.tvPairingGuide;
                                                                    TextView textView4 = (TextView) p095h3.d.t(R.id.tvPairingGuide, viewInflate);
                                                                    if (textView4 != null) {
                                                                        i3 = R.id.tvResearch;
                                                                        CommonBtnView commonBtnView2 = (CommonBtnView) p095h3.d.t(R.id.tvResearch, viewInflate);
                                                                        if (commonBtnView2 != null) {
                                                                            i3 = R.id.tvScanStatus;
                                                                            TextView textView5 = (TextView) p095h3.d.t(R.id.tvScanStatus, viewInflate);
                                                                            if (textView5 != null) {
                                                                                return new C0212o((ConstraintLayout) viewInflate, uButton, constraintLayout, imageView, appCompatImageView, linearLayout, linearLayout2, gVar, recyclerView, viewStub, viewStub2, viewStub3, commonBtnView, textView, textView2, textView3, textView4, commonBtnView2, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
