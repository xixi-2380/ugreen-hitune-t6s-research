package com.ugreen.db.room.base.dao.languagepack;

import com.baidu.platform.comapi.map.MapController;
import com.quick.qt.analytics.pro.az;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0012\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH§@¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u000eH'¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0019\u0010\nJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010 \u001a\u0004\u0018\u00010\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\u0018\u001a\u00020\u0007H§@¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b#\u0010\u0006J\u0018\u0010$\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b$\u0010\nJ\u0010\u0010&\u001a\u00020%H§@¢\u0006\u0004\b&\u0010\rJ*\u0010)\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b)\u0010*J*\u0010,\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b,\u0010-J,\u0010/\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b/\u00100J,\u00102\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\u00101\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b2\u00100J,\u00104\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b4\u00100J*\u00106\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b6\u0010-Jh\u0010:\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00072\b\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00105\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b:\u0010;JN\u0010<\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u00072\b\u00109\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\b<\u0010=J\"\u0010?\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b?\u0010@J\"\u0010B\u001a\u00020>2\u0006\u0010A\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\bB\u0010CJ(\u0010E\u001a\u00020>2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\bE\u0010FJ\"\u0010G\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\bG\u0010HJ\"\u0010I\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020'H§@¢\u0006\u0004\bI\u0010HJ\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH§@¢\u0006\u0004\bJ\u0010\rJ\u001a\u0010L\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020\u0002H\u0097@¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\u00020>2\u0006\u0010K\u001a\u00020\u0002H\u0096@¢\u0006\u0004\bN\u0010MJ\u001a\u0010O\u001a\u0004\u0018\u00010\u00032\u0006\u0010K\u001a\u00020\u0002H\u0096@¢\u0006\u0004\bO\u0010M¨\u0006P"}, d2 = {"Lcom/ugreen/db/room/base/dao/languagepack/LanguageSoftwareDao;", "Lcom/ugreen/db/room/base/b;", "Lw9/b;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "serialNo", "getBySerialNo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "Lx9/y;", "resourceType", "getByResourceType", "(Lx9/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resourceTypes", "getByResourceTypeValues", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", az.f24034N, "getByLanguage", "Lx9/l;", "state", "getByStatus", "(Lx9/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByTypeAndLanguage", "(Lx9/y;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByTypeValuesAndLanguage", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteById", "deleteBySerialNo", "Lkotlin/m;", "deleteAll", "", "updateTime", "updateStatus", "(JLx9/l;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadedSize", "updateDownloadedSize", "(JJDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eTag", "updateETag", "(JLjava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resourcePath", "updateResourcePath", "resourceFiles", "updateResourceFiles", "versionCode", "updateVersionCode", "resourceUrl", "resourceSize", "resourceMd5", "updateForVersionUpgrade", "(JLjava/lang/String;Lx9/y;JLjava/lang/String;Ljava/lang/String;JLx9/l;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateForResume", "(JLjava/lang/String;Lx9/y;JLjava/lang/String;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "existsCompletedBySerialNo", "(Ljava/lang/String;Lx9/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "existsCompletedByType", "(Lx9/y;Lx9/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "types", "existsCompletedByTypeValues", "(Ljava/util/List;Lx9/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementReferenceCount", "(JDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decrementReferenceCount", "getUnreferencedSoftware", MapController.ITEM_LAYER_TAG, "insertAndReturn", "(Lw9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LanguageSoftwareDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao$DefaultImpls", f = "LanguageSoftwareDao.kt", l = {228}, m = "exists")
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
            return a.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao$insertAndReturn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao$DefaultImpls", f = "LanguageSoftwareDao.kt", l = {222, 224}, m = "insertAndReturn")
    final class C15311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15311(Continuation<? super C15311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.e(null, null, this);
        }
    }

    Object decrementReferenceCount(long j, double d10, Continuation<? super Integer> continuation);

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    Object deleteBySerialNo(String str, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object exists(w9.b bVar, Continuation<? super Boolean> continuation);

    Object existsCompletedBySerialNo(String str, p281x9.l lVar, Continuation<? super Boolean> continuation);

    Object existsCompletedByType(p281x9.y yVar, p281x9.l lVar, Continuation<? super Boolean> continuation);

    Object existsCompletedByTypeValues(List<String> list, p281x9.l lVar, Continuation<? super Boolean> continuation);

    Object getAll(Continuation<? super List<w9.b>> continuation);

    InterfaceC2082i getAllFlow();

    Object getById(long j, Continuation<? super w9.b> continuation);

    Object getByLanguage(String str, Continuation<? super List<w9.b>> continuation);

    Object getByResourceType(p281x9.y yVar, Continuation<? super List<w9.b>> continuation);

    Object getByResourceTypeValues(List<String> list, Continuation<? super List<w9.b>> continuation);

    Object getBySerialNo(String str, Continuation<? super w9.b> continuation);

    Object getByStatus(p281x9.l lVar, Continuation<? super List<w9.b>> continuation);

    Object getByTypeAndLanguage(p281x9.y yVar, String str, Continuation<? super w9.b> continuation);

    Object getByTypeValuesAndLanguage(List<String> list, String str, Continuation<? super w9.b> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getItemId(w9.b bVar, Continuation<? super Long> continuation);

    Object getUnreferencedSoftware(Continuation<? super List<w9.b>> continuation);

    Object incrementReferenceCount(long j, double d10, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndReturn(w9.b bVar, Continuation<? super w9.b> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateDownloadedSize(long j, long j2, double d10, Continuation<? super Integer> continuation);

    Object updateETag(long j, String str, double d10, Continuation<? super Integer> continuation);

    Object updateForResume(long j, String str, p281x9.y yVar, long j2, String str2, String str3, double d10, Continuation<? super Integer> continuation);

    Object updateForVersionUpgrade(long j, String str, p281x9.y yVar, long j2, String str2, String str3, long j3, p281x9.l lVar, String str4, double d10, Continuation<? super Integer> continuation);

    Object updateResourceFiles(long j, String str, double d10, Continuation<? super Integer> continuation);

    Object updateResourcePath(long j, String str, double d10, Continuation<? super Integer> continuation);

    Object updateStatus(long j, p281x9.l lVar, double d10, Continuation<? super Integer> continuation);

    Object updateVersionCode(long j, long j2, double d10, Continuation<? super Integer> continuation);
}
