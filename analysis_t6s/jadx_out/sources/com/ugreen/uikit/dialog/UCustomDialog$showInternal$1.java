package com.ugreen.uikit.dialog;

import androidx.compose.ui.platform.Z0;
import com.aliyun.alink.dm.api.DMErrorCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.uikit.dialog.UCustomDialog$showInternal$1", f = "UCustomDialog.kt", l = {DMErrorCode.ERROR_API_CLIENT_SEND_FAIL}, m = "invokeSuspend")
final class UCustomDialog$showInternal$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC2082i $flow;
    final /* synthetic */ C1713l $handler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCustomDialog$showInternal$1(InterfaceC2082i interfaceC2082i, C1713l c1713l, Continuation<? super UCustomDialog$showInternal$1> continuation) {
        super(2, continuation);
        this.$flow = interfaceC2082i;
        this.$handler = c1713l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UCustomDialog$showInternal$1(this.$flow, this.$handler, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2082i interfaceC2082i = this.$flow;
            Z0 z10 = new Z0(this.$handler, 10);
            this.label = 1;
            if (interfaceC2082i.c(z10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UCustomDialog$showInternal$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
