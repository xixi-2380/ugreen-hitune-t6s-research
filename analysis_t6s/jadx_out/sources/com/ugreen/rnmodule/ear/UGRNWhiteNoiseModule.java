package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.ApiWhiteNoiseDto;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import com.ugreen.rnmodule.ear.model.WhiteNoiseItemDownloadData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\bJ+\u0010\u0012\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u0019\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNWhiteNoiseModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "initControllerIfNeeded", "()V", "", "getName", "()Ljava/lang/String;", "onModuleResume", "countryCode", "Lcom/facebook/react/bridge/ReadableArray;", "list", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "saveLatestWhiteNoiseList", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "getWhiteNoiseList", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "getDownloadWhiteNoiseList", "Lcom/facebook/react/bridge/ReadableMap;", "params", "setWhiteNoiseDownloaded", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/B;", "whiteNoiseController", "Lcom/ugreen/rnmodule/ear/controller/B;", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/P", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNWhiteNoiseModule extends BaseRNBridge {
    public static final P Companion = new P();
    public static final String MODULE_NAME = "UGRNWhiteNoiseModule";
    private static final String TAG = "UGRNWhiteNoiseModule";
    private com.ugreen.rnmodule.ear.controller.B whiteNoiseController;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$getDownloadWhiteNoiseList$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$getDownloadWhiteNoiseList$1", f = "UGRNWhiteNoiseModule.kt", l = {157}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ String $region;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Promise promise, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$region = str;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableArray invokeSuspend$lambda$3$lambda$2(List list) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UGRNWhiteNoiseModule.this.new AnonymousClass1(this.$region, this.$promise, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0044 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0010, B:19:0x003d, B:22:0x0044, B:23:0x0046, B:13:0x002b, B:15:0x0031), top: B:33:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0073  */
        /* JADX WARN: Code duplicated, block: B:30:0x0092  */
        /* JADX WARN: Instruction removed from duplicated block: B:28:0x0073, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            UGRNWhiteNoiseModule uGRNWhiteNoiseModule;
            Promise promise;
            Throwable thM711exceptionOrNullimpl;
            String message;
            Promise promise2;
            List list;
            Promise promise3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    UGRNWhiteNoiseModule uGRNWhiteNoiseModule2 = UGRNWhiteNoiseModule.this;
                    String str = this.$region;
                    promise2 = this.$promise;
                    com.ugreen.rnmodule.ear.controller.B b10 = uGRNWhiteNoiseModule2.whiteNoiseController;
                    if (b10 != null) {
                        this.L$0 = promise2;
                        this.label = 1;
                        obj = b10.a(str, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        promise3 = promise2;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    promise2.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(list, 0, "ok"), new C1691f(15)));
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                    uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
                    promise = this.$promise;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "getDownloadWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        promise.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(null, 1, message), new C1691f(16)));
                    }
                    return mVar;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise3 = (Promise) this.L$0;
                kotlin.f.b(obj);
                list = (List) obj;
                promise2 = promise3;
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                promise2.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(list, 0, "ok"), new C1691f(15)));
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
            promise = this.$promise;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "getDownloadWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                promise.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(null, 1, message), new C1691f(16)));
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$getWhiteNoiseList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$getWhiteNoiseList$1", f = "UGRNWhiteNoiseModule.kt", l = {125}, m = "invokeSuspend")
    public static final class C16831 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ String $region;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16831(String str, Promise promise, Continuation<? super C16831> continuation) {
            super(2, continuation);
            this.$region = str;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableArray invokeSuspend$lambda$3$lambda$2(List list) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16831 c16831 = UGRNWhiteNoiseModule.this.new C16831(this.$region, this.$promise, continuation);
            c16831.L$0 = obj;
            return c16831;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0044 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0010, B:19:0x003d, B:22:0x0044, B:23:0x0046, B:13:0x002b, B:15:0x0031), top: B:33:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0073  */
        /* JADX WARN: Code duplicated, block: B:30:0x0092  */
        /* JADX WARN: Instruction removed from duplicated block: B:28:0x0073, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            UGRNWhiteNoiseModule uGRNWhiteNoiseModule;
            Promise promise;
            Throwable thM711exceptionOrNullimpl;
            String message;
            Promise promise2;
            List list;
            Promise promise3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    UGRNWhiteNoiseModule uGRNWhiteNoiseModule2 = UGRNWhiteNoiseModule.this;
                    String str = this.$region;
                    promise2 = this.$promise;
                    com.ugreen.rnmodule.ear.controller.B b10 = uGRNWhiteNoiseModule2.whiteNoiseController;
                    if (b10 != null) {
                        this.L$0 = promise2;
                        this.label = 1;
                        obj = b10.b(str, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        promise3 = promise2;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    promise2.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(list, 0, "ok"), new C1691f(17)));
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                    uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
                    promise = this.$promise;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "getWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        promise.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(null, 1, message), new C1691f(18)));
                    }
                    return mVar;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise3 = (Promise) this.L$0;
                kotlin.f.b(obj);
                list = (List) obj;
                promise2 = promise3;
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                promise2.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(list, 0, "ok"), new C1691f(17)));
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
            promise = this.$promise;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "getWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                promise.resolve(EarMappersKt.toWritableMapWithArrayData(new StandardResponse(null, 1, message), new C1691f(18)));
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16831) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$saveLatestWhiteNoiseList$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$saveLatestWhiteNoiseList$2", f = "UGRNWhiteNoiseModule.kt", l = {90}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<ApiWhiteNoiseDto> $items;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ String $region;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, List<ApiWhiteNoiseDto> list, Promise promise, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$region = str;
            this.$items = list;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$2$lambda$1(String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("message", str);
            return writableMapCreateMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$4$lambda$3(String str) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = UGRNWhiteNoiseModule.this.new AnonymousClass2(this.$region, this.$items, this.$promise, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006e  */
        /* JADX WARN: Code duplicated, block: B:27:0x008d  */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x006e, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            UGRNWhiteNoiseModule uGRNWhiteNoiseModule;
            Promise promise;
            Throwable thM711exceptionOrNullimpl;
            String message;
            Promise promise2;
            Promise promise3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    UGRNWhiteNoiseModule uGRNWhiteNoiseModule2 = UGRNWhiteNoiseModule.this;
                    String str = this.$region;
                    List<ApiWhiteNoiseDto> list = this.$items;
                    promise2 = this.$promise;
                    com.ugreen.rnmodule.ear.controller.B b10 = uGRNWhiteNoiseModule2.whiteNoiseController;
                    if (b10 != null) {
                        this.L$0 = promise2;
                        this.label = 1;
                        if (b10.c(list, str, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        promise3 = promise2;
                    }
                    promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse("ok", 0, "save successfully"), new C1691f(19)));
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                    uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
                    promise = this.$promise;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "saveLatestWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1691f(20)));
                    }
                    return mVar;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise3 = (Promise) this.L$0;
                kotlin.f.b(obj);
                promise2 = promise3;
                promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse("ok", 0, "save successfully"), new C1691f(19)));
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
            promise = this.$promise;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "saveLatestWhiteNoiseList error: " + thM711exceptionOrNullimpl.getMessage());
                message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1691f(20)));
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$setWhiteNoiseDownloaded$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule$setWhiteNoiseDownloaded$3", f = "UGRNWhiteNoiseModule.kt", l = {HttpStatusCodesKt.HTTP_MULTI_STATUS}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ WhiteNoiseItemDownloadData $item;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ String $region;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, WhiteNoiseItemDownloadData whiteNoiseItemDownloadData, Promise promise, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$region = str;
            this.$item = whiteNoiseItemDownloadData;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$2$lambda$1(String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("message", str);
            return writableMapCreateMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$4$lambda$3(String str) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = UGRNWhiteNoiseModule.this.new AnonymousClass3(this.$region, this.$item, this.$promise, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0066 A[PHI: r8 r9
  0x0066: PHI (r8v1 com.ugreen.rnmodule.ear.model.WhiteNoiseItemDownloadData) = 
  (r8v0 com.ugreen.rnmodule.ear.model.WhiteNoiseItemDownloadData)
  (r8v3 com.ugreen.rnmodule.ear.model.WhiteNoiseItemDownloadData)
 binds: [B:14:0x003b, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0066: PHI (r9v1 com.facebook.react.bridge.Promise) = (r9v0 com.facebook.react.bridge.Promise), (r9v3 com.facebook.react.bridge.Promise) binds: [B:14:0x003b, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x0069 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:6:0x0019, B:19:0x005a, B:24:0x0069, B:26:0x0088, B:25:0x006f, B:13:0x0037, B:15:0x003d), top: B:36:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:25:0x006f A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:6:0x0019, B:19:0x005a, B:24:0x0069, B:26:0x0088, B:25:0x006f, B:13:0x0037, B:15:0x003d), top: B:36:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x006f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:31:0x00ad, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            UGRNWhiteNoiseModule uGRNWhiteNoiseModule;
            Promise promise;
            Throwable thM711exceptionOrNullimpl;
            String message;
            WhiteNoiseItemDownloadData whiteNoiseItemDownloadData;
            Promise promise2;
            WhiteNoiseItemDownloadData whiteNoiseItemDownloadData2;
            Promise promise3;
            boolean z10;
            StandardResponse standardResponse;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    UGRNWhiteNoiseModule uGRNWhiteNoiseModule2 = UGRNWhiteNoiseModule.this;
                    String str = this.$region;
                    whiteNoiseItemDownloadData = this.$item;
                    promise2 = this.$promise;
                    com.ugreen.rnmodule.ear.controller.B b10 = uGRNWhiteNoiseModule2.whiteNoiseController;
                    if (b10 != null) {
                        this.L$0 = whiteNoiseItemDownloadData;
                        this.L$1 = promise2;
                        this.label = 1;
                        obj = b10.f29514a.d(str, whiteNoiseItemDownloadData.getItem().getSerialNo(), whiteNoiseItemDownloadData.getFilePath(), this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        whiteNoiseItemDownloadData2 = whiteNoiseItemDownloadData;
                        promise3 = promise2;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        standardResponse = new StandardResponse("ok", 0, "ok");
                    } else {
                        standardResponse = new StandardResponse(null, 1, "serialNo not found: " + whiteNoiseItemDownloadData.getItem().getSerialNo());
                    }
                    promise2.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(21)));
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                    uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
                    promise = this.$promise;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "setWhiteNoiseDownloaded error: " + thM711exceptionOrNullimpl.getMessage());
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1691f(22)));
                    }
                    return mVar;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promise3 = (Promise) this.L$1;
                whiteNoiseItemDownloadData2 = (WhiteNoiseItemDownloadData) this.L$0;
                kotlin.f.b(obj);
                promise2 = promise3;
                whiteNoiseItemDownloadData = whiteNoiseItemDownloadData2;
                if (((Boolean) obj).booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    standardResponse = new StandardResponse("ok", 0, "ok");
                } else {
                    standardResponse = new StandardResponse(null, 1, "serialNo not found: " + whiteNoiseItemDownloadData.getItem().getSerialNo());
                }
                promise2.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(21)));
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            uGRNWhiteNoiseModule = UGRNWhiteNoiseModule.this;
            promise = this.$promise;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                uGRNWhiteNoiseModule.showLog("UGRNWhiteNoiseModule", "setWhiteNoiseDownloaded error: " + thM711exceptionOrNullimpl.getMessage());
                message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message), new C1691f(22)));
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNWhiteNoiseModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    private final void initControllerIfNeeded() {
        if (this.whiteNoiseController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.whiteNoiseController = new com.ugreen.rnmodule.ear.controller.B(new com.ugreen.care.repo.whitenoise.a(reactApplicationContext));
        }
        com.ugreen.rnmodule.ear.controller.B b10 = this.whiteNoiseController;
        if (b10 != null) {
            b10.f29515b = getEventEmitter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap saveLatestWhiteNoiseList$lambda$0(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap setWhiteNoiseDownloaded$lambda$1(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap setWhiteNoiseDownloaded$lambda$2(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @ReactMethod
    public final void getDownloadWhiteNoiseList(String countryCode, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (countryCode == null) {
            countryCode = "";
        }
        showLog("UGRNWhiteNoiseModule", "getDownloadWhiteNoiseList called, countryCode=".concat(countryCode));
        initControllerIfNeeded();
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass1(countryCode, promise, null), 3);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNWhiteNoiseModule";
    }

    @ReactMethod
    public final void getWhiteNoiseList(String countryCode, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (countryCode == null) {
            countryCode = "";
        }
        showLog("UGRNWhiteNoiseModule", "getWhiteNoiseList called, countryCode=".concat(countryCode));
        initControllerIfNeeded();
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16831(countryCode, promise, null), 3);
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        showLog("UGRNWhiteNoiseModule", "onModuleCleanup");
        this.whiteNoiseController = null;
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        initControllerIfNeeded();
    }

    @ReactMethod
    public final void saveLatestWhiteNoiseList(String countryCode, ReadableArray list, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (countryCode == null) {
            countryCode = "";
        }
        String str = countryCode;
        showLog("UGRNWhiteNoiseModule", "saveLatestWhiteNoiseList called, countryCode=" + str + ", size=" + (list != null ? list.size() : -1));
        if (list == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 100, "Parameter error: list is required"), new u(29)));
            return;
        }
        List<ApiWhiteNoiseDto> apiWhiteNoiseDtoList = ParamParsersKt.toApiWhiteNoiseDtoList(list);
        initControllerIfNeeded();
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass2(str, apiWhiteNoiseDtoList, promise, null), 3);
    }

    @ReactMethod
    public final void setWhiteNoiseDownloaded(String countryCode, ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (countryCode == null) {
            countryCode = "";
        }
        String str = countryCode;
        showLog("UGRNWhiteNoiseModule", "setWhiteNoiseDownloaded called, countryCode=".concat(str));
        if (params == null) {
            final int i3 = 0;
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 100, "Parameter error: item is required"), new Function1() { // from class: com.ugreen.rnmodule.ear.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str2 = (String) obj;
                    switch (i3) {
                        case 0:
                            return UGRNWhiteNoiseModule.setWhiteNoiseDownloaded$lambda$1(str2);
                        default:
                            return UGRNWhiteNoiseModule.setWhiteNoiseDownloaded$lambda$2(str2);
                    }
                }
            }));
            return;
        }
        WhiteNoiseItemDownloadData whiteNoiseItemDownloadData = ParamParsersKt.toWhiteNoiseItemDownloadData(params);
        if (kotlin.text.q.N0(whiteNoiseItemDownloadData.getItem().getSerialNo()) || kotlin.text.q.N0(whiteNoiseItemDownloadData.getFilePath())) {
            final int i10 = 1;
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 101, "Parameter error: serialNo and filePath are required"), new Function1() { // from class: com.ugreen.rnmodule.ear.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str2 = (String) obj;
                    switch (i10) {
                        case 0:
                            return UGRNWhiteNoiseModule.setWhiteNoiseDownloaded$lambda$1(str2);
                        default:
                            return UGRNWhiteNoiseModule.setWhiteNoiseDownloaded$lambda$2(str2);
                    }
                }
            }));
        } else {
            initControllerIfNeeded();
            kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass3(str, whiteNoiseItemDownloadData, promise, null), 3);
        }
    }
}
