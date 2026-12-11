package com.ugreen.common.dbmigr;

import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$2$1", f = "WrongDatabaseRepair.kt", l = {674, 677}, m = "invokeSuspend")
final class WrongDatabaseRepair$migrateFiles$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List<FilesEntity> $batch;
    final /* synthetic */ Map<Long, Long> $deviceIdMap;
    final /* synthetic */ l $stats;
    final /* synthetic */ DataManagerDB $target;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongDatabaseRepair$migrateFiles$2$1(List<FilesEntity> list, DataManagerDB dataManagerDB, l lVar, Map<Long, Long> map, Continuation<? super WrongDatabaseRepair$migrateFiles$2$1> continuation) {
        super(1, continuation);
        this.$batch = list;
        this.$target = dataManagerDB;
        this.$stats = lVar;
        this.$deviceIdMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new WrongDatabaseRepair$migrateFiles$2$1(this.$batch, this.$target, this.$stats, this.$deviceIdMap, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0086 -> B:19:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00da -> B:28:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateFiles$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((WrongDatabaseRepair$migrateFiles$2$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
