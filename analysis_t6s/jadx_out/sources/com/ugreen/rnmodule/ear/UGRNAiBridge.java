package com.ugreen.rnmodule.ear;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.controller.AbstractC1687a;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.GetLanguagePackParams;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.PauseDownloadParams;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import com.ugreen.rnmodule.ear.model.StartDownloadParams;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b$\u0010#J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010\bR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNAiBridge;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "initControllerIfNeeded", "()V", "attachProgressEmitterIfNeeded", "", "reason", "detachProgressEmitter", "(Ljava/lang/String;)V", "userId", "deviceUniqueCode", "Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;", "packageData", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "goDownload", "(Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;Lcom/facebook/react/bridge/Promise;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "()Ljava/lang/String;", "onModuleResume", "onModulePause", AUserTrack.UTKEY_EVENT_NAME, "addListener", "", "count", "removeListeners", "(I)V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "getLanguagePackList", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "startDownload", "pauseDownload", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/x;", "aiController", "Lcom/ugreen/rnmodule/ear/controller/x;", "", "progressEventSessionId", "J", "", "progressEmitterAttached", "Z", "Companion", "com/ugreen/rnmodule/ear/q", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNAiBridge extends BaseRNBridge {
    public static final q Companion = new q();
    private static final String EVENT_PROGRESS_UPDATE = "progress_update";
    public static final String MODULE_NAME = "UGRNAiBridge";
    private static final String TAG = "UGRNAiBridge";
    private com.ugreen.rnmodule.ear.controller.x aiController;
    private boolean progressEmitterAttached;
    private final long progressEventSessionId;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAiBridge$getLanguagePackList$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAiBridge$getLanguagePackList$1", f = "UGRNAiBridge.kt", l = {160}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ GetLanguagePackParams $p;
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GetLanguagePackParams getLanguagePackParams, Promise promise, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$p = getLanguagePackParams;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$1(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAiBridge.this.new AnonymousClass1(this.$p, this.$promise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: Exception -> 0x000d, TryCatch #0 {Exception -> 0x000d, blocks: (B:5:0x0009, B:17:0x003d, B:19:0x0041, B:20:0x0043, B:12:0x001a, B:14:0x0022), top: B:28:0x0005 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    com.ugreen.rnmodule.ear.controller.x xVar = UGRNAiBridge.this.aiController;
                    if (xVar != null) {
                        String userId = this.$p.getUserId();
                        String deviceUniqueCode = this.$p.getDeviceUniqueCode();
                        String softwarePackageSerialNo = this.$p.getSoftwarePackageSerialNo();
                        this.label = 1;
                        obj = xVar.f(userId, deviceUniqueCode, softwarePackageSerialNo, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        list = EmptyList.INSTANCE;
                    }
                    StandardResponse standardResponse = new StandardResponse(list, 0, "success");
                    Promise promise = this.$promise;
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, standardResponse.getCode());
                    writableMapCreateMap.putString("message", standardResponse.getMessage());
                    writableMapCreateMap.putArray("data", EarMappersKt.toWritableArray(list));
                    promise.resolve(writableMapCreateMap);
                    return kotlin.m.f33901a;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                list = (List) obj;
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                StandardResponse standardResponse2 = new StandardResponse(list, 0, "success");
                Promise promise2 = this.$promise;
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt(TmpConstant.PAYLOAD_CODE, standardResponse2.getCode());
                writableMapCreateMap2.putString("message", standardResponse2.getMessage());
                writableMapCreateMap2.putArray("data", EarMappersKt.toWritableArray(list));
                promise2.resolve(writableMapCreateMap2);
            } catch (Exception e10) {
                UGRNAiBridge.this.showLog("UGRNAiBridge", "getLanguagePackList error: " + e10.getMessage());
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                this.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1691f(10)));
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAiBridge$goDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAiBridge", f = "UGRNAiBridge.kt", l = {103}, m = "goDownload")
    public static final class C16611 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16611(Continuation<? super C16611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNAiBridge.this.goDownload(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAiBridge$startDownload$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAiBridge$startDownload$3", f = "UGRNAiBridge.kt", l = {236}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ StartDownloadParams $p;
        final /* synthetic */ LanguagePackDetailParams $packageData;
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(StartDownloadParams startDownloadParams, LanguagePackDetailParams languagePackDetailParams, Promise promise, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$p = startDownloadParams;
            this.$packageData = languagePackDetailParams;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAiBridge.this.new AnonymousClass3(this.$p, this.$packageData, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                UGRNAiBridge uGRNAiBridge = UGRNAiBridge.this;
                String userId = this.$p.getUserId();
                String deviceUniqueCode = this.$p.getDeviceUniqueCode();
                LanguagePackDetailParams languagePackDetailParams = this.$packageData;
                Promise promise = this.$promise;
                this.label = 1;
                if (uGRNAiBridge.goDownload(userId, deviceUniqueCode, languagePackDetailParams, promise, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAiBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        AtomicLong atomicLong = AbstractC1687a.f29516a;
        this.progressEventSessionId = AbstractC1687a.f29516a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0014  */
    private final void attachProgressEmitterIfNeeded() {
        Object objM708constructorimpl;
        boolean z10;
        if (this.progressEmitterAttached) {
            synchronized (AbstractC1687a.f29517b) {
                ReactApplicationContext reactApplicationContext = AbstractC1687a.f29518d;
                if (reactApplicationContext != null) {
                    z10 = AbstractC1687a.c(reactApplicationContext);
                }
            }
            if (z10) {
                return;
            }
        }
        try {
            AtomicLong atomicLong = AbstractC1687a.f29516a;
            long j = this.progressEventSessionId;
            ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext2, "getReactApplicationContext(...)");
            this.progressEmitterAttached = AbstractC1687a.a(j, reactApplicationContext2);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            this.progressEmitterAttached = false;
            showLog("UGRNAiBridge", "attach progress react context failed: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    private final void detachProgressEmitter(String reason) {
        boolean z10;
        if (this.progressEmitterAttached) {
            AtomicLong atomicLong = AbstractC1687a.f29516a;
            long j = this.progressEventSessionId;
            kotlin.jvm.internal.h.g(reason, "reason");
            synchronized (AbstractC1687a.f29517b) {
                Long l3 = AbstractC1687a.c;
                if (l3 != null && l3.longValue() == j) {
                    AbstractC1687a.f29518d = null;
                    AbstractC1687a.c = null;
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("LanguagePackDownloadEventDispatcher", "detach react context, sessionId=" + j + ", detached=" + z10 + ", reason=" + reason);
            this.progressEmitterAttached = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object goDownload(String str, String str2, LanguagePackDetailParams languagePackDetailParams, Promise promise, Continuation<? super kotlin.m> continuation) {
        C16611 c16611;
        Promise promise2;
        int iIntValue;
        String str3;
        String str4;
        if (continuation instanceof C16611) {
            c16611 = (C16611) continuation;
            int i3 = c16611.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c16611.label = i3 - Integer.MIN_VALUE;
            } else {
                c16611 = new C16611(continuation);
            }
        } else {
            c16611 = new C16611(continuation);
        }
        C16611 c16612 = c16611;
        Object objI = c16612.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c16612.label;
        if (i10 == 0) {
            kotlin.f.b(objI);
            try {
                com.ugreen.rnmodule.ear.controller.x xVar = this.aiController;
                if (xVar != null) {
                    ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                    kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
                    kotlinx.coroutines.B moduleScope = getModuleScope();
                    promise2 = promise;
                    try {
                        c16612.L$0 = promise2;
                        c16612.label = 1;
                        objI = xVar.i(reactApplicationContext, moduleScope, str, str2, languagePackDetailParams, c16612);
                        if (objI == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        iIntValue = ((Number) objI).intValue();
                        showLog("UGRNAiBridge", "startDownload result code: " + iIntValue);
                        if (iIntValue == 0) {
                            str3 = "Download started successfully";
                        } else if (iIntValue == 3) {
                            str3 = "Network error";
                        } else if (iIntValue == 1301) {
                            str3 = "Storage space insufficient";
                        } else if (iIntValue != 1302) {
                            str3 = "Unknown error";
                        } else {
                            str3 = "A package is already downloading";
                        }
                        if (iIntValue == 0) {
                            str4 = "ok";
                        } else {
                            str4 = null;
                        }
                        promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(str4, iIntValue, str3), new C1689d(18)));
                    } catch (Exception e10) {
                        e = e10;
                        showLog("UGRNAiBridge", "startDownload error: " + e.getMessage());
                        String message = e.getMessage();
                        promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message != null ? message : "Unknown error"), new C1689d(19)));
                    }
                } else {
                    promise2 = promise;
                    iIntValue = 1;
                    showLog("UGRNAiBridge", "startDownload result code: " + iIntValue);
                    if (iIntValue == 0) {
                        str3 = "Download started successfully";
                    } else if (iIntValue == 3) {
                        str3 = "Network error";
                    } else if (iIntValue == 1301) {
                        str3 = "Storage space insufficient";
                    } else if (iIntValue != 1302) {
                        str3 = "Unknown error";
                    } else {
                        str3 = "A package is already downloading";
                    }
                    if (iIntValue == 0) {
                        str4 = "ok";
                    } else {
                        str4 = null;
                    }
                    promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(str4, iIntValue, str3), new C1689d(18)));
                }
            } catch (Exception e11) {
                e = e11;
                promise2 = promise;
                showLog("UGRNAiBridge", "startDownload error: " + e.getMessage());
                String message2 = e.getMessage();
                promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message2 != null ? message2 : "Unknown error"), new C1689d(19)));
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Promise promise3 = (Promise) c16612.L$0;
            try {
                kotlin.f.b(objI);
                promise2 = promise3;
                iIntValue = ((Number) objI).intValue();
                showLog("UGRNAiBridge", "startDownload result code: " + iIntValue);
                if (iIntValue == 0) {
                    str3 = "Download started successfully";
                } else if (iIntValue == 3) {
                    str3 = "Network error";
                } else if (iIntValue == 1301) {
                    str3 = "Storage space insufficient";
                } else if (iIntValue != 1302) {
                    str3 = "Unknown error";
                } else {
                    str3 = "A package is already downloading";
                }
                if (iIntValue == 0) {
                    str4 = "ok";
                } else {
                    str4 = null;
                }
                promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(str4, iIntValue, str3), new C1689d(18)));
            } catch (Exception e12) {
                e = e12;
                promise2 = promise3;
                showLog("UGRNAiBridge", "startDownload error: " + e.getMessage());
                String message3 = e.getMessage();
                promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message3 != null ? message3 : "Unknown error"), new C1689d(19)));
            }
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap goDownload$lambda$3(String data) {
        kotlin.jvm.internal.h.g(data, "data");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", data);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap goDownload$lambda$4(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private final void initControllerIfNeeded() {
        if (this.aiController == null) {
            this.aiController = new com.ugreen.rnmodule.ear.controller.x(new com.ugreen.care.repo.languagepack.f());
        }
        attachProgressEmitterIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap pauseDownload$lambda$10(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap pauseDownload$lambda$9(String data) {
        kotlin.jvm.internal.h.g(data, "data");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", data);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startDownload$lambda$6(String data) {
        kotlin.jvm.internal.h.g(data, "data");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", data);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startDownload$lambda$7(String str, UGRNAiBridge uGRNAiBridge, StartDownloadParams startDownloadParams, LanguagePackDetailParams languagePackDetailParams, Promise promise, String callbackSerialNo) {
        kotlin.jvm.internal.h.g(callbackSerialNo, "callbackSerialNo");
        boolean zEquals = callbackSerialNo.equals(str);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zEquals) {
            return mVar;
        }
        uGRNAiBridge.showLog("UGRNAiBridge", "Network confirm callback triggered for: ".concat(callbackSerialNo));
        kotlinx.coroutines.D.A(uGRNAiBridge.getModuleScope(), null, null, new UGRNAiBridge$startDownload$2$1(uGRNAiBridge, startDownloadParams, languagePackDetailParams, promise, null), 3);
        return mVar;
    }

    @ReactMethod
    public final void addListener(String eventName) {
        kotlin.jvm.internal.h.g(eventName, "eventName");
        showLog("UGRNAiBridge", "addListener: ".concat(eventName));
        if (eventName.equals(EVENT_PROGRESS_UPDATE)) {
            attachProgressEmitterIfNeeded();
        }
    }

    @ReactMethod
    public final void getLanguagePackList(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAiBridge", "getLanguagePackList called");
        GetLanguagePackParams getLanguagePackParams = ParamParsersKt.toGetLanguagePackParams(params);
        initControllerIfNeeded();
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass1(getLanguagePackParams, promise, null), 3);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNAiBridge";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        showLog("UGRNAiBridge", "onModuleCleanup");
        detachProgressEmitter("module cleanup");
        com.ugreen.rnmodule.ear.controller.x xVar = this.aiController;
        if (xVar != null) {
            D1.e eVar = xVar.f29581d;
            ((ConcurrentHashMap) eVar.f801b).clear();
            ((ConcurrentHashMap) eVar.c).clear();
            ((ConcurrentHashMap) eVar.f802d).clear();
            ((ConcurrentHashMap) eVar.f803e).clear();
            com.ugreen.rnmodule.ear.controller.x.h("release controller, keep download callback state for active tasks");
        }
        this.aiController = null;
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModulePause() {
        super.onModulePause();
        detachProgressEmitter("module pause");
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        initControllerIfNeeded();
        attachProgressEmitterIfNeeded();
    }

    @ReactMethod
    public final void pauseDownload(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAiBridge", "pauseDownload called");
        PauseDownloadParams pauseDownloadParams = ParamParsersKt.toPauseDownloadParams(params);
        initControllerIfNeeded();
        try {
            com.ugreen.rnmodule.ear.controller.x xVar = this.aiController;
            promise.resolve(EarMappersKt.toWritableMap(xVar != null ? xVar.g(pauseDownloadParams.getUserId(), pauseDownloadParams.getDeviceUniqueCode(), pauseDownloadParams.getSoftwarePackageSerialNo()) : false ? new StandardResponse("ok", 0, "Download paused successfully") : new StandardResponse(null, 1, "Failed to pause download"), new C1689d(20)));
        } catch (Exception e10) {
            showLog("UGRNAiBridge", "pauseDownload error: " + e10.getMessage());
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1689d(21)));
        }
    }

    @ReactMethod
    public final void removeListeners(int count) {
        showLog("UGRNAiBridge", "removeListeners: " + count);
    }

    @ReactMethod
    public final void startDownload(ReadableMap params, Promise promise) {
        Promise promise2;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAiBridge", "startDownload called");
        StartDownloadParams startDownloadParams = ParamParsersKt.toStartDownloadParams(params);
        if (startDownloadParams.getPackageData() == null) {
            showLog("UGRNAiBridge", "startDownload error: packageData is null");
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 100, "packageData is required"), new C1689d(22)));
            return;
        }
        LanguagePackDetailParams packageData = startDownloadParams.getPackageData();
        String softwarePackageSerialNo = packageData.getSoftwarePackageSerialNo();
        initControllerIfNeeded();
        if (this.aiController != null) {
            C1701p c1701p = new C1701p(softwarePackageSerialNo, this, startDownloadParams, packageData, promise);
            promise2 = promise;
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                startDownloadParams = startDownloadParams;
                packageData = packageData;
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            startDownloadParams = startDownloadParams;
            packageData = packageData;
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                bVar.j = c1701p;
            }
        } else {
            promise2 = promise;
        }
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass3(startDownloadParams, packageData, promise2, null), 3);
    }
}
