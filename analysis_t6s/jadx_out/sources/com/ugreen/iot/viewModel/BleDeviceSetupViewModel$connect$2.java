package com.ugreen.iot.viewModel;

import com.alibaba.fastjson.asm.Opcodes;
import com.ugreen.care.domain.exception.SetupException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$connect$2", f = "BleDeviceSetupViewModel.kt", l = {146, 147, 161, 163, 172, 175, Opcodes.GETSTATIC}, m = "invokeSuspend")
final class BleDeviceSetupViewModel$connect$2 extends SuspendLambda implements Function2 {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC1622i this$0;

    public BleDeviceSetupViewModel$connect$2(AbstractC1622i abstractC1622i, Continuation<? super BleDeviceSetupViewModel$connect$2> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$delay(long j, Continuation<? super kotlin.m> continuation) {
        Object objM = kotlinx.coroutines.D.m(Math.max(0L, 2000 - (System.currentTimeMillis() - j)), continuation);
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : kotlin.m.f33901a;
    }

    private static final AbstractC1632p invokeSuspend$lambda$12$lambda$10$lambda$9(String str, String str2, AbstractC1632p abstractC1632p) {
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$lambda$12$lambda$11(AbstractC1632p abstractC1632p) {
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i3 = 6 & 4;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object invokeSuspend$onFailed(AbstractC1622i abstractC1622i, long j, Throwable th, Continuation<? super kotlin.m> continuation) {
        BleDeviceSetupViewModel$connect$2$onFailed$1 bleDeviceSetupViewModel$connect$2$onFailed$1;
        if (continuation instanceof BleDeviceSetupViewModel$connect$2$onFailed$1) {
            bleDeviceSetupViewModel$connect$2$onFailed$1 = (BleDeviceSetupViewModel$connect$2$onFailed$1) continuation;
            int i3 = bleDeviceSetupViewModel$connect$2$onFailed$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bleDeviceSetupViewModel$connect$2$onFailed$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bleDeviceSetupViewModel$connect$2$onFailed$1 = new BleDeviceSetupViewModel$connect$2$onFailed$1(continuation);
            }
        } else {
            bleDeviceSetupViewModel$connect$2$onFailed$1 = new BleDeviceSetupViewModel$connect$2$onFailed$1(continuation);
        }
        Object obj = bleDeviceSetupViewModel$connect$2$onFailed$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = bleDeviceSetupViewModel$connect$2$onFailed$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            bleDeviceSetupViewModel$connect$2$onFailed$1.L$0 = abstractC1622i;
            bleDeviceSetupViewModel$connect$2$onFailed$1.L$1 = th;
            bleDeviceSetupViewModel$connect$2$onFailed$1.label = 1;
            if (invokeSuspend$delay(j, bleDeviceSetupViewModel$connect$2$onFailed$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = (Throwable) bleDeviceSetupViewModel$connect$2$onFailed$1.L$1;
            if (bleDeviceSetupViewModel$connect$2$onFailed$1.L$0 != null) {
                throw new ClassCastException();
            }
            kotlin.f.b(obj);
        }
        if ((th instanceof SetupException.DeviceRegionError) || (th instanceof SetupException.DeviceBoundByOther) || (th instanceof SetupException.DeviceCannotBind)) {
            throw null;
        }
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$onFailed$lambda$0(AbstractC1632p abstractC1632p) {
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i3 = 6 & 4;
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$onFailed$lambda$1(AbstractC1632p abstractC1632p) {
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i3 = 6 & 4;
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$onFailed$lambda$2(Throwable th, AbstractC1632p abstractC1632p) {
        ((SetupException.DeviceCannotBind) th).getCode();
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i3 = 6 & 4;
        throw null;
    }

    private static final AbstractC1632p invokeSuspend$onFailed$lambda$3(AbstractC1632p abstractC1632p) {
        if ((6 & 1) != 0 || (6 & 2) != 0) {
            throw null;
        }
        int i3 = 6 & 4;
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BleDeviceSetupViewModel$connect$2 bleDeviceSetupViewModel$connect$2 = new BleDeviceSetupViewModel$connect$2(null, continuation);
        bleDeviceSetupViewModel$connect$2.L$0 = obj;
        return bleDeviceSetupViewModel$connect$2;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a1: INVOKE (r7 I:java.lang.Object) = (r3v0 ?? I:com.ugreen.iot.viewModel.i), (r4 I:long), (r7 I:java.lang.Throwable), (r6 I:kotlin.coroutines.Continuation) STATIC call: com.ugreen.iot.viewModel.BleDeviceSetupViewModel$connect$2.invokeSuspend$onFailed(com.ugreen.iot.viewModel.i, long, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object A[MD:(com.ugreen.iot.viewModel.i, long, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.m>):java.lang.Object (m)] (LINE:162), block:B:43:0x009c */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? InvokeSuspend$onFailed;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            switch (i3) {
                case 0:
                    kotlin.f.b(obj);
                    System.currentTimeMillis();
                    int i10 = AbstractC1622i.j;
                    throw null;
                case 1:
                    long j = this.J$0;
                    kotlin.f.b(obj);
                    if (((p008a9.c) obj) != null) {
                        int i11 = AbstractC1622i.j;
                        throw null;
                    }
                    this.L$0 = null;
                    this.J$0 = j;
                    this.label = 2;
                    if (invokeSuspend$onFailed(null, j, null, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return mVar;
                case 2:
                case 6:
                    long j2 = this.J$0;
                    kotlin.f.b(obj);
                    return mVar;
                case 3:
                    long j3 = this.J$0;
                    kotlin.f.b(obj);
                    Object value = ((Result) obj).getValue();
                    Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
                    if (thM711exceptionOrNullimpl != null) {
                        this.J$0 = j3;
                        this.label = 6;
                        if (invokeSuspend$onFailed(null, j3, thM711exceptionOrNullimpl, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return mVar;
                    }
                    this.L$0 = null;
                    this.J$0 = j3;
                    this.label = 4;
                    int i12 = AbstractC1622i.j;
                    throw null;
                case 4:
                    long j9 = this.J$0;
                    if (this.L$0 != null) {
                        throw new ClassCastException();
                    }
                    kotlin.f.b(obj);
                    ((Result) obj).getValue();
                    int i13 = AbstractC1622i.j;
                    throw null;
                case 5:
                    long j10 = this.J$0;
                    if (this.L$0 != null) {
                        throw new ClassCastException();
                    }
                    kotlin.f.b(obj);
                    throw null;
                case 7:
                    kotlin.f.b(obj);
                    return mVar;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            this.L$0 = null;
            this.label = 7;
            if (invokeSuspend$onFailed(null, InvokeSuspend$onFailed, th, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((BleDeviceSetupViewModel$connect$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
