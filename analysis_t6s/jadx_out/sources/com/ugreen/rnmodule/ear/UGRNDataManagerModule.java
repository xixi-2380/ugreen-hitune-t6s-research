package com.ugreen.rnmodule.ear;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.gson.reflect.TypeToken;
import com.jieli.jl_rcsp.constant.Command;
import com.quick.qt.analytics.pro.az;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.common.exce.AppException;
import com.ugreen.db.room.base.dao.datamanager.C1521t;
import com.ugreen.db.room.base.dao.datamanager.C1523v;
import com.ugreen.db.room.base.dao.datamanager.C1525x;
import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.dao.datamanager.TranslationDao;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.db.DeviceManagerDB;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Q2\u00020\u0001:\u0004R#STB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u0013J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001a\u0010\u0013J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u0013J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u0013J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u0013J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u0013J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001f\u0010\u0013J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010\u0013J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b!\u0010\u000fJ9\u0010'\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\"\u0010&\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060$\u0012\u0006\u0012\u0004\u0018\u00010%0\"¢\u0006\u0004\b'\u0010(J\u0018\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u0004\u0018\u00010+*\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200*\u00020\u0010H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u0004\u0018\u0001002\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b7\u00108J\u0013\u0010:\u001a\u000209*\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u0004\u0018\u000109*\u00020\u00102\b\b\u0002\u0010<\u001a\u000203H\u0002¢\u0006\u0004\b=\u0010>J\u0018\u0010@\u001a\u00020+2\u0006\u0010?\u001a\u00020\tH\u0082@¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010ER\u001c\u0010G\u001a\n F*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006U"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "onModuleCleanup", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "init", "(Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "insertAudioRecord", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "deleteAudioRecord", "updateAudioRecord", "queryAudioRecordList", "getAudioRecordDetail", "getSummaryDetail", "queryFirstSummaryDetail", "querySummaryCount", "queryTranslation", "queryFirstTranslation", "insertTranslation", "updateTranslation", "deleteTranslation", "getMaxNameIndex", "getAudioRecordStats", "Lkotlin/Function2;", "Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/coroutines/Continuation;", "", "block", "launchPromise", "(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function2;)V", "Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$WebRecordData;", "webRecordData", "", "getOrCreateDeviceId", "(Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$WebRecordData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readOptionalProviderFileId", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/Long;", "", "readRequiredRecordingAiType", "(Lcom/facebook/react/bridge/ReadableMap;)I", "", "required", "parseSummaryTargetLanguage", "(Lcom/facebook/react/bridge/ReadableMap;Z)Ljava/lang/String;", "parseOptionalSummaryAiType", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/Integer;", "Lx9/w;", "recordTypeNotNull", "(Lcom/facebook/react/bridge/ReadableMap;)Lx9/w;", "nullable", "recordType", "(Lcom/facebook/react/bridge/ReadableMap;Z)Lx9/w;", "recordUUID", "queryTranscriptionIdByRecordUUID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "throwable", "handleExceptionSafely", "(Lcom/facebook/react/bridge/Promise;Ljava/lang/Throwable;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Lcom/ugreen/db/room/base/db/DataManagerDB;", "getDb", "()Lcom/ugreen/db/room/base/db/DataManagerDB;", "db", "Lcom/ugreen/db/room/base/db/DeviceManagerDB;", "getDeviceDB", "()Lcom/ugreen/db/room/base/db/DeviceManagerDB;", "deviceDB", "Companion", "com/ugreen/rnmodule/ear/y", "Result", "WebRecordData", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNDataManagerModule extends BaseRNBridge {
    public static final y Companion = new y();
    public static final String MODULE_NAME = "UGRNAIRecordingDatabaseModule";
    private final String TAG;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$Result;", "", "", TmpConstant.PAYLOAD_CODE, "", "message", "", "data", "<init>", "(ILjava/lang/String;Ljava/util/Map;)V", "Lcom/facebook/react/bridge/WritableMap;", "toMap", "()Lcom/facebook/react/bridge/WritableMap;", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/Map;", "copy", "(ILjava/lang/String;Ljava/util/Map;)Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$Result;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCode", "Ljava/lang/String;", "getMessage", "Ljava/util/Map;", "getData", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        private final int code;
        private final Map<String, Object> data;
        private final String message;

        public Result() {
            this(0, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, int i3, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = result.code;
            }
            if ((i10 & 2) != 0) {
                str = result.message;
            }
            if ((i10 & 4) != 0) {
                map = result.data;
            }
            return result.copy(i3, str, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Map<String, Object> component3() {
            return this.data;
        }

        public final Result copy(int code, String message, Map<String, ? extends Object> data) {
            kotlin.jvm.internal.h.g(message, "message");
            return new Result(code, message, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.code == result.code && kotlin.jvm.internal.h.b(this.message, result.message) && kotlin.jvm.internal.h.b(this.data, result.data);
        }

        public final int getCode() {
            return this.code;
        }

        public final Map<String, Object> getData() {
            return this.data;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iD = androidx.compose.foundation.text.o.d(Integer.hashCode(this.code) * 31, 31, this.message);
            Map<String, Object> map = this.data;
            return iD + (map == null ? 0 : map.hashCode());
        }

        public final WritableMap toMap() {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, this.code);
            writableMapCreateMap.putString("message", this.message);
            Map<String, Object> map = this.data;
            if (map != null) {
                writableMapCreateMap.putMap("data", Arguments.makeNativeMap((Map<String, ? extends Object>) map));
            }
            return writableMapCreateMap;
        }

        public String toString() {
            int i3 = this.code;
            String str = this.message;
            Map<String, Object> map = this.data;
            StringBuilder sbN = androidx.media3.common.d.n("Result(code=", i3, ", message=", str, ", data=");
            sbN.append(map);
            sbN.append(")");
            return sbN.toString();
        }

        public Result(int i3, String message, Map<String, ? extends Object> map) {
            kotlin.jvm.internal.h.g(message, "message");
            this.code = i3;
            this.message = message;
            this.data = map;
        }

        public /* synthetic */ Result(int i3, String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i3, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : map);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteAudioRecord$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteAudioRecord$1", f = "UGRNDataManagerModule.kt", l = {313, 315}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$params, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
        
            if (kotlinx.coroutines.D.N(r4, r5, r7) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.ugreen.common.exce.AppException {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r0 = r7.L$0
                com.ugreen.rnmodule.ear.z r0 = (com.ugreen.rnmodule.ear.z) r0
                kotlin.f.b(r8)
                goto L7a
            L14:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1c:
                java.lang.Object r1 = r7.L$0
                com.ugreen.rnmodule.ear.z r1 = (com.ugreen.rnmodule.ear.z) r1
                kotlin.f.b(r8)
                goto L61
            L24:
                kotlin.f.b(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                com.ugreen.rnmodule.ear.z r1 = (com.ugreen.rnmodule.ear.z) r1
                com.facebook.react.bridge.ReadableMap r8 = r7.$params
                java.lang.String r4 = "recordId"
                java.lang.String r8 = r8.getString(r4)
                if (r8 == 0) goto L85
                com.ugreen.rnmodule.ear.UGRNDataManagerModule r4 = r7.this$0
                com.ugreen.db.room.base.db.DataManagerDB r4 = com.ugreen.rnmodule.ear.UGRNDataManagerModule.access$getDb(r4)
                com.ugreen.db.room.base.dao.datamanager.RecordingsDao r4 = r4.recordingsDao()
                com.ugreen.db.room.base.model.datamanager.RecordingsEntity r8 = r4.getByUUId(r8)
                if (r8 == 0) goto L7d
                java.lang.String r8 = r8.getFileId()
                if (r8 == 0) goto L7d
                com.ugreen.rnmodule.ear.UGRNDataManagerModule r4 = r7.this$0
                com.ugreen.db.room.base.db.DataManagerDB r4 = com.ugreen.rnmodule.ear.UGRNDataManagerModule.access$getDb(r4)
                com.ugreen.db.room.base.dao.datamanager.FilesDao r4 = r4.filesDao()
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = r4.getByStrId(r8, r7)
                if (r8 != r0) goto L61
                goto L79
            L61:
                com.ugreen.db.room.base.model.datamanager.FilesEntity r8 = (com.ugreen.db.room.base.model.datamanager.FilesEntity) r8
                if (r8 == 0) goto L7d
                com.ugreen.rnmodule.ear.UGRNDataManagerModule r3 = r7.this$0
                Zc.d r4 = kotlinx.coroutines.L.f35055b
                com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteAudioRecord$1$2$1 r5 = new com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteAudioRecord$1$2$1
                r6 = 0
                r5.<init>(r8, r3, r1, r6)
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.D.N(r4, r5, r7)
                if (r8 != r0) goto L7a
            L79:
                return r0
            L7a:
                kotlin.m r8 = kotlin.m.f33901a
                return r8
            L7d:
                com.ugreen.common.exce.AppException r8 = new com.ugreen.common.exce.AppException
                java.lang.String r0 = "delete fail"
                r8.<init>(r0)
                throw r8
            L85:
                com.ugreen.common.exce.AppException r8 = new com.ugreen.common.exce.AppException
                java.lang.String r0 = "recordId is null"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.UGRNDataManagerModule.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteTranslation$1", f = "UGRNDataManagerModule.kt", l = {721}, m = "invokeSuspend")
    public static final class C16621 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16621(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16621> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16621 c16621 = new C16621(this.$params, this.this$0, continuation);
            c16621.L$0 = obj;
            return c16621;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16621) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                Integer num = new Integer(this.$params.getInt("id"));
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num == null) {
                    throw new AppException("id is null");
                }
                int iIntValue = num.intValue();
                this.L$0 = zVar2;
                this.label = 1;
                Object objDeleteById = this.this$0.getDb().translationDao().deleteById(iIntValue, this);
                if (objDeleteById == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = objDeleteById;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            if (((Number) obj).intValue() <= 0) {
                obj = null;
            }
            if (((Integer) obj) == null) {
                throw new AppException("delete translation failed");
            }
            zVar.a(null);
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$getAudioRecordDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$getAudioRecordDetail$1", f = "UGRNDataManagerModule.kt", l = {477, 478}, m = "invokeSuspend")
    public static final class C16631 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16631(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16631> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16631 c16631 = new C16631(this.$params, this.this$0, continuation);
            c16631.L$0 = obj;
            return c16631;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16631) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        /* JADX WARN: Code duplicated, block: B:31:0x009c  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            C1521t c1521t;
            z zVar2;
            UGRNDataManagerModule uGRNDataManagerModule;
            p264v9.a aVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar3 = (z) this.L$0;
                String string = this.$params.getString("recordId");
                if (string == null) {
                    string = "";
                }
                if (kotlin.text.q.N0(string)) {
                    return mVar;
                }
                DMDao dmDao = this.this$0.getDb().dmDao();
                this.L$0 = zVar3;
                this.label = 1;
                Object objQueryRNAudioRecord = dmDao.queryRNAudioRecord(string, this);
                if (objQueryRNAudioRecord != coroutineSingletons) {
                    zVar = zVar3;
                    obj = objQueryRNAudioRecord;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1521t = (C1521t) this.L$2;
                uGRNDataManagerModule = (UGRNDataManagerModule) this.L$1;
                zVar2 = (z) this.L$0;
                kotlin.f.b(obj);
            }
            aVar = (p264v9.a) obj;
            if (aVar != null) {
                throw new AppException("device not exist");
            }
            c1521t.a(aVar);
            String str = uGRNDataManagerModule.TAG;
            kotlin.jvm.internal.h.f(str, "access$getTAG$p(...)");
            uGRNDataManagerModule.showLog(str, "getAudioRecordDetail found=true, devicePresent=" + (c1521t.k > 0));
            zVar2.a(kotlin.collections.E.N(new Pair("record", c1521t.b())));
            return mVar;
            C1521t c1521t2 = (C1521t) obj;
            if (c1521t2 == null) {
                zVar.a(null);
                return mVar;
            }
            UGRNDataManagerModule uGRNDataManagerModule2 = this.this$0;
            DevicesDao devicesDao = uGRNDataManagerModule2.getDeviceDB().devicesDao();
            long j = c1521t2.k;
            this.L$0 = zVar;
            this.L$1 = uGRNDataManagerModule2;
            this.L$2 = c1521t2;
            this.label = 2;
            Object byId = devicesDao.getById(j, this);
            if (byId != coroutineSingletons) {
                c1521t = c1521t2;
                obj = byId;
                zVar2 = zVar;
                uGRNDataManagerModule = uGRNDataManagerModule2;
                aVar = (p264v9.a) obj;
                if (aVar != null) {
                    throw new AppException("device not exist");
                }
                c1521t.a(aVar);
                String str2 = uGRNDataManagerModule.TAG;
                kotlin.jvm.internal.h.f(str2, "access$getTAG$p(...)");
                if (c1521t.k > 0) {
                }
                uGRNDataManagerModule.showLog(str2, "getAudioRecordDetail found=true, devicePresent=" + (c1521t.k > 0));
                zVar2.a(kotlin.collections.E.N(new Pair("record", c1521t.b())));
                return mVar;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$getAudioRecordStats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$getAudioRecordStats$1", f = "UGRNDataManagerModule.kt", l = {745}, m = "invokeSuspend")
    public static final class C16641 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C16641(Continuation<? super C16641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16641 c16641 = UGRNDataManagerModule.this.new C16641(continuation);
            c16641.L$0 = obj;
            return c16641;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16641) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                List<? extends p281x9.w> listB0 = kotlin.collections.t.b0(p281x9.u.f38454b, p281x9.r.f38451b, p281x9.v.f38455b);
                DMDao dmDao = UGRNDataManagerModule.this.getDb().dmDao();
                this.L$0 = zVar2;
                this.label = 1;
                Object recordingStatsByTypeList = dmDao.getRecordingStatsByTypeList(listB0, this);
                if (recordingStatsByTypeList == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = recordingStatsByTypeList;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            C1525x c1525x = (C1525x) obj;
            if (c1525x == null) {
                throw new AppException("获取统计信息失败");
            }
            zVar.a(kotlin.collections.E.O(new Pair("totalCount", new Integer(c1525x.f28003a)), new Pair("totalSize", new Long(c1525x.f28004b))));
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$getMaxNameIndex$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$getMaxNameIndex$1", f = "UGRNDataManagerModule.kt", l = {730}, m = "invokeSuspend")
    public static final class C16651 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16651(ReadableMap readableMap, Continuation<? super C16651> continuation) {
            super(2, continuation);
            this.$params = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16651 c16651 = UGRNDataManagerModule.this.new C16651(this.$params, continuation);
            c16651.L$0 = obj;
            return c16651;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16651) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                RecordingsDao recordingsDao = UGRNDataManagerModule.this.getDb().recordingsDao();
                p281x9.w wVarRecordTypeNotNull = UGRNDataManagerModule.this.recordTypeNotNull(this.$params);
                this.L$0 = zVar2;
                this.label = 1;
                Object maxNameIndexOfDataType = recordingsDao.getMaxNameIndexOfDataType(wVarRecordTypeNotNull, this);
                if (maxNameIndexOfDataType == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = maxNameIndexOfDataType;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            zVar.a(kotlin.collections.E.N(new Pair("maxNameIndex", new Integer(((Number) obj).intValue()))));
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$getOrCreateDeviceId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule", f = "UGRNDataManagerModule.kt", l = {254, 260, DfuException.ERROR_BATTERY_LEVEL_LOW}, m = "getOrCreateDeviceId")
    public static final class C16661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C16661(Continuation<? super C16661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNDataManagerModule.this.getOrCreateDeviceId(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$getSummaryDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$getSummaryDetail$1", f = "UGRNDataManagerModule.kt", l = {518, 520, DMErrorCode.ERROR_API_CLIENT_SEND_FAIL, 534}, m = "invokeSuspend")
    public static final class C16671 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16671(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16671> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16671 c16671 = new C16671(this.$params, this.this$0, continuation);
            c16671.L$0 = obj;
            return c16671;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16671) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0178  */
        /* JADX WARN: Code duplicated, block: B:56:0x018e  */
        /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r3v2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            String string;
            Object objQueryTranscriptionIdByRecordUUID;
            z zVar;
            int i3;
            Integer num;
            String str;
            String str2;
            Object byTranscriptionIdAndTemplateId;
            String str3;
            z zVar2;
            Object byTranscriptionIdTemplateAndTargetLanguage;
            Object bySummaryKey;
            SummaryDetailEntity summaryDetailEntity;
            String summary;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.f.b(obj);
                z zVar3 = (z) this.L$0;
                String string2 = this.$params.getString("recordId");
                if (string2 == null) {
                    throw new AppException("recordId is null");
                }
                string = this.$params.getString("summaryTemplateId");
                if (string == null) {
                    throw new AppException("summaryTemplateId is null");
                }
                ?? r12 = (!this.$params.hasKey("targetLanguage") || this.$params.isNull("targetLanguage")) ? 0 : 1;
                String summaryTargetLanguage = this.this$0.parseSummaryTargetLanguage(this.$params, false);
                Integer optionalSummaryAiType = this.this$0.parseOptionalSummaryAiType(this.$params);
                UGRNDataManagerModule uGRNDataManagerModule = this.this$0;
                String str4 = uGRNDataManagerModule.TAG;
                kotlin.jvm.internal.h.f(str4, "access$getTAG$p(...)");
                uGRNDataManagerModule.showLog(str4, "getSummaryDetail recordPresent=true,templatePresent=true,targetLanguagePresent=" + r12 + ",typePresent=" + (optionalSummaryAiType != null));
                UGRNDataManagerModule uGRNDataManagerModule2 = this.this$0;
                this.L$0 = zVar3;
                this.L$1 = string;
                this.L$2 = summaryTargetLanguage;
                this.L$3 = optionalSummaryAiType;
                this.I$0 = r12;
                this.label = 1;
                objQueryTranscriptionIdByRecordUUID = uGRNDataManagerModule2.queryTranscriptionIdByRecordUUID(string2, this);
                if (objQueryTranscriptionIdByRecordUUID != coroutineSingletons) {
                    ?? r3 = r12;
                    zVar = zVar3;
                    i3 = r3 == true ? 1 : 0;
                    num = optionalSummaryAiType;
                    str = summaryTargetLanguage;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    String str5 = (String) this.L$2;
                    str3 = (String) this.L$1;
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                    str2 = str5;
                    bySummaryKey = obj;
                    summaryDetailEntity = (SummaryDetailEntity) bySummaryKey;
                    if (summaryDetailEntity != null) {
                        Pair pair = new Pair("summaryTemplateId", str3);
                        Pair pair2 = new Pair("taskId", summaryDetailEntity.getTaskId());
                        summary = summaryDetailEntity.getSummary();
                        if (summary == null) {
                            summary = "";
                        }
                        zVar2.a(kotlin.collections.E.O(pair, pair2, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                    } else {
                        zVar2.a(null);
                    }
                    return kotlin.m.f33901a;
                }
                if (i10 == 3) {
                    String str6 = (String) this.L$2;
                    str3 = (String) this.L$1;
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                    str2 = str6;
                    byTranscriptionIdTemplateAndTargetLanguage = obj;
                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                    if (summaryDetailEntity != null) {
                        Pair pair3 = new Pair("summaryTemplateId", str3);
                        Pair pair4 = new Pair("taskId", summaryDetailEntity.getTaskId());
                        summary = summaryDetailEntity.getSummary();
                        if (summary == null) {
                            summary = "";
                        }
                        zVar2.a(kotlin.collections.E.O(pair3, pair4, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                    } else {
                        zVar2.a(null);
                    }
                    return kotlin.m.f33901a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = (String) this.L$2;
                str3 = (String) this.L$1;
                zVar2 = (z) this.L$0;
                kotlin.f.b(obj);
                str2 = str7;
                byTranscriptionIdAndTemplateId = obj;
                summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                if (summaryDetailEntity != null) {
                    Pair pair5 = new Pair("summaryTemplateId", str3);
                    Pair pair6 = new Pair("taskId", summaryDetailEntity.getTaskId());
                    summary = summaryDetailEntity.getSummary();
                    if (summary == null) {
                        summary = "";
                    }
                    zVar2.a(kotlin.collections.E.O(pair5, pair6, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                } else {
                    zVar2.a(null);
                }
                return kotlin.m.f33901a;
            }
            i3 = this.I$0;
            num = (Integer) this.L$3;
            str = (String) this.L$2;
            string = (String) this.L$1;
            zVar = (z) this.L$0;
            kotlin.f.b(obj);
            objQueryTranscriptionIdByRecordUUID = obj;
            String str8 = string;
            long jLongValue = ((Number) objQueryTranscriptionIdByRecordUUID).longValue();
            if (num == null || i3 == 0) {
                str2 = str;
                if (i3 != 0) {
                    SummaryDetailDao summaryDetailDao = this.this$0.getDb().summaryDetailDao();
                    this.L$0 = zVar;
                    this.L$1 = str8;
                    this.L$2 = str2;
                    this.L$3 = null;
                    this.label = 3;
                    byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao.getByTranscriptionIdTemplateAndTargetLanguage(jLongValue, str8, str2, this);
                    if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                        str3 = str8;
                        zVar2 = zVar;
                        summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                        if (summaryDetailEntity != null) {
                            Pair pair7 = new Pair("summaryTemplateId", str3);
                            Pair pair8 = new Pair("taskId", summaryDetailEntity.getTaskId());
                            summary = summaryDetailEntity.getSummary();
                            if (summary == null) {
                                summary = "";
                            }
                            zVar2.a(kotlin.collections.E.O(pair7, pair8, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                        } else {
                            zVar2.a(null);
                        }
                        return kotlin.m.f33901a;
                    }
                } else {
                    SummaryDetailDao summaryDetailDao2 = this.this$0.getDb().summaryDetailDao();
                    this.L$0 = zVar;
                    this.L$1 = str8;
                    this.L$2 = str2;
                    this.L$3 = null;
                    this.label = 4;
                    byTranscriptionIdAndTemplateId = summaryDetailDao2.getByTranscriptionIdAndTemplateId(jLongValue, str8, this);
                    if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                        str3 = str8;
                        zVar2 = zVar;
                        summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                        if (summaryDetailEntity != null) {
                            Pair pair9 = new Pair("summaryTemplateId", str3);
                            Pair pair10 = new Pair("taskId", summaryDetailEntity.getTaskId());
                            summary = summaryDetailEntity.getSummary();
                            if (summary == null) {
                                summary = "";
                            }
                            zVar2.a(kotlin.collections.E.O(pair9, pair10, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                        } else {
                            zVar2.a(null);
                        }
                        return kotlin.m.f33901a;
                    }
                }
            } else {
                SummaryDetailDao summaryDetailDao3 = this.this$0.getDb().summaryDetailDao();
                int iIntValue = num.intValue();
                this.L$0 = zVar;
                this.L$1 = str8;
                this.L$2 = str;
                this.L$3 = null;
                this.label = 2;
                str2 = str;
                bySummaryKey = summaryDetailDao3.getBySummaryKey(jLongValue, str8, str2, iIntValue, this);
                if (bySummaryKey != coroutineSingletons) {
                    str3 = str8;
                    zVar2 = zVar;
                    summaryDetailEntity = (SummaryDetailEntity) bySummaryKey;
                    if (summaryDetailEntity != null) {
                        Pair pair11 = new Pair("summaryTemplateId", str3);
                        Pair pair12 = new Pair("taskId", summaryDetailEntity.getTaskId());
                        summary = summaryDetailEntity.getSummary();
                        if (summary == null) {
                            summary = "";
                        }
                        zVar2.a(kotlin.collections.E.O(pair11, pair12, new Pair("summary", summary), new Pair("targetLanguage", str2)));
                    } else {
                        zVar2.a(null);
                    }
                    return kotlin.m.f33901a;
                }
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$init$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$init$1", f = "UGRNDataManagerModule.kt", l = {}, m = "invokeSuspend")
    public static final class C16681 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C16681(Continuation<? super C16681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16681 c16681 = new C16681(continuation);
            c16681.L$0 = obj;
            return c16681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16681) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((z) this.L$0).a(null);
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$insertAudioRecord$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$insertAudioRecord$1", f = "UGRNDataManagerModule.kt", l = {112, 117, 143, 167, Command.CMD_GET_EXTERNAL_FLASH_MSG, 224}, m = "invokeSuspend")
    public static final class C16691 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$insertAudioRecord$1$a */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"com/ugreen/common/utils/j", "Lcom/google/gson/reflect/TypeToken;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends TypeToken<WebRecordData> {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16691(ReadableMap readableMap, Continuation<? super C16691> continuation) {
            super(2, continuation);
            this.$params = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16691 c16691 = UGRNDataManagerModule.this.new C16691(this.$params, continuation);
            c16691.L$0 = obj;
            return c16691;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16691) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x03ac  */
        /* JADX WARN: Code duplicated, block: B:102:0x03af  */
        /* JADX WARN: Code duplicated, block: B:103:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:105:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:107:0x03b9  */
        /* JADX WARN: Code duplicated, block: B:110:0x03de  */
        /* JADX WARN: Code duplicated, block: B:112:0x03e8  */
        /* JADX WARN: Code duplicated, block: B:113:0x03ef  */
        /* JADX WARN: Code duplicated, block: B:116:0x03f4  */
        /* JADX WARN: Code duplicated, block: B:118:0x03fa  */
        /* JADX WARN: Code duplicated, block: B:120:0x03fd  */
        /* JADX WARN: Code duplicated, block: B:121:0x0402  */
        /* JADX WARN: Code duplicated, block: B:123:0x0405  */
        /* JADX WARN: Code duplicated, block: B:129:0x045d  */
        /* JADX WARN: Code duplicated, block: B:132:0x0463  */
        /* JADX WARN: Code duplicated, block: B:135:0x04b1  */
        /* JADX WARN: Code duplicated, block: B:138:0x04bc  */
        /* JADX WARN: Code duplicated, block: B:139:0x04be  */
        /* JADX WARN: Code duplicated, block: B:141:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:142:0x04c4  */
        /* JADX WARN: Code duplicated, block: B:144:0x04c7  */
        /* JADX WARN: Code duplicated, block: B:145:0x04c9  */
        /* JADX WARN: Code duplicated, block: B:149:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:151:0x0502  */
        /* JADX WARN: Code duplicated, block: B:152:0x0504  */
        /* JADX WARN: Code duplicated, block: B:154:0x0507  */
        /* JADX WARN: Code duplicated, block: B:155:0x050a  */
        /* JADX WARN: Code duplicated, block: B:157:0x050d  */
        /* JADX WARN: Code duplicated, block: B:158:0x050f  */
        /* JADX WARN: Code duplicated, block: B:161:0x0534  */
        /* JADX WARN: Code duplicated, block: B:166:0x034e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:26:0x01df  */
        /* JADX WARN: Code duplicated, block: B:29:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:40:0x021c  */
        /* JADX WARN: Code duplicated, block: B:42:0x0222  */
        /* JADX WARN: Code duplicated, block: B:48:0x025d  */
        /* JADX WARN: Code duplicated, block: B:49:0x0264  */
        /* JADX WARN: Code duplicated, block: B:53:0x029a  */
        /* JADX WARN: Code duplicated, block: B:57:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:59:0x02b0  */
        /* JADX WARN: Code duplicated, block: B:69:0x031b  */
        /* JADX WARN: Code duplicated, block: B:71:0x0327  */
        /* JADX WARN: Code duplicated, block: B:72:0x032d  */
        /* JADX WARN: Code duplicated, block: B:74:0x0349  */
        /* JADX WARN: Code duplicated, block: B:79:0x0353  */
        /* JADX WARN: Code duplicated, block: B:81:0x0356 A[Catch: all -> 0x0351, TryCatch #0 {all -> 0x0351, blocks: (B:76:0x034e, B:81:0x0356, B:85:0x0371, B:87:0x0375, B:90:0x037e, B:91:0x0385, B:92:0x0386, B:83:0x0360, B:84:0x0369), top: B:166:0x034e }] */
        /* JADX WARN: Code duplicated, block: B:82:0x035e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:83:0x0360 A[Catch: all -> 0x0351, TryCatch #0 {all -> 0x0351, blocks: (B:76:0x034e, B:81:0x0356, B:85:0x0371, B:87:0x0375, B:90:0x037e, B:91:0x0385, B:92:0x0386, B:83:0x0360, B:84:0x0369), top: B:166:0x034e }] */
        /* JADX WARN: Code duplicated, block: B:84:0x0369 A[Catch: all -> 0x0351, TryCatch #0 {all -> 0x0351, blocks: (B:76:0x034e, B:81:0x0356, B:85:0x0371, B:87:0x0375, B:90:0x037e, B:91:0x0385, B:92:0x0386, B:83:0x0360, B:84:0x0369), top: B:166:0x034e }] */
        /* JADX WARN: Code duplicated, block: B:87:0x0375 A[Catch: all -> 0x0351, TryCatch #0 {all -> 0x0351, blocks: (B:76:0x034e, B:81:0x0356, B:85:0x0371, B:87:0x0375, B:90:0x037e, B:91:0x0385, B:92:0x0386, B:83:0x0360, B:84:0x0369), top: B:166:0x034e }] */
        /* JADX WARN: Code duplicated, block: B:97:0x039d  */
        /* JADX WARN: Code duplicated, block: B:99:0x03aa  */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0239, code lost:
        
            if (r3 == r2) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0304, code lost:
        
            if (r4 == r2) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r47) throws com.ugreen.common.exce.AppException {
            /*
                Method dump skipped, instruction units count: 1378
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.UGRNDataManagerModule.C16691.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$insertTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$insertTranslation$1", f = "UGRNDataManagerModule.kt", l = {691}, m = "invokeSuspend")
    public static final class C16701 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16701(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16701> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16701 c16701 = new C16701(this.$params, this.this$0, continuation);
            c16701.L$0 = obj;
            return c16701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16701) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                String string = this.$params.getString("recordId");
                if (string == null) {
                    throw new AppException("recordId is null");
                }
                String string2 = this.$params.getString(az.f24034N);
                if (string2 == null) {
                    throw new AppException("language is null");
                }
                ReadableMap readableMap = this.$params;
                if (!readableMap.hasKey("textList")) {
                    readableMap = null;
                }
                String string3 = readableMap != null ? readableMap.getString("textList") : null;
                DMDao dmDao = this.this$0.getDb().dmDao();
                this.L$0 = zVar2;
                this.label = 1;
                Object objInternalInsertRNTranslation = dmDao.internalInsertRNTranslation(string, string2, string3, this);
                if (objInternalInsertRNTranslation == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = objInternalInsertRNTranslation;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            zVar.a(kotlin.collections.E.N(new Pair("id", new Long(((Number) obj).longValue()))));
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$launchPromise$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$launchPromise$2", f = "UGRNDataManagerModule.kt", l = {784}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Promise $promise;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Promise promise, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$promise = promise;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, this.$promise, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
                    Function2 function2 = this.$block;
                    Promise promise = this.$promise;
                    kotlin.jvm.internal.h.g(b10, "<this>");
                    kotlin.jvm.internal.h.g(promise, "promise");
                    z zVar = new z(promise, b10);
                    this.label = 1;
                    if (function2.invoke(zVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable th) {
                this.this$0.handleExceptionSafely(this.$promise, th);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryAudioRecordList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryAudioRecordList$1", f = "UGRNDataManagerModule.kt", l = {Profile.DEFAULT_PORT, 445}, m = "invokeSuspend")
    public static final class C16711 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16711(ReadableMap readableMap, Continuation<? super C16711> continuation) {
            super(2, continuation);
            this.$params = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16711 c16711 = UGRNDataManagerModule.this.new C16711(this.$params, continuation);
            c16711.L$0 = obj;
            return c16711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16711) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
        
            if (r2 == r6) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.UGRNDataManagerModule.C16711.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryFirstSummaryDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryFirstSummaryDetail$1", f = "UGRNDataManagerModule.kt", l = {559, 560}, m = "invokeSuspend")
    public static final class C16721 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16721(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16721> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16721 c16721 = new C16721(this.$params, this.this$0, continuation);
            c16721.L$0 = obj;
            return c16721;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16721) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0075  */
        /* JADX WARN: Code duplicated, block: B:24:0x008a  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            z zVar2;
            SummaryDetailEntity summaryDetailEntity;
            String summary;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    zVar = (z) this.L$0;
                    kotlin.f.b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                }
                summaryDetailEntity = (SummaryDetailEntity) obj;
                if (summaryDetailEntity != null) {
                    String summaryTemplateId = summaryDetailEntity.getSummaryTemplateId();
                    Pair pair = new Pair("taskId", summaryDetailEntity.getTaskId());
                    summary = summaryDetailEntity.getSummary();
                    if (summary == null) {
                        summary = "";
                    }
                    zVar2.a(kotlin.collections.E.N(new Pair(summaryTemplateId, kotlin.collections.E.O(pair, new Pair("summary", summary), new Pair("targetLanguage", summaryDetailEntity.getTargetLanguage())))));
                } else {
                    zVar2.a(null);
                }
                return kotlin.m.f33901a;
            }
            kotlin.f.b(obj);
            z zVar3 = (z) this.L$0;
            String string = this.$params.getString("recordId");
            if (string == null) {
                throw new AppException("recordId is null");
            }
            UGRNDataManagerModule uGRNDataManagerModule = this.this$0;
            String str = uGRNDataManagerModule.TAG;
            kotlin.jvm.internal.h.f(str, "access$getTAG$p(...)");
            uGRNDataManagerModule.showLog(str, "queryFirstSummaryDetail recordPresent=true");
            UGRNDataManagerModule uGRNDataManagerModule2 = this.this$0;
            this.L$0 = zVar3;
            this.label = 1;
            Object objQueryTranscriptionIdByRecordUUID = uGRNDataManagerModule2.queryTranscriptionIdByRecordUUID(string, this);
            if (objQueryTranscriptionIdByRecordUUID != coroutineSingletons) {
                zVar = zVar3;
                obj = objQueryTranscriptionIdByRecordUUID;
            }
            return coroutineSingletons;
            long jLongValue = ((Number) obj).longValue();
            SummaryDetailDao summaryDetailDao = this.this$0.getDb().summaryDetailDao();
            this.L$0 = zVar;
            this.label = 2;
            obj = summaryDetailDao.getLatestByTranscriptionId(jLongValue, this);
            if (obj != coroutineSingletons) {
                zVar2 = zVar;
                summaryDetailEntity = (SummaryDetailEntity) obj;
                if (summaryDetailEntity != null) {
                    String summaryTemplateId2 = summaryDetailEntity.getSummaryTemplateId();
                    Pair pair2 = new Pair("taskId", summaryDetailEntity.getTaskId());
                    summary = summaryDetailEntity.getSummary();
                    if (summary == null) {
                        summary = "";
                    }
                    zVar2.a(kotlin.collections.E.N(new Pair(summaryTemplateId2, kotlin.collections.E.O(pair2, new Pair("summary", summary), new Pair("targetLanguage", summaryDetailEntity.getTargetLanguage())))));
                } else {
                    zVar2.a(null);
                }
                return kotlin.m.f33901a;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryFirstTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryFirstTranslation$1", f = "UGRNDataManagerModule.kt", l = {671}, m = "invokeSuspend")
    public static final class C16731 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16731(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16731> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16731 c16731 = new C16731(this.$params, this.this$0, continuation);
            c16731.L$0 = obj;
            return c16731;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16731) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                String string = this.$params.getString("recordId");
                if (string == null) {
                    throw new AppException("recordId is null");
                }
                DMDao dmDao = this.this$0.getDb().dmDao();
                this.L$0 = zVar2;
                this.label = 1;
                Object objQueryTranslationByRecordIdAndLanguage = dmDao.queryTranslationByRecordIdAndLanguage(string, null, this);
                if (objQueryTranslationByRecordIdAndLanguage == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = objQueryTranslationByRecordIdAndLanguage;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            C1523v c1523v = (C1523v) obj;
            if (c1523v != null) {
                zVar.a(kotlin.collections.E.N(new Pair("record", c1523v.a())));
            } else {
                zVar.a(null);
            }
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$querySummaryCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$querySummaryCount$1", f = "UGRNDataManagerModule.kt", l = {629, 632}, m = "invokeSuspend")
    public static final class C16741 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16741(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16741> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16741 c16741 = new C16741(this.$params, this.this$0, continuation);
            c16741.L$0 = obj;
            return c16741;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16741) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            z zVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    zVar = (z) this.L$0;
                    kotlin.f.b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                }
                int iIntValue = ((Number) obj).intValue();
                UGRNDataManagerModule uGRNDataManagerModule = this.this$0;
                String str = uGRNDataManagerModule.TAG;
                kotlin.jvm.internal.h.f(str, "access$getTAG$p(...)");
                uGRNDataManagerModule.showLog(str, "querySummaryCount result,recordPresent=true,transcriptionFound=true,count=" + iIntValue);
                zVar2.a(kotlin.collections.E.N(new Pair("count", new Integer(iIntValue))));
                return kotlin.m.f33901a;
            }
            kotlin.f.b(obj);
            z zVar3 = (z) this.L$0;
            boolean z10 = this.$params.hasKey("recordId") && !this.$params.isNull("recordId");
            UGRNDataManagerModule uGRNDataManagerModule2 = this.this$0;
            String str2 = uGRNDataManagerModule2.TAG;
            kotlin.jvm.internal.h.f(str2, "access$getTAG$p(...)");
            uGRNDataManagerModule2.showLog(str2, "querySummaryCount request,recordPresent=" + z10);
            if (!z10 || this.$params.getType("recordId") != ReadableType.String) {
                throw new AppException("recordId is missing, null, or invalid");
            }
            String string = this.$params.getString("recordId");
            String string2 = string != null ? kotlin.text.q.l1(string).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            if (kotlin.text.q.N0(string2)) {
                throw new AppException("recordId is missing, null, or invalid");
            }
            UGRNDataManagerModule uGRNDataManagerModule3 = this.this$0;
            this.L$0 = zVar3;
            this.label = 1;
            Object objQueryTranscriptionIdByRecordUUID = uGRNDataManagerModule3.queryTranscriptionIdByRecordUUID(string2, this);
            if (objQueryTranscriptionIdByRecordUUID != coroutineSingletons) {
                zVar = zVar3;
                obj = objQueryTranscriptionIdByRecordUUID;
            }
            return coroutineSingletons;
            long jLongValue = ((Number) obj).longValue();
            SummaryDetailDao summaryDetailDao = this.this$0.getDb().summaryDetailDao();
            this.L$0 = zVar;
            this.label = 2;
            obj = summaryDetailDao.countByTranscriptionId(jLongValue, this);
            if (obj != coroutineSingletons) {
                zVar2 = zVar;
                int iIntValue2 = ((Number) obj).intValue();
                UGRNDataManagerModule uGRNDataManagerModule4 = this.this$0;
                String str3 = uGRNDataManagerModule4.TAG;
                kotlin.jvm.internal.h.f(str3, "access$getTAG$p(...)");
                uGRNDataManagerModule4.showLog(str3, "querySummaryCount result,recordPresent=true,transcriptionFound=true,count=" + iIntValue2);
                zVar2.a(kotlin.collections.E.N(new Pair("count", new Integer(iIntValue2))));
                return kotlin.m.f33901a;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryTranscriptionIdByRecordUUID$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule", f = "UGRNDataManagerModule.kt", l = {DfuException.ERROR_NOTIFICATION_NO_RESPONSE}, m = "queryTranscriptionIdByRecordUUID")
    public static final class C16751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16751(Continuation<? super C16751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNDataManagerModule.this.queryTranscriptionIdByRecordUUID(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$queryTranslation$1", f = "UGRNDataManagerModule.kt", l = {647}, m = "invokeSuspend")
    public static final class C16761 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16761(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16761> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16761 c16761 = new C16761(this.$params, this.this$0, continuation);
            c16761.L$0 = obj;
            return c16761;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16761) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                z zVar2 = (z) this.L$0;
                String string = this.$params.getString("recordId");
                if (string == null) {
                    throw new AppException("recordId is null");
                }
                DMDao dmDao = this.this$0.getDb().dmDao();
                String string2 = this.$params.getString(az.f24034N);
                if (string2 == null) {
                    throw new AppException("language is null");
                }
                this.L$0 = zVar2;
                this.label = 1;
                Object objQueryTranslationByRecordIdAndLanguage = dmDao.queryTranslationByRecordIdAndLanguage(string, string2, this);
                if (objQueryTranslationByRecordIdAndLanguage == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar = zVar2;
                obj = objQueryTranslationByRecordIdAndLanguage;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar = (z) this.L$0;
                kotlin.f.b(obj);
            }
            C1523v c1523v = (C1523v) obj;
            if (c1523v != null) {
                zVar.a(kotlin.collections.E.N(new Pair("record", c1523v.a())));
            } else {
                zVar.a(null);
            }
            return kotlin.m.f33901a;
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$updateAudioRecord$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$updateAudioRecord$1", f = "UGRNDataManagerModule.kt", l = {381, 383, 388, 396, 402, 408}, m = "invokeSuspend")
    public static final class C16771 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        int I$0;
        int I$1;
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
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16771(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16771> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16771 c16771 = new C16771(this.$params, this.this$0, continuation);
            c16771.L$0 = obj;
            return c16771;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16771) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:104:0x031e  */
        /* JADX WARN: Code duplicated, block: B:106:0x032b  */
        /* JADX WARN: Code duplicated, block: B:109:0x0330  */
        /* JADX WARN: Code duplicated, block: B:112:0x033d  */
        /* JADX WARN: Code duplicated, block: B:113:0x033f  */
        /* JADX WARN: Code duplicated, block: B:118:0x035e  */
        /* JADX WARN: Code duplicated, block: B:120:0x0361  */
        /* JADX WARN: Code duplicated, block: B:122:0x0367  */
        /* JADX WARN: Code duplicated, block: B:124:0x036a  */
        /* JADX WARN: Code duplicated, block: B:78:0x0241  */
        /* JADX WARN: Code duplicated, block: B:81:0x024a  */
        /* JADX WARN: Code duplicated, block: B:82:0x024c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:89:0x028c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:90:0x028e  */
        /* JADX WARN: Code duplicated, block: B:93:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:95:0x02c1  */
        /* JADX WARN: Code duplicated, block: B:98:0x02ea  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r11v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            RecordingsEntity byUUId;
            UGRNDataManagerModule uGRNDataManagerModule;
            String str;
            String string;
            String string2;
            Integer optionalSummaryAiType;
            Object objUpdateFileNameAndSummary;
            CoroutineSingletons coroutineSingletons;
            RecordingsEntity recordingsEntity;
            String str2;
            RecordingsEntity recordingsEntity2;
            String string3;
            ?? r11;
            int iIntValue;
            Object byFileId;
            RecordingsEntity recordingsEntity3;
            int i3;
            String str3;
            String str4;
            String str5;
            ?? r12;
            TranscriptionEntity transcriptionEntity;
            int iIntValue2;
            Object byTranscriptionIdAndTemplateId;
            String str6;
            RecordingsEntity recordingsEntity4;
            RecordingsEntity recordingsEntity5;
            UGRNDataManagerModule uGRNDataManagerModule2;
            z zVar2;
            Object byTranscriptionIdTemplateAndTargetLanguage;
            Object bySummaryKey;
            SummaryDetailEntity summaryDetailEntity;
            RecordingsEntity recordingsEntity6;
            String str7;
            UGRNDataManagerModule uGRNDataManagerModule3;
            z zVar3;
            Object objUpdateSummaryResult;
            UGRNDataManagerModule uGRNDataManagerModule4;
            RecordingsEntity recordingsEntity7;
            z zVar4;
            Integer num;
            boolean z10;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            String str8 = "access$getTAG$p(...)";
            switch (this.label) {
                case 0:
                    kotlin.f.b(obj);
                    zVar = (z) this.L$0;
                    String string4 = this.$params.getString("recordId");
                    if (string4 == null) {
                        throw new AppException("recordId is null");
                    }
                    byUUId = this.this$0.getDb().recordingsDao().getByUUId(string4);
                    if (byUUId != null) {
                        ReadableMap readableMap = this.$params;
                        uGRNDataManagerModule = this.this$0;
                        str = "";
                        if ((readableMap.hasKey("name") ? byUUId : null) == null || (string = readableMap.getString("name")) == null) {
                            string = "";
                        }
                        if ((readableMap.hasKey("summary") ? byUUId : null) == null || (string2 = readableMap.getString("summary")) == null) {
                            string2 = "";
                        }
                        if (((!readableMap.hasKey("fileDuration") || readableMap.isNull("fileDuration")) ? null : byUUId) != null) {
                            new Long((long) readableMap.getDouble("fileDuration"));
                        }
                        if ((readableMap.hasKey("summaryTemplateId") ? byUUId : null) != null && (string3 = readableMap.getString("summaryTemplateId")) != null) {
                            str = string3;
                        }
                        boolean z11 = readableMap.hasKey("targetLanguage") && !readableMap.isNull("targetLanguage");
                        String summaryTargetLanguage = uGRNDataManagerModule.parseSummaryTargetLanguage(readableMap, false);
                        optionalSummaryAiType = uGRNDataManagerModule.parseOptionalSummaryAiType(readableMap);
                        String str9 = uGRNDataManagerModule.TAG;
                        kotlin.jvm.internal.h.f(str9, "access$getTAG$p(...)");
                        boolean z12 = !kotlin.text.q.N0(str);
                        boolean z13 = optionalSummaryAiType != null;
                        StringBuilder sbQ = androidx.media3.common.d.q("updateAudioRecord summaryKey present=", ",targetLanguagePresent=", ",typePresent=", z12, z11);
                        sbQ.append(z13);
                        uGRNDataManagerModule.showLog(str9, sbQ.toString());
                        if (((kotlin.text.q.N0(string) && kotlin.text.q.N0(string2)) ? byUUId : null) != null) {
                            throw new AppException("update fail: no update params");
                        }
                        DMDao dmDao = uGRNDataManagerModule.getDb().dmDao();
                        this.L$0 = zVar;
                        this.L$1 = byUUId;
                        this.L$2 = uGRNDataManagerModule;
                        this.L$3 = byUUId;
                        this.L$4 = str;
                        this.L$5 = string2;
                        this.L$6 = summaryTargetLanguage;
                        this.L$7 = optionalSummaryAiType;
                        this.L$8 = byUUId;
                        this.I$0 = z11 ? 1 : 0;
                        this.label = 1;
                        objUpdateFileNameAndSummary = dmDao.updateFileNameAndSummary(string4, string, string2, this);
                        coroutineSingletons = coroutineSingletons2;
                        if (objUpdateFileNameAndSummary != coroutineSingletons) {
                            recordingsEntity = byUUId;
                            str2 = summaryTargetLanguage;
                            recordingsEntity2 = recordingsEntity;
                            r11 = z11;
                            iIntValue = ((Number) objUpdateFileNameAndSummary).intValue();
                            if (!kotlin.text.q.N0(str) && !kotlin.text.q.N0(string2)) {
                                TranscriptionDao transcriptionDao = uGRNDataManagerModule.getDb().transcriptionDao();
                                String fileId = byUUId.getFileId();
                                this.L$0 = zVar;
                                this.L$1 = recordingsEntity;
                                this.L$2 = uGRNDataManagerModule;
                                this.L$3 = recordingsEntity2;
                                this.L$4 = str;
                                this.L$5 = string2;
                                this.L$6 = str2;
                                this.L$7 = optionalSummaryAiType;
                                this.L$8 = null;
                                this.I$0 = r11 == true ? 1 : 0;
                                this.I$1 = iIntValue;
                                this.label = 2;
                                byFileId = transcriptionDao.getByFileId(fileId, this);
                                if (byFileId != coroutineSingletons) {
                                    recordingsEntity3 = recordingsEntity;
                                    i3 = iIntValue;
                                    str3 = string2;
                                    str4 = str2;
                                    str5 = str;
                                    r12 = r11;
                                    transcriptionEntity = (TranscriptionEntity) byFileId;
                                    if (transcriptionEntity != null) {
                                        iIntValue2 = 0;
                                    } else if (optionalSummaryAiType == null && r12 != 0) {
                                        SummaryDetailDao summaryDetailDao = uGRNDataManagerModule.getDb().summaryDetailDao();
                                        long id2 = transcriptionEntity.getId();
                                        int iIntValue3 = optionalSummaryAiType.intValue();
                                        this.L$0 = zVar;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule;
                                        this.L$3 = recordingsEntity2;
                                        this.L$4 = str3;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i3;
                                        this.label = 3;
                                        bySummaryKey = summaryDetailDao.getBySummaryKey(id2, str5, str4, iIntValue3, this);
                                        if (bySummaryKey != coroutineSingletons) {
                                            str6 = str3;
                                            recordingsEntity4 = recordingsEntity3;
                                            recordingsEntity5 = recordingsEntity2;
                                            uGRNDataManagerModule2 = uGRNDataManagerModule;
                                            zVar2 = zVar;
                                            summaryDetailEntity = (SummaryDetailEntity) bySummaryKey;
                                            recordingsEntity6 = recordingsEntity5;
                                            str7 = str6;
                                            uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                            recordingsEntity3 = recordingsEntity4;
                                            zVar3 = zVar2;
                                            if (summaryDetailEntity != null) {
                                                SummaryDetailDao summaryDetailDao2 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                                String taskId = summaryDetailEntity.getTaskId();
                                                this.L$0 = zVar3;
                                                this.L$1 = recordingsEntity3;
                                                this.L$2 = uGRNDataManagerModule3;
                                                this.L$3 = recordingsEntity6;
                                                this.L$4 = null;
                                                this.I$0 = i3;
                                                this.label = 6;
                                                objUpdateSummaryResult = summaryDetailDao2.updateSummaryResult(taskId, str7, 2, System.currentTimeMillis(), this);
                                                if (objUpdateSummaryResult != coroutineSingletons) {
                                                    uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                                    recordingsEntity7 = recordingsEntity3;
                                                    zVar4 = zVar3;
                                                    iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                                    uGRNDataManagerModule = uGRNDataManagerModule4;
                                                    recordingsEntity3 = recordingsEntity7;
                                                    zVar3 = zVar4;
                                                }
                                            } else {
                                                uGRNDataManagerModule = uGRNDataManagerModule3;
                                                iIntValue2 = 0;
                                            }
                                            zVar = zVar3;
                                        }
                                    } else if (r12 != 0) {
                                        SummaryDetailDao summaryDetailDao3 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                        long id3 = transcriptionEntity.getId();
                                        this.L$0 = zVar;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule;
                                        this.L$3 = recordingsEntity2;
                                        this.L$4 = str3;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i3;
                                        this.label = 4;
                                        byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao3.getByTranscriptionIdTemplateAndTargetLanguage(id3, str5, str4, this);
                                        if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                                            str6 = str3;
                                            recordingsEntity4 = recordingsEntity3;
                                            recordingsEntity5 = recordingsEntity2;
                                            uGRNDataManagerModule2 = uGRNDataManagerModule;
                                            zVar2 = zVar;
                                            summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                                            recordingsEntity6 = recordingsEntity5;
                                            str7 = str6;
                                            uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                            recordingsEntity3 = recordingsEntity4;
                                            zVar3 = zVar2;
                                            if (summaryDetailEntity != null) {
                                                SummaryDetailDao summaryDetailDao4 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                                String taskId2 = summaryDetailEntity.getTaskId();
                                                this.L$0 = zVar3;
                                                this.L$1 = recordingsEntity3;
                                                this.L$2 = uGRNDataManagerModule3;
                                                this.L$3 = recordingsEntity6;
                                                this.L$4 = null;
                                                this.I$0 = i3;
                                                this.label = 6;
                                                objUpdateSummaryResult = summaryDetailDao4.updateSummaryResult(taskId2, str7, 2, System.currentTimeMillis(), this);
                                                if (objUpdateSummaryResult != coroutineSingletons) {
                                                    uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                                    recordingsEntity7 = recordingsEntity3;
                                                    zVar4 = zVar3;
                                                    iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                                    uGRNDataManagerModule = uGRNDataManagerModule4;
                                                    recordingsEntity3 = recordingsEntity7;
                                                    zVar3 = zVar4;
                                                }
                                            } else {
                                                uGRNDataManagerModule = uGRNDataManagerModule3;
                                                iIntValue2 = 0;
                                            }
                                            zVar = zVar3;
                                        }
                                    } else {
                                        SummaryDetailDao summaryDetailDao5 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                        long id4 = transcriptionEntity.getId();
                                        this.L$0 = zVar;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule;
                                        this.L$3 = recordingsEntity2;
                                        this.L$4 = str3;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i3;
                                        this.label = 5;
                                        byTranscriptionIdAndTemplateId = summaryDetailDao5.getByTranscriptionIdAndTemplateId(id4, str5, this);
                                        if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                                            str6 = str3;
                                            recordingsEntity4 = recordingsEntity3;
                                            recordingsEntity5 = recordingsEntity2;
                                            uGRNDataManagerModule2 = uGRNDataManagerModule;
                                            zVar2 = zVar;
                                            summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                                            recordingsEntity6 = recordingsEntity5;
                                            str7 = str6;
                                            uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                            recordingsEntity3 = recordingsEntity4;
                                            zVar3 = zVar2;
                                            if (summaryDetailEntity != null) {
                                                SummaryDetailDao summaryDetailDao6 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                                String taskId3 = summaryDetailEntity.getTaskId();
                                                this.L$0 = zVar3;
                                                this.L$1 = recordingsEntity3;
                                                this.L$2 = uGRNDataManagerModule3;
                                                this.L$3 = recordingsEntity6;
                                                this.L$4 = null;
                                                this.I$0 = i3;
                                                this.label = 6;
                                                objUpdateSummaryResult = summaryDetailDao6.updateSummaryResult(taskId3, str7, 2, System.currentTimeMillis(), this);
                                                if (objUpdateSummaryResult != coroutineSingletons) {
                                                    uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                                    recordingsEntity7 = recordingsEntity3;
                                                    zVar4 = zVar3;
                                                    iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                                    uGRNDataManagerModule = uGRNDataManagerModule4;
                                                    recordingsEntity3 = recordingsEntity7;
                                                    zVar3 = zVar4;
                                                }
                                            } else {
                                                uGRNDataManagerModule = uGRNDataManagerModule3;
                                                iIntValue2 = 0;
                                            }
                                            zVar = zVar3;
                                        }
                                    }
                                    recordingsEntity = recordingsEntity3;
                                    String str10 = uGRNDataManagerModule.TAG;
                                    kotlin.jvm.internal.h.f(str10, str8);
                                    if (iIntValue2 > 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    uGRNDataManagerModule.showLog(str10, "updateAudioRecord summaryDetailUpdated=" + z10);
                                    iIntValue = i3;
                                }
                            }
                            num = new Integer(iIntValue);
                            if (num.intValue() <= 0) {
                                num = null;
                            }
                            if (num == null) {
                                throw new AppException("update fail");
                            }
                            zVar.a(null);
                            if (recordingsEntity != null) {
                                return kotlin.m.f33901a;
                            }
                        }
                        return coroutineSingletons;
                    }
                    throw new AppException("update fail: record not exist");
                case 1:
                    int i10 = this.I$0;
                    byUUId = (RecordingsEntity) this.L$8;
                    optionalSummaryAiType = (Integer) this.L$7;
                    str2 = (String) this.L$6;
                    string2 = (String) this.L$5;
                    str = (String) this.L$4;
                    recordingsEntity2 = (RecordingsEntity) this.L$3;
                    uGRNDataManagerModule = (UGRNDataManagerModule) this.L$2;
                    RecordingsEntity recordingsEntity8 = (RecordingsEntity) this.L$1;
                    zVar = (z) this.L$0;
                    kotlin.f.b(obj);
                    r11 = i10;
                    recordingsEntity = recordingsEntity8;
                    objUpdateFileNameAndSummary = obj;
                    coroutineSingletons = coroutineSingletons2;
                    iIntValue = ((Number) objUpdateFileNameAndSummary).intValue();
                    if (!kotlin.text.q.N0(str)) {
                        TranscriptionDao transcriptionDao2 = uGRNDataManagerModule.getDb().transcriptionDao();
                        String fileId2 = byUUId.getFileId();
                        this.L$0 = zVar;
                        this.L$1 = recordingsEntity;
                        this.L$2 = uGRNDataManagerModule;
                        this.L$3 = recordingsEntity2;
                        this.L$4 = str;
                        this.L$5 = string2;
                        this.L$6 = str2;
                        this.L$7 = optionalSummaryAiType;
                        this.L$8 = null;
                        this.I$0 = r11 == true ? 1 : 0;
                        this.I$1 = iIntValue;
                        this.label = 2;
                        byFileId = transcriptionDao2.getByFileId(fileId2, this);
                        if (byFileId != coroutineSingletons) {
                            recordingsEntity3 = recordingsEntity;
                            i3 = iIntValue;
                            str3 = string2;
                            str4 = str2;
                            str5 = str;
                            r12 = r11;
                            transcriptionEntity = (TranscriptionEntity) byFileId;
                            if (transcriptionEntity != null) {
                                iIntValue2 = 0;
                            } else if (optionalSummaryAiType == null) {
                                if (r12 != 0) {
                                    SummaryDetailDao summaryDetailDao7 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                    long id5 = transcriptionEntity.getId();
                                    this.L$0 = zVar;
                                    this.L$1 = recordingsEntity3;
                                    this.L$2 = uGRNDataManagerModule;
                                    this.L$3 = recordingsEntity2;
                                    this.L$4 = str3;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.I$0 = i3;
                                    this.label = 4;
                                    byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao7.getByTranscriptionIdTemplateAndTargetLanguage(id5, str5, str4, this);
                                    if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                                        str6 = str3;
                                        recordingsEntity4 = recordingsEntity3;
                                        recordingsEntity5 = recordingsEntity2;
                                        uGRNDataManagerModule2 = uGRNDataManagerModule;
                                        zVar2 = zVar;
                                        summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                                        recordingsEntity6 = recordingsEntity5;
                                        str7 = str6;
                                        uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                        recordingsEntity3 = recordingsEntity4;
                                        zVar3 = zVar2;
                                        if (summaryDetailEntity != null) {
                                            SummaryDetailDao summaryDetailDao8 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                            String taskId4 = summaryDetailEntity.getTaskId();
                                            this.L$0 = zVar3;
                                            this.L$1 = recordingsEntity3;
                                            this.L$2 = uGRNDataManagerModule3;
                                            this.L$3 = recordingsEntity6;
                                            this.L$4 = null;
                                            this.I$0 = i3;
                                            this.label = 6;
                                            objUpdateSummaryResult = summaryDetailDao8.updateSummaryResult(taskId4, str7, 2, System.currentTimeMillis(), this);
                                            if (objUpdateSummaryResult != coroutineSingletons) {
                                                uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                                recordingsEntity7 = recordingsEntity3;
                                                zVar4 = zVar3;
                                                iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                                uGRNDataManagerModule = uGRNDataManagerModule4;
                                                recordingsEntity3 = recordingsEntity7;
                                                zVar3 = zVar4;
                                            }
                                        } else {
                                            uGRNDataManagerModule = uGRNDataManagerModule3;
                                            iIntValue2 = 0;
                                        }
                                        zVar = zVar3;
                                    }
                                } else {
                                    SummaryDetailDao summaryDetailDao9 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                    long id6 = transcriptionEntity.getId();
                                    this.L$0 = zVar;
                                    this.L$1 = recordingsEntity3;
                                    this.L$2 = uGRNDataManagerModule;
                                    this.L$3 = recordingsEntity2;
                                    this.L$4 = str3;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.I$0 = i3;
                                    this.label = 5;
                                    byTranscriptionIdAndTemplateId = summaryDetailDao9.getByTranscriptionIdAndTemplateId(id6, str5, this);
                                    if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                                        str6 = str3;
                                        recordingsEntity4 = recordingsEntity3;
                                        recordingsEntity5 = recordingsEntity2;
                                        uGRNDataManagerModule2 = uGRNDataManagerModule;
                                        zVar2 = zVar;
                                        summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                                        recordingsEntity6 = recordingsEntity5;
                                        str7 = str6;
                                        uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                        recordingsEntity3 = recordingsEntity4;
                                        zVar3 = zVar2;
                                        if (summaryDetailEntity != null) {
                                            SummaryDetailDao summaryDetailDao10 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                            String taskId5 = summaryDetailEntity.getTaskId();
                                            this.L$0 = zVar3;
                                            this.L$1 = recordingsEntity3;
                                            this.L$2 = uGRNDataManagerModule3;
                                            this.L$3 = recordingsEntity6;
                                            this.L$4 = null;
                                            this.I$0 = i3;
                                            this.label = 6;
                                            objUpdateSummaryResult = summaryDetailDao10.updateSummaryResult(taskId5, str7, 2, System.currentTimeMillis(), this);
                                            if (objUpdateSummaryResult != coroutineSingletons) {
                                                uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                                recordingsEntity7 = recordingsEntity3;
                                                zVar4 = zVar3;
                                                iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                                uGRNDataManagerModule = uGRNDataManagerModule4;
                                                recordingsEntity3 = recordingsEntity7;
                                                zVar3 = zVar4;
                                            }
                                        } else {
                                            uGRNDataManagerModule = uGRNDataManagerModule3;
                                            iIntValue2 = 0;
                                        }
                                        zVar = zVar3;
                                    }
                                }
                            } else if (r12 != 0) {
                                SummaryDetailDao summaryDetailDao11 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                long id7 = transcriptionEntity.getId();
                                this.L$0 = zVar;
                                this.L$1 = recordingsEntity3;
                                this.L$2 = uGRNDataManagerModule;
                                this.L$3 = recordingsEntity2;
                                this.L$4 = str3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.I$0 = i3;
                                this.label = 4;
                                byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao11.getByTranscriptionIdTemplateAndTargetLanguage(id7, str5, str4, this);
                                if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                                    str6 = str3;
                                    recordingsEntity4 = recordingsEntity3;
                                    recordingsEntity5 = recordingsEntity2;
                                    uGRNDataManagerModule2 = uGRNDataManagerModule;
                                    zVar2 = zVar;
                                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                                    recordingsEntity6 = recordingsEntity5;
                                    str7 = str6;
                                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                    recordingsEntity3 = recordingsEntity4;
                                    zVar3 = zVar2;
                                    if (summaryDetailEntity != null) {
                                        SummaryDetailDao summaryDetailDao12 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                        String taskId6 = summaryDetailEntity.getTaskId();
                                        this.L$0 = zVar3;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule3;
                                        this.L$3 = recordingsEntity6;
                                        this.L$4 = null;
                                        this.I$0 = i3;
                                        this.label = 6;
                                        objUpdateSummaryResult = summaryDetailDao12.updateSummaryResult(taskId6, str7, 2, System.currentTimeMillis(), this);
                                        if (objUpdateSummaryResult != coroutineSingletons) {
                                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                            recordingsEntity7 = recordingsEntity3;
                                            zVar4 = zVar3;
                                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                            uGRNDataManagerModule = uGRNDataManagerModule4;
                                            recordingsEntity3 = recordingsEntity7;
                                            zVar3 = zVar4;
                                        }
                                    } else {
                                        uGRNDataManagerModule = uGRNDataManagerModule3;
                                        iIntValue2 = 0;
                                    }
                                    zVar = zVar3;
                                }
                            } else {
                                SummaryDetailDao summaryDetailDao13 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                long id8 = transcriptionEntity.getId();
                                this.L$0 = zVar;
                                this.L$1 = recordingsEntity3;
                                this.L$2 = uGRNDataManagerModule;
                                this.L$3 = recordingsEntity2;
                                this.L$4 = str3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.I$0 = i3;
                                this.label = 5;
                                byTranscriptionIdAndTemplateId = summaryDetailDao13.getByTranscriptionIdAndTemplateId(id8, str5, this);
                                if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                                    str6 = str3;
                                    recordingsEntity4 = recordingsEntity3;
                                    recordingsEntity5 = recordingsEntity2;
                                    uGRNDataManagerModule2 = uGRNDataManagerModule;
                                    zVar2 = zVar;
                                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                                    recordingsEntity6 = recordingsEntity5;
                                    str7 = str6;
                                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                    recordingsEntity3 = recordingsEntity4;
                                    zVar3 = zVar2;
                                    if (summaryDetailEntity != null) {
                                        SummaryDetailDao summaryDetailDao14 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                        String taskId7 = summaryDetailEntity.getTaskId();
                                        this.L$0 = zVar3;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule3;
                                        this.L$3 = recordingsEntity6;
                                        this.L$4 = null;
                                        this.I$0 = i3;
                                        this.label = 6;
                                        objUpdateSummaryResult = summaryDetailDao14.updateSummaryResult(taskId7, str7, 2, System.currentTimeMillis(), this);
                                        if (objUpdateSummaryResult != coroutineSingletons) {
                                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                            recordingsEntity7 = recordingsEntity3;
                                            zVar4 = zVar3;
                                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                            uGRNDataManagerModule = uGRNDataManagerModule4;
                                            recordingsEntity3 = recordingsEntity7;
                                            zVar3 = zVar4;
                                        }
                                    } else {
                                        uGRNDataManagerModule = uGRNDataManagerModule3;
                                        iIntValue2 = 0;
                                    }
                                    zVar = zVar3;
                                }
                            }
                            recordingsEntity = recordingsEntity3;
                            String str11 = uGRNDataManagerModule.TAG;
                            kotlin.jvm.internal.h.f(str11, str8);
                            if (iIntValue2 > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            uGRNDataManagerModule.showLog(str11, "updateAudioRecord summaryDetailUpdated=" + z10);
                            iIntValue = i3;
                        }
                        return coroutineSingletons;
                    }
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                case 2:
                    int i11 = this.I$1;
                    int i12 = this.I$0;
                    optionalSummaryAiType = (Integer) this.L$7;
                    String str12 = (String) this.L$6;
                    String str13 = (String) this.L$5;
                    String str14 = (String) this.L$4;
                    recordingsEntity2 = (RecordingsEntity) this.L$3;
                    uGRNDataManagerModule = (UGRNDataManagerModule) this.L$2;
                    RecordingsEntity recordingsEntity9 = (RecordingsEntity) this.L$1;
                    zVar = (z) this.L$0;
                    kotlin.f.b(obj);
                    r12 = i12;
                    str8 = "access$getTAG$p(...)";
                    recordingsEntity3 = recordingsEntity9;
                    byFileId = obj;
                    coroutineSingletons = coroutineSingletons2;
                    str3 = str13;
                    str4 = str12;
                    str5 = str14;
                    i3 = i11;
                    transcriptionEntity = (TranscriptionEntity) byFileId;
                    if (transcriptionEntity != null) {
                        if (optionalSummaryAiType == null) {
                            if (r12 != 0) {
                                SummaryDetailDao summaryDetailDao15 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                long id9 = transcriptionEntity.getId();
                                this.L$0 = zVar;
                                this.L$1 = recordingsEntity3;
                                this.L$2 = uGRNDataManagerModule;
                                this.L$3 = recordingsEntity2;
                                this.L$4 = str3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.I$0 = i3;
                                this.label = 4;
                                byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao15.getByTranscriptionIdTemplateAndTargetLanguage(id9, str5, str4, this);
                                if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                                    str6 = str3;
                                    recordingsEntity4 = recordingsEntity3;
                                    recordingsEntity5 = recordingsEntity2;
                                    uGRNDataManagerModule2 = uGRNDataManagerModule;
                                    zVar2 = zVar;
                                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                                    recordingsEntity6 = recordingsEntity5;
                                    str7 = str6;
                                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                    recordingsEntity3 = recordingsEntity4;
                                    zVar3 = zVar2;
                                    if (summaryDetailEntity != null) {
                                        SummaryDetailDao summaryDetailDao16 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                        String taskId8 = summaryDetailEntity.getTaskId();
                                        this.L$0 = zVar3;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule3;
                                        this.L$3 = recordingsEntity6;
                                        this.L$4 = null;
                                        this.I$0 = i3;
                                        this.label = 6;
                                        objUpdateSummaryResult = summaryDetailDao16.updateSummaryResult(taskId8, str7, 2, System.currentTimeMillis(), this);
                                        if (objUpdateSummaryResult != coroutineSingletons) {
                                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                            recordingsEntity7 = recordingsEntity3;
                                            zVar4 = zVar3;
                                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                            uGRNDataManagerModule = uGRNDataManagerModule4;
                                            recordingsEntity3 = recordingsEntity7;
                                            zVar3 = zVar4;
                                        }
                                    } else {
                                        uGRNDataManagerModule = uGRNDataManagerModule3;
                                        iIntValue2 = 0;
                                    }
                                    zVar = zVar3;
                                }
                            } else {
                                SummaryDetailDao summaryDetailDao17 = uGRNDataManagerModule.getDb().summaryDetailDao();
                                long id10 = transcriptionEntity.getId();
                                this.L$0 = zVar;
                                this.L$1 = recordingsEntity3;
                                this.L$2 = uGRNDataManagerModule;
                                this.L$3 = recordingsEntity2;
                                this.L$4 = str3;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.I$0 = i3;
                                this.label = 5;
                                byTranscriptionIdAndTemplateId = summaryDetailDao17.getByTranscriptionIdAndTemplateId(id10, str5, this);
                                if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                                    str6 = str3;
                                    recordingsEntity4 = recordingsEntity3;
                                    recordingsEntity5 = recordingsEntity2;
                                    uGRNDataManagerModule2 = uGRNDataManagerModule;
                                    zVar2 = zVar;
                                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                                    recordingsEntity6 = recordingsEntity5;
                                    str7 = str6;
                                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                    recordingsEntity3 = recordingsEntity4;
                                    zVar3 = zVar2;
                                    if (summaryDetailEntity != null) {
                                        SummaryDetailDao summaryDetailDao18 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                        String taskId9 = summaryDetailEntity.getTaskId();
                                        this.L$0 = zVar3;
                                        this.L$1 = recordingsEntity3;
                                        this.L$2 = uGRNDataManagerModule3;
                                        this.L$3 = recordingsEntity6;
                                        this.L$4 = null;
                                        this.I$0 = i3;
                                        this.label = 6;
                                        objUpdateSummaryResult = summaryDetailDao18.updateSummaryResult(taskId9, str7, 2, System.currentTimeMillis(), this);
                                        if (objUpdateSummaryResult != coroutineSingletons) {
                                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                            recordingsEntity7 = recordingsEntity3;
                                            zVar4 = zVar3;
                                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                            uGRNDataManagerModule = uGRNDataManagerModule4;
                                            recordingsEntity3 = recordingsEntity7;
                                            zVar3 = zVar4;
                                        }
                                    } else {
                                        uGRNDataManagerModule = uGRNDataManagerModule3;
                                        iIntValue2 = 0;
                                    }
                                    zVar = zVar3;
                                }
                            }
                        } else if (r12 != 0) {
                            SummaryDetailDao summaryDetailDao19 = uGRNDataManagerModule.getDb().summaryDetailDao();
                            long id11 = transcriptionEntity.getId();
                            this.L$0 = zVar;
                            this.L$1 = recordingsEntity3;
                            this.L$2 = uGRNDataManagerModule;
                            this.L$3 = recordingsEntity2;
                            this.L$4 = str3;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.I$0 = i3;
                            this.label = 4;
                            byTranscriptionIdTemplateAndTargetLanguage = summaryDetailDao19.getByTranscriptionIdTemplateAndTargetLanguage(id11, str5, str4, this);
                            if (byTranscriptionIdTemplateAndTargetLanguage != coroutineSingletons) {
                                str6 = str3;
                                recordingsEntity4 = recordingsEntity3;
                                recordingsEntity5 = recordingsEntity2;
                                uGRNDataManagerModule2 = uGRNDataManagerModule;
                                zVar2 = zVar;
                                summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                                recordingsEntity6 = recordingsEntity5;
                                str7 = str6;
                                uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                recordingsEntity3 = recordingsEntity4;
                                zVar3 = zVar2;
                                if (summaryDetailEntity != null) {
                                    SummaryDetailDao summaryDetailDao110 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                    String taskId10 = summaryDetailEntity.getTaskId();
                                    this.L$0 = zVar3;
                                    this.L$1 = recordingsEntity3;
                                    this.L$2 = uGRNDataManagerModule3;
                                    this.L$3 = recordingsEntity6;
                                    this.L$4 = null;
                                    this.I$0 = i3;
                                    this.label = 6;
                                    objUpdateSummaryResult = summaryDetailDao110.updateSummaryResult(taskId10, str7, 2, System.currentTimeMillis(), this);
                                    if (objUpdateSummaryResult != coroutineSingletons) {
                                        uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                        recordingsEntity7 = recordingsEntity3;
                                        zVar4 = zVar3;
                                        iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                        uGRNDataManagerModule = uGRNDataManagerModule4;
                                        recordingsEntity3 = recordingsEntity7;
                                        zVar3 = zVar4;
                                    }
                                } else {
                                    uGRNDataManagerModule = uGRNDataManagerModule3;
                                    iIntValue2 = 0;
                                }
                                zVar = zVar3;
                            }
                        } else {
                            SummaryDetailDao summaryDetailDao111 = uGRNDataManagerModule.getDb().summaryDetailDao();
                            long id12 = transcriptionEntity.getId();
                            this.L$0 = zVar;
                            this.L$1 = recordingsEntity3;
                            this.L$2 = uGRNDataManagerModule;
                            this.L$3 = recordingsEntity2;
                            this.L$4 = str3;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.I$0 = i3;
                            this.label = 5;
                            byTranscriptionIdAndTemplateId = summaryDetailDao111.getByTranscriptionIdAndTemplateId(id12, str5, this);
                            if (byTranscriptionIdAndTemplateId != coroutineSingletons) {
                                str6 = str3;
                                recordingsEntity4 = recordingsEntity3;
                                recordingsEntity5 = recordingsEntity2;
                                uGRNDataManagerModule2 = uGRNDataManagerModule;
                                zVar2 = zVar;
                                summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                                recordingsEntity6 = recordingsEntity5;
                                str7 = str6;
                                uGRNDataManagerModule3 = uGRNDataManagerModule2;
                                recordingsEntity3 = recordingsEntity4;
                                zVar3 = zVar2;
                                if (summaryDetailEntity != null) {
                                    SummaryDetailDao summaryDetailDao112 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                                    String taskId11 = summaryDetailEntity.getTaskId();
                                    this.L$0 = zVar3;
                                    this.L$1 = recordingsEntity3;
                                    this.L$2 = uGRNDataManagerModule3;
                                    this.L$3 = recordingsEntity6;
                                    this.L$4 = null;
                                    this.I$0 = i3;
                                    this.label = 6;
                                    objUpdateSummaryResult = summaryDetailDao112.updateSummaryResult(taskId11, str7, 2, System.currentTimeMillis(), this);
                                    if (objUpdateSummaryResult != coroutineSingletons) {
                                        uGRNDataManagerModule4 = uGRNDataManagerModule3;
                                        recordingsEntity7 = recordingsEntity3;
                                        zVar4 = zVar3;
                                        iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                                        uGRNDataManagerModule = uGRNDataManagerModule4;
                                        recordingsEntity3 = recordingsEntity7;
                                        zVar3 = zVar4;
                                    }
                                } else {
                                    uGRNDataManagerModule = uGRNDataManagerModule3;
                                    iIntValue2 = 0;
                                }
                                zVar = zVar3;
                            }
                        }
                        return coroutineSingletons;
                    }
                    iIntValue2 = 0;
                    recordingsEntity = recordingsEntity3;
                    String str15 = uGRNDataManagerModule.TAG;
                    kotlin.jvm.internal.h.f(str15, str8);
                    if (iIntValue2 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    uGRNDataManagerModule.showLog(str15, "updateAudioRecord summaryDetailUpdated=" + z10);
                    iIntValue = i3;
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                case 3:
                    int i13 = this.I$0;
                    str6 = (String) this.L$4;
                    recordingsEntity5 = (RecordingsEntity) this.L$3;
                    uGRNDataManagerModule2 = (UGRNDataManagerModule) this.L$2;
                    recordingsEntity4 = (RecordingsEntity) this.L$1;
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                    str8 = "access$getTAG$p(...)";
                    coroutineSingletons = coroutineSingletons2;
                    i3 = i13;
                    bySummaryKey = obj;
                    summaryDetailEntity = (SummaryDetailEntity) bySummaryKey;
                    recordingsEntity6 = recordingsEntity5;
                    str7 = str6;
                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                    recordingsEntity3 = recordingsEntity4;
                    zVar3 = zVar2;
                    if (summaryDetailEntity != null) {
                        SummaryDetailDao summaryDetailDao113 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                        String taskId12 = summaryDetailEntity.getTaskId();
                        this.L$0 = zVar3;
                        this.L$1 = recordingsEntity3;
                        this.L$2 = uGRNDataManagerModule3;
                        this.L$3 = recordingsEntity6;
                        this.L$4 = null;
                        this.I$0 = i3;
                        this.label = 6;
                        objUpdateSummaryResult = summaryDetailDao113.updateSummaryResult(taskId12, str7, 2, System.currentTimeMillis(), this);
                        if (objUpdateSummaryResult != coroutineSingletons) {
                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                            recordingsEntity7 = recordingsEntity3;
                            zVar4 = zVar3;
                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                            uGRNDataManagerModule = uGRNDataManagerModule4;
                            recordingsEntity3 = recordingsEntity7;
                            zVar3 = zVar4;
                        }
                        return coroutineSingletons;
                    }
                    uGRNDataManagerModule = uGRNDataManagerModule3;
                    iIntValue2 = 0;
                    zVar = zVar3;
                    recordingsEntity = recordingsEntity3;
                    String str16 = uGRNDataManagerModule.TAG;
                    kotlin.jvm.internal.h.f(str16, str8);
                    if (iIntValue2 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    uGRNDataManagerModule.showLog(str16, "updateAudioRecord summaryDetailUpdated=" + z10);
                    iIntValue = i3;
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                case 4:
                    int i14 = this.I$0;
                    str6 = (String) this.L$4;
                    recordingsEntity5 = (RecordingsEntity) this.L$3;
                    uGRNDataManagerModule2 = (UGRNDataManagerModule) this.L$2;
                    recordingsEntity4 = (RecordingsEntity) this.L$1;
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                    str8 = "access$getTAG$p(...)";
                    coroutineSingletons = coroutineSingletons2;
                    i3 = i14;
                    byTranscriptionIdTemplateAndTargetLanguage = obj;
                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdTemplateAndTargetLanguage;
                    recordingsEntity6 = recordingsEntity5;
                    str7 = str6;
                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                    recordingsEntity3 = recordingsEntity4;
                    zVar3 = zVar2;
                    if (summaryDetailEntity != null) {
                        SummaryDetailDao summaryDetailDao114 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                        String taskId13 = summaryDetailEntity.getTaskId();
                        this.L$0 = zVar3;
                        this.L$1 = recordingsEntity3;
                        this.L$2 = uGRNDataManagerModule3;
                        this.L$3 = recordingsEntity6;
                        this.L$4 = null;
                        this.I$0 = i3;
                        this.label = 6;
                        objUpdateSummaryResult = summaryDetailDao114.updateSummaryResult(taskId13, str7, 2, System.currentTimeMillis(), this);
                        if (objUpdateSummaryResult != coroutineSingletons) {
                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                            recordingsEntity7 = recordingsEntity3;
                            zVar4 = zVar3;
                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                            uGRNDataManagerModule = uGRNDataManagerModule4;
                            recordingsEntity3 = recordingsEntity7;
                            zVar3 = zVar4;
                        }
                        return coroutineSingletons;
                    }
                    uGRNDataManagerModule = uGRNDataManagerModule3;
                    iIntValue2 = 0;
                    zVar = zVar3;
                    recordingsEntity = recordingsEntity3;
                    String str17 = uGRNDataManagerModule.TAG;
                    kotlin.jvm.internal.h.f(str17, str8);
                    if (iIntValue2 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    uGRNDataManagerModule.showLog(str17, "updateAudioRecord summaryDetailUpdated=" + z10);
                    iIntValue = i3;
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                case 5:
                    int i15 = this.I$0;
                    str6 = (String) this.L$4;
                    recordingsEntity5 = (RecordingsEntity) this.L$3;
                    uGRNDataManagerModule2 = (UGRNDataManagerModule) this.L$2;
                    recordingsEntity4 = (RecordingsEntity) this.L$1;
                    zVar2 = (z) this.L$0;
                    kotlin.f.b(obj);
                    str8 = "access$getTAG$p(...)";
                    coroutineSingletons = coroutineSingletons2;
                    i3 = i15;
                    byTranscriptionIdAndTemplateId = obj;
                    summaryDetailEntity = (SummaryDetailEntity) byTranscriptionIdAndTemplateId;
                    recordingsEntity6 = recordingsEntity5;
                    str7 = str6;
                    uGRNDataManagerModule3 = uGRNDataManagerModule2;
                    recordingsEntity3 = recordingsEntity4;
                    zVar3 = zVar2;
                    if (summaryDetailEntity != null) {
                        SummaryDetailDao summaryDetailDao115 = uGRNDataManagerModule3.getDb().summaryDetailDao();
                        String taskId14 = summaryDetailEntity.getTaskId();
                        this.L$0 = zVar3;
                        this.L$1 = recordingsEntity3;
                        this.L$2 = uGRNDataManagerModule3;
                        this.L$3 = recordingsEntity6;
                        this.L$4 = null;
                        this.I$0 = i3;
                        this.label = 6;
                        objUpdateSummaryResult = summaryDetailDao115.updateSummaryResult(taskId14, str7, 2, System.currentTimeMillis(), this);
                        if (objUpdateSummaryResult != coroutineSingletons) {
                            uGRNDataManagerModule4 = uGRNDataManagerModule3;
                            recordingsEntity7 = recordingsEntity3;
                            zVar4 = zVar3;
                            iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                            uGRNDataManagerModule = uGRNDataManagerModule4;
                            recordingsEntity3 = recordingsEntity7;
                            zVar3 = zVar4;
                        }
                        return coroutineSingletons;
                    }
                    uGRNDataManagerModule = uGRNDataManagerModule3;
                    iIntValue2 = 0;
                    zVar = zVar3;
                    recordingsEntity = recordingsEntity3;
                    String str18 = uGRNDataManagerModule.TAG;
                    kotlin.jvm.internal.h.f(str18, str8);
                    if (iIntValue2 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    uGRNDataManagerModule.showLog(str18, "updateAudioRecord summaryDetailUpdated=" + z10);
                    iIntValue = i3;
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                case 6:
                    int i16 = this.I$0;
                    uGRNDataManagerModule4 = (UGRNDataManagerModule) this.L$2;
                    recordingsEntity7 = (RecordingsEntity) this.L$1;
                    zVar4 = (z) this.L$0;
                    kotlin.f.b(obj);
                    i3 = i16;
                    str8 = "access$getTAG$p(...)";
                    objUpdateSummaryResult = obj;
                    iIntValue2 = ((Number) objUpdateSummaryResult).intValue();
                    uGRNDataManagerModule = uGRNDataManagerModule4;
                    recordingsEntity3 = recordingsEntity7;
                    zVar3 = zVar4;
                    zVar = zVar3;
                    recordingsEntity = recordingsEntity3;
                    String str19 = uGRNDataManagerModule.TAG;
                    kotlin.jvm.internal.h.f(str19, str8);
                    if (iIntValue2 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    uGRNDataManagerModule.showLog(str19, "updateAudioRecord summaryDetailUpdated=" + z10);
                    iIntValue = i3;
                    num = new Integer(iIntValue);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num == null) {
                        throw new AppException("update fail");
                    }
                    zVar.a(null);
                    if (recordingsEntity != null) {
                        return kotlin.m.f33901a;
                    }
                    throw new AppException("update fail: record not exist");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDataManagerModule$updateTranslation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/rnmodule/ear/z;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/rnmodule/ear/z;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$updateTranslation$1", f = "UGRNDataManagerModule.kt", l = {704, 705}, m = "invokeSuspend")
    public static final class C16781 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadableMap $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UGRNDataManagerModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16781(ReadableMap readableMap, UGRNDataManagerModule uGRNDataManagerModule, Continuation<? super C16781> continuation) {
            super(2, continuation);
            this.$params = readableMap;
            this.this$0 = uGRNDataManagerModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16781 c16781 = new C16781(this.$params, this.this$0, continuation);
            c16781.L$0 = obj;
            return c16781;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(z zVar, Continuation<? super kotlin.m> continuation) {
            return ((C16781) create(zVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00be  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AppException {
            z zVar;
            Object byId;
            String str;
            Object objUpdate;
            z zVar2;
            Integer num;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                zVar = (z) this.L$0;
                Integer num2 = new Integer(this.$params.getInt("id"));
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 == null) {
                    throw new AppException("id is null");
                }
                int iIntValue = num2.intValue();
                String string = this.$params.getString("textList");
                if (string == null) {
                    throw new AppException("textList is null");
                }
                this.L$0 = zVar;
                this.L$1 = string;
                this.label = 1;
                byId = this.this$0.getDb().translationDao().getById(iIntValue, this);
                if (byId != coroutineSingletons) {
                    str = string;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                String str2 = (String) this.L$1;
                z zVar3 = (z) this.L$0;
                kotlin.f.b(obj);
                str = str2;
                zVar = zVar3;
                byId = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar2 = (z) this.L$0;
                kotlin.f.b(obj);
                objUpdate = obj;
            }
            num = new Integer(((Number) objUpdate).intValue());
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                zVar2.a(null);
                return kotlin.m.f33901a;
            }
            throw new AppException("update translation failed");
            TranslationEntity translationEntity = (TranslationEntity) byId;
            if (translationEntity != null) {
                TranslationDao translationDao = this.this$0.getDb().translationDao();
                TranslationEntity translationEntityCopy = translationEntity.copy((1014 & 1) != 0 ? translationEntity.id : 0L, (1014 & 2) != 0 ? translationEntity.fileId : null, (1014 & 4) != 0 ? translationEntity.uuid : null, (1014 & 8) != 0 ? translationEntity.transcriptionId : 0L, (1014 & 16) != 0 ? translationEntity.language : null, (1014 & 32) != 0 ? translationEntity.text : null, (1014 & 64) != 0 ? translationEntity.textList : str, (1014 & 128) != 0 ? translationEntity.extra : null, (1014 & 256) != 0 ? translationEntity.createTime : 0L, (1014 & 512) != 0 ? translationEntity.updateTime : System.currentTimeMillis());
                this.L$0 = zVar;
                this.L$1 = null;
                this.label = 2;
                objUpdate = translationDao.update(translationEntityCopy, this);
                if (objUpdate != coroutineSingletons) {
                    zVar2 = zVar;
                    num = new Integer(((Number) objUpdate).intValue());
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        zVar2.a(null);
                        return kotlin.m.f33901a;
                    }
                }
                return coroutineSingletons;
            }
            throw new AppException("update translation failed");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNDataManagerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.TAG = "UGRNDataManagerModule";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DataManagerDB getDb() {
        return com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceManagerDB getDeviceDB() {
        return com.ugreen.db.room.base.db.e.e(AppDatabase.Companion, null, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x0111  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
    
        if (r14 == r0) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOrCreateDeviceId(com.ugreen.rnmodule.ear.UGRNDataManagerModule.WebRecordData r13, kotlin.coroutines.Continuation<? super java.lang.Long> r14) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.UGRNDataManagerModule.getOrCreateDeviceId(com.ugreen.rnmodule.ear.UGRNDataManagerModule$WebRecordData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleExceptionSafely(Promise promise, Throwable throwable) {
        try {
            String message = throwable.getMessage();
            if (message == null) {
                message = "error message is null";
            }
            promise.resolve(new Result(-1, message, null, 4, null).toMap());
            kotlin.Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            kotlin.Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer parseOptionalSummaryAiType(ReadableMap params) throws AppException {
        if (!params.hasKey("type") || params.isNull("type")) {
            return null;
        }
        if (params.getType("type") != ReadableType.Number) {
            throw new AppException("type is invalid");
        }
        int i3 = params.getInt("type");
        com.ugreen.aiaudio.contract.G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(i3);
        if (gD0 instanceof com.ugreen.aiaudio.contract.F) {
            return Integer.valueOf(i3);
        }
        if (gD0 instanceof com.ugreen.aiaudio.contract.E) {
            throw new AppException("type is invalid");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String parseSummaryTargetLanguage(ReadableMap params, boolean required) throws AppException {
        if (!params.hasKey("targetLanguage") || params.isNull("targetLanguage")) {
            if (required) {
                throw new AppException("targetLanguage is null");
            }
            return "";
        }
        if (params.getType("targetLanguage") != ReadableType.String) {
            throw new AppException("targetLanguage is invalid");
        }
        String string = params.getString("targetLanguage");
        if (string != null) {
            return string;
        }
        throw new AppException("targetLanguage is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryTranscriptionIdByRecordUUID(String str, Continuation<? super Long> continuation) throws AppException {
        C16751 c16751;
        if (continuation instanceof C16751) {
            c16751 = (C16751) continuation;
            int i3 = c16751.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c16751.label = i3 - Integer.MIN_VALUE;
            } else {
                c16751 = new C16751(continuation);
            }
        } else {
            c16751 = new C16751(continuation);
        }
        Object byFileId = c16751.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c16751.label;
        if (i10 == 0) {
            kotlin.f.b(byFileId);
            RecordingsEntity byUUId = getDb().recordingsDao().getByUUId(str);
            if (byUUId == null) {
                throw new AppException("record not exist");
            }
            TranscriptionDao transcriptionDao = getDb().transcriptionDao();
            String fileId = byUUId.getFileId();
            c16751.label = 1;
            byFileId = transcriptionDao.getByFileId(fileId, c16751);
            if (byFileId == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byFileId);
        }
        TranscriptionEntity transcriptionEntity = (TranscriptionEntity) byFileId;
        if (transcriptionEntity != null) {
            return new Long(transcriptionEntity.getId());
        }
        throw new AppException("transcription not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Long readOptionalProviderFileId(ReadableMap readableMap) throws AppException {
        if (!readableMap.hasKey("providerFileId") || readableMap.isNull("providerFileId")) {
            return null;
        }
        if (readableMap.getType("providerFileId") != ReadableType.Number) {
            throw new AppException("providerFileId must be a number");
        }
        double d10 = readableMap.getDouble("providerFileId");
        if (Math.abs(d10) > Double.MAX_VALUE || d10 % 1.0d != 0.0d || d10 <= 0.0d || d10 > 9.223372036854776E18d) {
            throw new AppException("providerFileId must be a positive Long");
        }
        return Long.valueOf((long) d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readRequiredRecordingAiType(ReadableMap readableMap) throws AppException {
        if (!readableMap.hasKey("aiType") || readableMap.isNull("aiType")) {
            throw new AppException("aiType is required");
        }
        if (readableMap.getType("aiType") != ReadableType.Number) {
            String TAG = this.TAG;
            kotlin.jvm.internal.h.f(TAG, "TAG");
            showLog(TAG, "AI_RECORDING_TYPE invalid,reason=notNumber");
            throw new AppException("aiType must be a number");
        }
        double d10 = readableMap.getDouble("aiType");
        if (Math.abs(d10) > Double.MAX_VALUE || d10 % 1.0d != 0.0d || -2.147483648E9d > d10 || d10 > 2.147483647E9d) {
            throw new AppException("aiType must be an integer");
        }
        int i3 = (int) d10;
        com.ugreen.aiaudio.contract.G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(i3);
        if (gD0 instanceof com.ugreen.aiaudio.contract.F) {
            return i3;
        }
        if (gD0 instanceof com.ugreen.aiaudio.contract.E) {
            throw new AppException("aiType must be one of 0, 1, 2, 3");
        }
        throw new NoWhenBranchMatchedException();
    }

    private final p281x9.w recordType(ReadableMap readableMap, boolean z10) throws AppException {
        Object objM708constructorimpl;
        p281x9.w wVar;
        Object next;
        try {
            if (readableMap.hasKey("type")) {
                int i3 = readableMap.getInt("type");
                Iterator it = kotlin.collections.t.b0(p281x9.u.f38454b, p281x9.r.f38451b, p281x9.v.f38455b, p281x9.s.f38452b, p281x9.t.f38453b).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((p281x9.w) next).f38456a != i3);
                wVar = (p281x9.w) next;
            } else {
                wVar = null;
            }
            objM708constructorimpl = kotlin.Result.m708constructorimpl(wVar);
        } catch (Throwable th) {
            objM708constructorimpl = kotlin.Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (kotlin.Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = null;
        }
        p281x9.w wVar2 = (p281x9.w) objM708constructorimpl;
        if (wVar2 != null) {
            return wVar2;
        }
        if (z10) {
            return null;
        }
        throw new AppException("type is missing, null, or invalid");
    }

    public static /* synthetic */ p281x9.w recordType$default(UGRNDataManagerModule uGRNDataManagerModule, ReadableMap readableMap, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = true;
        }
        return uGRNDataManagerModule.recordType(readableMap, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p281x9.w recordTypeNotNull(ReadableMap readableMap) throws AppException {
        p281x9.w wVarRecordType = recordType(readableMap, false);
        kotlin.jvm.internal.h.d(wVarRecordType);
        return wVarRecordType;
    }

    @ReactMethod
    public final void deleteAudioRecord(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new AnonymousClass1(params, this, null));
    }

    @ReactMethod
    public final void deleteTranslation(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16621(params, this, null));
    }

    @ReactMethod
    public final void getAudioRecordDetail(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16631(params, this, null));
    }

    @ReactMethod
    public final void getAudioRecordStats(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16641(null));
    }

    @ReactMethod
    public final void getMaxNameIndex(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16651(params, null));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    @ReactMethod
    public final void getSummaryDetail(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16671(params, this, null));
    }

    @ReactMethod
    public final void init(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16681(null));
    }

    @ReactMethod
    public final void insertAudioRecord(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16691(params, null));
    }

    @ReactMethod
    public final void insertTranslation(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16701(params, this, null));
    }

    public final void launchPromise(Promise promise, Function2 block) {
        kotlin.jvm.internal.h.g(promise, "promise");
        kotlin.jvm.internal.h.g(block, "block");
        kotlinx.coroutines.D.A(getModuleScope(), new com.ugreen.iot.ui.fragment.home.n(this, promise), null, new AnonymousClass2(block, promise, this, null), 2);
    }

    @ReactMethod
    public final void queryAudioRecordList(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16711(params, null));
    }

    @ReactMethod
    public final void queryFirstSummaryDetail(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16721(params, this, null));
    }

    @ReactMethod
    public final void queryFirstTranslation(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16731(params, this, null));
    }

    @ReactMethod
    public final void querySummaryCount(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16741(params, this, null));
    }

    @ReactMethod
    public final void queryTranslation(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16761(params, this, null));
    }

    @ReactMethod
    public final void updateAudioRecord(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16771(params, this, null));
    }

    @ReactMethod
    public final void updateTranslation(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        launchPromise(promise, new C16781(params, this, null));
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0018J\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0018J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0018J\u0012\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010\u001aJÂ\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0018J\u0010\u0010/\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b/\u0010\u001aJ\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b8\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b9\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b<\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b>\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b?\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010@\u001a\u0004\bA\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\bB\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\bC\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\bD\u0010\u0018R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\bE\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u00104\u001a\u0004\bF\u0010\u0018R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\bG\u0010$R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\bH\u0010\u001a¨\u0006I"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$WebRecordData;", "", "", "name", "", "type", "productSerialNo", "deviceUniqueCode", "", "clientAudioRecordCreateTime", "fileDuration", "nameIndex", "filePath", "fileSize", "transcribeResultList", "summary", "inputLanguage", "outputLanguage", "mac", "providerFileId", "aiType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()J", "component6", "component7", "()Ljava/lang/Integer;", "component8", "component9", "()Ljava/lang/Long;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;I)Lcom/ugreen/rnmodule/ear/UGRNDataManagerModule$WebRecordData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "I", "getType", "getProductSerialNo", "getDeviceUniqueCode", "J", "getClientAudioRecordCreateTime", "getFileDuration", "Ljava/lang/Integer;", "getNameIndex", "getFilePath", "Ljava/lang/Long;", "getFileSize", "getTranscribeResultList", "getSummary", "getInputLanguage", "getOutputLanguage", "getMac", "getProviderFileId", "getAiType", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WebRecordData {
        private final int aiType;
        private final long clientAudioRecordCreateTime;
        private final String deviceUniqueCode;
        private final long fileDuration;
        private final String filePath;
        private final Long fileSize;
        private final String inputLanguage;
        private final String mac;
        private final String name;
        private final Integer nameIndex;
        private final String outputLanguage;
        private final String productSerialNo;
        private final Long providerFileId;
        private final String summary;
        private final String transcribeResultList;
        private final int type;

        public WebRecordData(String name, int i3, String productSerialNo, String deviceUniqueCode, long j, long j2, Integer num, String str, Long l3, String str2, String str3, String str4, String str5, String str6, Long l10, int i10) {
            kotlin.jvm.internal.h.g(name, "name");
            kotlin.jvm.internal.h.g(productSerialNo, "productSerialNo");
            kotlin.jvm.internal.h.g(deviceUniqueCode, "deviceUniqueCode");
            this.name = name;
            this.type = i3;
            this.productSerialNo = productSerialNo;
            this.deviceUniqueCode = deviceUniqueCode;
            this.clientAudioRecordCreateTime = j;
            this.fileDuration = j2;
            this.nameIndex = num;
            this.filePath = str;
            this.fileSize = l3;
            this.transcribeResultList = str2;
            this.summary = str3;
            this.inputLanguage = str4;
            this.outputLanguage = str5;
            this.mac = str6;
            this.providerFileId = l10;
            this.aiType = i10;
        }

        public static /* synthetic */ WebRecordData copy$default(WebRecordData webRecordData, String str, int i3, String str2, String str3, long j, long j2, Integer num, String str4, Long l3, String str5, String str6, String str7, String str8, String str9, Long l10, int i10, int i11, Object obj) {
            return webRecordData.copy((i11 & 1) != 0 ? webRecordData.name : str, (i11 & 2) != 0 ? webRecordData.type : i3, (i11 & 4) != 0 ? webRecordData.productSerialNo : str2, (i11 & 8) != 0 ? webRecordData.deviceUniqueCode : str3, (i11 & 16) != 0 ? webRecordData.clientAudioRecordCreateTime : j, (i11 & 32) != 0 ? webRecordData.fileDuration : j2, (i11 & 64) != 0 ? webRecordData.nameIndex : num, (i11 & 128) != 0 ? webRecordData.filePath : str4, (i11 & 256) != 0 ? webRecordData.fileSize : l3, (i11 & 512) != 0 ? webRecordData.transcribeResultList : str5, (i11 & 1024) != 0 ? webRecordData.summary : str6, (i11 & 2048) != 0 ? webRecordData.inputLanguage : str7, (i11 & 4096) != 0 ? webRecordData.outputLanguage : str8, (i11 & 8192) != 0 ? webRecordData.mac : str9, (i11 & 16384) != 0 ? webRecordData.providerFileId : l10, (i11 & 32768) != 0 ? webRecordData.aiType : i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTranscribeResultList() {
            return this.transcribeResultList;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getInputLanguage() {
            return this.inputLanguage;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getOutputLanguage() {
            return this.outputLanguage;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Long getProviderFileId() {
            return this.providerFileId;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final int getAiType() {
            return this.aiType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductSerialNo() {
            return this.productSerialNo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeviceUniqueCode() {
            return this.deviceUniqueCode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getClientAudioRecordCreateTime() {
            return this.clientAudioRecordCreateTime;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getFileDuration() {
            return this.fileDuration;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getNameIndex() {
            return this.nameIndex;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Long getFileSize() {
            return this.fileSize;
        }

        public final WebRecordData copy(String name, int type, String productSerialNo, String deviceUniqueCode, long clientAudioRecordCreateTime, long fileDuration, Integer nameIndex, String filePath, Long fileSize, String transcribeResultList, String summary, String inputLanguage, String outputLanguage, String mac, Long providerFileId, int aiType) {
            kotlin.jvm.internal.h.g(name, "name");
            kotlin.jvm.internal.h.g(productSerialNo, "productSerialNo");
            kotlin.jvm.internal.h.g(deviceUniqueCode, "deviceUniqueCode");
            return new WebRecordData(name, type, productSerialNo, deviceUniqueCode, clientAudioRecordCreateTime, fileDuration, nameIndex, filePath, fileSize, transcribeResultList, summary, inputLanguage, outputLanguage, mac, providerFileId, aiType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebRecordData)) {
                return false;
            }
            WebRecordData webRecordData = (WebRecordData) other;
            return kotlin.jvm.internal.h.b(this.name, webRecordData.name) && this.type == webRecordData.type && kotlin.jvm.internal.h.b(this.productSerialNo, webRecordData.productSerialNo) && kotlin.jvm.internal.h.b(this.deviceUniqueCode, webRecordData.deviceUniqueCode) && this.clientAudioRecordCreateTime == webRecordData.clientAudioRecordCreateTime && this.fileDuration == webRecordData.fileDuration && kotlin.jvm.internal.h.b(this.nameIndex, webRecordData.nameIndex) && kotlin.jvm.internal.h.b(this.filePath, webRecordData.filePath) && kotlin.jvm.internal.h.b(this.fileSize, webRecordData.fileSize) && kotlin.jvm.internal.h.b(this.transcribeResultList, webRecordData.transcribeResultList) && kotlin.jvm.internal.h.b(this.summary, webRecordData.summary) && kotlin.jvm.internal.h.b(this.inputLanguage, webRecordData.inputLanguage) && kotlin.jvm.internal.h.b(this.outputLanguage, webRecordData.outputLanguage) && kotlin.jvm.internal.h.b(this.mac, webRecordData.mac) && kotlin.jvm.internal.h.b(this.providerFileId, webRecordData.providerFileId) && this.aiType == webRecordData.aiType;
        }

        public final int getAiType() {
            return this.aiType;
        }

        public final long getClientAudioRecordCreateTime() {
            return this.clientAudioRecordCreateTime;
        }

        public final String getDeviceUniqueCode() {
            return this.deviceUniqueCode;
        }

        public final long getFileDuration() {
            return this.fileDuration;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final Long getFileSize() {
            return this.fileSize;
        }

        public final String getInputLanguage() {
            return this.inputLanguage;
        }

        public final String getMac() {
            return this.mac;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getNameIndex() {
            return this.nameIndex;
        }

        public final String getOutputLanguage() {
            return this.outputLanguage;
        }

        public final String getProductSerialNo() {
            return this.productSerialNo;
        }

        public final Long getProviderFileId() {
            return this.providerFileId;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final String getTranscribeResultList() {
            return this.transcribeResultList;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            int iD = d1.d(d1.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.c(this.type, this.name.hashCode() * 31, 31), 31, this.productSerialNo), 31, this.deviceUniqueCode), 31, this.clientAudioRecordCreateTime), 31, this.fileDuration);
            Integer num = this.nameIndex;
            int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.filePath;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l3 = this.fileSize;
            int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
            String str2 = this.transcribeResultList;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.summary;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.inputLanguage;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.outputLanguage;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.mac;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Long l10 = this.providerFileId;
            return Integer.hashCode(this.aiType) + ((iHashCode8 + (l10 != null ? l10.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.name;
            int i3 = this.type;
            String str2 = this.productSerialNo;
            String str3 = this.deviceUniqueCode;
            long j = this.clientAudioRecordCreateTime;
            long j2 = this.fileDuration;
            Integer num = this.nameIndex;
            String str4 = this.filePath;
            Long l3 = this.fileSize;
            String str5 = this.transcribeResultList;
            String str6 = this.summary;
            String str7 = this.inputLanguage;
            String str8 = this.outputLanguage;
            String str9 = this.mac;
            Long l10 = this.providerFileId;
            int i10 = this.aiType;
            StringBuilder sbQ = D0.c.q("WebRecordData(name=", i3, str, ", type=", ", productSerialNo=");
            D0.c.C(sbQ, str2, ", deviceUniqueCode=", str3, ", clientAudioRecordCreateTime=");
            sbQ.append(j);
            d1.C(sbQ, ", fileDuration=", j2, ", nameIndex=");
            sbQ.append(num);
            sbQ.append(", filePath=");
            sbQ.append(str4);
            sbQ.append(", fileSize=");
            sbQ.append(l3);
            sbQ.append(", transcribeResultList=");
            sbQ.append(str5);
            sbQ.append(", summary=");
            D0.c.C(sbQ, str6, ", inputLanguage=", str7, ", outputLanguage=");
            D0.c.C(sbQ, str8, ", mac=", str9, ", providerFileId=");
            sbQ.append(l10);
            sbQ.append(", aiType=");
            sbQ.append(i10);
            sbQ.append(")");
            return sbQ.toString();
        }

        public /* synthetic */ WebRecordData(String str, int i3, String str2, String str3, long j, long j2, Integer num, String str4, Long l3, String str5, String str6, String str7, String str8, String str9, Long l10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i3, str2, str3, j, j2, (i11 & 64) != 0 ? null : num, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : l3, (i11 & 512) != 0 ? null : str5, (i11 & 1024) != 0 ? null : str6, (i11 & 2048) != 0 ? null : str7, (i11 & 4096) != 0 ? null : str8, (i11 & 8192) != 0 ? null : str9, (i11 & 16384) != 0 ? null : l10, i10);
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
