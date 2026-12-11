package com.ugreen.webview.bridge;

import Wb.c;
import com.alibaba.fastjson.asm.Opcodes;
import com.ugreen.common.exce.AppException;
import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.datamanager.b0;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.e;
import com.ugreen.webview.DBRequest;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\fJ\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\fJ\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\fJ \u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/ugreen/webview/bridge/TranslationOperation;", "Lcom/ugreen/webview/bridge/DBOperation;", "<init>", "()V", "onInsert", "", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDelete", "request", "Lcom/ugreen/webview/DBRequest;", "(Lcom/ugreen/webview/DBRequest;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onUpdate", "onQuery", "getDetail", "queryFirst", "onSubOperation", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranslationOperation extends DBOperation {

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$getDetail$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {152}, m = "getDetail")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.getDetail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$onDelete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {65, 73, 78}, m = "onDelete")
    public static final class C17351 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C17351(Continuation<? super C17351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.onDelete(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$onInsert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {32, 38, 52}, m = "onInsert")
    public static final class C17361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C17361(Continuation<? super C17361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.onInsert(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$onQuery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {128, 135}, m = "onQuery")
    public static final class C17371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17371(Continuation<? super C17371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.onQuery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$onUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {101, 110}, m = "onUpdate")
    public static final class C17381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17381(Continuation<? super C17381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.onUpdate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.TranslationOperation$queryFirst$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.TranslationOperation", f = "TranslationOperation.kt", l = {170, Opcodes.ARETURN}, m = "queryFirst")
    public static final class C17391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C17391(Continuation<? super C17391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOperation.this.queryFirst(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDetail(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation) throws AppException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object translationDetail = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            f.b(translationDetail);
            Long id2 = dBRequest.getId();
            long jLongValue = id2 != null ? id2.longValue() : 0L;
            if (jLongValue <= 0) {
                throw new AppException("查询失败：翻译不存在");
            }
            DMDao dmDao = e.c(AppDatabase.Companion, null, null, 7).dmDao();
            anonymousClass1.label = 1;
            translationDetail = dmDao.getTranslationDetail(jLongValue, anonymousClass1);
            if (translationDetail == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(translationDetail);
        }
        b0 b0Var = (b0) translationDetail;
        if (b0Var != null) {
            return E.N(new Pair("translation", b0Var));
        }
        throw new AppException("查询失败：翻译不存在");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        if (r11.deleteTranslationAndUpdateFileStatus(r1, r12) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        if (r13 == r0) goto L44;
     */
    @Override // com.ugreen.webview.bridge.IOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onDelete(com.ugreen.webview.DBRequest r11, org.json.JSONObject r12, kotlin.coroutines.Continuation<java.lang.Object> r13) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.TranslationOperation.onDelete(com.ugreen.webview.DBRequest, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
    
        if (r1 == r4) goto L44;
     */
    @Override // com.ugreen.webview.bridge.IOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onInsert(org.json.JSONObject r29, kotlin.coroutines.Continuation<java.lang.Object> r30) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.TranslationOperation.onInsert(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0093 A[PHI: r1 r11
  0x0093: PHI (r1v3 com.ugreen.db.room.base.db.DataManagerDB) = (r1v2 com.ugreen.db.room.base.db.DataManagerDB), (r1v6 com.ugreen.db.room.base.db.DataManagerDB) binds: [B:26:0x0073, B:31:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v6 java.lang.String) binds: [B:26:0x0073, B:31:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        if (r12 == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
    
        if (r12 == r0) goto L36;
     */
    @Override // com.ugreen.webview.bridge.IOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onQuery(com.ugreen.webview.DBRequest r10, org.json.JSONObject r11, kotlin.coroutines.Continuation<java.lang.Object> r12) {
        /*
            r9 = this;
            boolean r10 = r12 instanceof com.ugreen.webview.bridge.TranslationOperation.C17371
            if (r10 == 0) goto L13
            r10 = r12
            com.ugreen.webview.bridge.TranslationOperation$onQuery$1 r10 = (com.ugreen.webview.bridge.TranslationOperation.C17371) r10
            int r0 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r10.label = r0
            goto L18
        L13:
            com.ugreen.webview.bridge.TranslationOperation$onQuery$1 r10 = new com.ugreen.webview.bridge.TranslationOperation$onQuery$1
            r10.<init>(r12)
        L18:
            java.lang.Object r12 = r10.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L40
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.f.b(r12)
            goto La5
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            java.lang.Object r11 = r10.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r10.L$0
            com.ugreen.db.room.base.db.DataManagerDB r1 = (com.ugreen.db.room.base.db.DataManagerDB) r1
            kotlin.f.b(r12)
            goto L8a
        L40:
            kotlin.f.b(r12)
            com.ugreen.db.room.base.db.e r12 = com.ugreen.db.room.base.db.AppDatabase.Companion
            r1 = 7
            com.ugreen.db.room.base.db.DataManagerDB r1 = com.ugreen.db.room.base.db.e.c(r12, r4, r4, r1)
            java.lang.String r12 = "recordingId"
            r5 = -1
            long r5 = r11.optLong(r12, r5)
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r5)
            long r5 = r12.longValue()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L62
            goto L63
        L62:
            r12 = r4
        L63:
            java.lang.String r5 = "language"
            java.lang.String r11 = r11.optString(r5)
            if (r11 == 0) goto L72
            int r5 = r11.length()
            if (r5 <= 0) goto L72
            goto L73
        L72:
            r11 = r4
        L73:
            if (r12 == 0) goto L93
            com.ugreen.db.room.base.dao.datamanager.RecordingsDao r5 = r1.recordingsDao()
            long r6 = r12.longValue()
            r10.L$0 = r1
            r10.L$1 = r11
            r10.label = r3
            java.lang.Object r12 = r5.getById(r6, r10)
            if (r12 != r0) goto L8a
            goto La4
        L8a:
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r12 = (com.ugreen.db.room.base.model.datamanager.RecordingsEntity) r12
            if (r12 == 0) goto L93
            java.lang.String r12 = r12.getFileId()
            goto L94
        L93:
            r12 = r4
        L94:
            com.ugreen.db.room.base.dao.datamanager.DMDao r1 = r1.dmDao()
            r10.L$0 = r4
            r10.L$1 = r4
            r10.label = r2
            java.lang.Object r12 = r1.queryTranslationDetail(r12, r11, r10)
            if (r12 != r0) goto La5
        La4:
            return r0
        La5:
            com.ugreen.db.room.base.dao.datamanager.b0 r12 = (com.ugreen.db.room.base.dao.datamanager.b0) r12
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "record"
            r10.<init>(r11, r12)
            java.util.Map r10 = kotlin.collections.E.N(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.TranslationOperation.onQuery(com.ugreen.webview.DBRequest, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ugreen.webview.bridge.DBOperation
    public Object onSubOperation(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation) {
        String operation = dBRequest.getOperation();
        if (h.b(operation, "detail")) {
            return getDetail(dBRequest, jSONObject, continuation);
        }
        if (h.b(operation, "queryFirst")) {
            return queryFirst(dBRequest, jSONObject, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f3, code lost:
    
        if (r4.update(r0, r1) == r3) goto L45;
     */
    @Override // com.ugreen.webview.bridge.IOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onUpdate(com.ugreen.webview.DBRequest r28, org.json.JSONObject r29, kotlin.coroutines.Continuation<java.lang.Object> r30) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.TranslationOperation.onUpdate(com.ugreen.webview.DBRequest, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        if (r13 == r0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryFirst(com.ugreen.webview.DBRequest r11, org.json.JSONObject r12, kotlin.coroutines.Continuation<java.lang.Object> r13) throws com.ugreen.common.exce.AppException {
        /*
            r10 = this;
            boolean r12 = r13 instanceof com.ugreen.webview.bridge.TranslationOperation.C17391
            if (r12 == 0) goto L13
            r12 = r13
            com.ugreen.webview.bridge.TranslationOperation$queryFirst$1 r12 = (com.ugreen.webview.bridge.TranslationOperation.C17391) r12
            int r0 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r12.label = r0
            goto L18
        L13:
            com.ugreen.webview.bridge.TranslationOperation$queryFirst$1 r12 = new com.ugreen.webview.bridge.TranslationOperation$queryFirst$1
            r12.<init>(r13)
        L18:
            java.lang.Object r13 = r12.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3c
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.f.b(r13)
            goto La0
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            java.lang.Object r11 = r12.L$0
            com.ugreen.db.room.base.db.DataManagerDB r11 = (com.ugreen.db.room.base.db.DataManagerDB) r11
            kotlin.f.b(r13)
            goto L89
        L3c:
            kotlin.f.b(r13)
            com.ugreen.db.room.base.db.e r13 = com.ugreen.db.room.base.db.AppDatabase.Companion
            r1 = 7
            com.ugreen.db.room.base.db.DataManagerDB r13 = com.ugreen.db.room.base.db.e.c(r13, r4, r4, r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            java.lang.Object r11 = r11.getParams()
            if (r11 == 0) goto L53
            java.lang.String r11 = com.ugreen.common.utils.g.m(r11, r3)
            goto L55
        L53:
            java.lang.String r11 = "{}"
        L55:
            r1.<init>(r11)
            java.lang.String r11 = "recordingId"
            r5 = -1
            long r5 = r1.optLong(r11, r5)
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r5)
            long r5 = r11.longValue()
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L70
            goto L71
        L70:
            r11 = r4
        L71:
            if (r11 == 0) goto Lb6
            long r5 = r11.longValue()
            com.ugreen.db.room.base.dao.datamanager.RecordingsDao r11 = r13.recordingsDao()
            r12.L$0 = r13
            r12.label = r3
            java.lang.Object r11 = r11.getById(r5, r12)
            if (r11 != r0) goto L86
            goto L9f
        L86:
            r9 = r13
            r13 = r11
            r11 = r9
        L89:
            com.ugreen.db.room.base.model.datamanager.RecordingsEntity r13 = (com.ugreen.db.room.base.model.datamanager.RecordingsEntity) r13
            if (r13 == 0) goto Lae
            java.lang.String r13 = r13.getFileId()
            com.ugreen.db.room.base.dao.datamanager.DMDao r11 = r11.dmDao()
            r12.L$0 = r4
            r12.label = r2
            java.lang.Object r13 = r11.queryTranslationDetail(r13, r4, r12)
            if (r13 != r0) goto La0
        L9f:
            return r0
        La0:
            com.ugreen.db.room.base.dao.datamanager.b0 r13 = (com.ugreen.db.room.base.dao.datamanager.b0) r13
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "record"
            r11.<init>(r12, r13)
            java.util.Map r11 = kotlin.collections.E.N(r11)
            return r11
        Lae:
            com.ugreen.common.exce.AppException r11 = new com.ugreen.common.exce.AppException
            java.lang.String r12 = "查询失败：录音不存在"
            r11.<init>(r12)
            throw r11
        Lb6:
            com.ugreen.common.exce.AppException r11 = new com.ugreen.common.exce.AppException
            java.lang.String r12 = "查询失败：recordingId 不能为空"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.TranslationOperation.queryFirst(com.ugreen.webview.DBRequest, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
