package com.ugreen.db.room.base.dao.devicemanager;

import com.baidu.platform.comapi.map.MapController;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p281x9.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0016\u0010\u0006J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001c\u0010\u000eJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001e\u0010\u000eJ*\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H§@¢\u0006\u0004\b!\u0010\u0013J\u001a\u0010$\u001a\u00020\u00152\b\b\u0002\u0010#\u001a\u00020\"H§@¢\u0006\u0004\b$\u0010%J*\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010'\u001a\u00020&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b+\u0010\u000eJH\u0010-\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000bH§@¢\u0006\u0004\b/\u0010\u000eJ\u0018\u00101\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0002H§@¢\u0006\u0004\b1\u00102J\u0018\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b5\u00102J\u001a\u00106\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b6\u00102¨\u00067"}, d2 = {"Lcom/ugreen/db/room/base/dao/devicemanager/DevicesDao;", "Lcom/ugreen/db/room/base/b;", "Lv9/a;", "", "id", "getById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "getByIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "name", "getByName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "getAllFlow", "()Lkotlinx/coroutines/flow/i;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestDeviceId", "", "deleteById", "Lx9/e;", "status", "getByType", "(Lx9/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mac", "getByMac", "deviceUniqueCode", "getByDeviceUniqueCode", "getByMacOrDeviceUniqueCode", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceList", "Lx9/b;", "dataExtra", "removeAllOfExtra", "(Lx9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/j;", "type", "userId", "getByTypeAndUserId", "(Lx9/j;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEarAndUserChargeBaoDevices", "productSerialNo", "getOrInsertDeviceByMac", "(Ljava/lang/String;Ljava/lang/String;Lx9/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceByMacInternal", "device", "insertDeviceInternal", "(Lv9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapController.ITEM_LAYER_TAG, "", "exists", "getItemId", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DevicesDao extends com.ugreen.db.room.base.b {

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.devicemanager.DevicesDao$exists$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.devicemanager.DevicesDao$DefaultImpls", f = "DevicesDao.kt", l = {112}, m = "exists")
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

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.devicemanager.DevicesDao$getAllEarAndUserChargeBaoDevices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.devicemanager.DevicesDao$DefaultImpls", f = "DevicesDao.kt", l = {74, 74}, m = "getAllEarAndUserChargeBaoDevices")
    final class C15281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15281(Continuation<? super C15281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.b(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.db.room.base.dao.devicemanager.DevicesDao$getOrInsertDeviceByMac$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.db.room.base.dao.devicemanager.DevicesDao$DefaultImpls", f = "DevicesDao.kt", l = {83, 86, 97}, m = "getOrInsertDeviceByMac")
    final class C15291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C15291(Continuation<? super C15291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.c(null, null, null, null, null, null, null, this);
        }
    }

    /* synthetic */ Object delete(Object obj, Continuation continuation);

    Object deleteById(long j, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object exists(Object obj, Continuation continuation);

    Object exists(p264v9.a aVar, Continuation<? super Boolean> continuation);

    Object getAll(Continuation<? super List<p264v9.a>> continuation);

    Object getAllEarAndUserChargeBaoDevices(String str, Continuation<? super List<p264v9.a>> continuation);

    InterfaceC2082i getAllFlow();

    Object getByDeviceUniqueCode(String str, Continuation<? super p264v9.a> continuation);

    Object getById(long j, Continuation<? super p264v9.a> continuation);

    Object getByIds(List<Long> list, Continuation<? super List<p264v9.a>> continuation);

    Object getByMac(String str, Continuation<? super p264v9.a> continuation);

    Object getByMacOrDeviceUniqueCode(String str, String str2, Continuation<? super p264v9.a> continuation);

    Object getByName(String str, Continuation<? super p264v9.a> continuation);

    Object getByType(p281x9.e eVar, Continuation<? super List<p264v9.a>> continuation);

    Object getByTypeAndUserId(j jVar, String str, Continuation<? super List<p264v9.a>> continuation);

    Object getDeviceByMacInternal(String str, Continuation<? super List<p264v9.a>> continuation);

    Object getDeviceList(Continuation<? super List<String>> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object getItemId(Object obj, Continuation continuation);

    Object getItemId(p264v9.a aVar, Continuation<? super Long> continuation);

    Object getLatestDeviceId(Continuation<? super Long> continuation);

    Object getOrInsertDeviceByMac(String str, String str2, j jVar, String str3, String str4, String str5, Continuation<? super p264v9.a> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object insert(Object obj, Continuation continuation);

    /* synthetic */ Object insert(List list, Continuation continuation);

    Object insertDeviceInternal(p264v9.a aVar, Continuation<? super Long> continuation);

    /* synthetic */ Object insertOrUpdate(Object obj, Continuation continuation);

    Object removeAllOfExtra(p281x9.b bVar, Continuation<? super Integer> continuation);

    @Override // com.ugreen.db.room.base.b
    /* synthetic */ Object update(Object obj, Continuation continuation);
}
