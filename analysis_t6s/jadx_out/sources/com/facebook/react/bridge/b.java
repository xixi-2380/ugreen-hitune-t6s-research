package com.facebook.react.bridge;

import android.view.View;
import androidx.core.view.L0;
import com.facebook.react.devsupport.LogBoxDialog;
import com.facebook.react.uimanager.ViewGroupDrawingOrderHelper;
import com.ugreen.aiaudio.contract.AbstractC1453k0;
import com.ugreen.aiaudio.contract.C1433a0;
import com.ugreen.aiaudio.contract.C1435b0;
import com.ugreen.aiaudio.contract.C1437c0;
import com.ugreen.aiaudio.contract.C1439d0;
import com.ugreen.aiaudio.contract.C1441e0;
import com.ugreen.aiaudio.contract.C1449i0;
import com.ugreen.aiaudio.contract.C1451j0;
import com.ugreen.aiaudio.contract.E0;
import com.ugreen.aiaudio.contract.F0;
import com.ugreen.aiaudio.contract.G0;
import com.ugreen.aiaudio.contract.H0;
import com.ugreen.aiaudio.contract.I0;
import com.ugreen.aiaudio.contract.InterfaceC1443f0;
import com.ugreen.aiaudio.contract.InterfaceC1455l0;
import com.ugreen.aiaudio.contract.K0;
import com.ugreen.aiaudio.contract.M0;
import com.ugreen.aiaudio.contract.N0;
import com.ugreen.aiaudio.contract.O0;
import com.ugreen.aiaudio.contract.Q0;
import com.ugreen.aiaudio.contract.R0;
import com.ugreen.aiaudio.contract.S0;
import com.ugreen.aiaudio.contract.T0;
import com.ugreen.aiaudio.contract.U0;
import com.ugreen.aiaudio.contract.Z;
import com.ugreen.iot.base.f;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.rnmodule.ear.ai.e;
import com.ugreen.rnmodule.ear.ai.g;
import com.ugreen.rnmodule.ear.ai.i;
import com.ugreen.rnmodule.ear.ai.j;
import com.ugreen.rnmodule.ear.ai.n;
import com.ugreen.rnmodule.ear.ai.o;
import com.ugreen.rnmodule.ear.s;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20245a;

    public /* synthetic */ b(int i3) {
        this.f20245a = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        s sVar;
        int i3 = this.f20245a;
        m mVar = m.f33901a;
        g gVar = g.f29449a;
        switch (i3) {
            case 0:
                return DynamicFromMap.asMap$lambda$6((ReadableMap) obj, (String) obj2);
            case 1:
                return Integer.valueOf(DynamicFromMap.asInt$lambda$3((ReadableMap) obj, (String) obj2));
            case 2:
                return Boolean.valueOf(DynamicFromMap.asBoolean$lambda$1((ReadableMap) obj, (String) obj2));
            case 3:
                return DynamicFromMap.asString$lambda$4((ReadableMap) obj, (String) obj2);
            case 4:
                return DynamicFromMap._get_type_$lambda$7((ReadableMap) obj, (String) obj2);
            case 5:
                return DynamicFromMap.asArray$lambda$5((ReadableMap) obj, (String) obj2);
            case 6:
                return Boolean.valueOf(DynamicFromMap._get_isNull_$lambda$0((ReadableMap) obj, (String) obj2));
            case 7:
                return Double.valueOf(DynamicFromMap.asDouble$lambda$2((ReadableMap) obj, (String) obj2));
            case 8:
                return LogBoxDialog.onCreate$lambda$3$lambda$1(647, (View) obj, (L0) obj2);
            case 9:
                return Integer.valueOf(ViewGroupDrawingOrderHelper.getChildDrawingOrder$lambda$0((View) obj, (View) obj2));
            case 10:
                return Boolean.valueOf(h.b(obj, obj2));
            case 11:
                int i10 = f.f28351h;
                return Boolean.FALSE;
            case 12:
                C0 old = (C0) obj;
                C0 c10 = (C0) obj2;
                int i11 = ScanDeviceActivity.w;
                h.g(old, "old");
                h.g(c10, "new");
                return Boolean.valueOf(h.b(old.f29110i, c10.f29110i));
            case 13:
                C0 old2 = (C0) obj;
                C0 c11 = (C0) obj2;
                int i12 = ScanDeviceActivity.w;
                h.g(old2, "old");
                h.g(c11, "new");
                return Boolean.valueOf(h.b(old2.f29109h, c11.f29109h));
            case 14:
                C0 old3 = (C0) obj;
                C0 c12 = (C0) obj2;
                int i13 = ScanDeviceOldActivity.w;
                h.g(old3, "old");
                h.g(c12, "new");
                return Boolean.valueOf(h.b(old3.f29109h, c12.f29109h));
            case 15:
                C0 old4 = (C0) obj;
                C0 c13 = (C0) obj2;
                int i14 = ScanDeviceOldActivity.w;
                h.g(old4, "old");
                h.g(c13, "new");
                return Boolean.valueOf(h.b(old4.f29110i, c13.f29110i));
            case 16:
                C0 old5 = (C0) obj;
                C0 c14 = (C0) obj2;
                int i15 = ScanDeviceOldActivity.w;
                h.g(old5, "old");
                h.g(c14, "new");
                return Boolean.valueOf(h.b(old5.j, c14.j));
            case 17:
                return Boolean.valueOf(h.b(obj, obj2));
            case 18:
                return Boolean.valueOf(h.b(obj, obj2));
            case 19:
                String mac = (String) obj;
                String deviceName = (String) obj2;
                h.g(mac, "mac");
                h.g(deviceName, "deviceName");
                Lazy lazy = com.ugreen.iot.ui.map.d.f28811a;
                com.ugreen.iot.ui.map.a aVarC = com.ugreen.iot.ui.map.d.c(deviceName, mac);
                if (aVarC == null || (str = aVarC.f28802f) == null || q.N0(str)) {
                    str = null;
                }
                if (aVarC == null || (str2 = aVarC.f28803g) == null || q.N0(str2)) {
                    str2 = null;
                }
                if (aVarC == null || (str3 = aVarC.f28804h) == null || q.N0(str3)) {
                    str3 = null;
                }
                String strI0 = kotlin.collections.s.I0(p.t0(new String[]{str, str2, str3}), "", null, null, null, 62);
                if (q.N0(strI0)) {
                    strI0 = null;
                }
                String str4 = strI0 != null ? strI0 : "";
                String strValueOf = String.valueOf(aVarC != null ? Double.valueOf(aVarC.c) : null);
                String strValueOf2 = String.valueOf(aVarC != null ? Double.valueOf(aVarC.f28800d) : null);
                if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                    com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
                }
                S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
                if (bVar != null && (sVar = bVar.f4706f) != null) {
                    sVar.invoke(strValueOf, strValueOf2, str4);
                }
                return mVar;
            case 20:
                InterfaceC1455l0 event = (InterfaceC1455l0) obj;
                h.g(event, "event");
                h.g((AtomicBoolean) obj2, "<unused var>");
                if (event instanceof AbstractC1453k0) {
                    return kotlin.reflect.full.a.H(new j(0, null, "", false));
                }
                if (event.equals(C1449i0.f27071a)) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (event instanceof C1451j0) {
                    return t.b0(p195p6.a.e(((C1451j0) event).f27072a), gVar);
                }
                throw new NoWhenBranchMatchedException();
            case 21:
                InterfaceC1443f0 event2 = (InterfaceC1443f0) obj;
                h.g(event2, "event");
                h.g((AtomicBoolean) obj2, "<unused var>");
                if (event2 instanceof C1439d0) {
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.d(((C1439d0) event2).f27050a));
                }
                if (event2 instanceof C1437c0) {
                    C1437c0 c1437c0 = (C1437c0) event2;
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.c(c1437c0.f27048a, c1437c0.f27049b));
                }
                if (event2 instanceof C1441e0) {
                    C1441e0 c1441e0 = (C1441e0) event2;
                    return kotlin.reflect.full.a.H(new e(c1441e0.f27054a, c1441e0.c, c1441e0.f27055b != 0));
                }
                if (event2 instanceof C1435b0) {
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.b());
                }
                if (event2.equals(Z.f27041a)) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (event2 instanceof C1433a0) {
                    return t.b0(p195p6.a.e(((C1433a0) event2).f27043a), gVar);
                }
                throw new NoWhenBranchMatchedException();
            case 22:
                U0 event3 = (U0) obj;
                h.g(event3, "event");
                h.g((AtomicBoolean) obj2, "<unused var>");
                if (event3 instanceof T0) {
                    T0 t3 = (T0) event3;
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.p(t3.f27027a, t3.f27028b));
                }
                if (event3 instanceof S0) {
                    return kotlin.reflect.full.a.H(new i(((S0) event3).f27023a));
                }
                if (event3.equals(Q0.f27021a)) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (event3 instanceof R0) {
                    return t.b0(p195p6.a.e(((R0) event3).f27022a), gVar);
                }
                throw new NoWhenBranchMatchedException();
            case 23:
                I0 event4 = (I0) obj;
                h.g(event4, "event");
                h.g((AtomicBoolean) obj2, "<unused var>");
                if (event4 instanceof H0) {
                    H0 h10 = (H0) event4;
                    return kotlin.reflect.full.a.H(new n(h10.f26986a, h10.c, h10.f26988d, h10.f26987b));
                }
                if (event4 instanceof G0) {
                    return kotlin.reflect.full.a.H(new i(((G0) event4).f26984a));
                }
                if (event4.equals(E0.f26981a)) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (event4 instanceof F0) {
                    return t.b0(p195p6.a.e(((F0) event4).f26983a), gVar);
                }
                throw new NoWhenBranchMatchedException();
            case 24:
                O0 event5 = (O0) obj;
                h.g(event5, "event");
                h.g((AtomicBoolean) obj2, "<unused var>");
                if (event5.equals(N0.f27013a)) {
                    return EmptyList.INSTANCE;
                }
                if (event5.equals(M0.f27011a)) {
                    return kotlin.reflect.full.a.H(new o());
                }
                if (event5.equals(K0.f27006a)) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (event5 instanceof com.ugreen.aiaudio.contract.L0) {
                    return t.b0(p195p6.a.e(((com.ugreen.aiaudio.contract.L0) event5).f27009a), gVar);
                }
                throw new NoWhenBranchMatchedException();
            case 25:
                h.g((kotlin.coroutines.h) obj, "<unused var>");
                h.g((Throwable) obj2, "<unused var>");
                return mVar;
            case 26:
                return Integer.valueOf(((p022b9.f) obj).getSort() - ((p022b9.f) obj2).getSort());
            case 27:
                return Integer.valueOf(((p022b9.h) obj).getSort() - ((p022b9.h) obj2).getSort());
            default:
                String m2 = (String) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                h.g(m2, "m");
                if (iIntValue == 5) {
                    try {
                        Result.m708constructorimpl(null);
                    } catch (Throwable th) {
                        Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    break;
                }
                Iterator it = p102ha.a.f30827g.iterator();
                while (it.hasNext()) {
                    try {
                        ((Function2) it.next()).invoke(m2, num);
                        Result.m708constructorimpl(mVar);
                    } catch (Throwable th2) {
                        Result.m708constructorimpl(kotlin.f.a(th2));
                    }
                }
                return mVar;
        }
    }
}
