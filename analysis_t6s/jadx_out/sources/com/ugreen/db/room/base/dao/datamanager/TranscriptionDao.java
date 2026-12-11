package com.ugreen.db.room.base.dao.datamanager;

import com.baidu.platform.comapi.map.MapController;
import com.quick.qt.analytics.pro.az;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e0\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0014\u0010\u0006J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0015\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0012J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001c\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u001e\u0010\u001aJ \u0010 \u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0003H§@¢\u0006\u0004\b \u0010!J\"\u0010#\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b#\u0010\u001aJ\u001a\u0010&\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020$H§@¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b)\u0010*J\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b-\u0010*J\u001a\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010+\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/TranscriptionDao;", "Lcom/ugreen/db/room/base/b;", "Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", com.quick.qt.analytics.pro.j.f24301Q, "getByUuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileId", "getByFileId", "Lkotlinx/coroutines/flow/i;", "", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteById", "deleteByFileId", "Lkotlin/m;", "deleteAll", "text", "updateText", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textList", "updateTextList", "summary", "updateSummary", "summaryUpdateTime", "updateSummaryTime", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", az.f24034N, "updateOutLanguage", "Lx9/b;", "dataExtra", "removeAllOfDataType", "(Lx9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcriptionEntity", "insertAndRemoveByFileId", "(Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TranscriptionDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.TranscriptionDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.TranscriptionDao$DefaultImpls", f = "TranscriptionDao.kt", l = {61}, m = "exists")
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
            return AbstractC1503a.e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.TranscriptionDao$insertAndRemoveByFileId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.TranscriptionDao$DefaultImpls", f = "TranscriptionDao.kt", l = {56, 57}, m = "insertAndRemoveByFileId")
    final class C15011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15011(Continuation<? super C15011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.g(null, null, this);
        }
    }

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteByFileId(String str, Continuation<? super Integer> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    Object exists(TranscriptionEntity transcriptionEntity, Continuation<? super Boolean> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object getAll(Continuation<? super List<TranscriptionEntity>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByFileId(String str, Continuation<? super TranscriptionEntity> continuation);

    Object getById(long j, Continuation<? super TranscriptionEntity> continuation);

    Object getByUuid(String str, Continuation<? super TranscriptionEntity> continuation);

    Object getItemId(TranscriptionEntity transcriptionEntity, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndRemoveByFileId(TranscriptionEntity transcriptionEntity, Continuation<? super Long> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object removeAllOfDataType(p281x9.b bVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateOutLanguage(String str, String str2, Continuation<? super Integer> continuation);

    Object updateSummary(String str, String str2, Continuation<? super Integer> continuation);

    Object updateSummaryTime(String str, long j, Continuation<? super Integer> continuation);

    Object updateText(String str, String str2, Continuation<? super Integer> continuation);

    Object updateTextList(String str, String str2, Continuation<? super Integer> continuation);
}
