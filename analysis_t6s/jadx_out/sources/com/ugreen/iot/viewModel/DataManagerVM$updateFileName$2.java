package com.ugreen.iot.viewModel;

import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.DataManagerVM$updateFileName$2", f = "DataManagerVM.kt", l = {186}, m = "invokeSuspend")
final class DataManagerVM$updateFileName$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $content;
    final /* synthetic */ String $fileId;
    int label;
    final /* synthetic */ C1630n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerVM$updateFileName$2(C1630n c1630n, String str, String str2, Continuation<? super DataManagerVM$updateFileName$2> continuation) {
        super(2, continuation);
        this.this$0 = c1630n;
        this.$fileId = str;
        this.$content = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerVM$updateFileName$2(this.this$0, this.$fileId, this.$content, continuation);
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
        DataManagerDB dataManagerDB = this.this$0.f29249f;
        if (dataManagerDB == null) {
            kotlin.jvm.internal.h.n("db");
            throw null;
        }
        FilesDao filesDao = dataManagerDB.filesDao();
        String str = this.$fileId;
        String str2 = this.$content;
        this.label = 1;
        Object objUpdateFileName = filesDao.updateFileName(str, str2, this);
        return objUpdateFileName == coroutineSingletons ? coroutineSingletons : objUpdateFileName;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super FilesEntity> continuation) {
        return ((DataManagerVM$updateFileName$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
