package com.ugreen.iot.dbmigr;

import com.ugreen.db.room.base.dao.datamanager.C1520s;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.dbmigr.AiTypeLegacyBackfillV1$run$2$1", f = "AiTypeLegacyBackfillV1.kt", l = {118}, m = "invokeSuspend")
final class AiTypeLegacyBackfillV1$run$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ Ref$IntRef $candidateCount;
    final /* synthetic */ List<C1520s> $candidates;
    final /* synthetic */ Map<Long, p264v9.a> $devicesById;
    final /* synthetic */ RecordingsDao $recordingsDao;
    final /* synthetic */ Ref$IntRef $unresolvedCount;
    final /* synthetic */ Ref$IntRef $updatedCount;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTypeLegacyBackfillV1$run$2$1(List<C1520s> list, Ref$IntRef ref$IntRef, Map<Long, p264v9.a> map, Ref$IntRef ref$IntRef2, Ref$IntRef ref$IntRef3, RecordingsDao recordingsDao, Continuation<? super AiTypeLegacyBackfillV1$run$2$1> continuation) {
        super(1, continuation);
        this.$candidates = list;
        this.$candidateCount = ref$IntRef;
        this.$devicesById = map;
        this.$unresolvedCount = ref$IntRef2;
        this.$updatedCount = ref$IntRef3;
        this.$recordingsDao = recordingsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AiTypeLegacyBackfillV1$run$2$1(this.$candidates, this.$candidateCount, this.$devicesById, this.$unresolvedCount, this.$updatedCount, this.$recordingsDao, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[LOOP:0: B:9:0x004d->B:31:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d5 -> B:36:0x00d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.dbmigr.AiTypeLegacyBackfillV1$run$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AiTypeLegacyBackfillV1$run$2$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
