package com.ugreen.db.room.base.dao.datamanager;

import com.baidu.platform.comapi.map.MapController;
import com.quick.qt.analytics.pro.az;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\r\u0010\nJ&\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u0014H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\fH§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001a\u0010\u0006J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001b\u0010\nJ\u0010\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001d\u0010\u0018J(\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001f\u0010 J(\u0010\"\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H§@¢\u0006\u0004\b\"\u0010 J\u001a\u0010%\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020#H§@¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b,\u0010)J\u001a\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010*\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b-\u0010)¨\u0006."}, d2 = {"Lcom/ugreen/db/room/base/dao/datamanager/TranslationDao;", "Lcom/ugreen/db/room/base/b;", "Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", com.quick.qt.analytics.pro.j.f24301Q, "getByUuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileId", "", "getByFileId", "transcriptionId", "getByFileIdAndTranscriptionId", "(Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", az.f24034N, "getByFileIdAndLanguage", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteById", "deleteByFileId", "Lkotlin/m;", "deleteAll", "text", "updateText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textList", "updateTextList", "Lx9/b;", "dataExtra", "removeAllOfDataType", "(Lx9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translationEntity", "insertAndRemoveByFileId", "(Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TranslationDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.TranslationDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.TranslationDao$DefaultImpls", f = "TranslationDao.kt", l = {60}, m = "exists")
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
            return AbstractC1503a.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.TranslationDao$insertAndRemoveByFileId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.datamanager.TranslationDao$DefaultImpls", f = "TranslationDao.kt", l = {54, 55}, m = "insertAndRemoveByFileId")
    final class C15021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15021(Continuation<? super C15021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbstractC1503a.h(null, null, this);
        }
    }

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteByFileId(String str, Continuation<? super Integer> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    Object exists(TranslationEntity translationEntity, Continuation<? super Boolean> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object getAll(Continuation<? super List<TranslationEntity>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByFileId(String str, Continuation<? super List<TranslationEntity>> continuation);

    Object getByFileIdAndLanguage(long j, String str, Continuation<? super TranslationEntity> continuation);

    Object getByFileIdAndTranscriptionId(String str, Long l3, Continuation<? super TranslationEntity> continuation);

    Object getById(long j, Continuation<? super TranslationEntity> continuation);

    Object getByUuid(String str, Continuation<? super TranslationEntity> continuation);

    Object getItemId(TranslationEntity translationEntity, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndRemoveByFileId(TranslationEntity translationEntity, Continuation<? super kotlin.m> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object removeAllOfDataType(p281x9.b bVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateText(String str, String str2, String str3, Continuation<? super Integer> continuation);

    Object updateTextList(String str, String str2, String str3, Continuation<? super Integer> continuation);
}
