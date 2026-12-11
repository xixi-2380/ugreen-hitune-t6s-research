package com.ugreen.common.dbmigr;

import com.tencent.mars.xlog.Log;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$H5JavascriptBridge$postMessage$3", f = "H5MigrationManager.kt", l = {}, m = "invokeSuspend")
public final class H5MigrationManager$H5JavascriptBridge$postMessage$3 extends SuspendLambda implements Function1 {
    final /* synthetic */ int $errCount;
    final /* synthetic */ int $successCount;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$H5JavascriptBridge$postMessage$3(j jVar, int i3, int i10, Continuation<? super H5MigrationManager$H5JavascriptBridge$postMessage$3> continuation) {
        super(1, continuation);
        this.this$0 = jVar;
        this.$successCount = i3;
        this.$errCount = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new H5MigrationManager$H5JavascriptBridge$postMessage$3(this.this$0, this.$successCount, this.$errCount, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (this.this$0.f27587o.isEmpty() && this.$successCount == this.this$0.f27584l.size() && (i3 = this.$errCount) == 0) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e(this.this$0.f27578d, "migration complete,successCount:" + this.$successCount + ",errCount:" + i3);
            Log.d(this.this$0.f27578d, "✓ 所有任务已完成，开始执行完成操作");
            j jVar = this.this$0;
            kotlinx.coroutines.internal.e eVar = jVar.f27583i;
            Zc.e eVar2 = L.f35054a;
            D.A(eVar, kotlinx.coroutines.internal.m.f35302a, null, new H5MigrationManager$sendDeleteCommand$1(jVar, null), 2);
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            j jVar2 = this.this$0;
            Log.e(jVar2.f27578d, "migration fail,errDBUserList:" + jVar2.f27587o + ",successCount:" + this.$successCount + ",errCount:" + this.$errCount);
            this.this$0.h(p162m9.e.f35918b);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((H5MigrationManager$H5JavascriptBridge$postMessage$3) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
