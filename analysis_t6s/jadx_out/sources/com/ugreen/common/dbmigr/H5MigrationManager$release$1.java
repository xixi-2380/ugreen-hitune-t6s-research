package com.ugreen.common.dbmigr;

import com.tencent.mars.xlog.Log;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$release$1", f = "H5MigrationManager.kt", l = {}, m = "invokeSuspend")
final class H5MigrationManager$release$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$release$1(j jVar, Continuation<? super H5MigrationManager$release$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new H5MigrationManager$release$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        try {
            this.this$0.f27588p.set(true);
            j.f(this.this$0);
            this.this$0.f27577b.stopLoading();
            this.this$0.f27577b.destroy();
            D.k(this.this$0.f27583i.f35280a);
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d(this.this$0.f27578d, "✓ 迁移管理器资源已完全释放");
        } catch (Exception unused) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e(this.this$0.f27578d, "释放资源失败");
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((H5MigrationManager$release$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
