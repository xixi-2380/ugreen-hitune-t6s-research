package com.ugreen.commonui.dialog.permission;

import androidx.compose.ui.platform.Z0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.H;
import com.ugreen.common.dialog.BaseDialogFragment;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.F0;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.commonui.dialog.permission.PermissionRationaleDialog$onViewCreated$1", f = "PermissionRationaleDialog.kt", l = {57}, m = "invokeSuspend")
final class PermissionRationaleDialog$onViewCreated$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRationaleDialog$onViewCreated$1(f fVar, Continuation<? super PermissionRationaleDialog$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new PermissionRationaleDialog$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            f fVar = this.this$0;
            c cVar = fVar.f27739b;
            AbstractC0924k0 childFragmentManager = fVar.getChildFragmentManager();
            h.f(childFragmentManager, "getChildFragmentManager(...)");
            cVar.getClass();
            String str = "GhostFragment_" + System.currentTimeMillis();
            System.currentTimeMillis();
            H hE = childFragmentManager.E(str);
            BaseDialogFragment.a aVar = hE instanceof BaseDialogFragment.a ? (BaseDialogFragment.a) hE : null;
            if (aVar == null) {
                aVar = new BaseDialogFragment.a();
                C0903a c0903a = new C0903a(childFragmentManager);
                c0903a.d(0, aVar, str, 1);
                c0903a.k();
            }
            com.ugreen.common.dialog.a aVar2 = new com.ugreen.common.dialog.a(cVar, 0);
            com.ugreen.common.dialog.a aVar3 = new com.ugreen.common.dialog.a(cVar, 1);
            String str2 = "BaseDialogFragment_RESULT_" + aVar3.hashCode() + "_" + System.currentTimeMillis();
            aVar.getChildFragmentManager().g0(str2, aVar, new com.jieli.jl_rcsp.watch.fatfs.a(1, aVar2, aVar));
            ((DialogInterfaceOnCancelListenerC0938w) aVar3.invoke(str2)).showNow(aVar.getChildFragmentManager(), aVar.getTag());
            F0 f10 = ((com.ugreen.common.dialog.c) cVar.f27614h.getValue()).c;
            Z0 z10 = new Z0(this.this$0, 4);
            this.label = 1;
            if (L0.l(f10.f35162a, z10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((PermissionRationaleDialog$onViewCreated$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
