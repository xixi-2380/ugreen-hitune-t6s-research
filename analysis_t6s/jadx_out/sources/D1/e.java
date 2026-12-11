package D1;

import C4.G;
import Nb.o;
import Nb.s;
import Nb.x;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.y1;
import androidx.collection.D;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.InterfaceC0386n;
import androidx.compose.animation.core.InterfaceC0395x;
import androidx.compose.animation.core.f0;
import androidx.core.util.Pools$SimplePool;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.load.engine.C1034b;
import com.bumptech.glide.load.engine.ThreadFactoryC1033a;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.load.engine.v;
import com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback;
import com.doubaosdk.doubaoagentsdk.domain.FGSInfoConfig;
import com.google.android.exoplayer2.L;
import com.google.android.exoplayer2.M;
import com.google.android.exoplayer2.P;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback;
import com.startburst.sdk.core.auth.model.DeviceRegisterRespBean;
import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1466r0;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.platform.android.AbstractC1481b;
import com.ugreen.aiaudio.platform.android.B;
import com.ugreen.aiaudio.platform.android.k;
import com.ugreen.aiaudio.platform.android.w;
import com.ugreen.common.l;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import java.io.File;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.C;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.A;
import kotlin.reflect.jvm.internal.impl.descriptors.C1984z;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.r;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p060e5.i;
import p113i6.j;
import p146l4.C2144h;
import p146l4.u;
import p201pc.Q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements IDeviceRegisterCallback, f0, u, Q3.g, p212qa.d, s, bleshadow.dagger.internal.b, kotlin.reflect.jvm.internal.impl.load.kotlin.s, q, r, h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static e f799f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f801b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f803e;

    public /* synthetic */ e(int i3, boolean z10) {
        this.f800a = i3;
    }

    public static e D() {
        if (f799f == null) {
            f799f = new e(18);
        }
        return f799f;
    }

    public void A(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((D) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                A(arrayList2.get(i3), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public s B(int i3) {
        if (i3 == 2) {
            return new P((e) this.c, 11);
        }
        if (i3 != 4) {
            return i3 != 6 ? p113i6.q.f31108a : new P((com.ugreen.unisdk.h6magic.custom.ota.e) this.f803e, 11);
        }
        return new P((p082g1.a) this.f802d, 11);
    }

    public InterfaceC1964e C(kotlin.reflect.jvm.internal.impl.name.b classId, List typeParametersCount) {
        kotlin.jvm.internal.h.g(classId, "classId");
        kotlin.jvm.internal.h.g(typeParametersCount, "typeParametersCount");
        return (InterfaceC1964e) ((kotlin.reflect.jvm.internal.impl.storage.e) this.f803e).invoke(new A(classId, typeParametersCount));
    }

    public boolean E(p060e5.d dVar) {
        i iVar = (i) this.f802d;
        return (iVar == null || dVar == null || iVar.f30241a.get() != dVar) ? false : true;
    }

    public void F() {
        synchronized (this.f803e) {
            while (((PriorityQueue) this.c).size() + ((PriorityQueue) this.f801b).size() >= 120 && !((PriorityQueue) this.f801b).isEmpty()) {
                try {
                    ((H3.b) ((PriorityQueue) this.f801b).poll()).f2413b.recycle();
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (((PriorityQueue) this.c).size() + ((PriorityQueue) this.f801b).size() >= 120 && !((PriorityQueue) this.c).isEmpty()) {
                ((H3.b) ((PriorityQueue) this.c).poll()).f2413b.recycle();
            }
        }
    }

    public boolean G(int i3, p146l4.q qVar) {
        M m2 = (M) this.f803e;
        L l3 = (L) this.f801b;
        p146l4.q qVarB = null;
        if (qVar != null) {
            for (int i10 = 0; i10 < l3.c.size(); i10++) {
                if (((p146l4.q) l3.c.get(i10)).f35605d == qVar.f35605d) {
                    qVarB = qVar.b(Pair.create(l3.f20661b, qVar.f35603a));
                    break;
                }
            }
            if (qVarB == null) {
                return false;
            }
        }
        int i11 = i3 + l3.f20662d;
        Q3.f fVar = (Q3.f) this.c;
        if (fVar.f4200a != i11 || !G.a(fVar.f4201b, qVarB)) {
            this.c = new Q3.f(((Q3.f) m2.f20669g).c, i11, qVarB);
        }
        Q3.f fVar2 = (Q3.f) this.f802d;
        if (fVar2.f4200a == i11 && G.a(fVar2.f4201b, qVarB)) {
            return true;
        }
        this.f802d = new Q3.f(((Q3.f) m2.f20670h).c, i11, qVarB);
        return true;
    }

    public void H() {
        Function1 function1 = (Function1) this.f803e;
        if (function1 != null) {
            function1.invoke(0);
        }
    }

    public void I() {
        Function1 function1 = (Function1) this.f803e;
        if (function1 != null) {
            function1.invoke(1);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void I0(kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        ((ArrayList) this.f801b).add(new kotlin.reflect.jvm.internal.impl.resolve.constants.u(new kotlin.reflect.jvm.internal.impl.resolve.constants.s(fVar)));
    }

    public com.ugreen.aiaudio.contract.G J(C1466r0 c1466r0) {
        Object objM708constructorimpl;
        k kVar;
        try {
            Set resources = (Set) this.f802d;
            kotlin.jvm.internal.h.f(resources, "resources");
            synchronized (resources) {
                if (((AtomicBoolean) this.f803e).get()) {
                    throw new IllegalStateException("AndroidAudioRuntime is released");
                }
                Context appContext = (Context) this.c;
                kotlin.jvm.internal.h.f(appContext, "appContext");
                kVar = new k(appContext, c1466r0, new w(this, 2));
                ((Set) this.f802d).add(kVar);
            }
            objM708constructorimpl = Result.m708constructorimpl(kVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new F((k) objM708constructorimpl);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to open AudioTrack";
        }
        return new E(new C1456m(message));
    }

    public void K(p060e5.d dVar) {
        synchronized (this.f801b) {
            try {
                if (E(dVar)) {
                    i iVar = (i) this.f802d;
                    if (!iVar.c) {
                        iVar.c = true;
                        ((Handler) this.c).removeCallbacksAndMessages(iVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.ugreen.aiaudio.contract.G L() {
        List listE1;
        if (!((AtomicBoolean) this.f803e).compareAndSet(false, true)) {
            return new F(m.f33901a);
        }
        Set resources = (Set) this.f802d;
        kotlin.jvm.internal.h.f(resources, "resources");
        synchronized (resources) {
            Set resources2 = (Set) this.f802d;
            kotlin.jvm.internal.h.f(resources2, "resources");
            listE1 = kotlin.collections.s.e1(resources2);
        }
        Iterator it = listE1.iterator();
        InterfaceC1473v interfaceC1473v = null;
        while (it.hasNext()) {
            com.ugreen.aiaudio.contract.G gA = ((B) it.next()).a();
            if ((gA instanceof E) && interfaceC1473v == null) {
                interfaceC1473v = ((E) gA).f26980a;
            }
        }
        ((Set) this.f802d).clear();
        return interfaceC1473v != null ? new E(interfaceC1473v) : new F(m.f33901a);
    }

    public void M(p060e5.d dVar) {
        synchronized (this.f801b) {
            try {
                if (E(dVar)) {
                    i iVar = (i) this.f802d;
                    if (iVar.c) {
                        iVar.c = false;
                        N(iVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void N(i iVar) {
        Handler handler = (Handler) this.c;
        int i3 = iVar.f30242b;
        if (i3 == -2) {
            return;
        }
        if (i3 <= 0) {
            i3 = i3 == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(iVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, iVar), i3);
    }

    public boolean O(byte[] bArr) {
        V8.b bVar = (V8.b) this.c;
        if (bVar != null) {
            return bVar.g(bArr);
        }
        return false;
    }

    public void P() {
        i iVar = (i) this.f803e;
        if (iVar != null) {
            this.f802d = iVar;
            this.f803e = null;
            p060e5.d dVar = (p060e5.d) iVar.f30241a.get();
            if (dVar == null) {
                this.f802d = null;
            } else {
                Handler handler = p060e5.f.x;
                handler.sendMessage(handler.obtainMessage(0, dVar.f30208a));
            }
        }
    }

    public com.ugreen.aiaudio.contract.G Q(String str, AiRecordingKeepAliveType type) {
        com.ugreen.aiaudio.contract.G f10;
        kotlin.jvm.internal.h.g(type, "type");
        synchronized (this.f802d) {
            try {
                if (((AtomicBoolean) this.f803e).get()) {
                    f10 = new E(new com.ugreen.aiaudio.contract.r("Recording keep-alive is released"));
                } else {
                    AiRecordingKeepAliveType aiRecordingKeepAliveType = (AiRecordingKeepAliveType) ((ConcurrentHashMap) this.c).get(new com.ugreen.aiaudio.contract.B(str));
                    if (aiRecordingKeepAliveType != null) {
                        f10 = aiRecordingKeepAliveType == type ? new F(m.f33901a) : new E(new com.ugreen.aiaudio.contract.r("Recording keep-alive type changed"));
                    } else {
                        ((ConcurrentHashMap) this.c).put(new com.ugreen.aiaudio.contract.B(str), type);
                        if (((ConcurrentHashMap) this.c).size() > 1) {
                            f10 = new F(m.f33901a);
                        } else {
                            com.ugreen.aiaudio.contract.G gB = ((com.ugreen.aiaudio.platform.android.h) this.f801b).b(type);
                            if (gB instanceof E) {
                                ((ConcurrentHashMap) this.c).remove(new com.ugreen.aiaudio.contract.B(str));
                            }
                            f10 = gB;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10;
    }

    public F R(String str) {
        F fC;
        synchronized (this.f802d) {
            try {
                fC = (((ConcurrentHashMap) this.c).remove(new com.ugreen.aiaudio.contract.B(str)) != null && ((ConcurrentHashMap) this.c).isEmpty()) ? ((com.ugreen.aiaudio.platform.android.h) this.f801b).c() : new F(m.f33901a);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fC;
    }

    public void S(int i3) {
        boolean z10 = l.f27667a;
        Log.d("OtaImp", "OtaImp updateProgress " + i3 + ", " + (((Function1) this.f802d) == null));
        Function1 function1 = (Function1) this.f802d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i3));
        }
    }

    public void T(String softwarePackageSerialNo, p281x9.l lVar) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        ((ConcurrentHashMap) this.f802d).put(softwarePackageSerialNo, lVar);
        if (lVar.equals(p281x9.k.f38441b) || lVar.equals(p281x9.k.f38442d)) {
            ((ConcurrentHashMap) this.f801b).remove(softwarePackageSerialNo);
        }
    }

    public y1 U(int i3, kotlin.reflect.jvm.internal.impl.name.b bVar, p224rc.a aVar) {
        kotlin.reflect.jvm.internal.impl.load.kotlin.u uVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.u(((kotlin.reflect.jvm.internal.impl.load.kotlin.u) this.f801b).f34364a + '@' + i3);
        z zVar = (z) this.f803e;
        HashMap map = (HashMap) zVar.c;
        List arrayList = (List) map.get(uVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(uVar, arrayList);
        }
        return ((kotlin.reflect.jvm.internal.impl.load.kotlin.g) zVar.f34331b).f(bVar, aVar, arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public q X(kotlin.reflect.jvm.internal.impl.name.b bVar) {
        ArrayList arrayList = new ArrayList();
        return new e(((kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.c).e(bVar, kotlin.reflect.jvm.internal.impl.descriptors.M.f34062q1, arrayList), this, arrayList);
    }

    @Override // androidx.compose.animation.core.c0
    public long b(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        Iterator it = p000a.a.D0(0, abstractC0385m.b()).iterator();
        long jMax = 0;
        while (((p119ic.h) it).c) {
            int iNextInt = ((C) it).nextInt();
            jMax = Math.max(jMax, ((InterfaceC0386n) this.f801b).get(iNextInt).e(abstractC0385m.a(iNextInt), abstractC0385m2.a(iNextInt), abstractC0385m3.a(iNextInt)));
        }
        return jMax;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.s
    public q c(kotlin.reflect.jvm.internal.impl.name.b bVar, p224rc.a aVar) {
        return ((kotlin.reflect.jvm.internal.impl.load.kotlin.g) ((z) this.f802d).f34331b).f(bVar, aVar, (ArrayList) this.c);
    }

    public synchronized void d(N1.d dVar, v vVar) {
        C1034b c1034b = (C1034b) ((HashMap) this.c).put(dVar, new C1034b(dVar, vVar, (ReferenceQueue) this.f802d));
        if (c1034b != null) {
            c1034b.c = null;
            c1034b.clear();
        }
    }

    public void e() {
        int i3;
        Ac.e eVar = (Ac.e) this.c;
        int i10 = 0;
        while (true) {
            if (i10 >= 8) {
                break;
            }
            int i11 = i10 * 16;
            int i12 = i11 + 1;
            int i13 = i11 + 2;
            int i14 = i11 + 3;
            int i15 = i11 + 4;
            int i16 = i11 + 5;
            int i17 = i11 + 6;
            int i18 = i11 + 7;
            int i19 = i11 + 8;
            int i20 = i11 + 9;
            int i21 = i11 + 10;
            int i22 = i11 + 11;
            int i23 = i11 + 12;
            int i24 = i11 + 13;
            int i25 = i10;
            int i26 = i11 + 14;
            int i27 = i11 + 15;
            long[] jArr = (long[]) eVar.f161b;
            Gd.a.c(jArr, i11, i15, i19, i23);
            Gd.a.c(jArr, i12, i16, i20, i24);
            Gd.a.c(jArr, i13, i17, i21, i26);
            Gd.a.c(jArr, i14, i18, i22, i27);
            Gd.a.c(jArr, i11, i16, i21, i27);
            Gd.a.c(jArr, i12, i17, i22, i23);
            Gd.a.c(jArr, i13, i18, i19, i24);
            Gd.a.c(jArr, i14, i15, i20, i26);
            i10 = i25 + 1;
            eVar = eVar;
        }
        Ac.e eVar2 = eVar;
        int i28 = 0;
        for (i3 = 8; i28 < i3; i3 = 8) {
            int i29 = i28 * 2;
            int i30 = i29 + 1;
            int i31 = i29 + 16;
            int i32 = i29 + 17;
            int i33 = i29 + 32;
            int i34 = i29 + 33;
            int i35 = i29 + 48;
            int i36 = i29 + 49;
            int i37 = i29 + 64;
            int i38 = i29 + 65;
            int i39 = i29 + 80;
            int i40 = i29 + 81;
            int i41 = i29 + 96;
            int i42 = i29 + 97;
            int i43 = i29 + 112;
            int i44 = i28;
            int i45 = i29 + 113;
            Ac.e eVar3 = eVar2;
            long[] jArr2 = (long[]) eVar3.f161b;
            Gd.a.c(jArr2, i29, i33, i37, i41);
            Gd.a.c(jArr2, i30, i34, i38, i42);
            Gd.a.c(jArr2, i31, i35, i39, i43);
            eVar2 = eVar3;
            Gd.a.c(jArr2, i32, i36, i40, i45);
            Gd.a.c(jArr2, i29, i34, i39, i45);
            Gd.a.c(jArr2, i30, i35, i40, i41);
            Gd.a.c(jArr2, i31, i36, i37, i42);
            Gd.a.c(jArr2, i32, i33, i38, i43);
            i28 = i44 + 1;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return ((y1) this.f801b).f(bVar, hVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
        ((y1) this.f801b).g(hVar, bVar, hVar2);
    }

    @Override // p123j1.a
    public Object get() {
        p113i6.s sVar = (p113i6.s) ((p123j1.a) this.f801b).get();
        o oVar = (o) ((Z5.d) this.c).get();
        o oVar2 = (o) ((p056e1.h) this.f802d).get();
        p113i6.l lVar = (p113i6.l) ((Z5.g) this.f803e).get();
        io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
        p289y3.a.n(dVar);
        return new j(sVar, oVar, oVar2, lVar, dVar);
    }

    public void h(LanguagePackDetailParams packageData) {
        kotlin.jvm.internal.h.g(packageData, "packageData");
        ((ConcurrentHashMap) this.f801b).put(packageData.getSoftwarePackageSerialNo(), packageData);
        ((ConcurrentHashMap) this.f803e).put(packageData.getSoftwarePackageSerialNo(), packageData.getName());
        ((ConcurrentHashMap) this.c).put(packageData.getSoftwarePackageSerialNo(), 0);
        ((ConcurrentHashMap) this.f802d).put(packageData.getSoftwarePackageSerialNo(), p281x9.k.c);
    }

    @Override // p146l4.u
    public void j(int i3, p146l4.q qVar, C2144h c2144h, p146l4.m mVar, IOException iOException, boolean z10) {
        if (G(i3, qVar)) {
            ((Q3.f) this.c).e(c2144h, mVar, iOException, z10);
        }
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        com.ugreen.unisdk.h6magic.jl.operate.g.c("设置壁纸序号：成功");
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) this.f801b;
        p185oa.b bVar = (p185oa.b) this.c;
        String str = (String) this.f802d;
        com.ugreen.unisdk.h6magic.utlis.h hVar = (com.ugreen.unisdk.h6magic.utlis.h) this.f803e;
        String strSubstring = str.substring(0, kotlin.text.q.P0(str, '/', 0, 6));
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        String targetFilePath = strSubstring.concat("/ANI3.RES");
        com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = new com.ugreen.unisdk.h6magic.jl.operate.c(27, bVar, targetFilePath, hVar);
        cVar.getClass();
        kotlin.jvm.internal.h.g(targetFilePath, "targetFilePath");
        com.ugreen.unisdk.h6magic.jl.operate.c.x(str + " 文件大小为: " + new File(str).length() + " 字节");
        ((ExecutorService) cVar.c).submit(new com.facebook.react.devsupport.f(str, cVar, targetFilePath, cVar2));
    }

    @Override // Nb.s
    public Nb.r l(o oVar) {
        return new io.reactivex.rxjava3.internal.operators.observable.B(oVar, new g6.l(this, 1), 1);
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m m(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        if (((AbstractC0385m) this.f803e) == null) {
            this.f803e = abstractC0385m3.c();
        }
        AbstractC0385m abstractC0385m4 = (AbstractC0385m) this.f803e;
        if (abstractC0385m4 == null) {
            kotlin.jvm.internal.h.n("endVelocityVector");
            throw null;
        }
        int iB = abstractC0385m4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m5 = (AbstractC0385m) this.f803e;
            if (abstractC0385m5 == null) {
                kotlin.jvm.internal.h.n("endVelocityVector");
                throw null;
            }
            abstractC0385m5.e(((InterfaceC0386n) this.f801b).get(i3).b(abstractC0385m.a(i3), abstractC0385m2.a(i3), abstractC0385m3.a(i3)), i3);
        }
        AbstractC0385m abstractC0385m6 = (AbstractC0385m) this.f803e;
        if (abstractC0385m6 != null) {
            return abstractC0385m6;
        }
        kotlin.jvm.internal.h.n("endVelocityVector");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        ((y1) this.f801b).o(hVar, fVar);
    }

    @Override // com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback
    public void onDeviceRegisterFailed(String str) {
        com.ugreen.unisdk.h6magic.custom.ota.a.c("register error ==> ", str, "AliLpImpl");
        IRegisterCallback iRegisterCallback = (IRegisterCallback) this.f802d;
        if (iRegisterCallback != null) {
            iRegisterCallback.onRegisterFailed(str, -100);
        }
    }

    @Override // com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback
    public void onDeviceRegisterSuccess(DeviceRegisterRespBean deviceRegisterRespBean) {
        p169n2.a.b("AliLpImpl", "register success ==> " + deviceRegisterRespBean.toString());
        FGSInfoConfig.sDeviceName = deviceRegisterRespBean.getDeviceName();
        FGSInfoConfig.sDeviceSecret = deviceRegisterRespBean.getDeviceSecret();
        FGSInfoConfig.sProductKey = deviceRegisterRespBean.getProductKey();
        String str = (String) this.f801b;
        FGSInfoConfig.sTimeStamp = str;
        FGSInfoConfig.sonce = (String) this.c;
        Oe.a.f3940g = str;
        IRegisterCallback iRegisterCallback = (IRegisterCallback) this.f802d;
        if (iRegisterCallback != null) {
            iRegisterCallback.onRegisterSuccess((String) this.f803e, deviceRegisterRespBean.getDeviceName(), deviceRegisterRespBean.getDeviceSecret(), (String) this.f801b, (String) this.c);
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        com.ugreen.unisdk.h6magic.jl.operate.g.c("设置壁纸序号失败：" + (baseError != null ? baseError.getMessage() : null));
        com.ugreen.unisdk.h6magic.utlis.h hVar = (com.ugreen.unisdk.h6magic.utlis.h) this.f803e;
        Integer numValueOf = baseError != null ? Integer.valueOf(baseError.getCode()) : null;
        kotlin.jvm.internal.h.d(numValueOf);
        hVar.onError(numValueOf.intValue());
    }

    public boolean p(i iVar, int i3) {
        p060e5.d dVar = (p060e5.d) iVar.f30241a.get();
        if (dVar == null) {
            return false;
        }
        ((Handler) this.c).removeCallbacksAndMessages(iVar);
        Handler handler = p060e5.f.x;
        handler.sendMessage(handler.obtainMessage(1, i3, 0, dVar.f30208a));
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        ((y1) this.f801b).q(hVar, obj);
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        if (((AbstractC0385m) this.f802d) == null) {
            this.f802d = abstractC0385m3.c();
        }
        AbstractC0385m abstractC0385m4 = (AbstractC0385m) this.f802d;
        if (abstractC0385m4 == null) {
            kotlin.jvm.internal.h.n("velocityVector");
            throw null;
        }
        int iB = abstractC0385m4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m5 = (AbstractC0385m) this.f802d;
            if (abstractC0385m5 == null) {
                kotlin.jvm.internal.h.n("velocityVector");
                throw null;
            }
            abstractC0385m5.e(((InterfaceC0386n) this.f801b).get(i3).d(j, abstractC0385m.a(i3), abstractC0385m2.a(i3), abstractC0385m3.a(i3)), i3);
        }
        AbstractC0385m abstractC0385m6 = (AbstractC0385m) this.f802d;
        if (abstractC0385m6 != null) {
            return abstractC0385m6;
        }
        kotlin.jvm.internal.h.n("velocityVector");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.h
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.g s(kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(classId, "classId");
        ProtoBuf$Class protoBuf$Class = (ProtoBuf$Class) ((LinkedHashMap) this.f803e).get(classId);
        if (protoBuf$Class == null) {
            return null;
        }
        Dc.h hVar = (Dc.h) this.f801b;
        Dc.a aVar = (Dc.a) this.c;
        ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.D) this.f802d).invoke(classId);
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.g(hVar, protoBuf$Class, aVar, kotlin.reflect.jvm.internal.impl.descriptors.M.f34062q1);
    }

    @Override // p146l4.u
    public void t(int i3, p146l4.q qVar, C2144h c2144h, p146l4.m mVar) {
        if (G(i3, qVar)) {
            ((Q3.f) this.c).d(c2144h, mVar);
        }
    }

    public String toString() {
        switch (this.f800a) {
            case 7:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format("HandshakeCmd(0x%04X) {", (byte) 14));
                Locale locale = Locale.US;
                androidx.media3.common.d.A("\n\toriginData=", com.th3rdwave.safeareacontext.g.d((byte[]) this.f801b), sb2);
                androidx.media3.common.d.A("\n\toriginEncryptData=", com.th3rdwave.safeareacontext.g.d((byte[]) this.c), sb2);
                androidx.media3.common.d.A("\n\ttargetData=", com.th3rdwave.safeareacontext.g.d((byte[]) this.f802d), sb2);
                sb2.append("\n\ttargetEncryptData=" + com.th3rdwave.safeareacontext.g.d((byte[]) this.f803e));
                sb2.append("\n}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // p146l4.u
    public void u(int i3, p146l4.q qVar, C2144h c2144h, p146l4.m mVar) {
        if (G(i3, qVar)) {
            ((Q3.f) this.c).c(c2144h, mVar);
        }
    }

    @Override // p146l4.u
    public void v(int i3, p146l4.q qVar, p146l4.m mVar) {
        if (G(i3, qVar)) {
            ((Q3.f) this.c).b(mVar);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void v0(Object obj) {
        ((ArrayList) this.f801b).add(kotlin.reflect.jvm.internal.impl.load.kotlin.g.h((kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.c, (kotlin.reflect.jvm.internal.impl.name.h) this.f802d, obj));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
        switch (this.f800a) {
            case 26:
                ArrayList arrayList = (ArrayList) this.c;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((z) this.f802d).c).put((kotlin.reflect.jvm.internal.impl.load.kotlin.u) this.f801b, arrayList);
                }
                break;
            case 27:
                ((y1) this.c).visitEnd();
                ((ArrayList) ((e) this.f802d).f801b).add(new C2009a((p177nc.b) kotlin.collections.s.T0((ArrayList) this.f803e)));
                break;
            default:
                y1 y1Var = (y1) this.f803e;
                kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) this.f802d;
                ArrayList elements = (ArrayList) this.f801b;
                y1Var.getClass();
                kotlin.jvm.internal.h.g(elements, "elements");
                if (hVar != null) {
                    InterfaceC1971l interfaceC1971lI = p000a.a.I(hVar, (InterfaceC1964e) y1Var.f8009d);
                    if (interfaceC1971lI != null) {
                        HashMap map = (HashMap) y1Var.f8008b;
                        List value = Vc.k.e(elements);
                        AbstractC2037w type = ((Q) interfaceC1971lI).getType();
                        kotlin.jvm.internal.h.f(type, "getType(...)");
                        kotlin.jvm.internal.h.g(value, "value");
                        map.put(hVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.z(value, type));
                        break;
                    } else if (((kotlin.reflect.jvm.internal.impl.load.kotlin.g) y1Var.c).d((kotlin.reflect.jvm.internal.impl.name.b) y1Var.f8010e) && kotlin.jvm.internal.h.b(hVar.b(), TmpConstant.PROPERTY_VALUE)) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : elements) {
                            if (obj instanceof C2009a) {
                                arrayList2.add(obj);
                            }
                        }
                        List list = (List) y1Var.f8011f;
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            list.add((p177nc.b) ((C2009a) it.next()).f34629a);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        if (((AbstractC0385m) this.c) == null) {
            this.c = abstractC0385m.c();
        }
        AbstractC0385m abstractC0385m4 = (AbstractC0385m) this.c;
        if (abstractC0385m4 == null) {
            kotlin.jvm.internal.h.n("valueVector");
            throw null;
        }
        int iB = abstractC0385m4.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m5 = (AbstractC0385m) this.c;
            if (abstractC0385m5 == null) {
                kotlin.jvm.internal.h.n("valueVector");
                throw null;
            }
            abstractC0385m5.e(((InterfaceC0386n) this.f801b).get(i3).c(j, abstractC0385m.a(i3), abstractC0385m2.a(i3), abstractC0385m3.a(i3)), i3);
        }
        AbstractC0385m abstractC0385m6 = (AbstractC0385m) this.c;
        if (abstractC0385m6 != null) {
            return abstractC0385m6;
        }
        kotlin.jvm.internal.h.n("valueVector");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.r
    public void w0(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        ((ArrayList) this.f801b).add(new kotlin.reflect.jvm.internal.impl.resolve.constants.i(bVar, hVar));
    }

    public void x(C1034b c1034b) {
        com.bumptech.glide.load.engine.A a2;
        synchronized (this) {
            ((HashMap) this.c).remove(c1034b.f19358a);
            if (c1034b.f19359b && (a2 = c1034b.c) != null) {
                ((n) this.f803e).e(c1034b.f19358a, new v(a2, true, false, c1034b.f19358a, (n) this.f803e));
            }
        }
    }

    @Override // p146l4.u
    public void y(int i3, p146l4.q qVar, C2144h c2144h, p146l4.m mVar) {
        if (G(i3, qVar)) {
            ((Q3.f) this.c).f(c2144h, mVar);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return ((y1) this.f801b).z(hVar);
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f800a = i3;
        this.f801b = obj;
        this.c = obj2;
        this.f802d = obj3;
        this.f803e = obj4;
    }

    public e(BluetoothDevice bluetoothDevice, V8.b bVar) {
        this.f800a = 23;
        this.f801b = bluetoothDevice;
        this.c = bVar;
    }

    public e(int i3) {
        this.f800a = i3;
        switch (i3) {
            case 5:
                this.f801b = new int[10];
                this.c = new int[10];
                this.f802d = new int[10];
                this.f803e = new int[10];
                break;
            case 6:
                this.f801b = new androidx.collection.f(0);
                this.c = new SparseArray();
                this.f802d = new androidx.collection.k((Object) null);
                this.f803e = new androidx.collection.f(0);
                break;
            case 9:
                this.f801b = new Pools$SimplePool(10);
                this.c = new D(0);
                this.f802d = new ArrayList();
                this.f803e = new HashSet();
                break;
            case 11:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC1033a(0));
                this.c = new HashMap();
                this.f802d = new ReferenceQueue();
                this.f801b = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new B4.z(this, 22));
                break;
            case 13:
                this.f803e = new Object();
                P0.a aVar = new P0.a(10);
                this.c = new PriorityQueue(120, aVar);
                this.f801b = new PriorityQueue(120, aVar);
                this.f802d = new ArrayList();
                break;
            case 18:
                this.f801b = new Object();
                this.c = new Handler(Looper.getMainLooper(), new P5.a(this, 4));
                break;
            default:
                this.f801b = new ConcurrentHashMap();
                this.c = new ConcurrentHashMap();
                this.f802d = new ConcurrentHashMap();
                this.f803e = new ConcurrentHashMap();
                break;
        }
    }

    public e(Context context, int i3) {
        this.f800a = i3;
        switch (i3) {
            case 16:
                F7.c cVar = new F7.c(13);
                int i10 = AbstractC1481b.f27211a;
                this.f801b = cVar;
                this.c = context.getApplicationContext();
                this.f802d = Collections.synchronizedSet(new LinkedHashSet());
                this.f803e = new AtomicBoolean(false);
                break;
            default:
                Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                this.f801b = new com.ugreen.aiaudio.platform.android.h(applicationContext);
                this.c = new ConcurrentHashMap();
                this.f802d = new Object();
                this.f803e = new AtomicBoolean(false);
                break;
        }
    }

    public e(kotlin.reflect.jvm.internal.impl.storage.k kVar, InterfaceC1982x module) {
        this.f800a = 24;
        kotlin.jvm.internal.h.g(module, "module");
        this.f801b = kVar;
        this.c = module;
        this.f802d = kVar.c(new C1984z(this, 0));
        this.f803e = kVar.c(new C1984z(this, 1));
    }

    public e(ProtoBuf$PackageFragment protoBuf$PackageFragment, Dc.h hVar, Dc.a metadataVersion, kotlin.reflect.jvm.internal.impl.serialization.deserialization.D d10) {
        this.f800a = 29;
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        this.f801b = hVar;
        this.c = metadataVersion;
        this.f802d = d10;
        List<ProtoBuf$Class> class_List = protoBuf$PackageFragment.getClass_List();
        kotlin.jvm.internal.h.f(class_List, "getClass_List(...)");
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(class_List));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (Object obj : class_List) {
            linkedHashMap.put(p095h3.d.u((Dc.h) this.f801b, ((ProtoBuf$Class) obj).getFqName()), obj);
        }
        this.f803e = linkedHashMap;
    }

    public e(x xVar, int i3) {
        this.f800a = i3;
        switch (i3) {
            case 20:
                this.f802d = new p082g1.a(this, 1);
                this.f803e = new com.ugreen.unisdk.h6magic.custom.ota.e(this, 6);
                this.f801b = xVar;
                this.c = new e(xVar, 19);
                break;
            default:
                this.f801b = new p045d6.h(7);
                this.c = o.s(10L, TimeUnit.SECONDS, xVar);
                this.f802d = new g6.l(this, 0);
                this.f803e = new p045d6.h(5);
                break;
        }
    }

    public e(Context context, com.ugreen.unisdk.h6magic.jl.operate.c cVar, p185oa.b bVar, String str, com.ugreen.unisdk.h6magic.utlis.h hVar) {
        this.f800a = 17;
        this.f801b = cVar;
        this.c = bVar;
        this.f802d = str;
        this.f803e = hVar;
    }

    public e(z zVar, kotlin.reflect.jvm.internal.impl.load.kotlin.u uVar) {
        this.f800a = 26;
        this.f803e = zVar;
        this.f800a = 26;
        this.f802d = zVar;
        this.f801b = uVar;
        this.c = new ArrayList();
    }

    public e(J5.e eVar, com.ugreen.iot.viewModel.P p3, Long l3, Long l10) {
        this.f800a = 2;
        this.f803e = eVar;
        this.f801b = p3;
        this.c = l3;
        this.f802d = l10;
    }

    public e(kotlin.reflect.jvm.internal.impl.load.kotlin.g gVar, kotlin.reflect.jvm.internal.impl.name.h hVar, y1 y1Var) {
        this.f800a = 28;
        this.c = gVar;
        this.f802d = hVar;
        this.f803e = y1Var;
        this.f801b = new ArrayList();
    }

    public e(y1 y1Var, e eVar, ArrayList arrayList) {
        this.f800a = 27;
        this.c = y1Var;
        this.f802d = eVar;
        this.f803e = arrayList;
        this.f801b = y1Var;
    }

    public e(M m2, L l3) {
        this.f800a = 14;
        this.f803e = m2;
        this.c = (Q3.f) m2.f20669g;
        this.f802d = (Q3.f) m2.f20670h;
        this.f801b = l3;
    }

    public e(InterfaceC0386n interfaceC0386n) {
        this.f800a = 8;
        this.f801b = interfaceC0386n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0395x interfaceC0395x) {
        this(new p056e1.h(interfaceC0395x, 15));
        this.f800a = 8;
    }
}
