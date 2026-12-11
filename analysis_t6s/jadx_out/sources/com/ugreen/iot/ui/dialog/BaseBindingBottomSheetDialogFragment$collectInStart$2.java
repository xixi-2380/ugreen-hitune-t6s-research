package com.ugreen.iot.ui.dialog;

import androidx.p011lifecycle.Lifecycle$State;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2078g;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.BaseBindingBottomSheetDialogFragment$collectInStart$2", f = "BaseBindingBottomSheetDialogFragment.kt", l = {86}, m = "invokeSuspend")
final class BaseBindingBottomSheetDialogFragment$collectInStart$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $areEquivalent;
    final /* synthetic */ Function2 $block;
    final /* synthetic */ InterfaceC2082i $this_collectInStart;
    int label;
    final /* synthetic */ AbstractC1577c<p015b1.a> this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.BaseBindingBottomSheetDialogFragment$collectInStart$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.dialog.BaseBindingBottomSheetDialogFragment$collectInStart$2$1", f = "BaseBindingBottomSheetDialogFragment.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $areEquivalent;
        final /* synthetic */ Function2 $block;
        final /* synthetic */ InterfaceC2082i $this_collectInStart;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC2082i interfaceC2082i, Function2 function2, Function2 function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_collectInStart = interfaceC2082i;
            this.$areEquivalent = function2;
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_collectInStart, this.$areEquivalent, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                C2078g c2078gI = AbstractC2086k.i(this.$this_collectInStart, this.$areEquivalent);
                com.ugreen.common.base.d dVar = new com.ugreen.common.base.d(this.$block, 2);
                this.label = 1;
                if (c2078gI.c(dVar, this) == coroutineSingletons) {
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
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBindingBottomSheetDialogFragment$collectInStart$2(AbstractC1577c<p015b1.a> abstractC1577c, InterfaceC2082i interfaceC2082i, Function2 function2, Function2 function3, Continuation<? super BaseBindingBottomSheetDialogFragment$collectInStart$2> continuation) {
        super(2, continuation);
        this.this$0 = abstractC1577c;
        this.$this_collectInStart = interfaceC2082i;
        this.$areEquivalent = function2;
        this.$block = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BaseBindingBottomSheetDialogFragment$collectInStart$2(this.this$0, this.$this_collectInStart, this.$areEquivalent, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            AbstractC1577c<p015b1.a> abstractC1577c = this.this$0;
            Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_collectInStart, this.$areEquivalent, this.$block, null);
            this.label = 1;
            if (androidx.p011lifecycle.A.l(abstractC1577c, lifecycle$State, anonymousClass1, this) == coroutineSingletons) {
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
        return ((BaseBindingBottomSheetDialogFragment$collectInStart$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
