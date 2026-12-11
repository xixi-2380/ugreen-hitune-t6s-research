package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.ModifyDeviceInfoViewModel$submitDeviceName$1", f = "ModifyDeviceInfoViewModel.kt", l = {50}, m = "invokeSuspend")
final class ModifyDeviceInfoViewModel$submitDeviceName$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $deviceName;
    int label;
    final /* synthetic */ p0 this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.ModifyDeviceInfoViewModel$submitDeviceName$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "()Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.ModifyDeviceInfoViewModel$submitDeviceName$1$1", f = "ModifyDeviceInfoViewModel.kt", l = {51}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $deviceName;
        int label;
        final /* synthetic */ p0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(p0 p0Var, String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$deviceName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return new AnonymousClass1(null, this.$deviceName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                throw null;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return Result.m707boximpl(((Result) obj).getValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Result<kotlin.m>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifyDeviceInfoViewModel$submitDeviceName$1(p0 p0Var, String str, Continuation<? super ModifyDeviceInfoViewModel$submitDeviceName$1> continuation) {
        super(1, continuation);
        this.$deviceName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new ModifyDeviceInfoViewModel$submitDeviceName$1(null, this.$deviceName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            new AnonymousClass1(null, this.$deviceName, null);
            this.label = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Object value = ((Result) obj).getValue();
        if (!Result.m715isSuccessimpl(value)) {
            return Result.m707boximpl(value);
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<? extends Object>> continuation) {
        return ((ModifyDeviceInfoViewModel$submitDeviceName$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
