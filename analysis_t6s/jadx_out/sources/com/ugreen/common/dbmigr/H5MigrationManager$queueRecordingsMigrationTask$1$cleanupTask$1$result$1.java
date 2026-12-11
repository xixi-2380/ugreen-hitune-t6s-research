package com.ugreen.common.dbmigr;

import com.ugreen.iot.base.MyApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1", f = "H5MigrationManager.kt", l = {353}, m = "invokeSuspend")
public final class H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1(j jVar, String str, Continuation<? super H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1(this.this$0, this.$userId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        j jVar = this.this$0;
        MyApplication myApplication = jVar.f27576a;
        String str = jVar.c;
        String str2 = this.$userId;
        this.label = 1;
        Object objB = d.f27568a.b(myApplication, str, str2, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Integer> continuation) {
        return ((H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
