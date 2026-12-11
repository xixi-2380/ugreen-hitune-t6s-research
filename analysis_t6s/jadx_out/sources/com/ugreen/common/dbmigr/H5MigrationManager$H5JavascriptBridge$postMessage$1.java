package com.ugreen.common.dbmigr;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.tencent.mars.xlog.Log;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$H5JavascriptBridge$postMessage$1", f = "H5MigrationManager.kt", l = {786}, m = "invokeSuspend")
public final class H5MigrationManager$H5JavascriptBridge$postMessage$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ JSONArray $list;
    final /* synthetic */ int $page;
    final /* synthetic */ int $totalPages;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$H5JavascriptBridge$postMessage$1(j jVar, JSONArray jSONArray, int i3, int i10, String str, Continuation<? super H5MigrationManager$H5JavascriptBridge$postMessage$1> continuation) {
        super(1, continuation);
        this.this$0 = jVar;
        this.$list = jSONArray;
        this.$page = i3;
        this.$totalPages = i10;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new H5MigrationManager$H5JavascriptBridge$postMessage$1(this.this$0, this.$list, this.$page, this.$totalPages, this.$userId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Zc.d dVar = L.f35055b;
            H5MigrationManager$H5JavascriptBridge$postMessage$1$stats$1 h5MigrationManager$H5JavascriptBridge$postMessage$1$stats$1 = new H5MigrationManager$H5JavascriptBridge$postMessage$1$stats$1(this.this$0, this.$list, this.$userId, null);
            this.label = 1;
            obj = D.N(dVar, h5MigrationManager$H5JavascriptBridge$postMessage$1$stats$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        a aVar = (a) obj;
        boolean z10 = com.ugreen.common.l.f27667a;
        String str = this.this$0.f27578d;
        int i10 = aVar.f27563a;
        int i11 = aVar.f27564b;
        int i12 = aVar.c;
        StringBuilder sbL = androidx.media3.common.d.l(i10, i11, "本批处理完成: Files=", ", Recordings=", ", Transcriptions=");
        sbL.append(i12);
        Log.d(str, sbL.toString());
        if (this.$list.length() != i10 || i10 <= 0) {
            Log.e(this.this$0.f27578d, d1.l(this.$list.length(), i10, "migr err size:", ",stats.filesCreated:", ",continue"));
            this.this$0.f27587o.add(this.$userId);
        } else {
            j jVar = this.this$0;
            jVar.f27581g.f27570a += i10;
            j.b(jVar, o.C("正在迁移 ", this.$userId, " 的录音记录"), new Integer((int) ((this.$page / this.$totalPages) * 100)));
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((H5MigrationManager$H5JavascriptBridge$postMessage$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
