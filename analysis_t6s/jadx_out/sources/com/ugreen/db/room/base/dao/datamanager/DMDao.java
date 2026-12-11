package com.ugreen.db.room.base.dao.datamanager;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.az;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J0\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001f\u0010\u001dJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b \u0010\u001dJ\u001a\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\"\u0010\u0015J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020!0#H§@¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#0&H'¢\u0006\u0004\b'\u0010(J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010*\u001a\u00020)H§@¢\u0006\u0004\b+\u0010,JT\u00103\u001a\b\u0012\u0004\u0012\u00020!0#2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120#2\u0006\u00100\u001a\u00020\r2\b\b\u0002\u00101\u001a\u00020\r2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\r0#H§@¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u0004\u0018\u00010!2\u0006\u00105\u001a\u00020\u0012H§@¢\u0006\u0004\b6\u0010\u0015J\u001e\u00108\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u00107\u001a\u00020\u001aH§@¢\u0006\u0004\b8\u0010\u001dJ\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020!0#H§@¢\u0006\u0004\b9\u0010%J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020!0#H§@¢\u0006\u0004\b:\u0010%J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020!0#H§@¢\u0006\u0004\b;\u0010%J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020!0#H§@¢\u0006\u0004\b<\u0010%J\u0018\u0010=\u001a\u00020\r2\u0006\u00107\u001a\u00020\u001aH§@¢\u0006\u0004\b=\u0010\u001dJ \u0010>\u001a\b\u0012\u0004\u0012\u00020!0#2\b\b\u0002\u00101\u001a\u00020\rH§@¢\u0006\u0004\b>\u0010?J&\u0010B\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001aH§@¢\u0006\u0004\bB\u0010CJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020D0#H§@¢\u0006\u0004\bE\u0010%J\u001a\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010F\u001a\u00020\u001aH§@¢\u0006\u0004\bH\u0010\u001dJ>\u0010K\u001a\b\u0012\u0004\u0012\u00020G0#2\b\u0010*\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020\r2\b\b\u0002\u00100\u001a\u00020\rH§@¢\u0006\u0004\bK\u0010LJ \u0010N\u001a\u0004\u0018\u00010M2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020I0#H§@¢\u0006\u0004\bN\u0010OJ\u001a\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\bQ\u0010\u001dJ>\u0010S\u001a\b\u0012\u0004\u0012\u00020P0#2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010R\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u00020\r2\b\b\u0002\u00100\u001a\u00020\rH§@¢\u0006\u0004\bS\u0010TJ&\u0010U\u001a\u0004\u0018\u00010P2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010R\u001a\u0004\u0018\u00010\u0012H§@¢\u0006\u0004\bU\u0010VJ2\u0010W\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010J\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020\r2\b\b\u0002\u00100\u001a\u00020\rH§@¢\u0006\u0004\bW\u0010XJ(\u0010\\\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u0012H\u0097@¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001aH'¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u0004\u0018\u00010\u00022\u0006\u0010Y\u001a\u00020\u0012H'¢\u0006\u0004\bc\u0010dJJ\u0010f\u001a\b\u0012\u0004\u0012\u00020e0#2\b\u0010*\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\r0#H§@¢\u0006\u0004\bf\u0010gJ4\u0010h\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\r0#H§@¢\u0006\u0004\bh\u0010iJ4\u0010l\u001a\u00020k2\b\u0010*\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010\u00122\u0006\u0010j\u001a\u00020\r2\u0006\u00101\u001a\u00020\rH\u0097@¢\u0006\u0004\bl\u0010LJ\u001a\u0010m\u001a\u0004\u0018\u00010e2\u0006\u0010Y\u001a\u00020\u0012H§@¢\u0006\u0004\bm\u0010\u0015J&\u0010o\u001a\u0004\u0018\u00010n2\u0006\u0010Y\u001a\u00020\u00122\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0012H§@¢\u0006\u0004\bo\u0010VJ,\u0010q\u001a\u0004\u0018\u00010\u00122\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010\u0012H\u0097@¢\u0006\u0004\bq\u0010]J*\u0010r\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010\u0012H\u0097@¢\u0006\u0004\br\u0010]J\u001a\u0010s\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bs\u0010\u0015J\u0018\u0010u\u001a\u00020\u001a2\u0006\u0010t\u001a\u00020\u001eH§@¢\u0006\u0004\bu\u0010vJ\u0015\u0010w\u001a\b\u0012\u0004\u0012\u00020\r0&H'¢\u0006\u0004\bw\u0010(J\u0016\u0010x\u001a\b\u0012\u0004\u0012\u00020I0#H§@¢\u0006\u0004\bx\u0010%J\u001b\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0#0&H'¢\u0006\u0004\by\u0010(¨\u0006z"}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/DMDao;", "", "Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "recording", "Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "transcription", "Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "file", "Lkotlin/m;", "updateRecordingWithTranscription", "(Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecordingInternal", "(Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "updateTranscriptionInternal", "(Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileInternal", "(Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileId", "deleteTranslationsByFileId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/o;", "status", "updateFileStatusInternal", "(Ljava/lang/String;Lx9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "translationId", "deleteTranslationAndUpdateFileStatus", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;", "getTranslationByIdInternal", "deleteTranslationByIdInternal", "Lcom/ugreen/db/room/base/model/datamanager/DMFile;", "getById", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "Lx9/q;", "type", "getByType", "(Lx9/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/A;", "typeList", "deviceIdList", "offset", "limit", "filterStatusList", "getByTypesAndDevices", "(Ljava/util/List;Ljava/util/List;IILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "getByName", "deviceId", "getByDeviceId", "getWithRecordings", "getWithTranscriptions", "getWithTranslations", "getWithAssociatedData", "countByDeviceId", "getRecentFiles", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", AUserTrack.UTKEY_START_TIME, AUserTrack.UTKEY_END_TIME, "getByTimeRange", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/db/room/base/dao/datamanager/m;", "countGroupByDeviceId", "recordingId", "Lcom/ugreen/db/room/base/dao/datamanager/w;", "getRecordingDetail", "Lx9/w;", "keyword", "queryRecordingList", "(Lx9/w;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/db/room/base/dao/datamanager/x;", "getRecordingStatsByTypeList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/db/room/base/dao/datamanager/b0;", "getTranslationDetail", az.f24034N, "queryTranslationList", "(Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTranslationDetail", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryByTextList", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordUUID", "updateName", "updateSummary", "updateFileNameAndSummary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordId", "getTranscriptionByRecordId", "(J)Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "getFileById", "(Ljava/lang/String;)Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "getRecordingEntityByUUID", "(Ljava/lang/String;)Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "Lcom/ugreen/db/room/base/dao/datamanager/t;", "queryRNAudioRecordListInternal", "(Lx9/w;Ljava/lang/String;IILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRNAudioRecordCount", "(Lx9/w;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "page", "Lcom/ugreen/db/room/base/dao/datamanager/u;", "queryRNAudioRecordList", "queryRNAudioRecord", "Lcom/ugreen/db/room/base/dao/datamanager/v;", "queryTranslationByRecordIdAndLanguage", "textList", "insertRNTranslation", "internalInsertRNTranslation", "getTranscriptionByFileId", "translationEntity", "insertTranslationInternal", "(Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocalRecordCount", "getAllRecordTypesAndFileExist", "getAllRecordTypesAndFileExistFlow", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DMDao {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$deleteTranslationAndUpdateFileStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {84, 87}, m = "deleteTranslationAndUpdateFileStatus")
    final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.a(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$insertRNTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {706, 707}, m = "insertRNTranslation")
    final class C14931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14931(Continuation<? super C14931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.j(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$internalInsertRNTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {727, 741}, m = "internalInsertRNTranslation")
    final class C14941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C14941(Continuation<? super C14941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.k(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$queryRNAudioRecordList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {625, 626}, m = "queryRNAudioRecordList")
    final class C14951 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C14951(Continuation<? super C14951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.l(null, null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$updateFileNameAndSummary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {511, 514}, m = "updateFileNameAndSummary")
    final class C14961 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C14961(Continuation<? super C14961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.n(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.DMDao$updateRecordingWithTranscription$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.DMDao$DefaultImpls", f = "DMDao.kt", l = {53, 54, 55}, m = "updateRecordingWithTranscription")
    final class C14971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C14971(Continuation<? super C14971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.o(null, null, null, null, this);
        }
    }

    Object countByDeviceId(long j, Continuation<? super Integer> continuation);

    Object countGroupByDeviceId(Continuation<? super List<C1515m>> continuation);

    Object deleteTranslationAndUpdateFileStatus(long j, Continuation<? super kotlin.m> continuation);

    Object deleteTranslationByIdInternal(long j, Continuation<? super kotlin.m> continuation);

    Object deleteTranslationsByFileId(String str, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<DMFile>> continuation);

    InterfaceC2082i getAllFlow();

    InterfaceC2082i getAllLocalRecordCount();

    Object getAllRecordTypesAndFileExist(Continuation<? super List<? extends p281x9.w>> continuation);

    InterfaceC2082i getAllRecordTypesAndFileExistFlow();

    Object getByDeviceId(long j, Continuation<? super List<DMFile>> continuation);

    Object getById(String str, Continuation<? super DMFile> continuation);

    Object getByName(String str, Continuation<? super DMFile> continuation);

    Object getByTimeRange(long j, long j2, Continuation<? super List<DMFile>> continuation);

    Object getByType(p281x9.q qVar, Continuation<? super List<DMFile>> continuation);

    Object getByTypesAndDevices(List<? extends p281x9.A> list, List<String> list2, int i3, int i10, List<Integer> list3, Continuation<? super List<DMFile>> continuation);

    FilesEntity getFileById(String fileId);

    Object getRecentFiles(int i3, Continuation<? super List<DMFile>> continuation);

    Object getRecordingDetail(long j, Continuation<? super C1524w> continuation);

    RecordingsEntity getRecordingEntityByUUID(String recordUUID);

    Object getRecordingStatsByTypeList(List<? extends p281x9.w> list, Continuation<? super C1525x> continuation);

    Object getTranscriptionByFileId(String str, Continuation<? super TranscriptionEntity> continuation);

    TranscriptionEntity getTranscriptionByRecordId(long recordId);

    Object getTranslationByIdInternal(long j, Continuation<? super TranslationEntity> continuation);

    Object getTranslationDetail(long j, Continuation<? super b0> continuation);

    Object getWithAssociatedData(Continuation<? super List<DMFile>> continuation);

    Object getWithRecordings(Continuation<? super List<DMFile>> continuation);

    Object getWithTranscriptions(Continuation<? super List<DMFile>> continuation);

    Object getWithTranslations(Continuation<? super List<DMFile>> continuation);

    Object insertRNTranslation(String str, String str2, String str3, Continuation<? super String> continuation);

    Object insertTranslationInternal(TranslationEntity translationEntity, Continuation<? super Long> continuation);

    Object internalInsertRNTranslation(String str, String str2, String str3, Continuation<? super Long> continuation);

    Object queryByTextList(String str, int i3, int i10, Continuation<? super List<DMFile>> continuation);

    Object queryRNAudioRecord(String str, Continuation<? super C1521t> continuation);

    Object queryRNAudioRecordCount(p281x9.w wVar, String str, List<Integer> list, Continuation<? super Integer> continuation);

    Object queryRNAudioRecordList(p281x9.w wVar, String str, int i3, int i10, Continuation<? super C1522u> continuation);

    Object queryRNAudioRecordListInternal(p281x9.w wVar, String str, int i3, int i10, List<Integer> list, Continuation<? super List<C1521t>> continuation);

    Object queryRecordingList(p281x9.w wVar, String str, int i3, int i10, Continuation<? super List<C1524w>> continuation);

    Object queryTranslationByRecordIdAndLanguage(String str, String str2, Continuation<? super C1523v> continuation);

    Object queryTranslationDetail(String str, String str2, Continuation<? super b0> continuation);

    Object queryTranslationList(String str, String str2, int i3, int i10, Continuation<? super List<b0>> continuation);

    Object updateFileInternal(FilesEntity filesEntity, Continuation<? super Integer> continuation);

    Object updateFileNameAndSummary(String str, String str2, String str3, Continuation<? super Integer> continuation);

    Object updateFileStatusInternal(String str, p281x9.o oVar, Continuation<? super kotlin.m> continuation);

    Object updateRecordingInternal(RecordingsEntity recordingsEntity, Continuation<? super kotlin.m> continuation);

    Object updateRecordingWithTranscription(RecordingsEntity recordingsEntity, TranscriptionEntity transcriptionEntity, FilesEntity filesEntity, Continuation<? super kotlin.m> continuation);

    Object updateTranscriptionInternal(TranscriptionEntity transcriptionEntity, Continuation<? super Integer> continuation);
}
