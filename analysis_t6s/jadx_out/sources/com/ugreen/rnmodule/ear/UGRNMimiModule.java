package com.ugreen.rnmodule.ear;

import androidx.compose.ui.platform.Z0;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.bluetooth_connect.constant.GattError;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.mimi.MimiRnException;
import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010%\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010!2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J1\u0010,\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\bJ\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\bJ\u0013\u00102\u001a\u00020\u0006*\u00020'H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u0006*\u00020'H\u0002¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNMimiModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "prepareMimiProcessing", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "disconnectMimiDevice", "clearMimiDeviceSettings", "(Lcom/facebook/react/bridge/Promise;)V", "completeMimiFirmwareRequest", "onModuleResume", "()V", "onModuleCleanup", "LU9/a;", com.quick.qt.analytics.pro.j.ag, "ensureEventCollection", "(LU9/a;)V", "LU9/d;", "event", "emitEvent", "(LU9/d;)V", "requireProvider", "(Lcom/facebook/react/bridge/Promise;)LU9/a;", "", "", "data", "message", "resolveSuccess", "(Lcom/facebook/react/bridge/Promise;Ljava/util/Map;Ljava/lang/String;)V", "", "throwable", "", "fallbackCode", "fallbackMessage", "resolveError", "(Lcom/facebook/react/bridge/Promise;Ljava/lang/Throwable;ILjava/lang/String;)V", "traceSummary", "(LU9/d;)Ljava/lang/String;", "reactStateSummary", "reactLifecycleState", "safeLogMessage", "(Ljava/lang/Throwable;)Ljava/lang/String;", "safeStackTrace", "traceInfo", "(Ljava/lang/String;)V", "traceWarn", "traceError", "Lkotlinx/coroutines/g0;", "eventJob", "Lkotlinx/coroutines/g0;", "eventProvider", "LU9/a;", "Companion", "com/ugreen/rnmodule/ear/H", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNMimiModule extends BaseRNBridge {
    private static final int CODE_SUCCESS = 0;
    public static final H Companion = new H();
    public static final String EVENT_FIRMWARE_REQUEST = "onMimiFirmwareRequest";
    public static final String EVENT_STATE_CHANGED = "onMimiStateChanged";
    private static final int MAX_LOG_MESSAGE_LENGTH = 240;
    private static final int MAX_LOG_STACK_LENGTH = 2000;
    public static final String MODULE_NAME = "UGRNMimiModule";
    private InterfaceC2117g0 eventJob;
    private U9.a eventProvider;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNMimiModule$clearMimiDeviceSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNMimiModule$clearMimiDeviceSettings$1", f = "UGRNMimiModule.kt", l = {102}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ U9.a $provider;
        int label;
        final /* synthetic */ UGRNMimiModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(U9.a aVar, UGRNMimiModule uGRNMimiModule, Promise promise, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$provider = aVar;
            this.this$0 = uGRNMimiModule;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$provider, this.this$0, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                U9.a aVar = this.$provider;
                this.label = 1;
                objM = ((com.ugreen.iot.mimi.data.d) aVar).m(this);
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objM = ((Result) obj).getValue();
            }
            UGRNMimiModule uGRNMimiModule = this.this$0;
            Promise promise = this.$promise;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM);
            if (thM711exceptionOrNullimpl == null) {
                uGRNMimiModule.resolveSuccess(promise, null, "Mimi device settings cleared");
            } else {
                uGRNMimiModule.resolveError(promise, thM711exceptionOrNullimpl, 1704, "Failed to clear Mimi settings");
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNMimiModule$completeMimiFirmwareRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNMimiModule$completeMimiFirmwareRequest$1", f = "UGRNMimiModule.kt", l = {GattError.GATT_ERROR}, m = "invokeSuspend")
    public static final class C16791 extends SuspendLambda implements Function2 {
        final /* synthetic */ U9.e $completion;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ U9.a $provider;
        int label;
        final /* synthetic */ UGRNMimiModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16791(U9.a aVar, U9.e eVar, UGRNMimiModule uGRNMimiModule, Promise promise, Continuation<? super C16791> continuation) {
            super(2, continuation);
            this.$provider = aVar;
            this.$completion = eVar;
            this.this$0 = uGRNMimiModule;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C16791(this.$provider, this.$completion, this.this$0, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.ugreen.iot.mimi.data.b bVar;
            Object objM708constructorimpl;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                U9.a aVar = this.$provider;
                U9.e eVar = this.$completion;
                this.label = 1;
                ((com.ugreen.iot.mimi.data.d) aVar).getClass();
                String str = eVar.f5247a;
                boolean z10 = eVar.f5248b;
                Integer num = eVar.c;
                StringBuilder sbP = androidx.media3.common.d.p("ack.received requestId=", str, ", success=", z10, ", statusCode=");
                sbP.append(num);
                com.ugreen.iot.mimi.data.d.u(sbP.toString());
                synchronized (com.ugreen.iot.mimi.data.d.f28413b) {
                    bVar = (com.ugreen.iot.mimi.data.b) com.ugreen.iot.mimi.data.d.j.get(eVar.f5247a);
                    com.ugreen.iot.mimi.data.a aVar2 = com.ugreen.iot.mimi.data.d.f28419i;
                    if (bVar == null || aVar2 == null || bVar.c != aVar2.c || !bVar.f28407b.equals(aVar2.f28399a.f5252a)) {
                        bVar = null;
                    }
                }
                if (bVar == null) {
                    com.ugreen.iot.mimi.data.d.t("ack.rejected requestId=" + eVar.f5247a + ", reason=unknown_completed_or_expired, pendingCount=" + com.ugreen.iot.mimi.data.d.v());
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1707, "Mimi requestId is unknown, completed or expired", null, 4, null)));
                } else if (bVar.f28410f.Y(eVar)) {
                    com.ugreen.iot.mimi.data.d.u("ack.accepted requestId=" + eVar.f5247a + ", operation=" + bVar.f28408d + ", elapsedMs=" + (System.currentTimeMillis() - bVar.f28409e));
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                } else {
                    com.ugreen.iot.mimi.data.d.t("ack.rejected requestId=" + eVar.f5247a + ", operation=" + bVar.f28408d + ", reason=already_completed");
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new MimiRnException(1707, "Mimi requestId has already been completed", null, 4, null)));
                }
                if (objM708constructorimpl == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objM708constructorimpl = ((Result) obj).getValue();
            }
            UGRNMimiModule uGRNMimiModule = this.this$0;
            U9.e eVar2 = this.$completion;
            Promise promise = this.$promise;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                uGRNMimiModule.traceInfo("ack.method.success requestId=".concat(eVar2.f5247a));
                uGRNMimiModule.resolveSuccess(promise, null, "Mimi firmware request completed");
            } else {
                String str2 = eVar2.f5247a;
                String simpleName = thM711exceptionOrNullimpl.getClass().getSimpleName();
                String strSafeLogMessage = uGRNMimiModule.safeLogMessage(thM711exceptionOrNullimpl);
                StringBuilder sbO = androidx.media3.common.d.o("ack.method.failed requestId=", str2, ", type=", simpleName, ", message=");
                sbO.append(strSafeLogMessage);
                uGRNMimiModule.traceError(sbO.toString());
                uGRNMimiModule.resolveError(promise, thM711exceptionOrNullimpl, 1707, "Mimi requestId is invalid");
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16791) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNMimiModule$disconnectMimiDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNMimiModule$disconnectMimiDevice$1", f = "UGRNMimiModule.kt", l = {84}, m = "invokeSuspend")
    public static final class C16801 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deviceUniqueCode;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ U9.a $provider;
        int label;
        final /* synthetic */ UGRNMimiModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16801(U9.a aVar, String str, UGRNMimiModule uGRNMimiModule, Promise promise, Continuation<? super C16801> continuation) {
            super(2, continuation);
            this.$provider = aVar;
            this.$deviceUniqueCode = str;
            this.this$0 = uGRNMimiModule;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C16801(this.$provider, this.$deviceUniqueCode, this.this$0, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objP;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                U9.a aVar = this.$provider;
                String str = this.$deviceUniqueCode;
                this.label = 1;
                objP = ((com.ugreen.iot.mimi.data.d) aVar).p(str, this);
                if (objP == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objP = ((Result) obj).getValue();
            }
            UGRNMimiModule uGRNMimiModule = this.this$0;
            Promise promise = this.$promise;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objP);
            if (thM711exceptionOrNullimpl == null) {
                uGRNMimiModule.resolveSuccess(promise, null, "Mimi device disconnected");
            } else {
                uGRNMimiModule.resolveError(promise, thM711exceptionOrNullimpl, 1706, "Failed to disconnect Mimi device");
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16801) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNMimiModule$ensureEventCollection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNMimiModule$ensureEventCollection$1", f = "UGRNMimiModule.kt", l = {186}, m = "invokeSuspend")
    public static final class C16811 extends SuspendLambda implements Function2 {
        final /* synthetic */ U9.a $provider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16811(U9.a aVar, Continuation<? super C16811> continuation) {
            super(2, continuation);
            this.$provider = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNMimiModule.this.new C16811(this.$provider, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            try {
                if (i3 != 0) {
                    try {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                    } catch (Throwable th) {
                        UGRNMimiModule.this.traceInfo("collector.finished");
                        throw th;
                    }
                } else {
                    kotlin.f.b(obj);
                    UGRNMimiModule uGRNMimiModule = UGRNMimiModule.this;
                    uGRNMimiModule.traceInfo("collector.started " + uGRNMimiModule.reactStateSummary());
                    ((com.ugreen.iot.mimi.data.d) this.$provider).getClass();
                    L0 l3 = com.ugreen.iot.mimi.data.d.f28417g;
                    Z0 z10 = new Z0(UGRNMimiModule.this, 9);
                    this.label = 1;
                    l3.getClass();
                    if (L0.l(l3, z10, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } catch (CancellationException e10) {
                UGRNMimiModule uGRNMimiModule2 = UGRNMimiModule.this;
                uGRNMimiModule2.traceWarn("collector.cancelled message=" + uGRNMimiModule2.safeLogMessage(e10));
                throw e10;
            } catch (Throwable th2) {
                UGRNMimiModule.this.traceError("collector.failed type=" + th2.getClass().getSimpleName() + ", message=" + UGRNMimiModule.this.safeLogMessage(th2) + ", stack=" + UGRNMimiModule.this.safeStackTrace(th2));
            }
            UGRNMimiModule.this.traceInfo("collector.finished");
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16811) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNMimiModule$prepareMimiProcessing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNMimiModule$prepareMimiProcessing$1", f = "UGRNMimiModule.kt", l = {62}, m = "invokeSuspend")
    public static final class C16821 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ U9.a $provider;
        final /* synthetic */ U9.g $request;
        int label;
        final /* synthetic */ UGRNMimiModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16821(U9.a aVar, U9.g gVar, UGRNMimiModule uGRNMimiModule, Promise promise, Continuation<? super C16821> continuation) {
            super(2, continuation);
            this.$provider = aVar;
            this.$request = gVar;
            this.this$0 = uGRNMimiModule;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C16821(this.$provider, this.$request, this.this$0, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objW;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                U9.a aVar = this.$provider;
                U9.g gVar = this.$request;
                this.label = 1;
                objW = ((com.ugreen.iot.mimi.data.d) aVar).w(gVar, this);
                if (objW == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objW = ((Result) obj).getValue();
            }
            UGRNMimiModule uGRNMimiModule = this.this$0;
            Promise promise = this.$promise;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objW);
            if (thM711exceptionOrNullimpl == null) {
                U9.h hVar = (U9.h) objW;
                uGRNMimiModule.resolveSuccess(promise, kotlin.collections.E.O(new Pair("sessionId", hVar.f5257a), new Pair("hasHearingData", Boolean.valueOf(hVar.f5258b)), new Pair("parametersAvailable", Boolean.valueOf(hVar.c))), "Mimi processing is ready");
            } else {
                uGRNMimiModule.resolveError(promise, thM711exceptionOrNullimpl, 1702, "Failed to prepare Mimi processing");
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16821) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNMimiModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.unisdk.h6magic.custom.ota.a.f29877b;
        boolean z10 = dVar != null;
        traceInfo("module.init providerRegistered=" + z10 + ", " + reactStateSummary());
        if (dVar != null) {
            ensureEventCollection(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitEvent(U9.d event) {
        Object objM708constructorimpl;
        Pair pair;
        String strTraceSummary = traceSummary(event);
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(getReactApplicationContext().hasActiveReactInstance()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            String simpleName = thM711exceptionOrNullimpl.getClass().getSimpleName();
            String strSafeLogMessage = safeLogMessage(thM711exceptionOrNullimpl);
            StringBuilder sbO = androidx.media3.common.d.o("event.reactState.failed ", strTraceSummary, ", type=", simpleName, ", message=");
            sbO.append(strSafeLogMessage);
            traceError(sbO.toString());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        boolean zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
        String strReactLifecycleState = reactLifecycleState();
        StringBuilder sbP = androidx.media3.common.d.p("event.dispatch.check ", strTraceSummary, ", hasActiveReactInstance=", zBooleanValue, ", lifecycleState=");
        sbP.append(strReactLifecycleState);
        traceInfo(sbP.toString());
        if (!zBooleanValue) {
            traceWarn(androidx.compose.foundation.text.o.C("event.dispatch.dropped ", strTraceSummary, ", reason=inactive_react_instance"));
            return;
        }
        if (event instanceof U9.b) {
            U9.f fVar = ((U9.b) event).f5245a;
            LinkedHashMap linkedHashMapP = kotlin.collections.E.P(new Pair("requestId", fVar.f5250a), new Pair("operation", fVar.f5251b.getWireValue()));
            Map map = fVar.c;
            if (!map.isEmpty()) {
                linkedHashMapP.put("payload", map);
            }
            pair = new Pair(EVENT_FIRMWARE_REQUEST, linkedHashMapP);
        } else {
            if (!(event instanceof U9.c)) {
                throw new NoWhenBranchMatchedException();
            }
            U9.i iVar = ((U9.c) event).f5246a;
            LinkedHashMap linkedHashMapP2 = kotlin.collections.E.P(new Pair("isActive", Boolean.valueOf(iVar.f5259a)), new Pair("hasHearingData", Boolean.valueOf(iVar.f5263f)), new Pair("isHearingTestActive", Boolean.valueOf(iVar.f5264g)), new Pair("parametersAvailable", Boolean.valueOf(iVar.f5265h)), new Pair("reason", iVar.f5266i));
            linkedHashMapP2.put("deviceUniqueCode", iVar.f5260b);
            linkedHashMapP2.put("sessionId", iVar.c);
            linkedHashMapP2.put("techLevel", Integer.valueOf(iVar.f5261d.intValue()));
            String str = iVar.f5262e;
            if (str != null) {
                linkedHashMapP2.put("presetHash", str);
            }
            pair = new Pair(EVENT_STATE_CHANGED, linkedHashMapP2);
        }
        String str2 = (String) pair.component1();
        Map map2 = (Map) pair.component2();
        try {
            traceInfo("event.convert.start eventName=" + str2 + ", " + strTraceSummary + ", keys=" + kotlin.collections.s.X0(map2.keySet()));
            WritableNativeMap writableNativeMapI = com.bumptech.glide.c.i(map2);
            StringBuilder sb2 = new StringBuilder("event.convert.success eventName=");
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(strTraceSummary);
            traceInfo(sb2.toString());
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str2, writableNativeMapI);
            traceInfo("event.dispatch.success eventName=" + str2 + ", " + strTraceSummary);
        } catch (Throwable th2) {
            String simpleName2 = th2.getClass().getSimpleName();
            String strSafeLogMessage2 = safeLogMessage(th2);
            String strSafeStackTrace = safeStackTrace(th2);
            StringBuilder sbO2 = androidx.media3.common.d.o("event.dispatch.failed eventName=", str2, ", ", strTraceSummary, ", type=");
            D0.c.C(sbO2, simpleName2, ", message=", strSafeLogMessage2, ", stack=");
            sbO2.append(strSafeStackTrace);
            traceError(sbO2.toString());
        }
    }

    private final synchronized void ensureEventCollection(U9.a provider) {
        InterfaceC2117g0 interfaceC2117g0;
        boolean z10 = true;
        if (this.eventProvider == provider && (interfaceC2117g0 = this.eventJob) != null && interfaceC2117g0.isActive()) {
            traceInfo("collector.reuse jobActive=true, " + reactStateSummary());
            return;
        }
        boolean z11 = this.eventProvider == provider;
        InterfaceC2117g0 interfaceC2117g1 = this.eventJob;
        if (interfaceC2117g1 == null || !interfaceC2117g1.isActive()) {
            z10 = false;
        }
        traceInfo("collector.replace previousProviderSame=" + z11 + ", previousJobActive=" + z10 + ", " + reactStateSummary());
        InterfaceC2117g0 interfaceC2117g2 = this.eventJob;
        if (interfaceC2117g2 != null) {
            interfaceC2117g2.a(null);
        }
        this.eventProvider = provider;
        this.eventJob = kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16811(provider, null), 3);
    }

    private final String reactLifecycleState() {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(getReactApplicationContext().getLifecycleState().name());
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = "unknown";
        }
        return (String) objM708constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String reactStateSummary() {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(getReactApplicationContext().hasActiveReactInstance()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return "hasActiveReactInstance=" + objM708constructorimpl + ", lifecycleState=" + reactLifecycleState();
    }

    private final U9.a requireProvider(Promise promise) {
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.unisdk.h6magic.custom.ota.a.f29877b;
        if (dVar != null) {
            return dVar;
        }
        traceError(D0.c.k("provider.required.failed reason=not_registered, ", reactStateSummary()));
        resolveError(promise, null, 1702, "Mimi provider is not registered");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0025  */
    public final void resolveError(Promise promise, Throwable throwable, int fallbackCode, String fallbackMessage) {
        String str;
        String message;
        MimiRnException mimiRnException = throwable instanceof MimiRnException ? (MimiRnException) throwable : null;
        if (mimiRnException != null) {
            fallbackCode = mimiRnException.getCode();
        }
        int i3 = fallbackCode;
        if (throwable == null || (message = throwable.getMessage()) == null) {
            str = fallbackMessage;
        } else {
            String str2 = kotlin.text.q.N0(message) ? null : message;
            if (str2 == null) {
                str = fallbackMessage;
            } else {
                str = str2;
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, i3, str, 1, null), new u(17)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap resolveError$lambda$12(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveSuccess(Promise promise, Map<String, ? extends Object> data, String message) {
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(data, 0, message), new u(18)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap resolveSuccess$lambda$10(Map value) {
        kotlin.jvm.internal.h.g(value, "value");
        return com.bumptech.glide.c.i(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String safeLogMessage(Throwable th) {
        String message = th.getMessage();
        String strK1 = message != null ? kotlin.text.q.k1(240, kotlin.text.x.r0('\n', message, ' ')) : null;
        return strK1 == null ? "" : strK1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String safeStackTrace(Throwable th) {
        return kotlin.text.q.k1(2000, kotlin.text.x.r0('\n', kotlin.d.d(th), '|'));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void traceError(String message) {
        boolean z10 = com.ugreen.common.l.f27667a;
        AbstractC1141j.z("[MimiBridgeTrace] ", message, MODULE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void traceInfo(String message) {
        boolean z10 = com.ugreen.common.l.f27667a;
        D0.c.B("[MimiBridgeTrace] ", message, MODULE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String traceSummary(U9.d dVar) {
        String strF;
        if (!(dVar instanceof U9.b)) {
            if (!(dVar instanceof U9.c)) {
                throw new NoWhenBranchMatchedException();
            }
            U9.i iVar = ((U9.c) dVar).f5246a;
            return "type=stateChanged, active=" + iVar.f5259a + ", reason=" + iVar.f5266i + ", parametersAvailable=" + iVar.f5265h;
        }
        U9.f fVar = ((U9.b) dVar).f5245a;
        MimiRnFirmwareOperation mimiRnFirmwareOperation = fVar.f5251b;
        Map map = fVar.c;
        switch (I.f29436a[mimiRnFirmwareOperation.ordinal()]) {
            case 1:
                Object obj = map.get("presetPayload");
                List list = obj instanceof List ? (List) obj : null;
                strF = "presetPayloadSize=" + (list != null ? Integer.valueOf(list.size()) : null);
                break;
            case 2:
                strF = androidx.media3.common.d.f(map.get("isEnabled"), "isEnabled=");
                break;
            case 3:
                strF = androidx.media3.common.d.f(map.get("intensity"), "intensity=");
                break;
            case 4:
            case 5:
            case 6:
                strF = "payload=empty";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return "type=firmwareRequest, requestId=" + fVar.f5250a + ", operation=" + mimiRnFirmwareOperation + ", " + strF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void traceWarn(String message) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.w(MODULE_NAME, "[MimiBridgeTrace] " + message);
    }

    @ReactMethod
    public final void clearMimiDeviceSettings(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog(MODULE_NAME, "clearMimiDeviceSettings...");
        U9.a aVarRequireProvider = requireProvider(promise);
        if (aVarRequireProvider == null) {
            return;
        }
        ensureEventCollection(aVarRequireProvider);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass1(aVarRequireProvider, this, promise, null), 3);
    }

    @ReactMethod
    public final void completeMimiFirmwareRequest(ReadableMap params, Promise promise) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        try {
            objM708constructorimpl = Result.m708constructorimpl(p058e3.a.G(params));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            traceError(androidx.media3.common.d.h("ack.parse.failed type=", thM711exceptionOrNullimpl.getClass().getSimpleName(), ", message=", safeLogMessage(thM711exceptionOrNullimpl)));
            resolveError(promise, thM711exceptionOrNullimpl, 101, "Invalid Mimi firmware completion");
            return;
        }
        U9.e eVar = (U9.e) objM708constructorimpl;
        String str = eVar.f5247a;
        boolean z10 = eVar.f5248b;
        Integer num = eVar.c;
        String strReactStateSummary = reactStateSummary();
        StringBuilder sbP = androidx.media3.common.d.p("ack.method.called requestId=", str, ", success=", z10, ", statusCode=");
        sbP.append(num);
        sbP.append(", ");
        sbP.append(strReactStateSummary);
        traceInfo(sbP.toString());
        U9.a aVarRequireProvider = requireProvider(promise);
        if (aVarRequireProvider == null) {
            return;
        }
        ensureEventCollection(aVarRequireProvider);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16791(aVarRequireProvider, eVar, this, promise, null), 3);
    }

    @ReactMethod
    public final void disconnectMimiDevice(ReadableMap params, Promise promise) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog(MODULE_NAME, "disconnectMimiDevice...");
        try {
            Map mapY = com.th3rdwave.safeareacontext.g.Y(params);
            if (mapY == null) {
                mapY = kotlin.collections.E.J();
            }
            objM708constructorimpl = Result.m708constructorimpl(p058e3.a.A("deviceUniqueCode", mapY));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            resolveError(promise, thM711exceptionOrNullimpl, 101, "Invalid Mimi device");
            return;
        }
        String str = (String) objM708constructorimpl;
        U9.a aVarRequireProvider = requireProvider(promise);
        if (aVarRequireProvider == null) {
            return;
        }
        ensureEventCollection(aVarRequireProvider);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16801(aVarRequireProvider, str, this, promise, null), 3);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        InterfaceC2117g0 interfaceC2117g0 = this.eventJob;
        boolean z10 = interfaceC2117g0 != null && interfaceC2117g0.isActive();
        boolean z11 = this.eventProvider != null;
        String strReactStateSummary = reactStateSummary();
        StringBuilder sbQ = androidx.media3.common.d.q("module.cleanup.start eventJobActive=", ", providerAttached=", ", ", z10, z11);
        sbQ.append(strReactStateSummary);
        traceInfo(sbQ.toString());
        InterfaceC2117g0 interfaceC2117g1 = this.eventJob;
        if (interfaceC2117g1 != null) {
            interfaceC2117g1.a(null);
        }
        this.eventJob = null;
        this.eventProvider = null;
        traceInfo("module.cleanup.complete");
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.unisdk.h6magic.custom.ota.a.f29877b;
        boolean z10 = false;
        boolean z11 = dVar != null;
        InterfaceC2117g0 interfaceC2117g0 = this.eventJob;
        if (interfaceC2117g0 != null && interfaceC2117g0.isActive()) {
            z10 = true;
        }
        String strReactStateSummary = reactStateSummary();
        StringBuilder sbQ = androidx.media3.common.d.q("module.resume providerRegistered=", ", eventJobActive=", ", ", z11, z10);
        sbQ.append(strReactStateSummary);
        traceInfo(sbQ.toString());
        if (dVar != null) {
            ensureEventCollection(dVar);
        }
    }

    @ReactMethod
    public final void prepareMimiProcessing(ReadableMap params, Promise promise) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog(MODULE_NAME, "prepareMimiProcessing...");
        try {
            objM708constructorimpl = Result.m708constructorimpl(p058e3.a.H(params));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            resolveError(promise, thM711exceptionOrNullimpl, 101, "Invalid Mimi processing parameters");
            return;
        }
        U9.g gVar = (U9.g) objM708constructorimpl;
        U9.a aVarRequireProvider = requireProvider(promise);
        if (aVarRequireProvider == null) {
            return;
        }
        ensureEventCollection(aVarRequireProvider);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16821(aVarRequireProvider, gVar, this, promise, null), 3);
    }
}
