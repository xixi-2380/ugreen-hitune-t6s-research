package com.ugreen.webview.bridge;

import Wb.c;
import com.jieli.lib.gif.GifError;
import com.ugreen.common.dbmigr.d;
import com.ugreen.common.exce.AppException;
import com.ugreen.common.utils.g;
import com.ugreen.db.room.base.dao.datamanager.C1524w;
import com.ugreen.db.room.base.dao.datamanager.C1525x;
import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.db.e;
import com.ugreen.webview.DBRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import org.json.JSONObject;
import p167n.B;
import p281x9.C2185a;
import p281x9.r;
import p281x9.u;
import p281x9.v;
import p281x9.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\r\u0010\fJ \u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/ugreen/webview/bridge/RecordOperation;", "Lcom/ugreen/webview/bridge/DBOperation;", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "", "onInsert", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/webview/DBRequest;", "request", "onDelete", "(Lcom/ugreen/webview/DBRequest;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onUpdate", "onQuery", "getDetail", "stats", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/w;", "type", "maxNameIndex", "(Lx9/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSubOperation", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordOperation extends DBOperation {

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$getDetail$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {127}, m = "getDetail")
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
            return RecordOperation.this.getDetail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$maxNameIndex$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {157}, m = "maxNameIndex")
    public static final class C17291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C17291(Continuation<? super C17291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.maxNameIndex(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$onDelete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {33}, m = "onDelete")
    public static final class C17301 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17301(Continuation<? super C17301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.onDelete(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$onInsert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {19}, m = "onInsert")
    public static final class C17311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17311(Continuation<? super C17311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.onInsert(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$onQuery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {GifError.ERR_D_NO_COLOR_MAP}, m = "onQuery")
    public static final class C17321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17321(Continuation<? super C17321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.onQuery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$onUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {47, 64, 67, 85}, m = "onUpdate")
    public static final class C17331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17331(Continuation<? super C17331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.onUpdate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RecordOperation$stats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RecordOperation", f = "RecordOperation.kt", l = {146}, m = "stats")
    public static final class C17341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17341(Continuation<? super C17341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordOperation.this.stats(this);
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
        Object recordingDetail = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            f.b(recordingDetail);
            Long id2 = dBRequest.getId();
            long jLongValue = id2 != null ? id2.longValue() : 0L;
            if (jLongValue <= 0) {
                throw new AppException("获取详情失败：ID错误：" + dBRequest.getId());
            }
            DMDao dmDao = e.c(AppDatabase.Companion, null, null, 7).dmDao();
            anonymousClass1.label = 1;
            recordingDetail = dmDao.getRecordingDetail(jLongValue, anonymousClass1);
            if (recordingDetail == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(recordingDetail);
        }
        C1524w c1524w = (C1524w) recordingDetail;
        return c1524w == null ? new Object() : E.N(new Pair("record", c1524w));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object maxNameIndex(w wVar, Continuation<Object> continuation) {
        C17291 c17291;
        String str;
        if (continuation instanceof C17291) {
            c17291 = (C17291) continuation;
            int i3 = c17291.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17291.label = i3 - Integer.MIN_VALUE;
            } else {
                c17291 = new C17291(continuation);
            }
        } else {
            c17291 = new C17291(continuation);
        }
        Object maxNameIndexOfDataType = c17291.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17291.label;
        if (i10 == 0) {
            f.b(maxNameIndexOfDataType);
            RecordingsDao recordingsDao = e.c(AppDatabase.Companion, null, null, 7).recordingsDao();
            c17291.L$0 = "maxNameIndex";
            c17291.label = 1;
            maxNameIndexOfDataType = recordingsDao.getMaxNameIndexOfDataType(wVar, c17291);
            if (maxNameIndexOfDataType == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = "maxNameIndex";
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c17291.L$0;
            f.b(maxNameIndexOfDataType);
        }
        return E.N(new Pair(str, maxNameIndexOfDataType));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.webview.bridge.IOperation
    public Object onDelete(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation) throws AppException {
        C17301 c17301;
        if (continuation instanceof C17301) {
            c17301 = (C17301) continuation;
            int i3 = c17301.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17301.label = i3 - Integer.MIN_VALUE;
            } else {
                c17301 = new C17301(continuation);
            }
        } else {
            c17301 = new C17301(continuation);
        }
        Object obj = c17301.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17301.label;
        if (i10 == 0) {
            f.b(obj);
            Object where = dBRequest.getWhere();
            Long l3 = new Long(new JSONObject(where != null ? g.m(where, true) : "{}").optLong("id", 0L));
            if (l3.longValue() <= 0) {
                l3 = null;
            }
            if (l3 == null) {
                throw new AppException("删除失败：ID不能为空");
            }
            long jLongValue = l3.longValue();
            RecordingsDao recordingsDao = e.c(AppDatabase.Companion, null, null, 7).recordingsDao();
            c17301.label = 1;
            if (recordingsDao.deleteById(jLongValue, c17301) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        return new Object();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.ugreen.webview.bridge.IOperation
    public Object onInsert(JSONObject jSONObject, Continuation<Object> continuation) throws Exception {
        C17311 c17311;
        if (continuation instanceof C17311) {
            c17311 = (C17311) continuation;
            int i3 = c17311.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17311.label = i3 - Integer.MIN_VALUE;
            } else {
                c17311 = new C17311(continuation);
            }
        } else {
            c17311 = new C17311(continuation);
        }
        C17311 c17312 = c17311;
        Object objA = c17312.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17312.label;
        if (i10 == 0) {
            f.b(objA);
            C2185a c2185a = C2185a.c;
            c17312.label = 1;
            objA = d.f27568a.a(jSONObject, null, null, c2185a, c17312);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objA);
        }
        return E.N(new Pair("id", new Long(((com.ugreen.common.dbmigr.c) objA).f27567b)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.ugreen.webview.bridge.IOperation
    public Object onQuery(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation) throws Exception {
        C17321 c17321;
        w wVar;
        if (continuation instanceof C17321) {
            c17321 = (C17321) continuation;
            int i3 = c17321.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17321.label = i3 - Integer.MIN_VALUE;
            } else {
                c17321 = new C17321(continuation);
            }
        } else {
            c17321 = new C17321(continuation);
        }
        C17321 c17322 = c17321;
        Object objQueryRecordingList = c17322.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17322.label;
        if (i10 == 0) {
            f.b(objQueryRecordingList);
            DataManagerDB dataManagerDBC = e.c(AppDatabase.Companion, null, null, 7);
            Object params = dBRequest.getParams();
            JSONObject jSONObject2 = params != null ? new JSONObject(g.m(params, true)) : new JSONObject();
            Integer num = new Integer(jSONObject2.optInt("type", -1));
            if (num.intValue() < 0) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    wVar = u.f38454b;
                } else if (iIntValue == 2) {
                    wVar = r.f38451b;
                } else {
                    if (iIntValue != 3) {
                        throw new Exception(B.b(iIntValue, "unknow migrate type："));
                    }
                    wVar = v.f38455b;
                }
            } else {
                wVar = null;
            }
            String strOptString = jSONObject2.optString("keyword");
            h.d(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            Integer num2 = new Integer(jSONObject2.optInt("page", 1));
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            int iIntValue2 = num2 != null ? num2.intValue() : 1;
            Integer num3 = new Integer(jSONObject2.optInt("limit", 10));
            Integer num4 = num3.intValue() > 0 ? num3 : null;
            int iIntValue3 = num4 != null ? num4.intValue() : 10;
            DMDao dmDao = dataManagerDBC.dmDao();
            c17322.label = 1;
            objQueryRecordingList = dmDao.queryRecordingList(wVar, strOptString, iIntValue3, (iIntValue2 - 1) * iIntValue3, c17322);
            if (objQueryRecordingList == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objQueryRecordingList);
        }
        return E.N(new Pair("list", (List) objQueryRecordingList));
    }

    @Override // com.ugreen.webview.bridge.DBOperation
    public Object onSubOperation(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation) throws Exception {
        w wVar;
        String operation = dBRequest.getOperation();
        int iHashCode = operation.hashCode();
        if (iHashCode == -1335224239) {
            if (operation.equals("detail")) {
                return getDetail(dBRequest, jSONObject, continuation);
            }
            return null;
        }
        if (iHashCode != -209917949) {
            if (iHashCode == 109757599 && operation.equals("stats")) {
                return stats(continuation);
            }
            return null;
        }
        if (!operation.equals("maxNameIndex")) {
            return null;
        }
        Integer type = dBRequest.getType();
        if (type == null) {
            throw new AppException("query fail: type is null");
        }
        int iIntValue = type.intValue();
        if (iIntValue == 1) {
            wVar = u.f38454b;
        } else if (iIntValue == 2) {
            wVar = r.f38451b;
        } else {
            if (iIntValue != 3) {
                throw new Exception(B.b(iIntValue, "unknow migrate type："));
            }
            wVar = v.f38455b;
        }
        return maxNameIndex(wVar, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0214  */
    /* JADX WARN: Code duplicated, block: B:103:0x0220  */
    /* JADX WARN: Code duplicated, block: B:106:0x022c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0238  */
    /* JADX WARN: Code duplicated, block: B:112:0x0244  */
    /* JADX WARN: Code duplicated, block: B:114:0x026e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01de  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:96:0x020a  */
    /* JADX WARN: Code duplicated, block: B:98:0x020e  */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0281, code lost:
    
        if (r7.updateRecordingWithTranscription(r6, r0, r4, r1) == r3) goto L117;
     */
    @Override // com.ugreen.webview.bridge.IOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onUpdate(com.ugreen.webview.DBRequest r57, org.json.JSONObject r58, kotlin.coroutines.Continuation<java.lang.Object> r59) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.RecordOperation.onUpdate(com.ugreen.webview.DBRequest, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object stats(Continuation<Object> continuation) throws AppException {
        C17341 c17341;
        if (continuation instanceof C17341) {
            c17341 = (C17341) continuation;
            int i3 = c17341.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17341.label = i3 - Integer.MIN_VALUE;
            } else {
                c17341 = new C17341(continuation);
            }
        } else {
            c17341 = new C17341(continuation);
        }
        Object recordingStatsByTypeList = c17341.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17341.label;
        if (i10 == 0) {
            f.b(recordingStatsByTypeList);
            DataManagerDB dataManagerDBC = e.c(AppDatabase.Companion, null, null, 7);
            List<? extends w> listB0 = t.b0(u.f38454b, r.f38451b, v.f38455b);
            DMDao dmDao = dataManagerDBC.dmDao();
            c17341.label = 1;
            recordingStatsByTypeList = dmDao.getRecordingStatsByTypeList(listB0, c17341);
            if (recordingStatsByTypeList == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(recordingStatsByTypeList);
        }
        C1525x c1525x = (C1525x) recordingStatsByTypeList;
        if (c1525x != null) {
            return E.O(new Pair("totalCount", new Integer(c1525x.f28003a)), new Pair("totalSize", new Long(c1525x.f28004b)));
        }
        throw new AppException("获取统计信息失败");
    }
}
