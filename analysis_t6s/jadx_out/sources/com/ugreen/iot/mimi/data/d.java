package com.ugreen.iot.mimi.data;

import K9.n;
import K9.o;
import android.os.Handler;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.common.l;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.mimi.api.MimiAccountRequiredException;
import com.ugreen.mimi.domain.model.MimiStage;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import com.ugreen.rnmodule.ear.mimi.MimiRnException;
import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements U9.a, J9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f28412a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f28413b = new Object();
    public static final kotlinx.coroutines.internal.e c = D.c(G2.a.H(L.f35054a, D.e()));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlinx.coroutines.sync.d f28414d = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlinx.coroutines.sync.d f28415e = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final L0 f28416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L0 f28417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f28418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static a f28419i;
    public static final LinkedHashMap j;

    static {
        L0 l0B = AbstractC2086k.b(0, 32, null, 5);
        f28416f = l0B;
        f28417g = l0B;
        j = new LinkedHashMap();
    }

    public static final a j() {
        a aVar;
        synchronized (f28413b) {
            aVar = f28419i;
            if (aVar == null) {
                throw new MimiRnException(1706, "No active Mimi device session", null, 4, null);
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0303 A[Catch: all -> 0x0341, TryCatch #0 {all -> 0x0341, blocks: (B:107:0x02f3, B:109:0x0303, B:113:0x0317, B:114:0x0340, B:117:0x0343, B:118:0x0388), top: B:134:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0312  */
    /* JADX WARN: Code duplicated, block: B:112:0x0315  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0219  */
    /* JADX WARN: Code duplicated, block: B:66:0x025e A[Catch: all -> 0x027a, TimeoutCancellationException -> 0x027e, TryCatch #15 {TimeoutCancellationException -> 0x027e, all -> 0x027a, blocks: (B:64:0x021a, B:66:0x025e, B:68:0x0262, B:76:0x0287, B:78:0x028b, B:86:0x029f, B:87:0x02a9, B:85:0x029a), top: B:144:0x021a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0262 A[Catch: all -> 0x027a, TimeoutCancellationException -> 0x027e, TryCatch #15 {TimeoutCancellationException -> 0x027e, all -> 0x027a, blocks: (B:64:0x021a, B:66:0x025e, B:68:0x0262, B:76:0x0287, B:78:0x028b, B:86:0x029f, B:87:0x02a9, B:85:0x029a), top: B:144:0x021a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0282  */
    /* JADX WARN: Code duplicated, block: B:75:0x0285  */
    /* JADX WARN: Code duplicated, block: B:78:0x028b A[Catch: all -> 0x027a, TimeoutCancellationException -> 0x027e, TryCatch #15 {TimeoutCancellationException -> 0x027e, all -> 0x027a, blocks: (B:64:0x021a, B:66:0x025e, B:68:0x0262, B:76:0x0287, B:78:0x028b, B:86:0x029f, B:87:0x02a9, B:85:0x029a), top: B:144:0x021a }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0291  */
    /* JADX WARN: Code duplicated, block: B:81:0x0292  */
    /* JADX WARN: Code duplicated, block: B:83:0x0295  */
    /* JADX WARN: Code duplicated, block: B:88:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0262, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    public static final Object k(d dVar, MimiRnFirmwareOperation mimiRnFirmwareOperation, Map map, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$requestFirmware$1 appMimiRnProvider$requestFirmware$1;
        String string;
        b bVar;
        String str;
        String str2;
        CoroutineSingletons coroutineSingletons;
        AppMimiRnProvider$requestFirmware$1 appMimiRnProvider$requestFirmware$2;
        MimiRnFirmwareOperation mimiRnFirmwareOperation2;
        String strF;
        String str3;
        b bVar2;
        MimiRnFirmwareOperation mimiRnFirmwareOperation3;
        String message;
        String strK1;
        U9.e eVar;
        Integer num;
        String str4;
        String strConcat;
        dVar.getClass();
        String str5 = "Mimi firmware request failed";
        String str6 = " (status=";
        String str7 = "ack.await.complete requestId=";
        if (continuationImpl instanceof AppMimiRnProvider$requestFirmware$1) {
            appMimiRnProvider$requestFirmware$1 = (AppMimiRnProvider$requestFirmware$1) continuationImpl;
            int i3 = appMimiRnProvider$requestFirmware$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$requestFirmware$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$requestFirmware$1 = new AppMimiRnProvider$requestFirmware$1(dVar, continuationImpl);
            }
        } else {
            appMimiRnProvider$requestFirmware$1 = new AppMimiRnProvider$requestFirmware$1(dVar, continuationImpl);
        }
        AppMimiRnProvider$requestFirmware$1 appMimiRnProvider$requestFirmware$3 = appMimiRnProvider$requestFirmware$1;
        Object objO = appMimiRnProvider$requestFirmware$3.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r8 = appMimiRnProvider$requestFirmware$3.label;
        try {
            if (r8 != 0) {
                if (r8 == 1) {
                    b bVar3 = (b) appMimiRnProvider$requestFirmware$3.L$1;
                    mimiRnFirmwareOperation2 = (MimiRnFirmwareOperation) appMimiRnProvider$requestFirmware$3.L$0;
                    try {
                        kotlin.f.b(objO);
                        str = "ack.await.timeout requestId=";
                        str2 = "request.failed requestId=";
                        appMimiRnProvider$requestFirmware$2 = appMimiRnProvider$requestFirmware$3;
                        bVar2 = bVar3;
                        coroutineSingletons = coroutineSingletons2;
                        try {
                            try {
                                u("event.emit.complete requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", subscribers=" + f28416f.i().getValue());
                                u("ack.await.start requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", timeoutMs=8000");
                                str3 = null;
                                try {
                                    AppMimiRnProvider$requestFirmware$completion$1 appMimiRnProvider$requestFirmware$completion$1 = new AppMimiRnProvider$requestFirmware$completion$1(bVar2, null);
                                    appMimiRnProvider$requestFirmware$2.L$0 = mimiRnFirmwareOperation2;
                                    appMimiRnProvider$requestFirmware$2.L$1 = bVar2;
                                    appMimiRnProvider$requestFirmware$2.label = 2;
                                    objO = D.O(8000L, appMimiRnProvider$requestFirmware$completion$1, appMimiRnProvider$requestFirmware$2);
                                    if (objO != coroutineSingletons) {
                                        mimiRnFirmwareOperation3 = mimiRnFirmwareOperation2;
                                        eVar = (U9.e) objO;
                                        u(str7 + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", success=" + eVar.f5248b + ", statusCode=" + eVar.c + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e));
                                        if (eVar.f5248b) {
                                            synchronized (f28413b) {
                                                u("request.finished requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", pendingCount=" + v());
                                                return m.f33901a;
                                            }
                                        }
                                        num = eVar.c;
                                        if (num != null) {
                                            str4 = str6 + num.intValue() + ")";
                                        } else {
                                            str4 = str3;
                                        }
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        strConcat = eVar.f5249d;
                                        if (strConcat == null) {
                                            strConcat = str5.concat(str4);
                                        } else {
                                            if (q.N0(strConcat)) {
                                                strConcat = str3;
                                            }
                                            if (strConcat == null) {
                                                strConcat = str5.concat(str4);
                                            }
                                        }
                                        throw new MimiRnException(1704, strConcat, null, 4, null);
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str3 = null;
                            }
                        } catch (TimeoutCancellationException e10) {
                            e = e10;
                            t(str + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e) + ", subscribers=" + f28416f.i().getValue());
                            throw new MimiRnException(1705, "Mimi firmware request timed out", e);
                        }
                    } catch (TimeoutCancellationException e11) {
                        e = e11;
                        bVar2 = bVar3;
                        str = "ack.await.timeout requestId=";
                        t(str + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e) + ", subscribers=" + f28416f.i().getValue());
                        throw new MimiRnException(1705, "Mimi firmware request timed out", e);
                    } catch (Throwable th3) {
                        th = th3;
                        bVar2 = bVar3;
                        str2 = "request.failed requestId=";
                        str3 = null;
                        String str8 = bVar2.f28406a;
                        String simpleName = th.getClass().getSimpleName();
                        message = th.getMessage();
                        if (message != null) {
                            strK1 = q.k1(240, x.r0('\n', message, ' '));
                        } else {
                            strK1 = str3;
                        }
                        if (strK1 == null) {
                            strK1 = "";
                        }
                        t(str2 + str8 + ", operation=" + mimiRnFirmwareOperation2 + ", type=" + simpleName + ", message=" + strK1);
                        throw th;
                    }
                } else {
                    if (r8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar2 = (b) appMimiRnProvider$requestFirmware$3.L$1;
                    mimiRnFirmwareOperation3 = (MimiRnFirmwareOperation) appMimiRnProvider$requestFirmware$3.L$0;
                    try {
                        kotlin.f.b(objO);
                        str = "ack.await.timeout requestId=";
                        str2 = "request.failed requestId=";
                        str5 = "Mimi firmware request failed";
                        str6 = " (status=";
                        str7 = "ack.await.complete requestId=";
                        str3 = null;
                        try {
                            eVar = (U9.e) objO;
                            u(str7 + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", success=" + eVar.f5248b + ", statusCode=" + eVar.c + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e));
                            if (eVar.f5248b) {
                                synchronized (f28413b) {
                                }
                                u("request.finished requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", pendingCount=" + v());
                                return m.f33901a;
                            }
                            num = eVar.c;
                            if (num != null) {
                                str4 = str6 + num.intValue() + ")";
                            } else {
                                str4 = str3;
                            }
                            if (str4 == null) {
                                str4 = "";
                            }
                            strConcat = eVar.f5249d;
                            if (strConcat == null) {
                                strConcat = str5.concat(str4);
                            } else {
                                if (q.N0(strConcat)) {
                                    strConcat = str3;
                                }
                                if (strConcat == null) {
                                    strConcat = str5.concat(str4);
                                }
                            }
                            throw new MimiRnException(1704, strConcat, null, 4, null);
                        } catch (TimeoutCancellationException e12) {
                            e = e12;
                            mimiRnFirmwareOperation2 = mimiRnFirmwareOperation3;
                            t(str + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e) + ", subscribers=" + f28416f.i().getValue());
                            throw new MimiRnException(1705, "Mimi firmware request timed out", e);
                        } catch (Throwable th4) {
                            th = th4;
                            mimiRnFirmwareOperation2 = mimiRnFirmwareOperation3;
                        }
                    } catch (TimeoutCancellationException e13) {
                        e = e13;
                        mimiRnFirmwareOperation2 = mimiRnFirmwareOperation3;
                        str = "ack.await.timeout requestId=";
                        t(str + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e) + ", subscribers=" + f28416f.i().getValue());
                        throw new MimiRnException(1705, "Mimi firmware request timed out", e);
                    } catch (Throwable th5) {
                        th = th5;
                        mimiRnFirmwareOperation2 = mimiRnFirmwareOperation3;
                        str2 = "request.failed requestId=";
                        str3 = null;
                    }
                }
                String str9 = bVar2.f28406a;
                String simpleName2 = th.getClass().getSimpleName();
                message = th.getMessage();
                if (message != null) {
                    strK1 = q.k1(240, x.r0('\n', message, ' '));
                } else {
                    strK1 = str3;
                }
                if (strK1 == null) {
                    strK1 = "";
                }
                t(str2 + str9 + ", operation=" + mimiRnFirmwareOperation2 + ", type=" + simpleName2 + ", message=" + strK1);
                throw th;
            }
            kotlin.f.b(objO);
            synchronized (f28413b) {
                a aVar = f28419i;
                if (aVar == null) {
                    throw new MimiRnException(1706, "No active Mimi device session", null, 4, null);
                }
                string = UUID.randomUUID().toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                str = "ack.await.timeout requestId=";
                str2 = "request.failed requestId=";
                coroutineSingletons = coroutineSingletons2;
                appMimiRnProvider$requestFirmware$2 = appMimiRnProvider$requestFirmware$3;
                mimiRnFirmwareOperation2 = mimiRnFirmwareOperation;
                bVar = new b(string, aVar.f28399a.f5252a, aVar.c, mimiRnFirmwareOperation2, System.currentTimeMillis(), D.b());
                j.put(string, bVar);
            }
            switch (c.f28411a[mimiRnFirmwareOperation2.ordinal()]) {
                case 1:
                    Object obj = map.get("presetPayload");
                    List list = obj instanceof List ? (List) obj : null;
                    strF = "presetPayloadSize=" + (list != null ? Integer.valueOf(list.size()) : null);
                    break;
                case 2:
                    strF = androidx.media3.common.d.f(map.get("isEnabled"), "isEnabled=");
                    break;
                case 3:
                    strF = androidx.media3.common.d.f(map.get("intensity"), "intensity=");
                    break;
                case 4:
                case 5:
                case 6:
                    strF = "payload=empty";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            L0 l3 = f28416f;
            u("request.created requestId=" + string + ", operation=" + mimiRnFirmwareOperation2 + ", " + strF + ", subscribers=" + l3.i().getValue() + ", pendingCount=" + v());
            try {
                u("event.emit.start requestId=" + string + ", operation=" + mimiRnFirmwareOperation2 + ", subscribers=" + l3.i().getValue());
                U9.b bVar4 = new U9.b(new U9.f(string, mimiRnFirmwareOperation2, map));
                appMimiRnProvider$requestFirmware$2.L$0 = mimiRnFirmwareOperation2;
                appMimiRnProvider$requestFirmware$2.L$1 = bVar;
                appMimiRnProvider$requestFirmware$2.label = 1;
                if (l3.emit(bVar4, appMimiRnProvider$requestFirmware$2) != coroutineSingletons) {
                    bVar2 = bVar;
                    u("event.emit.complete requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", subscribers=" + f28416f.i().getValue());
                    u("ack.await.start requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", timeoutMs=8000");
                    str3 = null;
                    AppMimiRnProvider$requestFirmware$completion$1 appMimiRnProvider$requestFirmware$completion$2 = new AppMimiRnProvider$requestFirmware$completion$1(bVar2, null);
                    appMimiRnProvider$requestFirmware$2.L$0 = mimiRnFirmwareOperation2;
                    appMimiRnProvider$requestFirmware$2.L$1 = bVar2;
                    appMimiRnProvider$requestFirmware$2.label = 2;
                    objO = D.O(8000L, appMimiRnProvider$requestFirmware$completion$2, appMimiRnProvider$requestFirmware$2);
                    if (objO != coroutineSingletons) {
                        mimiRnFirmwareOperation3 = mimiRnFirmwareOperation2;
                        eVar = (U9.e) objO;
                        u(str7 + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", success=" + eVar.f5248b + ", statusCode=" + eVar.c + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e));
                        if (eVar.f5248b) {
                            synchronized (f28413b) {
                                u("request.finished requestId=" + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation3 + ", pendingCount=" + v());
                                return m.f33901a;
                            }
                        }
                        num = eVar.c;
                        if (num != null) {
                            str4 = str6 + num.intValue() + ")";
                        } else {
                            str4 = str3;
                        }
                        if (str4 == null) {
                            str4 = "";
                        }
                        strConcat = eVar.f5249d;
                        if (strConcat == null) {
                            strConcat = str5.concat(str4);
                        } else {
                            if (q.N0(strConcat)) {
                                strConcat = str3;
                            }
                            if (strConcat == null) {
                                strConcat = str5.concat(str4);
                            }
                        }
                        throw new MimiRnException(1704, strConcat, null, 4, null);
                    }
                }
                return coroutineSingletons;
            } catch (TimeoutCancellationException e14) {
                e = e14;
                bVar2 = bVar;
                t(str + bVar2.f28406a + ", operation=" + mimiRnFirmwareOperation2 + ", elapsedMs=" + (System.currentTimeMillis() - bVar2.f28409e) + ", subscribers=" + f28416f.i().getValue());
                throw new MimiRnException(1705, "Mimi firmware request timed out", e);
            } catch (Throwable th6) {
                th = th6;
                str3 = null;
                bVar2 = bVar;
            }
        } catch (Throwable th7) {
            synchronized (f28413b) {
                u("request.finished requestId=" + "event.emit.complete requestId=".f28406a + ", operation=" + ((Object) r8) + ", pendingCount=" + v());
                throw th7;
            }
        }
    }

    public static void l(String str) {
        MimiRnException mimiRnException = new MimiRnException(1707, str, null, 4, null);
        LinkedHashMap linkedHashMap = j;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f28410f.Y(new C2130t(mimiRnException, false));
        }
        linkedHashMap.clear();
    }

    public static void n(String str) {
        a aVar;
        synchronized (f28413b) {
            l("Mimi device session cleared");
            aVar = f28419i;
            f28419i = null;
        }
        if (aVar == null) {
            return;
        }
        q(aVar, str);
    }

    public static void o(a aVar, String str) {
        a aVar2;
        synchronized (f28413b) {
            a aVar3 = f28419i;
            aVar2 = null;
            if (aVar3 != null && aVar3.c == aVar.c) {
                l(str);
                a aVar4 = f28419i;
                f28419i = null;
                aVar2 = aVar4;
            }
        }
        if (aVar2 != null) {
            q(aVar2, str);
        }
    }

    public static void q(a aVar, String str) {
        U9.g gVar = aVar.f28399a;
        D.A(c, null, null, new AppMimiRnProvider$emitInactiveState$1(new U9.i(false, gVar.f5252a, aVar.f28400b, Integer.valueOf(gVar.c), aVar.f28401d, aVar.f28402e, false, false, str), null), 3);
    }

    public static Object r(a aVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        U9.g gVar = aVar.f28399a;
        Object objEmit = f28416f.emit(new U9.c(new U9.i(true, gVar.f5252a, aVar.f28400b, Integer.valueOf(gVar.c), aVar.f28401d, aVar.f28402e, aVar.f28403f, aVar.f28404g, str)), continuationImpl);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : m.f33901a;
    }

    public static void t(String str) {
        boolean z10 = l.f27667a;
        AbstractC1141j.z("[MimiBridgeTrace] ", str, "AppMimiRnProvider");
    }

    public static void u(String str) {
        boolean z10 = l.f27667a;
        D0.c.B("[MimiBridgeTrace] ", str, "AppMimiRnProvider");
    }

    public static int v() {
        int size;
        synchronized (f28413b) {
            size = j.size();
        }
        return size;
    }

    public static MimiRnException y(Throwable th) {
        int i3;
        if (th instanceof MimiRnException) {
            return (MimiRnException) th;
        }
        if (th instanceof MimiAccountRequiredException) {
            i3 = 1700;
        } else {
            com.ugreen.mimi.api.d dVar = com.ugreen.mimi.api.f.f29329b;
            if (dVar == null) {
                throw new IllegalStateException("MimiFeature has not been installed");
            }
            Object value = dVar.f29315g.f35163a.getValue();
            K9.f fVar = value instanceof K9.f ? (K9.f) value : null;
            i3 = (fVar != null ? fVar.f3091a : null) == MimiStage.IDENTITY ? 1701 : 1702;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        if (q.N0(message)) {
            message = "Mimi ProcessingSession activation failed";
        }
        return new MimiRnException(i3, message, th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object a(Continuation continuation) {
        AppMimiRnProvider$endHearingTest$1 appMimiRnProvider$endHearingTest$1;
        if (continuation instanceof AppMimiRnProvider$endHearingTest$1) {
            appMimiRnProvider$endHearingTest$1 = (AppMimiRnProvider$endHearingTest$1) continuation;
            int i3 = appMimiRnProvider$endHearingTest$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$endHearingTest$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$endHearingTest$1 = new AppMimiRnProvider$endHearingTest$1(this, continuation);
            }
        } else {
            appMimiRnProvider$endHearingTest$1 = new AppMimiRnProvider$endHearingTest$1(this, continuation);
        }
        Object obj = appMimiRnProvider$endHearingTest$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$endHearingTest$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$endHearingTest$2 = new AppMimiRnProvider$endHearingTest$2(null);
        appMimiRnProvider$endHearingTest$1.label = 1;
        Object objZ = z(appMimiRnProvider$endHearingTest$2, appMimiRnProvider$endHearingTest$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    @Override // J9.a
    public final void b(String reason) {
        kotlin.jvm.internal.h.g(reason, "reason");
        synchronized (f28413b) {
            l(reason);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object c(Continuation continuation) {
        AppMimiRnProvider$startHearingTest$1 appMimiRnProvider$startHearingTest$1;
        if (continuation instanceof AppMimiRnProvider$startHearingTest$1) {
            appMimiRnProvider$startHearingTest$1 = (AppMimiRnProvider$startHearingTest$1) continuation;
            int i3 = appMimiRnProvider$startHearingTest$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$startHearingTest$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$startHearingTest$1 = new AppMimiRnProvider$startHearingTest$1(this, continuation);
            }
        } else {
            appMimiRnProvider$startHearingTest$1 = new AppMimiRnProvider$startHearingTest$1(this, continuation);
        }
        Object obj = appMimiRnProvider$startHearingTest$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$startHearingTest$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$startHearingTest$2 = new AppMimiRnProvider$startHearingTest$2(null);
        appMimiRnProvider$startHearingTest$1.label = 1;
        Object objZ = z(appMimiRnProvider$startHearingTest$2, appMimiRnProvider$startHearingTest$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object d(double d10, Continuation continuation) throws Throwable {
        AppMimiRnProvider$setIntensity$1 appMimiRnProvider$setIntensity$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Object objZ;
        kotlinx.coroutines.sync.a aVar3;
        if (continuation instanceof AppMimiRnProvider$setIntensity$1) {
            appMimiRnProvider$setIntensity$1 = (AppMimiRnProvider$setIntensity$1) continuation;
            int i3 = appMimiRnProvider$setIntensity$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$setIntensity$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$setIntensity$1 = new AppMimiRnProvider$setIntensity$1(this, continuation);
            }
        } else {
            appMimiRnProvider$setIntensity$1 = new AppMimiRnProvider$setIntensity$1(this, continuation);
        }
        Object obj = appMimiRnProvider$setIntensity$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$setIntensity$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                dVar = f28415e;
                appMimiRnProvider$setIntensity$1.L$0 = dVar;
                appMimiRnProvider$setIntensity$1.D$0 = d10;
                appMimiRnProvider$setIntensity$1.label = 1;
                if (dVar.c(appMimiRnProvider$setIntensity$1) != coroutineSingletons) {
                }
                aVar = dVar;
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) appMimiRnProvider$setIntensity$1.L$0;
                try {
                    kotlin.f.b(obj);
                    objZ = ((Result) obj).getValue();
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return objZ;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            d10 = appMimiRnProvider$setIntensity$1.D$0;
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) appMimiRnProvider$setIntensity$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            aVar = dVar;
            d dVar2 = f28412a;
            AppMimiRnProvider$setIntensity$2$1 appMimiRnProvider$setIntensity$2$1 = new AppMimiRnProvider$setIntensity$2$1(d10, null);
            appMimiRnProvider$setIntensity$1.L$0 = aVar;
            appMimiRnProvider$setIntensity$1.label = 2;
            objZ = dVar2.z(appMimiRnProvider$setIntensity$2$1, appMimiRnProvider$setIntensity$1);
            if (objZ != coroutineSingletons) {
                aVar3 = aVar;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return objZ;
            }
            aVar = dVar;
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object e(n nVar, Continuation continuation) {
        AppMimiRnProvider$applyPreset$1 appMimiRnProvider$applyPreset$1;
        if (continuation instanceof AppMimiRnProvider$applyPreset$1) {
            appMimiRnProvider$applyPreset$1 = (AppMimiRnProvider$applyPreset$1) continuation;
            int i3 = appMimiRnProvider$applyPreset$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$applyPreset$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$applyPreset$1 = new AppMimiRnProvider$applyPreset$1(this, continuation);
            }
        } else {
            appMimiRnProvider$applyPreset$1 = new AppMimiRnProvider$applyPreset$1(this, continuation);
        }
        Object obj = appMimiRnProvider$applyPreset$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$applyPreset$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$applyPreset$2 = new AppMimiRnProvider$applyPreset$2(nVar, null);
        appMimiRnProvider$applyPreset$1.label = 1;
        Object objZ = z(appMimiRnProvider$applyPreset$2, appMimiRnProvider$applyPreset$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    @Override // J9.a
    public final void f(String reason) {
        kotlin.jvm.internal.h.g(reason, "reason");
        n(reason);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object g(Continuation continuation) {
        AppMimiRnProvider$clearUserData$1 appMimiRnProvider$clearUserData$1;
        if (continuation instanceof AppMimiRnProvider$clearUserData$1) {
            appMimiRnProvider$clearUserData$1 = (AppMimiRnProvider$clearUserData$1) continuation;
            int i3 = appMimiRnProvider$clearUserData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$clearUserData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$clearUserData$1 = new AppMimiRnProvider$clearUserData$1(this, continuation);
            }
        } else {
            appMimiRnProvider$clearUserData$1 = new AppMimiRnProvider$clearUserData$1(this, continuation);
        }
        Object obj = appMimiRnProvider$clearUserData$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$clearUserData$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$clearUserData$2 = new AppMimiRnProvider$clearUserData$2(null);
        appMimiRnProvider$clearUserData$1.label = 1;
        Object objZ = z(appMimiRnProvider$clearUserData$2, appMimiRnProvider$clearUserData$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object h(boolean z10, Continuation continuation) {
        AppMimiRnProvider$setEnabled$1 appMimiRnProvider$setEnabled$1;
        if (continuation instanceof AppMimiRnProvider$setEnabled$1) {
            appMimiRnProvider$setEnabled$1 = (AppMimiRnProvider$setEnabled$1) continuation;
            int i3 = appMimiRnProvider$setEnabled$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$setEnabled$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$setEnabled$1 = new AppMimiRnProvider$setEnabled$1(this, continuation);
            }
        } else {
            appMimiRnProvider$setEnabled$1 = new AppMimiRnProvider$setEnabled$1(this, continuation);
        }
        Object obj = appMimiRnProvider$setEnabled$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$setEnabled$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$setEnabled$2 = new AppMimiRnProvider$setEnabled$2(z10, null);
        appMimiRnProvider$setEnabled$1.label = 1;
        Object objZ = z(appMimiRnProvider$setEnabled$2, appMimiRnProvider$setEnabled$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object i(Continuation continuation) {
        AppMimiRnProvider$clearPreset$1 appMimiRnProvider$clearPreset$1;
        if (continuation instanceof AppMimiRnProvider$clearPreset$1) {
            appMimiRnProvider$clearPreset$1 = (AppMimiRnProvider$clearPreset$1) continuation;
            int i3 = appMimiRnProvider$clearPreset$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$clearPreset$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$clearPreset$1 = new AppMimiRnProvider$clearPreset$1(this, continuation);
            }
        } else {
            appMimiRnProvider$clearPreset$1 = new AppMimiRnProvider$clearPreset$1(this, continuation);
        }
        Object obj = appMimiRnProvider$clearPreset$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$clearPreset$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        Function1 appMimiRnProvider$clearPreset$2 = new AppMimiRnProvider$clearPreset$2(null);
        appMimiRnProvider$clearPreset$1.label = 1;
        Object objZ = z(appMimiRnProvider$clearPreset$2, appMimiRnProvider$clearPreset$1);
        return objZ == obj2 ? obj2 : objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(ContinuationImpl continuationImpl) {
        AppMimiRnProvider$clearDeviceSettings$1 appMimiRnProvider$clearDeviceSettings$1;
        Object objF;
        if (continuationImpl instanceof AppMimiRnProvider$clearDeviceSettings$1) {
            appMimiRnProvider$clearDeviceSettings$1 = (AppMimiRnProvider$clearDeviceSettings$1) continuationImpl;
            int i3 = appMimiRnProvider$clearDeviceSettings$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$clearDeviceSettings$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$clearDeviceSettings$1 = new AppMimiRnProvider$clearDeviceSettings$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$clearDeviceSettings$1 = new AppMimiRnProvider$clearDeviceSettings$1(this, continuationImpl);
        }
        Object obj = appMimiRnProvider$clearDeviceSettings$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$clearDeviceSettings$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (com.ugreen.mimi.api.f.f29329b == null) {
                return Result.m708constructorimpl(m.f33901a);
            }
            com.ugreen.mimi.api.d dVar = com.ugreen.mimi.api.f.f29329b;
            if (dVar == null) {
                throw new IllegalStateException("MimiFeature has not been installed");
            }
            appMimiRnProvider$clearDeviceSettings$1.label = 1;
            objF = dVar.f(appMimiRnProvider$clearDeviceSettings$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objF = ((Result) obj).getValue();
        }
        if (Result.m715isSuccessimpl(objF)) {
            n("deviceSettingsCleared");
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$disconnectDevice$1 appMimiRnProvider$disconnectDevice$1;
        a aVar;
        Object objH;
        if (continuationImpl instanceof AppMimiRnProvider$disconnectDevice$1) {
            appMimiRnProvider$disconnectDevice$1 = (AppMimiRnProvider$disconnectDevice$1) continuationImpl;
            int i3 = appMimiRnProvider$disconnectDevice$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$disconnectDevice$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$disconnectDevice$1 = new AppMimiRnProvider$disconnectDevice$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$disconnectDevice$1 = new AppMimiRnProvider$disconnectDevice$1(this, continuationImpl);
        }
        Object obj = appMimiRnProvider$disconnectDevice$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$disconnectDevice$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            synchronized (f28413b) {
                aVar = f28419i;
            }
            if (aVar != null && !aVar.f28399a.f5252a.equals(str)) {
                return Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1706, "Mimi session belongs to another device", null, 4, null)));
            }
            com.ugreen.mimi.api.d dVar = com.ugreen.mimi.api.f.f29329b;
            if (dVar == null) {
                throw new IllegalStateException("MimiFeature has not been installed");
            }
            appMimiRnProvider$disconnectDevice$1.label = 1;
            objH = dVar.h(str, appMimiRnProvider$disconnectDevice$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objH = ((Result) obj).getValue();
        }
        if (Result.m715isSuccessimpl(objH)) {
            n("deviceDisconnected");
            Handler handler = com.ugreen.mimi.presentation.c.f29344a;
            MimiProfileActivity mimiProfileActivity = (MimiProfileActivity) com.ugreen.mimi.presentation.c.f29345b.get();
            if (mimiProfileActivity != null) {
                com.ugreen.mimi.presentation.c.f29344a.post(new com.facebook.react.packagerconnection.a(mimiProfileActivity, 24));
            }
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(String str, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$loadLocalProductSerialNo$1 appMimiRnProvider$loadLocalProductSerialNo$1;
        String str2;
        String string;
        if (continuationImpl instanceof AppMimiRnProvider$loadLocalProductSerialNo$1) {
            appMimiRnProvider$loadLocalProductSerialNo$1 = (AppMimiRnProvider$loadLocalProductSerialNo$1) continuationImpl;
            int i3 = appMimiRnProvider$loadLocalProductSerialNo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$loadLocalProductSerialNo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$loadLocalProductSerialNo$1 = new AppMimiRnProvider$loadLocalProductSerialNo$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$loadLocalProductSerialNo$1 = new AppMimiRnProvider$loadLocalProductSerialNo$1(this, continuationImpl);
        }
        Object byMacOrDeviceUniqueCode = appMimiRnProvider$loadLocalProductSerialNo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$loadLocalProductSerialNo$1.label;
        if (i10 == 0) {
            kotlin.f.b(byMacOrDeviceUniqueCode);
            DevicesDao devicesDao = com.ugreen.db.room.base.db.e.e(AppDatabase.Companion, null, 3).devicesDao();
            appMimiRnProvider$loadLocalProductSerialNo$1.label = 1;
            byMacOrDeviceUniqueCode = devicesDao.getByMacOrDeviceUniqueCode(str, str, appMimiRnProvider$loadLocalProductSerialNo$1);
            if (byMacOrDeviceUniqueCode == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byMacOrDeviceUniqueCode);
        }
        p264v9.a aVar = (p264v9.a) byMacOrDeviceUniqueCode;
        if (aVar != null && (str2 = aVar.f37957f) != null && (string = q.l1(str2).toString()) != null) {
            String str3 = string.length() > 0 ? string : null;
            if (str3 != null) {
                return str3;
            }
        }
        throw new IllegalStateException("Current device has no local productSerialNo");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(U9.g gVar, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$prepareProcessing$1 appMimiRnProvider$prepareProcessing$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        Object value;
        kotlinx.coroutines.sync.a aVar3;
        if (continuationImpl instanceof AppMimiRnProvider$prepareProcessing$1) {
            appMimiRnProvider$prepareProcessing$1 = (AppMimiRnProvider$prepareProcessing$1) continuationImpl;
            int i3 = appMimiRnProvider$prepareProcessing$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$prepareProcessing$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$prepareProcessing$1 = new AppMimiRnProvider$prepareProcessing$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$prepareProcessing$1 = new AppMimiRnProvider$prepareProcessing$1(this, continuationImpl);
        }
        Object obj = appMimiRnProvider$prepareProcessing$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$prepareProcessing$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                appMimiRnProvider$prepareProcessing$1.L$0 = gVar;
                dVar = f28414d;
                appMimiRnProvider$prepareProcessing$1.L$1 = dVar;
                appMimiRnProvider$prepareProcessing$1.label = 1;
                if (dVar.c(appMimiRnProvider$prepareProcessing$1) != coroutineSingletons) {
                }
                aVar = dVar;
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) appMimiRnProvider$prepareProcessing$1.L$0;
                try {
                    kotlin.f.b(obj);
                    value = ((Result) obj).getValue();
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return value;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) appMimiRnProvider$prepareProcessing$1.L$1;
            U9.g gVar2 = (U9.g) appMimiRnProvider$prepareProcessing$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            gVar = gVar2;
            aVar = dVar;
            d dVar2 = f28412a;
            appMimiRnProvider$prepareProcessing$1.L$0 = aVar;
            appMimiRnProvider$prepareProcessing$1.L$1 = null;
            appMimiRnProvider$prepareProcessing$1.label = 2;
            Object objX = dVar2.x(gVar, appMimiRnProvider$prepareProcessing$1);
            if (objX != coroutineSingletons) {
                kotlinx.coroutines.sync.a aVar5 = aVar;
                value = objX;
                aVar3 = aVar5;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return value;
            }
            aVar = dVar;
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar6 = aVar;
            th = th3;
            aVar2 = aVar6;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b8 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:40:0x0087, B:42:0x008b, B:44:0x0097, B:46:0x00a1, B:48:0x00a7, B:52:0x00de, B:51:0x00b8), top: B:95:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010c A[Catch: CancellationException -> 0x011e, TryCatch #4 {CancellationException -> 0x011e, blocks: (B:57:0x0106, B:59:0x010c, B:63:0x0121, B:64:0x0128, B:74:0x0149, B:76:0x014c, B:78:0x0161, B:84:0x0182, B:85:0x0183, B:54:0x00e1, B:65:0x0129, B:67:0x012d, B:69:0x0135), top: B:101:0x00e1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0121 A[Catch: CancellationException -> 0x011e, TryCatch #4 {CancellationException -> 0x011e, blocks: (B:57:0x0106, B:59:0x010c, B:63:0x0121, B:64:0x0128, B:74:0x0149, B:76:0x014c, B:78:0x0161, B:84:0x0182, B:85:0x0183, B:54:0x00e1, B:65:0x0129, B:67:0x012d, B:69:0x0135), top: B:101:0x00e1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:76:0x014c A[Catch: CancellationException -> 0x011e, TryCatch #4 {CancellationException -> 0x011e, blocks: (B:57:0x0106, B:59:0x010c, B:63:0x0121, B:64:0x0128, B:74:0x0149, B:76:0x014c, B:78:0x0161, B:84:0x0182, B:85:0x0183, B:54:0x00e1, B:65:0x0129, B:67:0x012d, B:69:0x0135), top: B:101:0x00e1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0161 A[Catch: CancellationException -> 0x011e, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x011e, blocks: (B:57:0x0106, B:59:0x010c, B:63:0x0121, B:64:0x0128, B:74:0x0149, B:76:0x014c, B:78:0x0161, B:84:0x0182, B:85:0x0183, B:54:0x00e1, B:65:0x0129, B:67:0x012d, B:69:0x0135), top: B:101:0x00e1, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object x(U9.g gVar, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$prepareProcessingLocked$1 appMimiRnProvider$prepareProcessingLocked$1;
        U9.g gVar2;
        String str;
        a aVar;
        Object objF;
        a aVar2;
        Throwable thM711exceptionOrNullimpl;
        a aVar3;
        a aVarA;
        U9.g gVar3 = gVar;
        if (continuationImpl instanceof AppMimiRnProvider$prepareProcessingLocked$1) {
            appMimiRnProvider$prepareProcessingLocked$1 = (AppMimiRnProvider$prepareProcessingLocked$1) continuationImpl;
            int i3 = appMimiRnProvider$prepareProcessingLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$prepareProcessingLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$prepareProcessingLocked$1 = new AppMimiRnProvider$prepareProcessingLocked$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$prepareProcessingLocked$1 = new AppMimiRnProvider$prepareProcessingLocked$1(this, continuationImpl);
        }
        Object objS = appMimiRnProvider$prepareProcessingLocked$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$prepareProcessingLocked$1.label;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(objS);
                    if (com.ugreen.mimi.api.f.f29329b == null) {
                        return Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1702, "Mimi feature is not installed", null, 4, null)));
                    }
                    String str2 = gVar3.f5252a;
                    appMimiRnProvider$prepareProcessingLocked$1.L$0 = gVar3;
                    appMimiRnProvider$prepareProcessingLocked$1.label = 1;
                    objS = s(str2, appMimiRnProvider$prepareProcessingLocked$1);
                    if (objS == obj) {
                    }
                    return obj;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVarA = (a) appMimiRnProvider$prepareProcessingLocked$1.L$1;
                        aVar2 = (a) appMimiRnProvider$prepareProcessingLocked$1.L$0;
                        try {
                            kotlin.f.b(objS);
                            return Result.m708constructorimpl(new U9.h(aVarA.f28400b, aVarA.f28402e, aVarA.f28404g));
                        } catch (CancellationException e10) {
                            e = e10;
                            o(aVar2, "Mimi Processing preparation was cancelled");
                            throw e;
                        }
                    }
                    a aVar4 = (a) appMimiRnProvider$prepareProcessingLocked$1.L$0;
                    try {
                        kotlin.f.b(objS);
                        objF = ((Result) objS).getValue();
                        aVar = aVar4;
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objF);
                        if (thM711exceptionOrNullimpl != null) {
                            o(aVar, "Mimi Processing preparation failed");
                            return Result.m708constructorimpl(kotlin.f.a(y(thM711exceptionOrNullimpl)));
                        }
                        kotlin.f.b(objF);
                        o oVar = (o) objF;
                        synchronized (f28413b) {
                            aVar3 = f28419i;
                            if (aVar3 == null && aVar3.c == aVar.c) {
                                aVarA = a.a(aVar3, null, null, oVar.f3102b, false, oVar.c, false, 175);
                                f28419i = aVarA;
                            } else {
                                aVarA = null;
                            }
                        }
                        if (aVarA == null) {
                            return Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1706, "Mimi device changed during preparation", null, 4, null)));
                        }
                        appMimiRnProvider$prepareProcessingLocked$1.L$0 = aVar;
                        appMimiRnProvider$prepareProcessingLocked$1.L$1 = aVarA;
                        appMimiRnProvider$prepareProcessingLocked$1.label = 3;
                        if (r(aVarA, "prepared", appMimiRnProvider$prepareProcessingLocked$1) != obj) {
                            aVar2 = aVar;
                            return Result.m708constructorimpl(new U9.h(aVarA.f28400b, aVarA.f28402e, aVarA.f28404g));
                        }
                        return obj;
                    } catch (CancellationException e11) {
                        e = e11;
                        aVar2 = aVar4;
                        o(aVar2, "Mimi Processing preparation was cancelled");
                        throw e;
                    }
                }
                gVar3 = (U9.g) appMimiRnProvider$prepareProcessingLocked$1.L$0;
                kotlin.f.b(objS);
                com.ugreen.mimi.api.h hVar = com.ugreen.mimi.api.h.f29332a;
                K9.b bVar = new K9.b(aVar.f28400b, gVar2.f5252a, gVar2.f5253b, gVar2.c, gVar2.f5254d, gVar2.f5255e, gVar2.f5256f, str);
                appMimiRnProvider$prepareProcessingLocked$1.L$0 = aVar;
                appMimiRnProvider$prepareProcessingLocked$1.label = 2;
                objF = hVar.f(bVar, appMimiRnProvider$prepareProcessingLocked$1);
                if (objF != obj) {
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objF);
                    if (thM711exceptionOrNullimpl != null) {
                        o(aVar, "Mimi Processing preparation failed");
                        return Result.m708constructorimpl(kotlin.f.a(y(thM711exceptionOrNullimpl)));
                    }
                    kotlin.f.b(objF);
                    o oVar2 = (o) objF;
                    synchronized (f28413b) {
                        aVar3 = f28419i;
                        if (aVar3 == null) {
                            aVarA = null;
                        } else {
                            aVarA = null;
                        }
                        if (aVarA == null) {
                            return Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1706, "Mimi device changed during preparation", null, 4, null)));
                        }
                        appMimiRnProvider$prepareProcessingLocked$1.L$0 = aVar;
                        appMimiRnProvider$prepareProcessingLocked$1.L$1 = aVarA;
                        appMimiRnProvider$prepareProcessingLocked$1.label = 3;
                        if (r(aVarA, "prepared", appMimiRnProvider$prepareProcessingLocked$1) != obj) {
                            aVar2 = aVar;
                            return Result.m708constructorimpl(new U9.h(aVarA.f28400b, aVarA.f28402e, aVarA.f28404g));
                        }
                    }
                }
                return obj;
            } catch (CancellationException e12) {
                e = e12;
                aVar2 = aVar;
                o(aVar2, "Mimi Processing preparation was cancelled");
                throw e;
            }
            gVar2 = gVar3;
            str = (String) objS;
            synchronized (f28413b) {
                try {
                    a aVar5 = f28419i;
                    if (aVar5 != null) {
                        U9.g gVar4 = aVar5.f28399a;
                        if (gVar4.f5252a.equals(gVar2.f5252a) && gVar4.f5253b.equals(gVar2.f5253b) && gVar4.c == gVar2.c) {
                            aVar = a.a(aVar5, gVar2, gVar2.f5256f, false, false, false, false, 246);
                        } else {
                            l("Mimi ProcessingSession was replaced");
                            String string = UUID.randomUUID().toString();
                            kotlin.jvm.internal.h.f(string, "toString(...)");
                            long j2 = f28418h + 1;
                            f28418h = j2;
                            aVar = new a(gVar2, string, j2, gVar2.f5256f, false, false, false, false);
                        }
                    } else {
                        l("Mimi ProcessingSession was replaced");
                        String string2 = UUID.randomUUID().toString();
                        kotlin.jvm.internal.h.f(string2, "toString(...)");
                        long j3 = f28418h + 1;
                        f28418h = j3;
                        aVar = new a(gVar2, string2, j3, gVar2.f5256f, false, false, false, false);
                    }
                    f28419i = aVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (CancellationException e13) {
            throw e13;
        } catch (Throwable th2) {
            return Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1702, "Current device productSerialNo is unavailable in local storage", th2)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(Function1 function1, ContinuationImpl continuationImpl) {
        AppMimiRnProvider$transportResult$1 appMimiRnProvider$transportResult$1;
        if (continuationImpl instanceof AppMimiRnProvider$transportResult$1) {
            appMimiRnProvider$transportResult$1 = (AppMimiRnProvider$transportResult$1) continuationImpl;
            int i3 = appMimiRnProvider$transportResult$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appMimiRnProvider$transportResult$1.label = i3 - Integer.MIN_VALUE;
            } else {
                appMimiRnProvider$transportResult$1 = new AppMimiRnProvider$transportResult$1(this, continuationImpl);
            }
        } else {
            appMimiRnProvider$transportResult$1 = new AppMimiRnProvider$transportResult$1(this, continuationImpl);
        }
        Object objInvoke = appMimiRnProvider$transportResult$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appMimiRnProvider$transportResult$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                appMimiRnProvider$transportResult$1.label = 1;
                objInvoke = function1.invoke(appMimiRnProvider$transportResult$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            return Result.m708constructorimpl(objInvoke);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            return Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
