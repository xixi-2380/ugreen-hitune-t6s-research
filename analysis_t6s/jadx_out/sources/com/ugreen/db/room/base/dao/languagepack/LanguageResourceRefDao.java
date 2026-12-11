package com.ugreen.db.room.base.dao.languagepack;

import com.alibaba.fastjson.asm.Opcodes;
import com.baidu.platform.comapi.map.MapController;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\t\u0010\u0006J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0004\b\u000b\u0010\u0006J\"\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0014\u0010\u0006J#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u00102\u0006\u0010\u0007\u001a\u00020\u0003H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0018\u0010\u0006J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0019\u0010\u0006J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001a\u0010\u0006J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001b\u0010\u0006J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001c\u0010\u0006J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001d\u0010\u0006J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001e\u0010\u0006J\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001f\u0010\u0006J \u0010 \u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0004\b \u0010\rJ\u0010\u0010\"\u001a\u00020!H§@¢\u0006\u0004\b\"\u0010\u000fJ\u001a\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b'\u0010%J\u001a\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b(\u0010%¨\u0006)"}, d2 = {"Lcom/ugreen/db/room/base/dao/languagepack/LanguageResourceRefDao;", "Lcom/ugreen/db/room/base/b;", "Lw9/a;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packId", "", "getByPackId", "softwareId", "getBySoftwareId", "getByPackIdAndSoftwareId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "Lw9/b;", "getSoftwareByPackId", "getSoftwareByPackIdFlow", "(J)Lkotlinx/coroutines/flow/i;", "", "countByPackId", "getTotalDownloadedSizeByPackId", "getDownloadingTotalSizeByPackId", "getResourceTotalSizeByPackId", "countBySoftwareId", "deleteById", "deleteByPackId", "deleteBySoftwareId", "deleteByPackIdAndSoftwareId", "Lkotlin/m;", "deleteAll", MapController.ITEM_LAYER_TAG, "insertAndReturn", "(Lw9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LanguageResourceRefDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao$DefaultImpls", f = "LanguageResourceRefDao.kt", l = {157}, m = "exists")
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
            return a.a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao$insertAndReturn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao$DefaultImpls", f = "LanguageResourceRefDao.kt", l = {Opcodes.DCMPL, Opcodes.IFEQ}, m = "insertAndReturn")
    final class C15301 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15301(Continuation<? super C15301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.d(null, null, this);
        }
    }

    Object countByPackId(long j, Continuation<? super Integer> continuation);

    Object countBySoftwareId(long j, Continuation<? super Integer> continuation);

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    Object deleteByPackId(long j, Continuation<? super Integer> continuation);

    Object deleteByPackIdAndSoftwareId(long j, long j2, Continuation<? super Integer> continuation);

    Object deleteBySoftwareId(long j, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object exists(w9.a aVar, Continuation<? super Boolean> continuation);

    Object getAll(Continuation<? super List<w9.a>> continuation);

    InterfaceC2082i getAllFlow();

    Object getById(long j, Continuation<? super w9.a> continuation);

    Object getByPackId(long j, Continuation<? super List<w9.a>> continuation);

    Object getByPackIdAndSoftwareId(long j, long j2, Continuation<? super w9.a> continuation);

    Object getBySoftwareId(long j, Continuation<? super List<w9.a>> continuation);

    Object getDownloadingTotalSizeByPackId(long j, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getItemId(w9.a aVar, Continuation<? super Long> continuation);

    Object getResourceTotalSizeByPackId(long j, Continuation<? super Long> continuation);

    Object getSoftwareByPackId(long j, Continuation<? super List<w9.b>> continuation);

    InterfaceC2082i getSoftwareByPackIdFlow(long packId);

    Object getTotalDownloadedSizeByPackId(long j, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndReturn(w9.a aVar, Continuation<? super w9.a> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);
}
