package com.ugreen.db.room.base.dao.languagepack;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.baidu.platform.comapi.map.MapController;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.jieli.bluetooth_connect.constant.GattError;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\b\u0010\u0006J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH§@¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\fH'¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H§@¢\u0006\u0004\b\u0019\u0010\u000bJ*\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001c\u0010\u001dJ2\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001f\u0010 J*\u0010!\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b!\u0010\"J*\u0010%\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b%\u0010&J:\u0010'\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b'\u0010(J*\u0010*\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b*\u0010+J\u0018\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u0004\u0018\u00010\u00022\u0006\u0010,\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b/\u0010.J\u0018\u00100\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b0\u0010.J\u001a\u00101\u001a\u0004\u0018\u00010\u00132\u0006\u0010,\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b1\u0010.¨\u00062"}, d2 = {"Lcom/ugreen/db/room/base/dao/languagepack/LanguageSoftwarePackDao;", "Lcom/ugreen/db/room/base/b;", "Lw9/c;", "", "softwarePackageSerialNo", "getBySoftwarePackageSerialNo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "getByName", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "Lx9/l;", "state", "getByState", "(Lx9/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "packId", "", "deleteById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "deleteAll", "", "updateTime", "updateStatus", "(Ljava/lang/String;Lx9/l;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ReactProgressBarViewManager.PROP_PROGRESS, "updateStatusAndProgress", "(Ljava/lang/String;Lx9/l;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgress", "(Ljava/lang/String;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isUpdate", "updateIsUpdate", "(Ljava/lang/String;ZDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDownloadInfo", "(Ljava/lang/String;Lx9/l;IZDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "totalSize", "updateTotalSize", "(Ljava/lang/String;JDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "upsertKeepCreateTime", "(Lw9/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAndReturn", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LanguageSoftwarePackDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$DefaultImpls", f = "LanguageSoftwarePackDao.kt", l = {147}, m = "exists")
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
            return a.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$insertAndReturn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$DefaultImpls", f = "LanguageSoftwarePackDao.kt", l = {142, 143}, m = "insertAndReturn")
    final class C15321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15321(Continuation<? super C15321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$upsertKeepCreateTime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao$DefaultImpls", f = "LanguageSoftwarePackDao.kt", l = {119, 129, OptionNumberRegistry.RESERVED_2, GattError.GATT_ERROR}, m = "upsertKeepCreateTime")
    final class C15331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15331(Continuation<? super C15331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.j(null, null, this);
        }
    }

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super kotlin.m> continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object exists(w9.c cVar, Continuation<? super Boolean> continuation);

    Object getAll(Continuation<? super List<w9.c>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByName(String str, Continuation<? super w9.c> continuation);

    Object getBySoftwarePackageSerialNo(String str, Continuation<? super w9.c> continuation);

    Object getByState(p281x9.l lVar, Continuation<? super List<w9.c>> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getItemId(w9.c cVar, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertAndReturn(w9.c cVar, Continuation<? super w9.c> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateDownloadInfo(String str, p281x9.l lVar, int i3, boolean z10, double d10, Continuation<? super Integer> continuation);

    Object updateIsUpdate(String str, boolean z10, double d10, Continuation<? super Integer> continuation);

    Object updateProgress(String str, int i3, double d10, Continuation<? super Integer> continuation);

    Object updateStatus(String str, p281x9.l lVar, double d10, Continuation<? super Integer> continuation);

    Object updateStatusAndProgress(String str, p281x9.l lVar, int i3, double d10, Continuation<? super Integer> continuation);

    Object updateTotalSize(String str, long j, double d10, Continuation<? super Integer> continuation);

    Object upsertKeepCreateTime(w9.c cVar, Continuation<? super w9.c> continuation);
}
