package com.ugreen.device.manager;

import com.clj.fastble.exception.OtherException;
import com.tencent.mars.xlog.Log;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f28196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U0 f28197b;

    public m(String mac) {
        kotlin.jvm.internal.h.g(mac, "mac");
        U0 u0C = AbstractC2086k.c(g.f28186b);
        this.f28196a = u0C;
        this.f28197b = u0C;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(long j, ContinuationImpl continuationImpl) {
        DeviceSession$connect$1 deviceSession$connect$1;
        Object objD;
        U0 u3 = this.f28196a;
        if (continuationImpl instanceof DeviceSession$connect$1) {
            deviceSession$connect$1 = (DeviceSession$connect$1) continuationImpl;
            int i3 = deviceSession$connect$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceSession$connect$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceSession$connect$1 = new DeviceSession$connect$1(this, continuationImpl);
            }
        } else {
            deviceSession$connect$1 = new DeviceSession$connect$1(this, continuationImpl);
        }
        Object obj = deviceSession$connect$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSession$connect$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            try {
                g gVar = g.f28185a;
                u3.getClass();
                u3.l(null, gVar);
                new j();
                throw null;
            } catch (Exception e10) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("BleDeviceConnectionManager", "connectDevice error: " + e10.getMessage());
                String message = e10.getMessage();
                if (message == null) {
                    message = "连接异常";
                }
                h hVar = new h(message);
                u3.getClass();
                u3.l(null, hVar);
                com.ugreen.common.dbmigr.e eVar = new com.ugreen.common.dbmigr.e(3);
                deviceSession$connect$1.label = 1;
                objD = d(j, eVar, deviceSession$connect$1);
                if (objD == obj2) {
                    return obj2;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objD = ((Result) obj).getValue();
        }
        if (Result.m715isSuccessimpl(objD)) {
            try {
                i iVar = (i) objD;
                if (kotlin.jvm.internal.h.b(iVar, f.f28184a)) {
                    return Result.m708constructorimpl(kotlin.m.f33901a);
                }
                if (iVar instanceof h) {
                    throw new Exception(((h) iVar).f28187a);
                }
                throw new Exception("unknown error");
            } catch (Throwable th) {
                objD = kotlin.f.a(th);
            }
        }
        return Result.m708constructorimpl(objD);
    }

    public final void b() {
        U0 u3 = this.f28196a;
        try {
            try {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("BleDeviceConnectionManager", "disconnect enter");
                g gVar = g.c;
                u3.getClass();
                u3.l(null, gVar);
                Log.i("BleDeviceConnectionManager", "disconnect done");
                Log.i("BleDeviceConnectionManager", "disconnect exit");
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "断开连接异常";
                }
                h hVar = new h(message);
                u3.getClass();
                u3.l(null, hVar);
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("BleDeviceConnectionManager", "disconnect exit");
            }
        } catch (Throwable th) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.i("BleDeviceConnectionManager", "disconnect exit");
            throw th;
        }
    }

    public final void c() {
        if (this.f28197b.getValue() instanceof f) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, com.ugreen.common.dbmigr.e eVar, ContinuationImpl continuationImpl) {
        DeviceSession$waitForState$1 deviceSession$waitForState$1;
        i iVar;
        if (continuationImpl instanceof DeviceSession$waitForState$1) {
            deviceSession$waitForState$1 = (DeviceSession$waitForState$1) continuationImpl;
            int i3 = deviceSession$waitForState$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceSession$waitForState$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceSession$waitForState$1 = new DeviceSession$waitForState$1(this, continuationImpl);
            }
        } else {
            deviceSession$waitForState$1 = new DeviceSession$waitForState$1(this, continuationImpl);
        }
        Object objO = deviceSession$waitForState$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSession$waitForState$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objO);
                Object value = this.f28196a.getValue();
                if (!((Boolean) eVar.invoke(value)).booleanValue()) {
                    value = null;
                }
                iVar = (i) value;
                if (iVar == null) {
                    DeviceSession$waitForState$2$1 deviceSession$waitForState$2$1 = new DeviceSession$waitForState$2$1(this, eVar, null);
                    deviceSession$waitForState$1.label = 1;
                    objO = D.O(D.K(j), deviceSession$waitForState$2$1, deviceSession$waitForState$1);
                    if (objO == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Result.m708constructorimpl(iVar);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objO);
            iVar = (i) objO;
            return Result.m708constructorimpl(iVar);
        } catch (Throwable th) {
            return Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final void e(String str, String str2, byte[] bArr, int i3, kotlin.coroutines.i iVar) {
        if (!(((i) this.f28197b.getValue()) instanceof f)) {
            iVar.resumeWith(Result.m708constructorimpl(Result.m707boximpl(Result.m708constructorimpl(kotlin.f.a(new Exception("设备未连接"))))));
            return;
        }
        android.util.Log.i("BleDeviceConnectionManager", "uuidService: " + str);
        android.util.Log.i("BleDeviceConnectionManager", "uuidService: " + str2);
        android.util.Log.i("BleDeviceConnectionManager", "bytes: " + (bArr != null ? kotlin.text.g.d(bArr) : null));
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        kotlin.jvm.internal.h.d(null);
        l lVar = new l(ref$BooleanRef, iVar, i3, this, str, str2, bArr);
        if (bArr != null) {
            if (bArr.length > 20) {
                android.util.Log.w("FastBle", "Be careful: data's length beyond 20! Ensure MTU higher than 23, or use spilt write!");
            }
            throw null;
        }
        android.util.Log.e("FastBle", "data is Null!");
        OtherException otherException = new OtherException("data is Null!");
        android.util.Log.i("fangyichao", "onWriteFailure 发送失败: " + otherException);
        Ref$BooleanRef ref$BooleanRef2 = lVar.k;
        if (ref$BooleanRef2.element) {
            return;
        }
        ref$BooleanRef2.element = true;
        kotlin.coroutines.i iVar2 = lVar.f28190l;
        int i10 = lVar.f28191m;
        if (i10 > 0) {
            lVar.f28192n.e(lVar.f28193o, lVar.f28194p, lVar.f28195q, i10 - 1, iVar2);
            return;
        }
        String description = otherException.getDescription();
        if (description == null) {
            description = "发送失败";
        }
        iVar2.resumeWith(Result.m708constructorimpl(Result.m707boximpl(Result.m708constructorimpl(kotlin.f.a(new Exception(description))))));
    }
}
