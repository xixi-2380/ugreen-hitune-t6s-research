package com.ugreen.common.dbmigr;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair$awaitCompletion$2", f = "WrongDatabaseRepair.kt", l = {}, m = "invokeSuspend")
final class WrongDatabaseRepair$awaitCompletion$2 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;

    public WrongDatabaseRepair$awaitCompletion$2(Continuation<? super WrongDatabaseRepair$awaitCompletion$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        WrongDatabaseRepair$awaitCompletion$2 wrongDatabaseRepair$awaitCompletion$2 = new WrongDatabaseRepair$awaitCompletion$2(continuation);
        wrongDatabaseRepair$awaitCompletion$2.I$0 = ((Number) obj).intValue();
        return wrongDatabaseRepair$awaitCompletion$2;
    }

    public final Object invoke(int i3, Continuation<? super Boolean> continuation) {
        return ((WrongDatabaseRepair$awaitCompletion$2) create(Integer.valueOf(i3), continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        int i3 = this.I$0;
        return Boolean.valueOf(i3 == 2 || i3 == 3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (Continuation<? super Boolean>) obj2);
    }
}
