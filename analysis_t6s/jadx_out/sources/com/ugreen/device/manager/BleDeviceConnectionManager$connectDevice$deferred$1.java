package com.ugreen.device.manager;

import com.tencent.mars.xlog.Log;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lcom/ugreen/device/manager/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.manager.BleDeviceConnectionManager$connectDevice$deferred$1", f = "BleDeviceConnectionManager.kt", l = {378, 99}, m = "invokeSuspend")
final class BleDeviceConnectionManager$connectDevice$deferred$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ long $timeout;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleDeviceConnectionManager$connectDevice$deferred$1(String str, long j, Continuation<? super BleDeviceConnectionManager$connectDevice$deferred$1> continuation) {
        super(2, continuation);
        this.$mac = str;
        this.$timeout = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceConnectionManager$connectDevice$deferred$1(this.$mac, this.$timeout, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d2 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:7:0x001f, B:26:0x00af, B:28:0x00d2, B:30:0x00dd, B:32:0x00e5, B:33:0x010b, B:29:0x00d9), top: B:38:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:7:0x001f, B:26:0x00af, B:28:0x00d2, B:30:0x00dd, B:32:0x00e5, B:33:0x010b, B:29:0x00d9), top: B:38:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:7:0x001f, B:26:0x00af, B:28:0x00d2, B:30:0x00dd, B:32:0x00e5, B:33:0x010b, B:29:0x00d9), top: B:38:0x001f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00e5, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.sync.d dVar;
        String str;
        long j;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        Object value;
        m mVar;
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                dVar = a.c;
                str = this.$mac;
                j = this.$timeout;
                this.L$0 = dVar;
                this.L$1 = str;
                this.J$0 = j;
                this.label = 1;
                if (dVar.c(this) != coroutineSingletons) {
                }
                aVar = dVar;
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mVar = (m) this.L$2;
                str = (String) this.L$1;
                aVar2 = (kotlinx.coroutines.sync.a) this.L$0;
                try {
                    kotlin.f.b(obj);
                    value = ((Result) obj).getValue();
                    aVar2 = aVar2;
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.d("BleDeviceConnectionManager", "session.connect: " + str + " 连接结果: " + Result.m716toStringimpl(value));
                    if (Result.m715isSuccessimpl(value)) {
                        objM708constructorimpl = Result.m708constructorimpl(mVar);
                    } else {
                        objM708constructorimpl = Result.m708constructorimpl(value);
                    }
                    if (!a.f28178b.containsKey(str)) {
                        Log.d("BleDeviceConnectionManager", "connectDevice: " + str + " 会话已被移除，自动断联");
                        mVar.b();
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("session is closed")));
                    }
                    Result resultM707boximpl = Result.m707boximpl(objM708constructorimpl);
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return resultM707boximpl;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            j = this.J$0;
            str = (String) this.L$1;
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) this.L$0;
            kotlin.f.b(obj);
            aVar = aVar3;
            aVar = dVar;
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d("BleDeviceConnectionManager", "connectDevice: " + str);
            ConcurrentHashMap concurrentHashMap = a.f28178b;
            m mVar2 = (m) concurrentHashMap.get(str);
            if (mVar2 != null) {
                mVar2.c();
            }
            m mVar3 = new m(str);
            concurrentHashMap.put(str, mVar3);
            Log.d("BleDeviceConnectionManager", "connectDevice: " + str + " 开始连接设备");
            this.L$0 = aVar;
            this.L$1 = str;
            this.L$2 = mVar3;
            this.label = 2;
            Object objA = mVar3.a(j, this);
            if (objA != coroutineSingletons) {
                aVar2 = aVar;
                value = objA;
                mVar = mVar3;
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.d("BleDeviceConnectionManager", "session.connect: " + str + " 连接结果: " + Result.m716toStringimpl(value));
                if (Result.m715isSuccessimpl(value)) {
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                } else {
                    objM708constructorimpl = Result.m708constructorimpl(value);
                }
                if (!a.f28178b.containsKey(str)) {
                    Log.d("BleDeviceConnectionManager", "connectDevice: " + str + " 会话已被移除，自动断联");
                    mVar.b();
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("session is closed")));
                }
                Result resultM707boximpl2 = Result.m707boximpl(objM708constructorimpl);
                ((kotlinx.coroutines.sync.d) aVar2).e(null);
                return resultM707boximpl2;
            }
            aVar = dVar;
            return coroutineSingletons;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<m>> continuation) {
        return ((BleDeviceConnectionManager$connectDevice$deferred$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
