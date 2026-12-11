package com.ugreen.common.dbmigr;

import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateRecordings$2$1", f = "WrongDatabaseRepair.kt", l = {706}, m = "invokeSuspend")
final class WrongDatabaseRepair$migrateRecordings$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List<RecordingsEntity> $batch;
    final /* synthetic */ Map<Long, Long> $idMap;
    final /* synthetic */ l $stats;
    final /* synthetic */ DataManagerDB $target;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongDatabaseRepair$migrateRecordings$2$1(List<RecordingsEntity> list, DataManagerDB dataManagerDB, Map<Long, Long> map, l lVar, Continuation<? super WrongDatabaseRepair$migrateRecordings$2$1> continuation) {
        super(1, continuation);
        this.$batch = list;
        this.$target = dataManagerDB;
        this.$idMap = map;
        this.$stats = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new WrongDatabaseRepair$migrateRecordings$2$1(this.$batch, this.$target, this.$idMap, this.$stats, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:18:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0092 -> B:17:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0094
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            r25 = this;
            r0 = r25
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            java.lang.Object r2 = r0.L$5
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r2 = (com.ugreen.db.room.base.model.datamanager.RecordingsEntity) r2
            java.lang.Object r4 = r0.L$4
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r4 = (com.ugreen.db.room.base.model.datamanager.RecordingsEntity) r4
            java.lang.Object r5 = r0.L$3
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$2
            com.ugreen.common.dbmigr.l r6 = (com.ugreen.common.dbmigr.l) r6
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.L$0
            com.ugreen.db.room.base.db.DataManagerDB r8 = (com.ugreen.db.room.base.db.DataManagerDB) r8
            kotlin.f.b(r26)
            r9 = r4
            r4 = r26
            goto L95
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L32:
            kotlin.f.b(r26)
            java.util.List<com.ugreen.db.room.base.model.datamanager.RecordingsEntity> r2 = r0.$batch
            com.ugreen.db.room.base.db.DataManagerDB r4 = r0.$target
            java.util.Map<java.lang.Long, java.lang.Long> r5 = r0.$idMap
            com.ugreen.common.dbmigr.l r6 = r0.$stats
            java.util.Iterator r2 = r2.iterator()
            r8 = r4
            r7 = r5
            r5 = r2
        L44:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto Lba
            java.lang.Object r2 = r5.next()
            r9 = r2
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r9 = (com.ugreen.db.room.base.model.datamanager.RecordingsEntity) r9
            com.ugreen.db.room.base.dao.datamanager.RecordingsDao r2 = r8.recordingsDao()
            java.lang.String r4 = r9.getUuid()
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r2 = r2.getByUUId(r4)
            if (r2 == 0) goto L64
            long r10 = r2.getId()
            goto L9b
        L64:
            com.ugreen.db.room.base.dao.datamanager.RecordingsDao r4 = r8.recordingsDao()
            r23 = 1022(0x3fe, float:1.432E-42)
            r24 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r10 = com.ugreen.db.room.base.model.datamanager.RecordingsEntity.copy$default(r9, r10, r12, r13, r14, r15, r16, r17, r18, r20, r22, r23, r24)
            r0.L$0 = r8
            r0.L$1 = r7
            r0.L$2 = r6
            r0.L$3 = r5
            r0.L$4 = r9
            r0.L$5 = r2
            r0.label = r3
            java.lang.Object r4 = r4.insert(r10, r0)
            if (r4 != r1) goto L95
            return r1
        L95:
            java.lang.Number r4 = (java.lang.Number) r4
            long r10 = r4.longValue()
        L9b:
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r10)
            long r9 = r9.getId()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            r7.put(r11, r4)
            if (r2 != 0) goto Lb4
            int r2 = r6.f27600e
            int r2 = r2 + r3
            r6.f27600e = r2
            goto L44
        Lb4:
            int r2 = r6.f27601f
            int r2 = r2 + r3
            r6.f27601f = r2
            goto L44
        Lba:
            kotlin.m r1 = kotlin.m.f33901a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateRecordings$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((WrongDatabaseRepair$migrateRecordings$2$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
