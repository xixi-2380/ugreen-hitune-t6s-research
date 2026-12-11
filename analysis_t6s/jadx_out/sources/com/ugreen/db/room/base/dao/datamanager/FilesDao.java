package com.ugreen.db.room.base.dao.datamanager;

import com.baidu.platform.comapi.map.MapController;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\b\u0010\u0006J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\nH§@¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0011\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0012\u0010\u0006J\u001e\u0010\u0014\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nH§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u000eJ \u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001e\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u001a\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010%\u001a\u00020$H§@¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u0004\u0018\u00010\u00032\u0006\u0010(\u001a\u00020 H§@¢\u0006\u0004\b)\u0010*J\"\u0010,\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0097@¢\u0006\u0004\b,\u0010-J \u0010.\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H§@¢\u0006\u0004\b.\u0010-J\u001a\u00101\u001a\u00020\u00102\b\b\u0002\u00100\u001a\u00020/H§@¢\u0006\u0004\b1\u00102J\u0018\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b5\u00106J\u001a\u00107\u001a\u0004\u0018\u00010 2\u0006\u00103\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b7\u00106¨\u00068"}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/FilesDao;", "Lcom/ugreen/db/room/base/b;", "Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "", "id", "getByStrId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "getByName", "Lkotlinx/coroutines/flow/i;", "", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getZeroDeviceIdFiles", "", "countZeroDeviceIdFiles", "deleteById", "ids", "deleteByIdList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "deleteAll", "fileId", "Lx9/o;", "status", "updateFileStatus", "(Ljava/lang/String;Lx9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileIds", "updateFileListStatus", "(Ljava/util/List;Lx9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceId", "updateDeviceId", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/q;", "type", "getByType", "(Lx9/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "originalId", "getByOriginalId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "updateFileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileNameInternal", "Lx9/b;", "dataExtra", "removeAllOfDataType", "(Lx9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "", "exists", "(Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FilesDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.FilesDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.FilesDao$DefaultImpls", f = "FilesDao.kt", l = {90}, m = "exists")
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.FilesDao$updateFileName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.FilesDao$DefaultImpls", f = "FilesDao.kt", l = {80, 81}, m = "updateFileName")
    final class C14981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14981(Continuation<? super C14981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.m(null, null, null, this);
        }
    }

    Object countZeroDeviceIdFiles(Continuation<? super Integer> continuation);

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteById(String str, Continuation<? super Integer> continuation);

    Object deleteByIdList(List<String> list, Continuation<? super Integer> continuation);

    Object exists(FilesEntity filesEntity, Continuation<? super Boolean> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object getAll(Continuation<? super List<FilesEntity>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByName(String str, Continuation<? super FilesEntity> continuation);

    Object getByOriginalId(long j, Continuation<? super String> continuation);

    Object getByStrId(String str, Continuation<? super FilesEntity> continuation);

    Object getByType(p281x9.q qVar, Continuation<? super List<FilesEntity>> continuation);

    Object getItemId(FilesEntity filesEntity, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getZeroDeviceIdFiles(Continuation<? super List<FilesEntity>> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object removeAllOfDataType(p281x9.b bVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateDeviceId(String str, long j, Continuation<? super Integer> continuation);

    Object updateFileListStatus(List<String> list, p281x9.o oVar, Continuation<? super Integer> continuation);

    Object updateFileName(String str, String str2, Continuation<? super FilesEntity> continuation);

    Object updateFileNameInternal(String str, String str2, Continuation<? super Integer> continuation);

    Object updateFileStatus(String str, p281x9.o oVar, Continuation<? super Integer> continuation);
}
