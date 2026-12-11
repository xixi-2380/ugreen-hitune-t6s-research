package com.ugreen.db.room.base.dao.datamanager;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.baidu.platform.comapi.map.MapController;
import com.jieli.lib.gif.GifError;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\tH§@¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\tH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0019\u0010\u0006J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001a\u0010\u0006J\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001c\u0010\u000bJ\u0010\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001e\u0010\u0014J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u001f\u0010 J \u0010\"\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H§@¢\u0006\u0004\b\"\u0010#J \u0010%\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H§@¢\u0006\u0004\b%\u0010#J \u0010'\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0018H§@¢\u0006\u0004\b'\u0010(J&\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\t2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0018H§@¢\u0006\u0004\b,\u0010(J \u0010.\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0018H§@¢\u0006\u0004\b.\u0010(J\u001a\u00101\u001a\u00020\u00182\b\b\u0002\u00100\u001a\u00020/H§@¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b3\u0010 J\u001a\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u00104\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b5\u00106J\u0018\u00108\u001a\u0002072\u0006\u00104\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b8\u00106J\u001a\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u00104\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b9\u00106J\u0019\u0010;\u001a\u0004\u0018\u00010\u00022\u0006\u0010:\u001a\u00020\u0007H'¢\u0006\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/RecordingsDao;", "Lcom/ugreen/db/room/base/b;", "Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileId", "", "getByFileId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/w;", "type", "getByFileIdAndType", "(Ljava/lang/String;Lx9/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeList", "getAllByTypeList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteById", "deleteByFileId", com.quick.qt.analytics.pro.j.f24301Q, "deleteByUUId", "Lkotlin/m;", "deleteAll", "getByType", "(Lx9/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AUserTrack.UTKEY_START_TIME, "updateStartTime", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "duration", "updateDuration", "nameIndex", "updateNameIndex", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterRecordingId", "limit", "Lcom/ugreen/db/room/base/dao/datamanager/s;", "getLegacyAiTypeCandidates", "aiType", "updateAiTypeIfMissing", "Lx9/b;", "dataExtra", "removeAllOfDataType", "(Lx9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxNameIndexOfDataType", MapController.ITEM_LAYER_TAG, "insertAndReturn", "(Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exists", "getItemId", "recordUUID", "getByUUId", "(Ljava/lang/String;)Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RecordingsDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.RecordingsDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.RecordingsDao$DefaultImpls", f = "RecordingsDao.kt", l = {GifError.ERR_D_NO_COLOR_MAP}, m = "exists")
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
            return AbstractC1503a.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.RecordingsDao$insertAndReturn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.RecordingsDao$DefaultImpls", f = "RecordingsDao.kt", l = {101, 103}, m = "insertAndReturn")
    final class C14991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14991(Continuation<? super C14991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.i(null, null, this);
        }
    }

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteByFileId(long j, Continuation<? super Integer> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    Object deleteByUUId(String str, Continuation<? super Integer> continuation);

    Object exists(RecordingsEntity recordingsEntity, Continuation<? super Boolean> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object getAll(Continuation<? super List<RecordingsEntity>> continuation);

    Object getAllByTypeList(List<? extends p281x9.w> list, Continuation<? super List<RecordingsEntity>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByFileId(String str, Continuation<? super List<RecordingsEntity>> continuation);

    Object getByFileIdAndType(String str, p281x9.w wVar, Continuation<? super List<RecordingsEntity>> continuation);

    Object getById(long j, Continuation<? super RecordingsEntity> continuation);

    Object getByType(p281x9.w wVar, Continuation<? super List<RecordingsEntity>> continuation);

    RecordingsEntity getByUUId(String recordUUID);

    Object getItemId(RecordingsEntity recordingsEntity, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getLegacyAiTypeCandidates(long j, int i3, Continuation<? super List<C1520s>> continuation);

    Object getMaxNameIndexOfDataType(p281x9.w wVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndReturn(RecordingsEntity recordingsEntity, Continuation<? super RecordingsEntity> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object removeAllOfDataType(p281x9.b bVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateAiTypeIfMissing(long j, int i3, Continuation<? super Integer> continuation);

    Object updateDuration(long j, long j2, Continuation<? super Integer> continuation);

    Object updateNameIndex(long j, int i3, Continuation<? super Integer> continuation);

    Object updateStartTime(long j, long j2, Continuation<? super Integer> continuation);
}
