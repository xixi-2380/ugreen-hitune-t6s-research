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
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1", f = "H5MigrationManager.kt", l = {352}, m = "invokeSuspend")
final class H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1(j jVar, String str, Continuation<? super H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1> continuation) {
        super(1, continuation);
        this.this$0 = jVar;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1(this.this$0, this.$userId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.d(this.this$0.f27578d, "🧹 开始为 userId=" + this.$userId + " 清理数据...");
                Zc.d dVar = L.f35055b;
                H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1 h5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1 = new H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1(this.this$0, this.$userId, null);
                this.label = 1;
                obj = D.N(dVar, h5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1$result$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d(this.this$0.f27578d, "✅ userId=" + this.$userId + " 数据清理完成 count: " + iIntValue);
            return kotlin.m.f33901a;
        } catch (Exception e10) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e(this.this$0.f27578d, "❌ userId=" + this.$userId + " 数据清理失败");
            throw e10;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
