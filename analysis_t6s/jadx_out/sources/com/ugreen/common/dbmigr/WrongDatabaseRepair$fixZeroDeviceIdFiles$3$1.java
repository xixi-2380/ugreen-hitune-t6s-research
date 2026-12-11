package com.ugreen.common.dbmigr;

import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1", f = "WrongDatabaseRepair.kt", l = {572}, m = "invokeSuspend")
final class WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List<FilesEntity> $batch;
    final /* synthetic */ Long $latestDeviceId;
    final /* synthetic */ l $stats;
    final /* synthetic */ DataManagerDB $targetData;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1(List<FilesEntity> list, DataManagerDB dataManagerDB, Long l3, l lVar, Continuation<? super WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1> continuation) {
        super(1, continuation);
        this.$batch = list;
        this.$targetData = dataManagerDB;
        this.$latestDeviceId = l3;
        this.$stats = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1(this.$batch, this.$targetData, this.$latestDeviceId, this.$stats, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0041  */
    /* JADX WARN: Code duplicated, block: B:13:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0064 -> B:14:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L29
            if (r1 != r2) goto L21
            java.lang.Object r1 = r11.L$4
            com.ugreen.db.room.base.model.datamanager.FilesEntity r1 = (com.ugreen.db.room.base.model.datamanager.FilesEntity) r1
            java.lang.Object r3 = r11.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r11.L$2
            com.ugreen.common.dbmigr.l r4 = (com.ugreen.common.dbmigr.l) r4
            java.lang.Object r5 = r11.L$1
            java.lang.Long r5 = (java.lang.Long) r5
            java.lang.Object r6 = r11.L$0
            com.ugreen.db.room.base.db.DataManagerDB r6 = (com.ugreen.db.room.base.db.DataManagerDB) r6
            kotlin.f.b(r12)
            goto L67
        L21:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L29:
            kotlin.f.b(r12)
            java.util.List<com.ugreen.db.room.base.model.datamanager.FilesEntity> r12 = r11.$batch
            com.ugreen.db.room.base.db.DataManagerDB r1 = r11.$targetData
            java.lang.Long r3 = r11.$latestDeviceId
            com.ugreen.common.dbmigr.l r4 = r11.$stats
            java.util.Iterator r12 = r12.iterator()
            r6 = r1
            r5 = r3
            r3 = r12
        L3b:
            boolean r12 = r3.hasNext()
            if (r12 == 0) goto Lc0
            java.lang.Object r12 = r3.next()
            r1 = r12
            com.ugreen.db.room.base.model.datamanager.FilesEntity r1 = (com.ugreen.db.room.base.model.datamanager.FilesEntity) r1
            com.ugreen.db.room.base.dao.datamanager.FilesDao r12 = r6.filesDao()
            java.lang.String r7 = r1.getId()
            long r8 = r5.longValue()
            r11.L$0 = r6
            r11.L$1 = r5
            r11.L$2 = r4
            r11.L$3 = r3
            r11.L$4 = r1
            r11.label = r2
            java.lang.Object r12 = r12.updateDeviceId(r7, r8, r11)
            if (r12 != r0) goto L67
            return r0
        L67:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.String r7 = "WrongDatabaseRepair"
            if (r12 <= 0) goto La2
            int r12 = r4.k
            int r12 = r12 + r2
            r4.k = r12
            boolean r12 = com.ugreen.common.l.f27667a
            java.lang.String r12 = r1.getId()
            long r8 = r1.getDeviceId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r10 = "zero device fix updated: fileId="
            r1.<init>(r10)
            r1.append(r12)
            java.lang.String r12 = ", oldDeviceId="
            r1.append(r12)
            r1.append(r8)
            java.lang.String r12 = ", newDeviceId="
            r1.append(r12)
            r1.append(r5)
            java.lang.String r12 = r1.toString()
            com.tencent.mars.xlog.Log.i(r7, r12)
            goto L3b
        La2:
            int r12 = r4.f27605l
            int r12 = r12 + r2
            r4.f27605l = r12
            boolean r12 = com.ugreen.common.l.f27667a
            java.lang.String r12 = r1.getId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = "zero device fix missed file: "
            r1.<init>(r8)
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            com.tencent.mars.xlog.Log.w(r7, r12)
            goto L3b
        Lc0:
            kotlin.m r12 = kotlin.m.f33901a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((WrongDatabaseRepair$fixZeroDeviceIdFiles$3$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
