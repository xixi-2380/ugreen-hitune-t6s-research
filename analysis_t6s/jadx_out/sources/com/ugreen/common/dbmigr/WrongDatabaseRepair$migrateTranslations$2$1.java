package com.ugreen.common.dbmigr;

import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$2$1", f = "WrongDatabaseRepair.kt", l = {772, 774}, m = "invokeSuspend")
final class WrongDatabaseRepair$migrateTranslations$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List<TranslationEntity> $batch;
    final /* synthetic */ l $stats;
    final /* synthetic */ DataManagerDB $target;
    final /* synthetic */ Map<Long, Long> $transcriptionIdMap;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongDatabaseRepair$migrateTranslations$2$1(List<TranslationEntity> list, Map<Long, Long> map, l lVar, DataManagerDB dataManagerDB, Continuation<? super WrongDatabaseRepair$migrateTranslations$2$1> continuation) {
        super(1, continuation);
        this.$batch = list;
        this.$transcriptionIdMap = map;
        this.$stats = lVar;
        this.$target = dataManagerDB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new WrongDatabaseRepair$migrateTranslations$2$1(this.$batch, this.$transcriptionIdMap, this.$stats, this.$target, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0062  */
    /* JADX WARN: Code duplicated, block: B:15:0x0079 A[LOOP:0: B:11:0x005c->B:15:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:27:0x0100  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f6 -> B:26:0x00f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0100 -> B:28:0x0105). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0062
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.WrongDatabaseRepair$migrateTranslations$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((WrongDatabaseRepair$migrateTranslations$2$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
