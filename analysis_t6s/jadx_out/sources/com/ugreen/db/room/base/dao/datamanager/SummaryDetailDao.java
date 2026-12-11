package com.ugreen.db.room.base.dao.datamanager;

import com.alibaba.fastjson.asm.Opcodes;
import com.baidu.platform.comapi.map.MapController;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0003H§@¢\u0006\u0004\b\t\u0010\u0007J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH§@¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0017\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0018\u0010\u0007J4\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001c\u0010\u001dJ<\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001e\u0010\u001fJL\u0010 \u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b \u0010!JV\u0010#\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b#\u0010$J2\u0010%\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b%\u0010&JB\u0010'\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b*\u0010+J\u0018\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b-\u0010+J\u001a\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b.\u0010+¨\u0006/"}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/SummaryDetailDao;", "Lcom/ugreen/db/room/base/b;", "Lcom/ugreen/db/room/base/model/datamanager/SummaryDetailEntity;", "", "transcriptionId", "", "countByTranscriptionId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "getById", "", "taskId", "getByTaskId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "summaryTemplateId", "getByTranscriptionIdAndTemplateId", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetLanguage", "getByTranscriptionIdTemplateAndTargetLanguage", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aiType", "getBySummaryKey", "(JLjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestByTranscriptionId", "deleteByTranscriptionId", "summary", "status", "updateTime", "updateSummaryResult", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSummaryResultByTranscriptionIdAndTemplateId", "(JLjava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSummaryResultBySummaryKey", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "title", "updateSummaryResultAndTitleBySummaryKey", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatusByTranscriptionIdAndTemplateId", "(JLjava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatusBySummaryKey", "(JLjava/lang/String;Ljava/lang/String;IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "upsertByTranscriptionIdAndTemplateId", "(Lcom/ugreen/db/room/base/model/datamanager/SummaryDetailEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SummaryDetailDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao$DefaultImpls", f = "SummaryDetailDao.kt", l = {196}, m = "exists")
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
            return AbstractC1503a.d(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao$upsertByTranscriptionIdAndTemplateId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao$DefaultImpls", f = "SummaryDetailDao.kt", l = {174, Opcodes.PUTFIELD, Opcodes.INVOKESPECIAL}, m = "upsertByTranscriptionIdAndTemplateId")
    final class C15001 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15001(Continuation<? super C15001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.p(null, null, this);
        }
    }

    Object countByTranscriptionId(long j, Continuation<? super Integer> continuation);

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteByTranscriptionId(long j, Continuation<? super Integer> continuation);

    Object exists(SummaryDetailEntity summaryDetailEntity, Continuation<? super Boolean> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object getById(long j, Continuation<? super SummaryDetailEntity> continuation);

    Object getBySummaryKey(long j, String str, String str2, int i3, Continuation<? super SummaryDetailEntity> continuation);

    Object getByTaskId(String str, Continuation<? super SummaryDetailEntity> continuation);

    Object getByTranscriptionIdAndTemplateId(long j, String str, Continuation<? super SummaryDetailEntity> continuation);

    Object getByTranscriptionIdTemplateAndTargetLanguage(long j, String str, String str2, Continuation<? super SummaryDetailEntity> continuation);

    Object getItemId(SummaryDetailEntity summaryDetailEntity, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getLatestByTranscriptionId(long j, Continuation<? super SummaryDetailEntity> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateStatusBySummaryKey(long j, String str, String str2, int i3, int i10, long j2, Continuation<? super Integer> continuation);

    Object updateStatusByTranscriptionIdAndTemplateId(long j, String str, int i3, long j2, Continuation<? super Integer> continuation);

    Object updateSummaryResult(String str, String str2, int i3, long j, Continuation<? super Integer> continuation);

    Object updateSummaryResultAndTitleBySummaryKey(long j, String str, String str2, int i3, String str3, String str4, int i10, long j2, Continuation<? super Integer> continuation);

    Object updateSummaryResultBySummaryKey(long j, String str, String str2, int i3, String str3, int i10, long j2, Continuation<? super Integer> continuation);

    Object updateSummaryResultByTranscriptionIdAndTemplateId(long j, String str, String str2, int i3, long j2, Continuation<? super Integer> continuation);

    Object upsertByTranscriptionIdAndTemplateId(SummaryDetailEntity summaryDetailEntity, Continuation<? super Long> continuation);
}
