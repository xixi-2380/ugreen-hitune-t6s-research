package com.ugreen.iot.viewModel;

import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.DataManagerVM$deleteFile$2", f = "DataManagerVM.kt", l = {HttpStatusCodesKt.HTTP_CREATED}, m = "invokeSuspend")
final class DataManagerVM$deleteFile$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<DMFile> $items;
    int label;
    final /* synthetic */ C1630n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerVM$deleteFile$2(List<DMFile> list, C1630n c1630n, Continuation<? super DataManagerVM$deleteFile$2> continuation) {
        super(2, continuation);
        this.$items = list;
        this.this$0 = c1630n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerVM$deleteFile$2(this.$items, this.this$0, continuation);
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
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.$items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DMFile dMFile = (DMFile) it.next();
            arrayList.add(dMFile.getFile().getId());
            String filePath = dMFile.getFile().getFilePath();
            if (filePath != null) {
                File file = new File(filePath);
                File file2 = file.exists() ? file : null;
                if (file2 != null) {
                    file2.delete();
                }
            }
        }
        DataManagerDB dataManagerDB = this.this$0.f29249f;
        if (dataManagerDB == null) {
            kotlin.jvm.internal.h.n("db");
            throw null;
        }
        FilesDao filesDao = dataManagerDB.filesDao();
        this.label = 1;
        Object objDeleteByIdList = filesDao.deleteByIdList(arrayList, this);
        return objDeleteByIdList == coroutineSingletons ? coroutineSingletons : objDeleteByIdList;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Integer> continuation) {
        return ((DataManagerVM$deleteFile$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
