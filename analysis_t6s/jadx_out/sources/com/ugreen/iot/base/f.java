package com.ugreen.iot.base;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.p011lifecycle.A;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jmesh.blebase.utils.BleLruHashMap;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.ui.user.V;
import com.ugreen.iot.viewModel.C1620h;
import com.ugreen.webview.refactor.RefactoredWebViewActivity;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.x0;
import org.greenrobot.eventbus.ThreadMode;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f extends AbstractActivityC1757j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f28351h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MMKV f28352b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f28353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f28354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f28356g;

    public f() {
        kotlin.jvm.internal.k.f33897a.b(getClass()).w();
        this.f28352b = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        this.c = "CN";
        this.f28353d = "zh-Hans";
        this.f28354e = "zh";
        this.f28356g = new LinkedHashMap();
    }

    public static x0 f(f fVar, InterfaceC2082i interfaceC2082i, Function2 function2) {
        com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(11);
        fVar.getClass();
        kotlin.jvm.internal.h.g(interfaceC2082i, "<this>");
        return fVar.g(interfaceC2082i, bVar, function2);
    }

    public static /* synthetic */ x0 h(f fVar, InterfaceC2082i interfaceC2082i, Function2 function2) {
        return fVar.g(interfaceC2082i, new com.facebook.react.bridge.b(10), function2);
    }

    public static void i() {
        p102ha.a.b();
        p102ha.a.g("disconnect all ble device...");
        Function1 function1 = I5.i.f2683h;
        I5.i.f2683h = null;
        HashMap map = I5.i.c;
        if (map.isEmpty()) {
            I5.i.f("disconnectAll 无连接记录");
        } else {
            map.clear();
            I5.i.f2679d.clear();
            I5.i.f2680e.clear();
            I5.i.f2681f.clear();
            I5.i.f2682g.clear();
            HashMap map2 = I5.f.f2672a;
            I5.f.g("disconnectAll...");
            I5.f.f2672a.clear();
            I5.f.f2673b.clear();
            y yVar = (y) J5.d.f2913a.f2918e;
            if (yVar != null) {
                synchronized (yVar) {
                    try {
                        Iterator it = ((BleLruHashMap) yVar.f19568b).entrySet().iterator();
                        while (it.hasNext()) {
                            ((com.jmesh.blebase.bluetooth.c) ((Map.Entry) it.next()).getValue()).d();
                        }
                        ((BleLruHashMap) yVar.f19568b).clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        I5.i.f2683h = function1;
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("SPPUtil", "spp disconnect all spp device...");
        ConcurrentHashMap concurrentHashMap = V8.a.f5354a;
        Iterator it2 = concurrentHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            ((V8.b) ((Map.Entry) it2.next()).getValue()).a();
        }
        concurrentHashMap.clear();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        kotlin.jvm.internal.h.g(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public final x0 g(InterfaceC2082i interfaceC2082i, Function2 function2, Function2 function3) {
        kotlin.jvm.internal.h.g(interfaceC2082i, "<this>");
        return D.A(A.h(this), null, null, new BaseActivity$collectInStart$2(this, interfaceC2082i, function2, function3, null), 3);
    }

    public final MMKV j() {
        return this.f28352b;
    }

    public final int k(Integer num) {
        return (int) TypedValue.applyDimension(1, num.floatValue(), getResources().getDisplayMetrics());
    }

    public final String l() {
        try {
            InputStream inputStreamOpen = getAssets().open("local-device-list.json");
            kotlin.jvm.internal.h.f(inputStreamOpen, "open(...)");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            Charset charsetForName = Charset.forName("UTF-8");
            kotlin.jvm.internal.h.f(charsetForName, "forName(...)");
            return new String(bArr, charsetForName);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final String m() {
        try {
            InputStream inputStreamOpen = getAssets().open("country-list.json");
            kotlin.jvm.internal.h.f(inputStreamOpen, "open(...)");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            Charset charsetForName = Charset.forName("UTF-8");
            kotlin.jvm.internal.h.f(charsetForName, "forName(...)");
            return new String(bArr, charsetForName);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final Intent n() {
        return new Intent(this, (Class<?>) RefactoredWebViewActivity.class);
    }

    public final void o() {
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j(ak.f23976a, "");
        String strJ2 = mmkv.j("countryId", "");
        String strJ3 = mmkv.j(com.ugreen.common.g.f27622B, "zh-Hans");
        kotlin.jvm.internal.h.d(strJ2);
        this.c = strJ2;
        s(strJ2, String.valueOf(strJ3), strJ);
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        t(false);
        com.gyf.immersionbar.g gVarA = com.gyf.immersionbar.m.f22291a.a(this);
        gVarA.f22285h.getClass();
        gVarA.j();
        gVarA.f22285h.f22261a = gVarA.f22279a.getColor(R.color.ac_home_bottom_bg);
        gVarA.f();
        gVarA.d();
        we.d.b().i(this);
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        we.d.b().k(this);
        LinkedHashMap linkedHashMap = this.f28356g;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC2117g0) it.next()).a(null);
        }
        linkedHashMap.clear();
    }

    @we.j(threadMode = ThreadMode.MAIN)
    public final void onEvent(Object event) {
        kotlin.jvm.internal.h.g(event, "event");
    }

    public final void p() {
        com.ugreen.rnmodule.ear.controller.n nVar;
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        p000a.a.M().e();
        if (com.th3rdwave.safeareacontext.g.f26798e == null) {
            com.th3rdwave.safeareacontext.g.f26798e = new He.d();
        }
        He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
        if (dVar != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2556f) != null) {
            nVar.invoke();
        }
        startActivity(V.e(this, false, false, 20));
        finish();
    }

    public final void q() {
        com.ugreen.rnmodule.ear.controller.n nVar;
        EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        p000a.a.M().e();
        if (com.th3rdwave.safeareacontext.g.f26798e == null) {
            com.th3rdwave.safeareacontext.g.f26798e = new He.d();
        }
        He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
        if (dVar != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2556f) != null) {
            nVar.invoke();
        }
        if (envData == null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("BaseActivity", "Cannot enter tourist mode: current environment is unavailable");
            startActivity(V.e(this, false, false, 20));
            finish();
            return;
        }
        com.ugreen.common.session.c cVarM = p000a.a.M();
        cVarM.getClass();
        cVarM.d(envData, "", "", null);
        this.f28352b.n(com.ugreen.common.g.f27624D, true);
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("login_flow_open_mine", true);
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
    }

    public final void r(C1620h viewModel) {
        kotlin.jvm.internal.h.g(viewModel, "viewModel");
        LinkedHashMap linkedHashMap = this.f28356g;
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) linkedHashMap.get(viewModel);
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        linkedHashMap.put(viewModel, h(this, viewModel.c, new BaseActivity$observeMessageEvents$job$1(this, null)));
    }

    public final void s(String countryCode, String language, String str) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(language, "language");
        if (str != null) {
            this.f28355f = str;
            this.c = countryCode;
            this.f28353d = language;
            com.ugreen.manager.c cVar = com.ugreen.manager.c.f29299e;
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication != null) {
                cVar.a(myApplication, countryCode, language, str);
            } else {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
        }
    }

    public final void t(boolean z10) {
        String strValueOf = String.valueOf(this.f28352b.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage()));
        this.f28354e = strValueOf;
        t.a(strValueOf);
        if (z10) {
            Lazy lazy = com.ugreen.common.session.c.f27675e;
            Iterator it = p000a.a.M().f27676a.iterator();
            while (it.hasNext()) {
                ((com.ugreen.common.session.a) it.next()).b();
            }
        }
    }

    public final void u(String msg) {
        kotlin.jvm.internal.h.g(msg, "msg");
        runOnUiThread(new e(this, msg, 2));
    }

    public final void v(String msg) {
        kotlin.jvm.internal.h.g(msg, "msg");
        runOnUiThread(new e(this, msg, 0));
    }
}
