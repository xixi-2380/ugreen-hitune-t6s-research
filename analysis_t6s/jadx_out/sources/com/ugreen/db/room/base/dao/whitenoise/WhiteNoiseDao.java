package com.ugreen.db.room.base.dao.whitenoise;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.baidu.platform.comapi.map.MapController;
import com.facebook.react.modules.dialog.AlertFragment;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.lib.gif.GifError;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H§@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\tJ*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0018\u0010\tJ\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0097@¢\u0006\u0004\b\u001e\u0010\u0017J\u001e\u0010\u001f\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0097@¢\u0006\u0004\b\u001f\u0010\u0017J\u0018\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b!\u0010\u001bJ\u001a\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\"\u0010\u001b¨\u0006#"}, d2 = {"Lcom/ugreen/db/room/base/dao/whitenoise/WhiteNoiseDao;", "Lcom/ugreen/db/room/base/b;", "Ly9/b;", "", "serialNo", "getBySerialNo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAllSerialNos", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllOnShelf", "getAll", "getDownloaded", "audioPath", "", "updateTime", "", "updateAudioPath", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAudioPath", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serialNos", "deleteBySerialNos", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", MapController.ITEM_LAYER_TAG, "upsertKeepAudioPath", "(Ly9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AlertFragment.ARG_ITEMS, "Lkotlin/m;", "upsertAllKeepAudioPath", "replaceLatestKeepAudioPath", "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WhiteNoiseDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$DefaultImpls", f = "WhiteNoiseDao.kt", l = {138}, m = "exists")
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

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$replaceLatestKeepAudioPath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$DefaultImpls", f = "WhiteNoiseDao.kt", l = {OptionNumberRegistry.RESERVED_2, GattError.GATT_ERROR, 134}, m = "replaceLatestKeepAudioPath")
    final class C15341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15341(Continuation<? super C15341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$upsertAllKeepAudioPath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$DefaultImpls", f = "WhiteNoiseDao.kt", l = {118}, m = "upsertAllKeepAudioPath")
    final class C15351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15351(Continuation<? super C15351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$upsertKeepAudioPath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao$DefaultImpls", f = "WhiteNoiseDao.kt", l = {100, GifError.ERR_D_DATA_TOO_BIG, 111, 112}, m = "upsertKeepAudioPath")
    final class C15361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15361(Continuation<? super C15361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.d(null, null, this);
        }
    }

    Object clearAudioPath(String str, long j, Continuation<? super Integer> continuation);

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteBySerialNos(List<String> list, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object exists(p293y9.b bVar, Continuation<? super Boolean> continuation);

    Object getAll(Continuation<? super List<p293y9.b>> continuation);

    Object getAllOnShelf(Continuation<? super List<p293y9.b>> continuation);

    Object getAllSerialNos(Continuation<? super List<String>> continuation);

    Object getBySerialNo(String str, Continuation<? super p293y9.b> continuation);

    Object getDownloaded(Continuation<? super List<p293y9.b>> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getItemId(p293y9.b bVar, Continuation<? super Long> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object replaceLatestKeepAudioPath(List<p293y9.b> list, Continuation<? super m> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);

    Object updateAudioPath(String str, String str2, long j, Continuation<? super Integer> continuation);

    Object upsertAllKeepAudioPath(List<p293y9.b> list, Continuation<? super m> continuation);

    Object upsertKeepAudioPath(p293y9.b bVar, Continuation<? super p293y9.b> continuation);
}
