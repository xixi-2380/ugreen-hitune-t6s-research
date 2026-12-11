package com.ugreen.common.dbmigr;

import android.content.Context;
import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/common/dbmigr/b;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/common/dbmigr/b;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.DatabaseMigration$migrateTranslationBatch$2", f = "DatabaseMigration.kt", l = {256, 261, DfuException.ERROR_READ_REMOTE_MAC_ADDR}, m = "invokeSuspend")
final class DatabaseMigration$migrateTranslationBatch$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ p281x9.b $dataExtra;
    final /* synthetic */ String $env;
    final /* synthetic */ JSONArray $jsonArray;
    final /* synthetic */ String $userId;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseMigration$migrateTranslationBatch$2(Context context, String str, String str2, JSONArray jSONArray, p281x9.b bVar, Continuation<? super DatabaseMigration$migrateTranslationBatch$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$env = str;
        this.$userId = str2;
        this.$jsonArray = jSONArray;
        this.$dataExtra = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DatabaseMigration$migrateTranslationBatch$2 databaseMigration$migrateTranslationBatch$2 = new DatabaseMigration$migrateTranslationBatch$2(this.$context, this.$env, this.$userId, this.$jsonArray, this.$dataExtra, continuation);
        databaseMigration$migrateTranslationBatch$2.L$0 = obj;
        return databaseMigration$migrateTranslationBatch$2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x012e A[Catch: Exception -> 0x0041, TryCatch #0 {Exception -> 0x0041, blocks: (B:8:0x0035, B:61:0x0276, B:63:0x02ad, B:34:0x012e, B:39:0x015c, B:43:0x019d, B:45:0x01a3, B:47:0x01a9, B:51:0x01e5, B:53:0x01e9, B:56:0x01f7, B:57:0x020e, B:62:0x0289, B:64:0x02b5, B:15:0x0076, B:19:0x00b6, B:23:0x00d1, B:30:0x00df, B:32:0x00fb, B:31:0x00e8), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0155  */
    /* JADX WARN: Code duplicated, block: B:38:0x015a  */
    /* JADX WARN: Code duplicated, block: B:41:0x018f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0191  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a3 A[Catch: Exception -> 0x0041, TryCatch #0 {Exception -> 0x0041, blocks: (B:8:0x0035, B:61:0x0276, B:63:0x02ad, B:34:0x012e, B:39:0x015c, B:43:0x019d, B:45:0x01a3, B:47:0x01a9, B:51:0x01e5, B:53:0x01e9, B:56:0x01f7, B:57:0x020e, B:62:0x0289, B:64:0x02b5, B:15:0x0076, B:19:0x00b6, B:23:0x00d1, B:30:0x00df, B:32:0x00fb, B:31:0x00e8), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0289 A[Catch: Exception -> 0x0041, TryCatch #0 {Exception -> 0x0041, blocks: (B:8:0x0035, B:61:0x0276, B:63:0x02ad, B:34:0x012e, B:39:0x015c, B:43:0x019d, B:45:0x01a3, B:47:0x01a9, B:51:0x01e5, B:53:0x01e9, B:56:0x01f7, B:57:0x020e, B:62:0x0289, B:64:0x02b5, B:15:0x0076, B:19:0x00b6, B:23:0x00d1, B:30:0x00df, B:32:0x00fb, B:31:0x00e8), top: B:71:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01f7 -> B:63:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0274 -> B:61:0x0276). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r38) {
        /*
            Method dump skipped, instruction units count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.common.dbmigr.DatabaseMigration$migrateTranslationBatch$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super b> continuation) {
        return ((DatabaseMigration$migrateTranslationBatch$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
