package com.ugreen.common.dbmigr;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import org.apache.commons.codec.binary.BaseNCodec;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/common/dbmigr/a;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/common/dbmigr/a;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.DatabaseMigration$migrateRecordingsBatch$2", f = "DatabaseMigration.kt", l = {BaseNCodec.MIME_CHUNK_SIZE}, m = "invokeSuspend")
final class DatabaseMigration$migrateRecordingsBatch$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p281x9.b $dataExtra;
    final /* synthetic */ String $env;
    final /* synthetic */ JSONArray $jsonArray;
    final /* synthetic */ String $userId;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseMigration$migrateRecordingsBatch$2(JSONArray jSONArray, String str, String str2, p281x9.b bVar, Continuation<? super DatabaseMigration$migrateRecordingsBatch$2> continuation) {
        super(2, continuation);
        this.$jsonArray = jSONArray;
        this.$env = str;
        this.$userId = str2;
        this.$dataExtra = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DatabaseMigration$migrateRecordingsBatch$2 databaseMigration$migrateRecordingsBatch$2 = new DatabaseMigration$migrateRecordingsBatch$2(this.$jsonArray, this.$env, this.$userId, this.$dataExtra, continuation);
        databaseMigration$migrateRecordingsBatch$2.L$0 = obj;
        return databaseMigration$migrateRecordingsBatch$2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007b A[Catch: Exception -> 0x0118, TRY_LEAVE, TryCatch #2 {Exception -> 0x0118, blocks: (B:38:0x00f9, B:40:0x00ff, B:43:0x011a, B:15:0x007b, B:37:0x00f0, B:44:0x0120, B:13:0x0043), top: B:56:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ba A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:6:0x002a, B:22:0x00b0, B:24:0x00ba, B:25:0x00bf, B:27:0x00c7, B:28:0x00cc, B:30:0x00d2, B:31:0x00d7), top: B:52:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:6:0x002a, B:22:0x00b0, B:24:0x00ba, B:25:0x00bf, B:27:0x00c7, B:28:0x00cc, B:30:0x00d2, B:31:0x00d7), top: B:52:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:6:0x002a, B:22:0x00b0, B:24:0x00ba, B:25:0x00bf, B:27:0x00c7, B:28:0x00cc, B:30:0x00d2, B:31:0x00d7), top: B:52:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff A[Catch: Exception -> 0x0118, TryCatch #2 {Exception -> 0x0118, blocks: (B:38:0x00f9, B:40:0x00ff, B:43:0x011a, B:15:0x007b, B:37:0x00f0, B:44:0x0120, B:13:0x0043), top: B:56:0x0043 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a9 -> B:22:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.DatabaseMigration$migrateRecordingsBatch$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super a> continuation) {
        return ((DatabaseMigration$migrateRecordingsBatch$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
