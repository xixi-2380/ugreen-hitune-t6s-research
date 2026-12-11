package com.ugreen.iot.ui.fragment.home;

import F9.F;
import android.app.Activity;
import android.app.Dialog;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import androidx.recyclerview.widget.K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.topstep.wearkit.base.connector.AutoReconnectMode;
import com.ugreen.aiaudio.vendor.sparkchain.B;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.EnvData;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1541e;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.adapter.C1549m;
import com.ugreen.iot.adapter.C1550n;
import com.ugreen.iot.adapter.G;
import com.ugreen.iot.base.CommonFragmentActivity;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.ui.dialog.w;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.U;
import com.ugreen.iot.ui.user.V;
import com.ugreen.iot.viewModel.C1619g0;
import com.ugreen.iot.viewModel.C1634s;
import com.ugreen.iot.viewModel.I;
import com.ugreen.iot.viewModel.MainTab;
import com.ugreen.iot.viewModel.T;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.DeviceInitInfoData;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.rnmodule.rn.ReactNativeEarActivity;
import com.ugreen.uikit.dialog.C1710i;
import com.ugreen.uikit.dialog.c0;
import com.ugreen.uikit.dialog.d0;
import com.ugreen.uikit.dialog.e0;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.webview.BuildConfig;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.u;
import kotlin.text.Regex;
import kotlin.text.x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ugreen/iot/ui/fragment/home/DevicesFragment;", "Lcom/ugreen/iot/ui/fragment/c;", "LF9/F;", "<init>", "()V", "Lcom/ugreen/common/c;", "event", "Lkotlin/m;", "onEvent", "(Lcom/ugreen/common/c;)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevicesFragment extends com.ugreen.iot.ui.fragment.c<F> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28730f = "DevicesFragment";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f28731g = kotlin.d.b(new e(this, 3));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I2.b f28732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I2.b f28733i;
    public final I2.b j;
    public G k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.foundation.lazy.staggeredgrid.n f28734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Dialog f28735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f28736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f28738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w f28739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f28741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f28742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f28743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.ugreen.common.j f28744v;

    public DevicesFragment() {
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(1);
        final p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.f28732h = new I2.b(lVar.b(com.ugreen.iot.viewModel.F.class), new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
            }
        });
        this.f28733i = new I2.b(lVar.b(C1619g0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.j = new I2.b(lVar.b(C1634s.class), new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.home.DevicesFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28741s = 1000;
        this.f28742t = 1001;
    }

    public static void B() {
        ContextWrapper contextWrapper;
        U uB;
        Intent intent;
        M mA = com.ugreen.iot.base.d.c.a();
        if (mA == null || mA.isFinishing() || mA.isDestroyed()) {
            mA = null;
        }
        if (mA == null) {
            contextWrapper = F0.a.f1568a;
            if (contextWrapper == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
        } else {
            contextWrapper = mA;
        }
        Intent intent2 = new Intent(contextWrapper, (Class<?>) LoginActivity.class);
        intent2.putExtra("login_flow_can_return_to_entry", true);
        intent2.putExtra("login_flow_open_mine", false);
        Activity activity = contextWrapper instanceof Activity ? (Activity) contextWrapper : null;
        if (activity == null || (intent = activity.getIntent()) == null || (uB = V.c(intent)) == null) {
            uB = V.b();
        }
        V.d(intent2, uB);
        if (mA == null) {
            intent2.addFlags(ClientDefaults.MAX_MSG_SIZE);
        }
        contextWrapper.startActivity(intent2);
    }

    public static final F q(DevicesFragment devicesFragment) {
        p015b1.a aVar = devicesFragment.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        return (F) aVar;
    }

    public final void A(DeviceBean deviceBean) {
        M mRequireActivity = requireActivity();
        kotlin.jvm.internal.h.e(mRequireActivity, "null cannot be cast to non-null type com.ugreen.iot.ui.MainActivity");
        Intent intentN = ((MainActivity) mRequireActivity).n();
        intentN.putExtra("type", deviceBean.getTypeName());
        intentN.putExtra("name", deviceBean.getName());
        intentN.putExtra("address", deviceBean.getMac());
        intentN.putExtra("classicState", deviceBean.getState());
        intentN.putExtra("productType", deviceBean.getType());
        startActivity(intentN);
    }

    public final void C(DeviceBean deviceBean) {
        boolean z10;
        String serialNo;
        String str = p128ja.k.f33531a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        Object obj = null;
        boolean zN = p128ja.k.n(contextRequireContext, deviceBean.getMac(), null);
        boolean zB = com.ugreen.iot.utils.c.b(deviceBean);
        String strJ = AbstractC1141j.i(this.c.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
        Type type = new m().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (Object obj2 : arrayList) {
            String productName = ((ProductsBean) obj2).getProductName();
            String typeName = deviceBean.getTypeName();
            if (typeName == null) {
                typeName = "";
            }
            if (kotlin.jvm.internal.h.b(productName, typeName)) {
                obj = obj2;
                break;
            }
        }
        ProductsBean productsBean = (ProductsBean) obj;
        String str2 = (productsBean == null || (serialNo = productsBean.getSerialNo()) == null) ? "" : serialNo;
        boolean requiresEncryption = deviceBean.getRequiresEncryption();
        String typeName2 = deviceBean.getTypeName();
        String str3 = typeName2 == null ? "" : typeName2;
        String mac = deviceBean.getMac();
        BluetoothConnectionState bluetoothConnectionState = zB ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        BluetoothConnectionState bluetoothConnectionState2 = zN ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        String name = deviceBean.getName();
        Integer deviceColor = deviceBean.getDeviceColor();
        CopyOnWriteArrayList copyOnWriteArrayList = x().k;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (kotlin.jvm.internal.h.b(((DeviceBean) it.next()).getMac(), deviceBean.getMac())) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        NativeInitialPropsData nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption, str3, mac, str2, null, null, bluetoothConnectionState, bluetoothConnectionState2, name, deviceColor, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
        E();
        if (p162m9.k.f35923d.a().a()) {
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext2, "requireContext(...)");
            int i3 = CommonFragmentActivity.f28337m;
            contextRequireContext2.startActivity(new Intent(contextRequireContext2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
            return;
        }
        int i10 = ReactNativeEarActivity.f29624e;
        M activity = getActivity();
        kotlin.jvm.internal.h.e(activity, "null cannot be cast to non-null type com.ugreen.iot.ui.MainActivity");
        F0.a.d0((MainActivity) activity, nativeInitialPropsData, "earbuds");
    }

    public final void D() {
        Dialog dialog = this.f28735m;
        if (dialog != null) {
            View view = this.f28736n;
            if (view != null) {
                view.animate().cancel();
                this.f28737o = true;
                view.animate().alpha(CropImageView.DEFAULT_ASPECT_RATIO).translationY(view.getHeight()).setDuration(300L).withEndAction(new b(dialog, this, 0)).start();
            } else {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                this.f28735m = null;
                this.f28736n = null;
                this.f28737o = false;
                this.f28738p = null;
            }
        }
    }

    public final void E() {
        com.th3rdwave.safeareacontext.g.s();
        com.ugreen.iot.utils.k kVar = com.ugreen.iot.utils.k.f29084a;
        c cVar = new c(this);
        int i3 = 1;
        p102ha.a.c(new com.ugreen.iot.utils.n(i3));
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar != null) {
            com.ugreen.iot.utils.j jVar = new com.ugreen.iot.utils.j();
            aVar.f4695e = null;
            aVar.f4695e = jVar;
        }
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar2 != null) {
            C1541e c1541e = new C1541e(cVar, 8);
            aVar2.f4699i = null;
            aVar2.f4699i = c1541e;
        }
        com.ugreen.aiisolate.c cVar2 = kotlin.reflect.full.a.f33916a;
        int i10 = 0;
        if (cVar2 == null || cVar2.f27486a.f29473q) {
            if (cVar2 != null && cVar2.f27486a.f29473q) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("BluetoothDataDispathUtil", "AI isolate registration resumed: released provider will be rebuilt");
            }
            EmptyList additionalFactories = EmptyList.INSTANCE;
            Map mapJ = E.J();
            Map mapJ2 = E.J();
            EmptySet additionalAgentAuthTypes = EmptySet.INSTANCE;
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            Context applicationContext = myApplication.getApplicationContext();
            kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
            com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
            kotlin.jvm.internal.h.g(additionalFactories, "additionalFactories");
            kotlin.jvm.internal.h.g(additionalAgentAuthTypes, "additionalAgentAuthTypes");
            com.ugreen.aiisolate.c cVar3 = kotlin.reflect.full.a.f33916a;
            if (!ve.a.f38001b || cVar3 == null || cVar3.f27486a.f29473q) {
                if (ve.a.f38001b || (cVar3 != null && cVar3.f27486a.f29473q)) {
                    try {
                        com.ugreen.aiisolate.c cVar4 = kotlin.reflect.full.a.f33916a;
                        if (cVar4 != null) {
                            cVar4.h();
                        }
                    } catch (Throwable unused) {
                    }
                    kotlin.reflect.full.a.f33916a = null;
                    com.ugreen.aiisolate.d.f27488b = null;
                    com.th3rdwave.safeareacontext.g.f26800g = null;
                    ve.a.f38001b = false;
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.i("AiIsolateChannelInit", "released provider detected: composition root will be rebuilt");
                }
                Context applicationContext2 = applicationContext.getApplicationContext();
                kotlin.jvm.internal.h.f(applicationContext2, "getApplicationContext(...)");
                kotlin.reflect.full.a.f33916a = new com.ugreen.aiisolate.c(applicationContext2, additionalFactories, mapJ, mapJ2, additionalAgentAuthTypes);
                com.th3rdwave.safeareacontext.g.f26800g = com.ugreen.aiisolate.d.f27487a;
                ve.a.f38001b = true;
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.i("AiIsolateChannelInit", "domestic AI isolate initialized, route=facade_vendor_session_sdk");
            } else {
                boolean z13 = com.ugreen.common.l.f27667a;
                Log.i("AiIsolateChannelInit", "already registered");
            }
        } else {
            boolean z14 = com.ugreen.common.l.f27667a;
            Log.i("BluetoothDataDispathUtil", "AI isolate registration skipped: provider already present");
        }
        d dVar = new d(this, i10);
        d dVar2 = new d(this, i3);
        e eVar = new e(this, i10);
        d dVar3 = new d(this, 2);
        com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(19);
        f fVar = new f(this, i10);
        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
        }
        S9.b bVar2 = com.th3rdwave.safeareacontext.g.f26797d;
        if (bVar2 != null) {
            B b10 = new B(dVar, 3);
            B b11 = new B(dVar2, 4);
            S8.a aVar3 = new S8.a(eVar, 15);
            B b12 = new B(dVar3, 5);
            B b13 = new B(bVar, 6);
            com.ugreen.iot.utils.i iVar = new com.ugreen.iot.utils.i(fVar, i3);
            bVar2.f4702a = b10;
            bVar2.f4703b = b11;
            bVar2.c = aVar3;
            bVar2.f4704d = b12;
            bVar2.f4705e = b13;
            bVar2.f4709i = iVar;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final String F(String str) {
        Map map = (Map) com.ugreen.common.a.f27541a.get("Earphone");
        if (map == null) {
            J("initUUID Earphone map is null, type: ".concat(str));
            return null;
        }
        Object obj = map.containsKey(str) ? map.get(str) : map.get("default");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 == null) {
            J("initUUID uuidMap is null, type: ".concat(str));
            return null;
        }
        Object obj2 = map2.get("SERVICE_ID");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null && !kotlin.text.q.N0(str2)) {
            return str2;
        }
        J("initUUID SERVICE_ID is null or blank, type: ".concat(str));
        return null;
    }

    public final void G(DeviceBean deviceBean) {
        String string = getString(R.string.rename);
        String name = deviceBean.getName();
        if (name == null) {
            name = "";
        }
        c0 c0VarC = e0.c(string, name, getString(R.string.enter_name), getString(R.string.dialog_changename_dev_tip_custom, 2, 30), new p119ic.i(2, 30, 1), getString(R.string.confirm));
        AbstractC0924k0 supportFragmentManager = requireActivity().getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        d0 d0Var = new d0(new C1710i(c0VarC, 1));
        d0Var.f29735f = new j(this, deviceBean, 1);
        d0Var.f29763a = new C1710i(d0Var, 2);
        c0VarC.G(supportFragmentManager, "UInputDialog", null, d0Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    public final void H(DeviceBean deviceBean) {
        p051dc.a hVar;
        w().f29265b.d(deviceBean.getMac(), "key_selected_device_mac");
        G g3 = this.k;
        if (g3 != null) {
            g3.c(deviceBean);
        }
        x().getClass();
        ArrayList<C1550n> arrayList = new ArrayList();
        arrayList.add(new C1550n("modify_name", R.drawable.edit_name_img, R.string.rename));
        Integer state = deviceBean.getState();
        if (state != null && state.intValue() == 1) {
            arrayList.add(new C1550n("disconnect", R.drawable.offline_device_img, R.string.disconnect));
        }
        arrayList.add(new C1550n(RequestParameters.SUBRESOURCE_DELETE, R.drawable.del_device_img, R.string.delete_device));
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (C1550n c1550n : arrayList) {
            String str = c1550n.f28310a;
            int i3 = c1550n.f28311b;
            String string = getString(c1550n.c);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            String str2 = c1550n.f28310a;
            int iHashCode = str2.hashCode();
            if (iHashCode != -1335458389) {
                if (iHashCode != -1091363088) {
                    if (iHashCode == 530405532 && str2.equals("disconnect")) {
                        hVar = new h(this, deviceBean, 4);
                    } else {
                        hVar = new E9.a(19);
                    }
                } else if (str2.equals("modify_name")) {
                    hVar = new h(this, deviceBean, 3);
                } else {
                    hVar = new E9.a(19);
                }
            } else if (str2.equals(RequestParameters.SUBRESOURCE_DELETE)) {
                hVar = new h(this, deviceBean, 0);
            } else {
                hVar = new E9.a(19);
            }
            arrayList2.add(new C1547k(i3, hVar, str, string));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() > 5) {
            arrayList2 = kotlin.collections.s.R0(kotlin.collections.s.Z0(arrayList2, 4), new C1547k(android.R.drawable.ic_menu_more, new p(this, arrayList2), "more", "更多"));
        }
        if (this.f28737o) {
            this.f28738p = arrayList2;
            return;
        }
        Dialog dialog = this.f28735m;
        View view = this.f28736n;
        if (dialog == null || !dialog.isShowing() || view == null) {
            K(arrayList2);
            return;
        }
        this.f28737o = true;
        this.f28738p = arrayList2;
        view.animate().cancel();
        view.animate().alpha(CropImageView.DEFAULT_ASPECT_RATIO).translationY(view.getHeight()).setDuration(200L).withEndAction(new b(dialog, this, 1)).start();
    }

    public final void I(int i3, String str, String str2, String str3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i3;
        if (i3 == this.f28742t) {
            Bundle bundle = new Bundle();
            bundle.putString("mac", str);
            bundle.putString("serviceUUID", str2);
            bundle.putString("characteristicUUID", str3);
            messageObtain.setData(bundle);
        } else {
            messageObtain.obj = str;
        }
        com.ugreen.common.j jVar = this.f28744v;
        if (jVar != null) {
            jVar.sendMessage(messageObtain);
        }
    }

    public final void J(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i(this.f28730f, str);
    }

    public final void K(ArrayList arrayList) {
        View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_device_actions, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rvDeviceActions);
        requireContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        recyclerView.setAdapter(new C1549m(contextRequireContext, arrayList));
        Dialog dialog = new Dialog(requireContext(), android.R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        dialog.setContentView(viewInflate);
        this.f28735m = dialog;
        this.f28736n = viewInflate;
        Window window = dialog.getWindow();
        if (window != null) {
            window.setType(1000);
            window.setFlags(40, 40);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            attributes.type = 1000;
            window.setAttributes(attributes);
        }
        dialog.show();
        viewInflate.post(new g(viewInflate, 0));
    }

    public final void L() {
        EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
        if (envData == null) {
            return;
        }
        String environmentKey = androidx.compose.foundation.text.o.o(envData.getCountryId(), "|", envData.getAppUrl());
        com.ugreen.iot.viewModel.F fV = v();
        kotlin.jvm.internal.h.g(environmentKey, "environmentKey");
        if (!fV.f29131o) {
            fV.f29131o = true;
            fV.f29130n = environmentKey;
            fV.m();
        } else {
            if (kotlin.jvm.internal.h.b(fV.f29130n, environmentKey)) {
                fV.m();
                return;
            }
            fV.f29130n = environmentKey;
            fV.j();
            fV.m();
            this.f28740r = false;
            w wVar = this.f28739q;
            if (wVar != null) {
                wVar.f28660h = E.J();
                wVar.c();
            }
        }
    }

    public final void M() {
        String str = com.ugreen.common.g.f27623C;
        MMKV mmkv = this.c;
        boolean zE = mmkv.e(str, true);
        if ((x().f29175s.f35163a.getValue() instanceof I) && getView() != null && isAdded() && getLifecycle().b().isAtLeast(Lifecycle$State.STARTED) && !isHidden() && ((C1619g0) this.f28733i.getValue()).j.getValue() == MainTab.Device && mmkv.e(str, true) && ((Boolean) v().f29126h.f35163a.getValue()).booleanValue()) {
            J5.e eVar = J5.d.f2913a;
            if (eVar.c() && eVar.b()) {
                MMKV mmkv2 = com.ugreen.common.utils.n.f27696a;
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                if (com.ugreen.common.utils.n.d(contextRequireContext)) {
                    if (this.f28740r) {
                        return;
                    }
                    com.ugreen.iot.viewModel.F fV = v();
                    fV.m();
                    com.ugreen.care.domain.device.setup.repo.a aVar = fV.f29134r;
                    if (aVar != null && fV.k && ((Boolean) fV.f29125g.getValue()).booleanValue() && !fV.f29128l) {
                        fV.f29128l = true;
                        fV.f29129m++;
                        fV.f29127i.clear();
                        fV.f29123e.k(EmptyList.INSTANCE);
                        ((com.ugreen.care.repo.device.setup.b) aVar).c(com.ugreen.iot.viewModel.F.f29119u);
                        return;
                    }
                    return;
                }
            }
        }
        if (!zE || !((Boolean) v().f29126h.f35163a.getValue()).booleanValue()) {
            v().l();
            w wVar = this.f28739q;
            if (wVar != null) {
                wVar.f28660h = E.J();
                wVar.c();
                return;
            }
            return;
        }
        com.ugreen.iot.viewModel.F fV2 = v();
        fV2.f29128l = false;
        fV2.f29129m++;
        com.ugreen.care.domain.device.setup.repo.a aVar2 = fV2.f29134r;
        if (aVar2 != null) {
            ((com.ugreen.care.repo.device.setup.b) aVar2).d();
        }
        w wVar2 = this.f28739q;
        if (wVar2 != null) {
            wVar2.c();
        }
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home_devices, viewGroup, false);
        int i3 = R.id.btnAddDevice;
        UButton uButton = (UButton) p095h3.d.t(R.id.btnAddDevice, viewInflate);
        if (uButton != null) {
            i3 = R.id.clTitle;
            ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.clTitle, viewInflate);
            if (constraintLayout != null) {
                i3 = R.id.clTitle_edit;
                if (((ConstraintLayout) p095h3.d.t(R.id.clTitle_edit, viewInflate)) != null) {
                    i3 = R.id.ivAddDevice;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivAddDevice, viewInflate);
                    if (appCompatImageView != null) {
                        i3 = R.id.ivConfirmEdit;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) p095h3.d.t(R.id.ivConfirmEdit, viewInflate);
                        if (appCompatImageView2 != null) {
                            i3 = R.id.llEmptyDevice;
                            LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.llEmptyDevice, viewInflate);
                            if (linearLayout != null) {
                                i3 = R.id.rvDevices;
                                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvDevices, viewInflate);
                                if (recyclerView != null) {
                                    i3 = R.id.tvDeviceName;
                                    TextView textView = (TextView) p095h3.d.t(R.id.tvDeviceName, viewInflate);
                                    if (textView != null) {
                                        i3 = R.id.tvDevicesName;
                                        TextView textView2 = (TextView) p095h3.d.t(R.id.tvDevicesName, viewInflate);
                                        if (textView2 != null) {
                                            i3 = R.id.tvEmptyDevice;
                                            TextView textView3 = (TextView) p095h3.d.t(R.id.tvEmptyDevice, viewInflate);
                                            if (textView3 != null) {
                                                i3 = R.id.tvTitleEdit;
                                                TextView textView4 = (TextView) p095h3.d.t(R.id.tvTitleEdit, viewInflate);
                                                if (textView4 != null) {
                                                    return new F((ConstraintLayout) viewInflate, uButton, constraintLayout, appCompatImageView, appCompatImageView2, linearLayout, recyclerView, textView, textView2, textView3, textView4);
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

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        com.ugreen.iot.ui.fragment.c.i(this, ((C1619g0) this.f28733i.getValue()).j, new DevicesFragment$initObserver$1(this, null));
        com.ugreen.iot.ui.fragment.c.i(this, x().f29175s, new DevicesFragment$initObserver$2(this, null));
        com.ugreen.iot.ui.fragment.c.i(this, p087g9.c.f30625a.e().d(), new DevicesFragment$initObserver$3(this, null));
        com.ugreen.iot.ui.fragment.c.i(this, v().f29126h, new DevicesFragment$initObserver$4(this, null));
        D.A(A.h(this), null, null, new DevicesFragment$initObserver$5(this, null), 3);
        x().j.e(this, new C1571j(new i(this, 2), 2));
        D.A(A.h(this), null, null, new DevicesFragment$initObserver$7(this, null), 3);
        com.ugreen.iot.ui.fragment.c.i(this, v().f29124f, new DevicesFragment$initObserver$8(this, null));
        x().f29173q.e(this, new C1571j(new i(this, 11), 2));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void n() {
        AbstractC0924k0 supportFragmentManager = requireActivity().getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        M mRequireActivity = requireActivity();
        kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity(...)");
        Resources resources = getResources();
        kotlin.jvm.internal.h.f(resources, "getResources(...)");
        int i3 = 3;
        this.f28739q = new w(supportFragmentManager, mRequireActivity, resources, new DevicesFragment$initView$1(this), new i(this, i3));
        T.J(x());
        M mRequireActivity2 = requireActivity();
        kotlin.jvm.internal.h.f(mRequireActivity2, "requireActivity(...)");
        int i10 = 0;
        int i11 = 1;
        this.k = new G(mRequireActivity2, new i(this, 6), new i(this, i10), new i(this, i11));
        p015b1.a aVar = this.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        RecyclerView recyclerView = ((F) aVar).f1804g;
        requireActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        p015b1.a aVar2 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar2);
        com.ugreen.common.utils.g.j(((F) aVar2).f1804g, k(12), 6);
        p015b1.a aVar3 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar3);
        ((F) aVar3).f1804g.setAdapter(this.k);
        p015b1.a aVar4 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar4);
        ((F) aVar4).f1804g.addOnScrollListener(new o(this));
        G g3 = this.k;
        if (g3 != null) {
            p015b1.a aVar5 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar5);
            this.f28734l = new androidx.compose.foundation.lazy.staggeredgrid.n(((F) aVar5).f1804g, g3, new i(this, 9));
        }
        p015b1.a aVar6 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar6);
        ((F) aVar6).f1800b.setTextAppearance(R.style.text_body_1_regular);
        a aVar7 = new a(this, i11);
        p015b1.a aVar8 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar8);
        ((F) aVar8).f1801d.setOnClickListener(aVar7);
        p015b1.a aVar9 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar9);
        ((F) aVar9).f1800b.setOnClickListener(aVar7);
        p015b1.a aVar10 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar10);
        ((F) aVar10).f1802e.setOnClickListener(new a(this, i10));
        if (w().i()) {
            w().f29265b.d(Boolean.TRUE, "key_is_edit_mode");
            G g10 = this.k;
            if (g10 != null) {
                g10.b(true);
            }
            p015b1.a aVar11 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar11);
            ((F) aVar11).k.setVisibility(0);
            p015b1.a aVar12 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar12);
            ((F) aVar12).f1802e.setVisibility(0);
            p015b1.a aVar13 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar13);
            ((F) aVar13).f1801d.setVisibility(8);
            p015b1.a aVar14 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar14);
            ((F) aVar14).f1805h.setVisibility(8);
            p015b1.a aVar15 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar15);
            ((F) aVar15).f1806i.setVisibility(8);
            androidx.compose.foundation.lazy.staggeredgrid.n nVar = this.f28734l;
            if (nVar != null) {
                nVar.f9044a = true;
                K k = (K) nVar.f9047e;
                if (k != null) {
                    k.a((RecyclerView) nVar.f9045b);
                }
            }
        }
        D.A(A.h(this), null, null, new DevicesFragment$initView$4(this, null), 3);
        x().t();
        Looper mainLooper = requireContext().getMainLooper();
        kotlin.jvm.internal.h.f(mainLooper, "getMainLooper(...)");
        this.f28744v = new com.ugreen.common.j(mainLooper, this, new d(this, i3));
        Context applicationContext = requireContext().getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (com.bumptech.glide.d.f19270i == null || com.bumptech.glide.d.j == null) {
            try {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("FatFileHelper", "start initJlSdkPlugin...");
                kotlin.jvm.internal.h.d(applicationContext2);
                Context applicationContext3 = applicationContext2.getApplicationContext();
                kotlin.jvm.internal.h.g(applicationContext3, "<set-?>");
                com.bumptech.glide.e.c = applicationContext3;
                if (com.bumptech.glide.d.f19270i == null) {
                    com.ugreen.unisdk.h6magic.utlis.a.f29935f = false;
                    com.bumptech.glide.d.f19270i = new p185oa.b(applicationContext2);
                }
                if (com.bumptech.glide.d.j == null) {
                    p185oa.b bVar = com.bumptech.glide.d.f19270i;
                    kotlin.jvm.internal.h.d(bVar);
                    com.bumptech.glide.d.j = new com.ugreen.unisdk.h6magic.jl.operate.c(bVar);
                }
                Log.e("FatFileHelper", "initJlSdkPlugin success");
            } catch (Throwable th) {
                if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                    throw th;
                }
                String log = "initJlSdkPlugin failed: " + th.getMessage();
                kotlin.jvm.internal.h.g(log, "log");
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.e("FatFileHelper", log);
            }
        } else {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", "skip initJlSdkPlugin, already initialized");
        }
        AbstractC0960s lifecycle = getViewLifecycleOwner().getLifecycle();
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.h.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C0963v c0963vH = A.h(viewLifecycleOwner);
        kotlin.jvm.internal.h.g(lifecycle, "lifecycle");
        com.ugreen.unisdk.h6magic.utlis.a.j = c0963vH;
        lifecycle.a(new com.ugreen.unisdk.h6magic.utlis.j(c0963vH, lifecycle, i10));
        kotlin.jvm.internal.h.f(requireContext(), "requireContext(...)");
        this.c.j("userId", "");
        Log.i("AiIsolateChannelInit", "legacy JoyGem preload ignored: owner=vendor_runtime");
        com.ugreen.iot.utils.k kVar = com.ugreen.iot.utils.k.f29084a;
        AbstractC0960s lifecycle2 = getViewLifecycleOwner().getLifecycle();
        d dVar = new d(this, 4);
        kotlin.jvm.internal.h.g(lifecycle2, "lifecycle");
        int i12 = 2;
        B b10 = new B(dVar, i12);
        p102ha.a.b();
        int iIdentityHashCode = System.identityHashCode(b10);
        LinkedList linkedList = p102ha.a.f30827g;
        p102ha.a.g("onBLEConnectionState: " + iIdentityHashCode + ",size:" + linkedList.size());
        linkedList.push(b10);
        lifecycle2.a(new com.ugreen.unisdk.h6magic.utlis.j(b10, lifecycle2, i11));
        AbstractC0960s lifecycle3 = getViewLifecycleOwner().getLifecycle();
        i iVar = new i(this, 7);
        f fVar = new f(this, i11);
        kotlin.jvm.internal.h.g(lifecycle3, "lifecycle");
        String str = p128ja.k.f33531a;
        K5.d dVar2 = new K5.d(iVar, 23);
        com.ugreen.iot.utils.i iVar2 = new com.ugreen.iot.utils.i(fVar, i10);
        p128ja.a aVar16 = p128ja.k.f33532b;
        if (aVar16 != null) {
            LinkedList linkedList2 = aVar16.f33507g;
            linkedList2.push(dVar2);
            aVar16.c.push(iVar2);
            p128ja.k.p("addBluetoothListener: state size=" + linkedList2.size());
        }
        lifecycle3.a(new p128ja.h(lifecycle3, dVar2, iVar2));
        i iVar3 = new i(this, 5);
        e eVar = new e(this, i12);
        e eVar2 = new e(this, i11);
        if (com.th3rdwave.safeareacontext.g.f26798e == null) {
            com.th3rdwave.safeareacontext.g.f26798e = new He.d();
        }
        He.d dVar3 = com.th3rdwave.safeareacontext.g.f26798e;
        if (dVar3 != null) {
            K5.d dVar4 = new K5.d(iVar3, 24);
            S8.a aVar17 = new S8.a(eVar, 13);
            S8.a aVar18 = new S8.a(eVar2, 14);
            dVar3.f2552a = dVar4;
            dVar3.f2553b = aVar17;
            dVar3.c = aVar18;
        }
    }

    @Override // androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        we.d.b().i(this);
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        we.d.b().k(this);
    }

    @Override // com.ugreen.iot.ui.fragment.c, androidx.fragment.app.H
    public final void onDestroyView() {
        v().l();
        w wVar = this.f28739q;
        if (wVar != null) {
            wVar.f28660h = E.J();
            wVar.c();
        }
        this.f28739q = null;
        super.onDestroyView();
    }

    @we.j(threadMode = ThreadMode.MAIN)
    public final void onEvent(com.ugreen.common.c event) {
        BluetoothDevice bluetoothDevice;
        Object next;
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(event, "event");
        Map map = event.f27560b;
        String str = event.f27559a;
        if (str.equals("add_bind_dev")) {
            x().t();
            return;
        }
        if (str.equals("intent_to_login")) {
            B();
            return;
        }
        if (str.equals("con_class")) {
            Object obj = map != null ? map.get("mac") : null;
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null) {
                return;
            }
            com.ugreen.track.d.h(str2);
            String str3 = p128ja.k.f33531a;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            p128ja.k.e(contextRequireContext, str2);
            return;
        }
        boolean z10 = false;
        if (str.equals("dis_class")) {
            kotlin.jvm.internal.h.d(map);
            Object obj2 = map.get("mac");
            kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj2;
            t(str4);
            x().r(str4);
            x().p(0, str4);
            return;
        }
        if (str.equals("connect_success")) {
            kotlin.jvm.internal.h.d(map);
            Object obj3 = map.get("mac");
            kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.String");
            x().p(1, (String) obj3);
            return;
        }
        if (str.equals("con_ble")) {
            kotlin.jvm.internal.h.d(map);
            Object obj4 = map.get("mac");
            kotlin.jvm.internal.h.e(obj4, "null cannot be cast to non-null type kotlin.String");
            Object obj5 = map.get("sUUID");
            kotlin.jvm.internal.h.e(obj5, "null cannot be cast to non-null type kotlin.String");
            Object obj6 = map.get("nUUID");
            kotlin.jvm.internal.h.e(obj6, "null cannot be cast to non-null type kotlin.String");
            I(this.f28742t, (String) obj4, (String) obj5, (String) obj6);
            return;
        }
        if (str.equals("dis_ble")) {
            kotlin.jvm.internal.h.d(map);
            Object obj7 = map.get("mac");
            kotlin.jvm.internal.h.e(obj7, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj7;
            try {
                p102ha.a.a(str5);
                objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                J("EventApi.DIS_BLE disconnect error: " + thM711exceptionOrNullimpl.getMessage());
            }
            J("EventApi.DIS_BLE mac: ".concat(str5));
            T tX = x();
            Object obj8 = map.get("mac");
            kotlin.jvm.internal.h.e(obj8, "null cannot be cast to non-null type kotlin.String");
            tX.r((String) obj8);
            T tX2 = x();
            Object obj9 = map.get("mac");
            kotlin.jvm.internal.h.e(obj9, "null cannot be cast to non-null type kotlin.String");
            tX2.p(0, (String) obj9);
            return;
        }
        if (str.equals("device_rename")) {
            kotlin.jvm.internal.h.d(map);
            Object obj10 = map.get("mac");
            kotlin.jvm.internal.h.e(obj10, "null cannot be cast to non-null type kotlin.String");
            Object obj11 = map.get("name");
            kotlin.jvm.internal.h.e(obj11, "null cannot be cast to non-null type kotlin.String");
            x().o((String) obj10, (String) obj11);
            return;
        }
        if (str.equals("device_delete")) {
            kotlin.jvm.internal.h.d(map);
            Object obj12 = map.get("mac");
            kotlin.jvm.internal.h.e(obj12, "null cannot be cast to non-null type kotlin.String");
            Object obj13 = map.get("deviceName");
            kotlin.jvm.internal.h.e(obj13, "null cannot be cast to non-null type kotlin.String");
            r((String) obj13, (String) obj12);
            return;
        }
        boolean zEquals = str.equals("box_mac");
        w2.c cVar = com.ugreen.common.h.f27662b;
        if (!zEquals) {
            if (!str.equals("box_dis")) {
                if (!str.equals("add_joy")) {
                    if (str.equals("GO_TO_RN_ACTIVITY")) {
                        E();
                        return;
                    }
                    return;
                }
                MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), "cur_info");
                String strJ = mmkvB.j("userId", "");
                String strJ2 = mmkvB.j("token", "");
                String strJ3 = mmkvB.j(ak.f23976a, "");
                if (x.n0(strJ, "", false) || x.n0(strJ2, "", false) || x.n0(strJ3, "", false)) {
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.i("isLoginApp", "isLoginApp false");
                } else {
                    boolean z12 = com.ugreen.common.l.f27667a;
                    Log.i("isLoginApp", "isLoginApp true");
                    z10 = true;
                }
                if (!z10) {
                    J("未登陆,不鉴权...");
                    return;
                }
                com.ugreen.common.j jVar = this.f28744v;
                if (jVar != null) {
                    jVar.postDelayed(new g(event, 1), 1000L);
                    return;
                }
                return;
            }
            kotlin.jvm.internal.h.d(map);
            Object obj14 = map.get("boxmac");
            kotlin.jvm.internal.h.e(obj14, "null cannot be cast to non-null type kotlin.String");
            String log = "disConnectMagic address: ".concat((String) obj14);
            kotlin.jvm.internal.h.g(log, "log");
            boolean z13 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log);
            com.ugreen.unisdk.h6magic.utlis.a.f29932b = null;
            com.ugreen.unisdk.h6magic.utlis.a.c = null;
            com.ugreen.unisdk.h6magic.utlis.a.f29933d = null;
            com.ugreen.unisdk.h6magic.utlis.a.f29934e = null;
            p185oa.b bVar = com.bumptech.glide.d.f19270i;
            if (bVar != null && (bluetoothDevice = bVar.f36303d) != null) {
                p185oa.b.b("disconnectDevice : " + bluetoothDevice.getAddress());
                p199pa.d.e().d(bVar.f36303d);
            }
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar);
            }
            com.ugreen.fitcloudsdk.j jVar2 = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar2);
            try {
                jVar2.f28218a.b().f14163f.f(new L8.f(true, 0));
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        kotlin.jvm.internal.h.d(map);
        Object obj15 = map.get("mac");
        kotlin.jvm.internal.h.e(obj15, "null cannot be cast to non-null type kotlin.String");
        String str6 = (String) obj15;
        Object obj16 = map.get("boxmac");
        kotlin.jvm.internal.h.e(obj16, "null cannot be cast to non-null type kotlin.String");
        String str7 = (String) obj16;
        Object obj17 = map.get("zhongke");
        kotlin.jvm.internal.h.e(obj17, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj17).booleanValue();
        T tX3 = x();
        tX3.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = tX3.k;
        Iterator it = copyOnWriteArrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.h.b(((DeviceBean) next).getMac(), str6));
        DeviceBean deviceBean = (DeviceBean) next;
        if (deviceBean != null) {
            deviceBean.setBoxmac(str7);
            AbstractC1141j.i(tX3.f29237d.i(ak.f23976a), "-info", cVar.q()).m(com.ugreen.common.g.f27661z, new Gson().toJson(copyOnWriteArrayList));
            tX3.f29167i.h(copyOnWriteArrayList);
        }
        if (zBooleanValue) {
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar2 = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar2);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar2);
            }
            com.ugreen.fitcloudsdk.j jVar3 = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar3);
            p034c8.f fVar3 = jVar3.f28218a;
            try {
                fVar3.b().j.f11431a = true;
                p034c8.e eVarB = fVar3.b();
                AutoReconnectMode mode = AutoReconnectMode.BALANCED;
                eVarB.getClass();
                kotlin.jvm.internal.h.g(mode, "mode");
                M8.j jVar4 = eVarB.f14163f;
                jVar4.getClass();
                jVar4.j = mode;
                fVar3.b().d(str7);
            } catch (Exception e11) {
                android.util.Log.d("FitCloudModule", "扫描设备错误：" + e11);
            }
        } else {
            com.ugreen.common.dbmigr.e eVar = new com.ugreen.common.dbmigr.e(14);
            String log2 = "connectMagic address: " + str7 + "  jlSdkPlugin is null: " + (com.bumptech.glide.d.f19270i == null);
            kotlin.jvm.internal.h.g(log2, "log");
            boolean z14 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log2);
            if (com.ugreen.unisdk.h6magic.utlis.a.f29936g != null) {
                com.ugreen.unisdk.h6magic.utlis.a.f29936g = null;
            }
            com.ugreen.unisdk.h6magic.utlis.a.f29936g = eVar;
            p185oa.b bVar2 = com.bumptech.glide.d.f19270i;
            if (bVar2 != null) {
                p185oa.b.b("connectDevice bleAddress: ".concat(str7));
                if (bVar2.f36304e != null) {
                    bVar2.f36304e = null;
                }
                bVar2.f36304e = com.ugreen.unisdk.h6magic.utlis.a.k;
                p185oa.b.b("setBluetoothConnectListener...");
                p199pa.d dVarE = p199pa.d.e();
                p185oa.a aVar = bVar2.f36307h;
                ArrayList arrayList = (ArrayList) dVarE.f37157d.f793b;
                if (aVar != null && !arrayList.contains(aVar)) {
                    arrayList.add(aVar);
                }
                p199pa.d dVarE2 = p199pa.d.e();
                if (!dVarE2.f37156b.isConnecting()) {
                    BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(com.bumptech.glide.e.c, str7);
                    if (remoteDevice == null ? false : p199pa.d.e().f37156b.isConnectedDevice(remoteDevice)) {
                        p185oa.b.b("bleAddress : " + str7 + ", device is connected...");
                    } else {
                        bVar2.f36305f = str7;
                        p185oa.b.b("开启杰理 sdk log打印");
                        JL_Log.configureLog(bVar2.f36301a, true, false);
                        bVar2.a(str7);
                    }
                } else if (str7.equals(bVar2.f36305f)) {
                    bVar2.f36306g = false;
                    p185oa.b.b("device mac ==");
                } else {
                    p185oa.b.b("last device connecting... bleAddress: ".concat(str7));
                    bVar2.f36306g = true;
                    bVar2.f36305f = str7;
                    dVarE2.d(dVarE2.f37156b.getConnectingDevice());
                }
            }
        }
        J("isZhongke: " + zBooleanValue);
    }

    @Override // androidx.fragment.app.H
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        M();
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        v().l();
        w wVar = this.f28739q;
        if (wVar != null) {
            wVar.c();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() throws JSONException {
        boolean z10;
        Object next;
        super.onResume();
        MMKV mmkv = this.c;
        String str = com.ugreen.common.g.f27624D;
        w2.c cVar = com.ugreen.common.h.f27662b;
        MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (x.n0(strJ, "", false) || x.n0(strJ2, "", false) || x.n0(strJ3, "", false)) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
            z10 = false;
        } else {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            z10 = true;
        }
        mmkv.n(str, !z10);
        this.c.n(com.ugreen.common.g.f27625E, false);
        this.c.n(com.ugreen.common.g.f27626F, false);
        this.c.n(com.ugreen.common.g.f27627G, false);
        if (ve.a.f38001b) {
            try {
                com.ugreen.aiisolate.c cVar2 = kotlin.reflect.full.a.f33916a;
                if (cVar2 != null) {
                    cVar2.h();
                }
            } catch (Throwable unused) {
            }
            kotlin.reflect.full.a.f33916a = null;
            com.ugreen.aiisolate.d.f27488b = null;
            com.th3rdwave.safeareacontext.g.f26800g = null;
            ve.a.f38001b = false;
            boolean z13 = com.ugreen.common.l.f27667a;
            Log.i("AiIsolateChannelInit", "domestic AI isolate released");
        }
        L();
        M();
        this.c.j("pic", "");
        MMKV mmkv2 = com.ugreen.common.utils.n.f27696a;
        M mRequireActivity = requireActivity();
        kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity(...)");
        if (com.ugreen.common.utils.n.d(mRequireActivity)) {
            T tX = x();
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            tX.E(contextRequireContext);
        }
        MMKV mmkv3 = this.c;
        if (mmkv3.e(com.ugreen.common.g.f27621A, false)) {
            new ArrayList();
            M activity = getActivity();
            kotlin.jvm.internal.h.e(activity, "null cannot be cast to non-null type com.ugreen.iot.ui.MainActivity");
            String strL = ((MainActivity) activity).l();
            if (strL != null && strL.length() != 0) {
                Object objFromJson = new Gson().fromJson(new JSONObject(strL).getJSONArray("localDevice").toString(), new k().getType());
                kotlin.jvm.internal.h.f(objFromJson, "fromJson(...)");
                List list = (List) objFromJson;
                T tX2 = x();
                tX2.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = tX2.k;
                Iterator it = copyOnWriteArrayList.iterator();
                kotlin.jvm.internal.h.f(it, "iterator(...)");
                while (it.hasNext()) {
                    DeviceBean deviceBean = (DeviceBean) it.next();
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!kotlin.jvm.internal.h.b(((ProductsBean) next).getProductName(), deviceBean.getTypeName()));
                    ProductsBean productsBean = (ProductsBean) next;
                    deviceBean.setImageSrc(productsBean != null ? productsBean.getImage() : null);
                }
                tX2.f29167i.h(copyOnWriteArrayList);
            }
            mmkv3.n(com.ugreen.common.g.f27621A, false);
        }
        MMKV mmkvI = AbstractC1141j.i(x().f29237d.i(ak.f23976a), "-info", cVar.q());
        mmkvI.i(com.ugreen.common.g.f27642b);
        mmkvI.i(com.ugreen.common.g.f27646g);
        mmkvI.i(com.ugreen.common.g.f27649l);
        mmkvI.i(com.ugreen.common.g.f27654q);
        mmkvI.g(com.ugreen.common.g.f27643d);
        mmkvI.g(com.ugreen.common.g.f27648i);
        mmkvI.g(com.ugreen.common.g.f27651n);
        mmkvI.g(com.ugreen.common.g.f27656s);
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        this.f28740r = false;
        M();
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        v().l();
        w wVar = this.f28739q;
        if (wVar != null) {
            wVar.c();
        }
        super.onStop();
    }

    public final void r(String deviceName, String mac) {
        String str;
        T tX = x();
        CopyOnWriteArrayList copyOnWriteArrayList = tX.k;
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        kotlin.jvm.internal.h.g(mac, "mac");
        MMKV mmkv = tX.f29237d;
        String strI = mmkv.i(ak.f23976a);
        w2.c cVar = com.ugreen.common.h.f27662b;
        MMKV mmkvI = AbstractC1141j.i(strI, "-info", cVar.q());
        String strI2 = mmkv.i("userId");
        if (strI2 == null || strI2.length() == 0) {
            strI2 = "";
        }
        if (com.ugreen.common.a.f27546g.contains(deviceName)) {
            str = "Speaker";
        } else {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.w("ReactNativeBundleMapper", "无法匹配到设备，默认使用 耳机 bundle");
            str = "Headphones";
        }
        int i3 = 3;
        MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), new Regex("[/:*?\"<>|\\\\]").replace(str, new com.ugreen.iot.viewModel.B(i3)) + ":" + new Regex("[/:*?\"<>|\\\\]").replace(strI2, new com.ugreen.iot.viewModel.B(i3)) + ":" + new Regex("[/:*?\"<>|\\\\]").replace(mac, new com.ugreen.iot.viewModel.B(i3)));
        mmkvB.clearAll();
        mmkvB.b();
        com.ugreen.iot.utils.k kVar = com.ugreen.iot.utils.k.f29084a;
        com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
        com.ugreen.iot.utils.o.g().getClass();
        AbstractC1141j.i(com.ugreen.common.h.b(cVar.q(), "cur_info").i(ak.f23976a), "-info", cVar.q()).m(com.ugreen.common.g.f27637Q + "-" + mac, "");
        Iterator it = copyOnWriteArrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            int i11 = i10 + 1;
            if (kotlin.jvm.internal.h.b(((DeviceBean) it.next()).getMac(), mac)) {
                break;
            } else {
                i10 = i11;
            }
        }
        if (i10 != -1) {
            copyOnWriteArrayList.remove(i10);
        }
        mmkvI.m(com.ugreen.common.g.f27661z, new Gson().toJson(copyOnWriteArrayList));
        tX.f29167i.h(copyOnWriteArrayList);
        com.ugreen.track.d.t(mac);
        t(mac);
        s(mac);
        LinkedHashMap linkedHashMap = com.ugreen.iot.ui.map.d.f28812b;
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("DeviceLocationManager", "clearLocation, deviceName=" + deviceName + ", mac=" + mac);
        try {
            String strConcat = com.ugreen.iot.ui.map.d.b().concat("_");
            MMKV mmkvD = com.ugreen.iot.ui.map.d.d();
            if (!kotlin.text.q.N0(deviceName)) {
                String strA = com.ugreen.iot.ui.map.d.a(deviceName, mac);
                linkedHashMap.remove(strA);
                mmkvD.q(strA);
            }
            if (kotlin.text.q.N0(mac)) {
                return;
            }
            String strConcat2 = "_".concat(mac);
            Set setKeySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String str2 = (String) obj;
                if (x.v0(str2, strConcat, false) && x.m0(str2, strConcat2, false)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashMap.remove((String) it2.next());
            }
            String[] strArrA = mmkvD.a();
            if (strArrA != null) {
                for (String str3 : strArrA) {
                    kotlin.jvm.internal.h.d(str3);
                    if (x.v0(str3, strConcat, false) && x.m0(str3, strConcat2, false)) {
                        mmkvD.q(str3);
                    }
                }
            }
        } catch (Exception e10) {
            boolean z12 = com.ugreen.common.l.f27667a;
            StringBuilder sbO = androidx.media3.common.d.o("clear DeviceLocationEntry from MMKV failed, deviceName=", deviceName, ", mac=", mac, ", e=");
            sbO.append(e10);
            Log.i("DeviceLocationManager", sbO.toString());
        }
    }

    public final void s(String str) {
        Object objM708constructorimpl;
        J("disConnectBle disconnect mac: " + str);
        try {
            UUID uuid = p102ha.a.f30822a;
            if (str == null) {
                str = "";
            }
            p102ha.a.a(str);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            J("disConnectBle disconnect error: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    public final void t(String str) {
        He.d dVar;
        String str2 = p128ja.k.f33531a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        if (str == null) {
            str = "";
        }
        p128ja.k.h(contextRequireContext, str);
        V8.b bVar = J.c.f2842f;
        if (bVar == null || (dVar = bVar.f5357b) == null) {
            return;
        }
        String address = ((BluetoothDevice) dVar.f2552a).getAddress();
        kotlin.jvm.internal.h.f(address, "getAddress(...)");
        J.c.s(address, (String) dVar.f2553b);
    }

    public final String u(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        J("getDeviceName mac: " + str);
        G g3 = this.k;
        Iterator it = (g3 == null || (copyOnWriteArrayList = g3.f27552a) == null) ? null : copyOnWriteArrayList.iterator();
        while (it != null && it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.h.e(next, "null cannot be cast to non-null type com.ugreen.data.DeviceBean");
            DeviceBean deviceBean = (DeviceBean) next;
            if (kotlin.jvm.internal.h.b(deviceBean.getMac(), str)) {
                J("getDeviceName deviceBean.typeName: " + deviceBean.getTypeName());
                String typeName = deviceBean.getTypeName();
                return typeName == null ? "" : typeName;
            }
        }
        J("getDeviceName mac: " + str + ", 没有找到此设备...");
        return "";
    }

    public final com.ugreen.iot.viewModel.F v() {
        return (com.ugreen.iot.viewModel.F) this.f28732h.getValue();
    }

    public final C1634s w() {
        return (C1634s) this.j.getValue();
    }

    public final T x() {
        return (T) this.f28731g.getValue();
    }

    public final void y(String str) {
        String strU = u(str);
        J("gotoConnectDevice2 mac: " + str + ", name: " + strU);
        if (strU.length() == 0) {
            return;
        }
        this.f28743u = 0;
        ArrayList arrayList = com.ugreen.common.a.f27545f;
        if (arrayList.contains(strU)) {
            com.ugreen.track.d.d(str);
        } else {
            com.ugreen.track.d.f(str);
        }
        if (!arrayList.contains(strU)) {
            z(str);
            return;
        }
        I(this.f28742t, str, p102ha.a.c, p102ha.a.f30824d);
    }

    public final void z(String mac) {
        J("startClassicSocket spp mac: " + mac);
        String strU = u(mac);
        if (strU.length() == 0) {
            J("gotoConnectSpp device name is empty, skip connect. mac: " + mac);
            return;
        }
        String strF = F(strU);
        if (strF == null || strF.length() == 0) {
            J("gotoConnectSpp uuid is null or empty, skip connect. name: " + strU + ", mac: " + mac);
            return;
        }
        kotlin.jvm.internal.h.g(mac, "mac");
        V8.b bVarC = V8.a.c(mac, strF);
        if ((bVarC == null || !bVarC.d()) && isAdded()) {
            x().r(mac);
            D.A(A.h(this), L.f35055b, null, new DevicesFragment$gotoConnectSpp$1(mac, this, strF, null), 2);
        }
    }
}
