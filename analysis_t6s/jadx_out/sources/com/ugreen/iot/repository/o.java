package com.ugreen.iot.repository;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f28443a = new kotlinx.coroutines.sync.d();

    public static MMKV b() {
        w2.c cVar = com.ugreen.common.h.f27662b;
        return AbstractC1141j.i(com.ugreen.common.h.b(cVar.q(), "cur_info").i(ak.f23976a), "-info", cVar.q());
    }

    public static ArrayList c(MMKV mmkv) {
        ArrayList arrayList = (ArrayList) new Gson().fromJson(mmkv.j(com.ugreen.common.g.f27661z, ""), new n().getType());
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(DeviceBean deviceBean, boolean z10, ContinuationImpl continuationImpl) throws Throwable {
        DeviceBindRepository$addIfAbsent$1 deviceBindRepository$addIfAbsent$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        if (continuationImpl instanceof DeviceBindRepository$addIfAbsent$1) {
            deviceBindRepository$addIfAbsent$1 = (DeviceBindRepository$addIfAbsent$1) continuationImpl;
            int i3 = deviceBindRepository$addIfAbsent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceBindRepository$addIfAbsent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceBindRepository$addIfAbsent$1 = new DeviceBindRepository$addIfAbsent$1(this, continuationImpl);
            }
        } else {
            deviceBindRepository$addIfAbsent$1 = new DeviceBindRepository$addIfAbsent$1(this, continuationImpl);
        }
        Object obj = deviceBindRepository$addIfAbsent$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceBindRepository$addIfAbsent$1.label;
        boolean z11 = true;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                deviceBindRepository$addIfAbsent$1.L$0 = deviceBean;
                dVar = this.f28443a;
                deviceBindRepository$addIfAbsent$1.L$1 = dVar;
                deviceBindRepository$addIfAbsent$1.Z$0 = z10;
                deviceBindRepository$addIfAbsent$1.label = 1;
                if (dVar.c(deviceBindRepository$addIfAbsent$1) != obj2) {
                }
                aVar = dVar;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) deviceBindRepository$addIfAbsent$1.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar2 = aVar2;
                    Boolean boolValueOf = Boolean.valueOf(z11);
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return boolValueOf;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            z10 = deviceBindRepository$addIfAbsent$1.Z$0;
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) deviceBindRepository$addIfAbsent$1.L$1;
            DeviceBean deviceBean2 = (DeviceBean) deviceBindRepository$addIfAbsent$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar3;
            deviceBean = deviceBean2;
            aVar = dVar;
            String mac = deviceBean.getMac();
            if (mac == null) {
                aVar2 = aVar;
                z11 = false;
            } else {
                if (kotlin.text.q.N0(mac)) {
                    mac = null;
                }
                if (mac != null) {
                    MMKV mmkvB = b();
                    ArrayList arrayListC = c(mmkvB);
                    if (!arrayListC.isEmpty()) {
                        Iterator it = arrayListC.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (kotlin.jvm.internal.h.b(((DeviceBean) it.next()).getMac(), mac)) {
                                }
                            }
                        }
                    }
                    if (z10) {
                        arrayListC.add(0, deviceBean);
                    } else {
                        arrayListC.add(deviceBean);
                    }
                    mmkvB.m(com.ugreen.common.g.f27661z, new Gson().toJson(arrayListC));
                    try {
                        we.d.b().e(new com.ugreen.common.c("add_bind_dev", null, 6));
                        deviceBindRepository$addIfAbsent$1.L$0 = aVar;
                        deviceBindRepository$addIfAbsent$1.L$1 = null;
                        deviceBindRepository$addIfAbsent$1.label = 2;
                        if (d(deviceBean, mac, deviceBindRepository$addIfAbsent$1) != obj2) {
                            aVar2 = aVar;
                        }
                        aVar = dVar;
                        return obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2 = aVar;
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        throw th;
                    }
                }
                aVar2 = aVar;
                z11 = false;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z11);
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            return boolValueOf2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:53:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ca -> B:38:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(com.ugreen.data.DeviceBean r17, java.lang.String r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.repository.o.d(com.ugreen.data.DeviceBean, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
