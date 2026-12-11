package com.ugreen.iot.viewModel;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.rnmodule.ear.model.HomeBarRectType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends C1620h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final L0 f29157A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final L0 f29158B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29159C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29160D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public HomeBarRectType f29161E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f29162F;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.iot.repository.p f29163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.care.domain.repo.k f29164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.ugreen.care.repo.a f29165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f29166h = "HomeViewModel";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29167i;
    public final androidx.p011lifecycle.N j;
    public final CopyOnWriteArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f29168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final U0 f29174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC1614e f29176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final L0 f29177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final L0 f29178v;
    public final U0 w;
    public final kotlinx.coroutines.flow.G0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final L0 f29179y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final L0 f29180z;

    public T(com.ugreen.iot.repository.p pVar, com.ugreen.care.domain.repo.k kVar, com.ugreen.care.repo.a aVar) {
        this.f29163e = pVar;
        this.f29164f = kVar;
        this.f29165g = aVar;
        androidx.p011lifecycle.N n6 = new androidx.p011lifecycle.N();
        this.f29167i = n6;
        this.j = n6;
        this.k = new CopyOnWriteArrayList();
        this.f29168l = new CopyOnWriteArrayList();
        this.f29169m = new androidx.p011lifecycle.N();
        androidx.p011lifecycle.N n8 = new androidx.p011lifecycle.N();
        this.f29170n = n8;
        this.f29171o = n8;
        androidx.p011lifecycle.N n10 = new androidx.p011lifecycle.N();
        this.f29172p = n10;
        this.f29173q = n10;
        U0 u0C = AbstractC2086k.c(H.f29140a);
        this.f29174r = u0C;
        this.f29175s = new kotlinx.coroutines.flow.G0(u0C);
        this.f29176t = C1608b.f29195a;
        L0 l0B = AbstractC2086k.b(0, 1, null, 5);
        this.f29177u = l0B;
        this.f29178v = l0B;
        U0 u0C2 = AbstractC2086k.c(G0.f29139a);
        this.w = u0C2;
        this.x = new kotlinx.coroutines.flow.G0(u0C2);
        L0 l0B2 = AbstractC2086k.b(0, 32, null, 4);
        this.f29179y = l0B2;
        this.f29180z = l0B2;
        L0 l0B3 = AbstractC2086k.b(0, 1, null, 4);
        this.f29157A = l0B3;
        this.f29158B = l0B3;
        androidx.p011lifecycle.N n11 = new androidx.p011lifecycle.N();
        this.f29159C = n11;
        this.f29160D = n11;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    public static boolean A(String str, String str2) {
        Object objM708constructorimpl;
        boolean z10;
        Object objM708constructorimpl2;
        if (com.ugreen.common.a.f27545f.contains(str2)) {
            try {
                objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(p102ha.a.d(str)));
            } catch (Throwable th) {
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
            }
            if (Result.m711exceptionOrNullimpl(objM708constructorimpl2) != null) {
                objM708constructorimpl2 = Boolean.FALSE;
            }
            return ((Boolean) objM708constructorimpl2).booleanValue();
        }
        try {
            V8.b bVarC = V8.a.c(str, z(str2));
            if (bVarC != null) {
                z10 = true;
                if (!bVarC.d()) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            objM708constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public static void J(T t3) {
        t3.getClass();
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(t3), null, null, new HomeViewModel$simulateNetworkRequest$1(t3, 0L, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ea, code lost:
    
        if (r9 == r12) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(com.ugreen.iot.viewModel.T r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.T.l(com.ugreen.iot.viewModel.T, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static String z(String str) {
        Object obj = com.ugreen.common.a.f27541a.get("Earphone");
        kotlin.jvm.internal.h.d(obj);
        Map map = (Map) obj;
        Object obj2 = map.containsKey(str) ? map.get(str) : map.get("default");
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Object obj3 = ((Map) obj2).get("SERVICE_ID");
        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.String");
        return (String) obj3;
    }

    public final void B(List list) {
        if (this.f29176t instanceof C1608b) {
            this.f29176t = list.isEmpty() ? C1610c.f29197a : new C1612d(list);
            if (this.f29174r.getValue() instanceof G) {
                n();
            }
        }
    }

    public final void C() {
        if (this.f29174r.getValue() instanceof H) {
            n();
        }
    }

    public final void D(String str, String str2, String str3, boolean z10, boolean z11) {
        U0 u3 = this.f29174r;
        if (u3.getValue() instanceof H) {
            K k = new K(str, str2, str3, z10, z11);
            u3.getClass();
            u3.l(null, k);
        }
    }

    public final void E(Context context) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), kotlinx.coroutines.L.f35055b, null, new HomeViewModel$refreshDeviceStates$1(this, context, null), 2);
    }

    public final void F() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), kotlinx.coroutines.L.f35055b, null, new HomeViewModel$requestAutoConnectForActiveDevices$1(this, null), 2);
    }

    public final void G(ArrayList arrayList) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$saveDeviceOrder$1(arrayList, this, null), 3);
    }

    public final void H(ArrayList arrayList) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f29168l;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
        MMKV mmkvI = AbstractC1141j.i(this.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.k;
        Iterator it = copyOnWriteArrayList2.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        boolean z10 = false;
        while (it.hasNext()) {
            DeviceBean deviceBean = (DeviceBean) it.next();
            if (copyOnWriteArrayList.contains(deviceBean.getMac())) {
                Integer state = deviceBean.getState();
                if (state == null || state.intValue() != 1) {
                    deviceBean.setState(1);
                    String mac = deviceBean.getMac();
                    if (mac == null) {
                        mac = "";
                    }
                    String typeName = deviceBean.getTypeName();
                    deviceBean.setConnectState(Boolean.valueOf(A(mac, typeName != null ? typeName : "")));
                    z10 = true;
                }
            } else {
                Integer state2 = deviceBean.getState();
                if (state2 == null || state2.intValue() != 0) {
                    deviceBean.setState(0);
                    deviceBean.setConnectState(Boolean.FALSE);
                    z10 = true;
                }
            }
        }
        if (z10) {
            if (copyOnWriteArrayList2.size() > 1) {
                kotlin.collections.x.k0(copyOnWriteArrayList2, new N(1));
            }
            mmkvI.m(com.ugreen.common.g.f27661z, new Gson().toJson(copyOnWriteArrayList2));
            this.f29167i.h(copyOnWriteArrayList2);
        }
    }

    public final void I(HomeBarRectType homeBarRectType) {
        this.f29161E = homeBarRectType;
        String strH = androidx.compose.foundation.text.o.h(homeBarRectType.getX(), homeBarRectType.getY(), ", y: ", androidx.media3.common.d.l(homeBarRectType.getHeight(), homeBarRectType.getWidth(), "height: ", ", width: ", ", x: "));
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i(this.f29166h, strH);
    }

    public final Object K(List list, Continuation continuation) {
        return kotlinx.coroutines.D.N(kotlinx.coroutines.L.f35055b, new HomeViewModel$sortDeviceList$2(this, list, null), continuation);
    }

    public final void m(MainActivity mainActivity) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$addBluetoothConState$1(mainActivity, this, null), 3);
    }

    public final void n() {
        Object j;
        InterfaceC1614e interfaceC1614e = this.f29176t;
        if (kotlin.jvm.internal.h.b(interfaceC1614e, C1608b.f29195a)) {
            j = G.f29138a;
        } else if (kotlin.jvm.internal.h.b(interfaceC1614e, C1610c.f29197a)) {
            j = I.f29142a;
        } else {
            if (!(interfaceC1614e instanceof C1612d)) {
                throw new NoWhenBranchMatchedException();
            }
            j = new J(((C1612d) interfaceC1614e).f29199a);
        }
        U0 u3 = this.f29174r;
        u3.getClass();
        u3.l(null, j);
    }

    public final void o(String str, String name) {
        Object next;
        kotlin.jvm.internal.h.g(name, "name");
        CopyOnWriteArrayList copyOnWriteArrayList = this.k;
        Iterator it = copyOnWriteArrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.h.b(((DeviceBean) next).getMac(), str));
        DeviceBean deviceBean = (DeviceBean) next;
        if (deviceBean != null) {
            deviceBean.setName(name);
            AbstractC1141j.i(this.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).m(com.ugreen.common.g.f27661z, new Gson().toJson(copyOnWriteArrayList));
            this.f29167i.h(copyOnWriteArrayList);
        }
    }

    public final void p(int i3, String str) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$changeDevState$1(this, i3, str, null), 3);
    }

    public final void q() {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (kotlin.text.x.n0(strJ, "", false) || kotlin.text.x.n0(strJ2, "", false) || kotlin.text.x.n0(strJ3, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$checkForceMergeAccount$1(this, null), 3);
        }
    }

    public final void r(String str) {
        Object next;
        Iterator it = this.k.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.h.b(((DeviceBean) next).getMac(), str));
        if (((DeviceBean) next) != null) {
            AbstractC1141j.i(this.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).m(str + com.ugreen.common.g.f27631K, "");
        }
    }

    public final void s() {
        T t3;
        String str;
        MMKV mmkv = this.f29237d;
        String strI = mmkv.i(ak.f23976a);
        w2.c cVar = com.ugreen.common.h.f27662b;
        MMKV mmkvI = AbstractC1141j.i(strI, "-info", cVar.q());
        MMKV mmkv2 = p174n9.a.f36122a;
        boolean zE = mmkv2.e("isForceUpdateAllAgreements", false);
        boolean z10 = com.ugreen.common.l.f27667a;
        String str2 = this.f29166h;
        Log.d(str2, "compareUgreenInformation start, env=" + strI + ", forceUpdate=" + zE);
        int iG = mmkvI.g(com.ugreen.common.g.f27643d);
        int iG2 = mmkvI.g(com.ugreen.common.g.f27648i);
        int iG3 = mmkvI.g(com.ugreen.common.g.f27651n);
        int iG4 = mmkvI.g(com.ugreen.common.g.f27656s);
        int iG5 = mmkvI.g(com.ugreen.common.g.f27644e);
        int iG6 = mmkvI.g(com.ugreen.common.g.j);
        int iG7 = mmkvI.g(com.ugreen.common.g.f27652o);
        int iG8 = mmkvI.g(com.ugreen.common.g.f27657t);
        StringBuilder sbL = androidx.media3.common.d.l(iG, iG5, "compareUgreenInformation versions, privacyPolicy=", "/", ", userAgreement=");
        androidx.media3.common.d.B(sbL, iG2, "/", iG6, ", collectionList=");
        androidx.media3.common.d.B(sbL, iG3, "/", iG7, ", sharingList=");
        sbL.append(iG4);
        sbL.append("/");
        sbL.append(iG8);
        Log.d(str2, sbL.toString());
        ArrayList arrayList = new ArrayList();
        if (zE || iG != iG5) {
            Log.d(str2, "compareUgreenInformation privacyPolicy changed, forceUpdate=" + zE + ", remoteVersion=" + iG + ", currentVersion=" + iG5);
            if (iG > iG5) {
                String str3 = com.ugreen.common.g.f27642b;
                arrayList.add(str3);
                Log.d(str2, "compareUgreenInformation add updateUgreenInformation key=" + str3);
            } else {
                StringBuilder sbQ = D0.c.q("compareUgreenInformation skip popup key=", iG, com.ugreen.common.g.f27642b, ", remoteVersion=", ", currentVersion=");
                sbQ.append(iG5);
                Log.d(str2, sbQ.toString());
            }
            t3 = this;
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$updatePrivacyPolicy$1(AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", cVar.q()), t3, null), 3);
        } else {
            t3 = this;
        }
        if (zE || iG2 != iG6) {
            Log.d(str2, "compareUgreenInformation userAgreement changed, forceUpdate=" + zE + ", remoteVersion=" + iG2 + ", currentVersion=" + iG6);
            if (iG2 > iG6) {
                String str4 = com.ugreen.common.g.f27646g;
                arrayList.add(str4);
                Log.d(str2, "compareUgreenInformation add updateUgreenInformation key=" + str4);
            } else {
                StringBuilder sbQ2 = D0.c.q("compareUgreenInformation skip popup key=", iG2, com.ugreen.common.g.f27646g, ", remoteVersion=", ", currentVersion=");
                sbQ2.append(iG6);
                Log.d(str2, sbQ2.toString());
            }
            str = r6;
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(t3), null, null, new HomeViewModel$updateUserAgreement$1(AbstractC1141j.i(mmkv.i(ak.f23976a), str, cVar.q()), t3, null), 3);
        } else {
            str = "-info";
        }
        if (zE || iG3 != iG7) {
            Log.d(str2, "compareUgreenInformation collectionList changed, forceUpdate=" + zE + ", remoteVersion=" + iG3 + ", currentVersion=" + iG7);
            if (iG3 > iG7) {
                String str5 = com.ugreen.common.g.f27649l;
                arrayList.add(str5);
                Log.d(str2, "compareUgreenInformation add updateUgreenInformation key=" + str5);
            } else {
                StringBuilder sbQ3 = D0.c.q("compareUgreenInformation skip popup key=", iG3, com.ugreen.common.g.f27649l, ", remoteVersion=", ", currentVersion=");
                sbQ3.append(iG7);
                Log.d(str2, sbQ3.toString());
            }
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(t3), null, null, new HomeViewModel$updatePersonalInformationCollectionList$1(AbstractC1141j.i(mmkv.i(ak.f23976a), str, cVar.q()), t3, null), 3);
        }
        if (zE || iG4 != iG8) {
            Log.d(str2, "compareUgreenInformation sharingList changed, forceUpdate=" + zE + ", remoteVersion=" + iG4 + ", currentVersion=" + iG8);
            if (iG4 > iG8) {
                String str6 = com.ugreen.common.g.f27654q;
                arrayList.add(str6);
                Log.d(str2, "compareUgreenInformation add updateUgreenInformation key=" + str6);
            } else {
                StringBuilder sbQ4 = D0.c.q("compareUgreenInformation skip popup key=", iG4, com.ugreen.common.g.f27654q, ", remoteVersion=", ", currentVersion=");
                sbQ4.append(iG8);
                Log.d(str2, sbQ4.toString());
            }
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(t3), null, null, new HomeViewModel$updatePersonalInformationSharingList$1(AbstractC1141j.i(mmkv.i(ak.f23976a), str, cVar.q()), t3, null), 3);
        }
        if (zE) {
            mmkv2.n("isForceUpdateAllAgreements", false);
            Log.d(str2, "compareUgreenInformation reset forceUpdate=false");
        }
        Log.d(str2, "compareUgreenInformation emit updateUgreenInformation=" + arrayList);
        t3.B(arrayList);
    }

    public final void t() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Integer num;
        String str;
        MMKV mmkv = this.f29237d;
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), androidx.compose.foundation.text.o.m(mmkv.i(ak.f23976a), "-info")).j(com.ugreen.common.g.f27661z, "");
        Type type = new O().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.k;
        copyOnWriteArrayList2.clear();
        copyOnWriteArrayList2.addAll(arrayList);
        String strI = mmkv.i("userId");
        if (copyOnWriteArrayList2.isEmpty() && (kotlin.jvm.internal.h.b(strI, "45081582") || kotlin.jvm.internal.h.b(strI, "25103641") || kotlin.jvm.internal.h.b(strI, "35058767") || kotlin.jvm.internal.h.b(strI, "1310008"))) {
            Boolean bool = Boolean.FALSE;
            copyOnWriteArrayList = copyOnWriteArrayList2;
            num = 0;
            str = "";
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:10", "UGREEN HiTune T6 Magic", 1, bool, "11:11:11:11:11:10", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:11", "UGREEN HiTune T6 Magic1", 1, bool, "11:11:11:11:11:11", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:12", "UGREEN HiTune T6 Magic2", 1, bool, "11:11:11:11:11:12", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:13", "UGREEN HiTune T6 Magic3", 1, bool, "11:11:11:11:11:13", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:14", "UGREEN HiTune T6 Magic4", 1, bool, "11:11:11:11:11:14", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:15", "UGREEN HiTune T6 Magic5", 1, bool, "11:11:11:11:11:15", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
            copyOnWriteArrayList.add(new DeviceBean(null, null, "11:11:11:11:11:16", "UGREEN HiTune T6 Magic6", 1, bool, "11:11:11:11:11:16", "UGREEN HiTune T6 Magic", 1, "android.resource://com.ugreen.iot/mipmap/earbuds_t6_magic", "", null, null, false, null, null, 61442, null));
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList2;
            num = 0;
            str = "";
        }
        Iterator it = copyOnWriteArrayList.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        while (it.hasNext()) {
            DeviceBean deviceBean = (DeviceBean) it.next();
            if (this.f29168l.contains(deviceBean.getMac())) {
                deviceBean.setState(1);
                String mac = deviceBean.getMac();
                if (mac == null) {
                    mac = str;
                }
                String typeName = deviceBean.getTypeName();
                if (typeName == null) {
                    typeName = str;
                }
                deviceBean.setConnectState(Boolean.valueOf(A(mac, typeName)));
            } else {
                deviceBean.setState(num);
                deviceBean.setConnectState(Boolean.FALSE);
            }
        }
        this.f29167i.h(copyOnWriteArrayList);
    }

    public final void u(androidx.fragment.app.M activity) {
        kotlin.jvm.internal.h.g(activity, "activity");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$getConnectedDev$1(activity, this, null), 3);
    }

    public final void v() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$getEnvInfo$1(this, null), 3);
    }

    public final void w() {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (kotlin.text.x.n0(strJ, "", false) || kotlin.text.x.n0(strJ2, "", false) || kotlin.text.x.n0(strJ3, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$getUserInfo$1(this, null), 3);
        }
    }

    public final void x() {
        i(kotlin.reflect.full.a.H(new HomeViewModel$initData$1(this, null)));
    }

    public final void y(int i3, String str, String str2, String str3) {
        String str4;
        if (this.f29162F) {
            return;
        }
        this.f29162F = true;
        if ("".equals(com.ugreen.net.a.c)) {
            C();
            str4 = str2;
        } else {
            str4 = str2;
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new HomeViewModel$versionCheckUpgrade$1(this, i3, str4, str3, null), 3);
        }
        D0.a aVarJ = androidx.p011lifecycle.A.j(this);
        Zc.d dVar = kotlinx.coroutines.L.f35055b;
        kotlinx.coroutines.D.A(aVarJ, dVar, null, new HomeViewModel$initMainStartupOnce$1(this, null), 2);
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), dVar, null, new HomeViewModel$initMainStartupOnce$2(this, str, str4, null), 2);
    }
}
