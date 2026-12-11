package com.ugreen.rnmodule.communication;

import android.util.Log;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b&\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\tJ\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\tJ\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\u0007H$¢\u0006\u0004\b\u001d\u0010\tR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010)\u001a\u00020\u001e8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\f¨\u0006."}, d2 = {"Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "ensureExecutorAvailable", "()V", "Lkotlinx/coroutines/B;", "createCoroutineScope", "()Lkotlinx/coroutines/B;", "ensureCoroutineScopeAvailable", "cleanupResources", "", "getLogTag", "()Ljava/lang/String;", "tag", "message", "showLog", "(Ljava/lang/String;Ljava/lang/String;)V", "onHostResume", "onHostPause", "onHostDestroy", "onCatalystInstanceDestroy", "onModuleResume", "onModulePause", "onModuleDestroy", "onModuleCleanup", "Ljava/util/concurrent/ExecutorService;", "_executor", "Ljava/util/concurrent/ExecutorService;", "", "executorLock", "Ljava/lang/Object;", "_moduleScope", "Lkotlinx/coroutines/B;", "scopeLock", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor", "getModuleScope", "moduleScope", "Companion", "com/ugreen/rnmodule/communication/a", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseRNBridge extends ReactContextBaseJavaModule implements LifecycleEventListener {
    private static final String TAG = "BaseRNBridge";
    private volatile ExecutorService _executor;
    private volatile B _moduleScope;
    private final Object executorLock;
    private final Object scopeLock;
    public static final a Companion = new a();
    private static final B cleanupScope = D.c(G2.a.H(L.f35055b, D.e()));

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.BaseRNBridge$onHostDestroy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.communication.BaseRNBridge$onHostDestroy$1", f = "BaseRNBridge.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return BaseRNBridge.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            BaseRNBridge.this.cleanupResources();
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRNBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        kotlin.jvm.internal.h.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        this._executor = executorServiceNewCachedThreadPool;
        this.executorLock = new Object();
        this._moduleScope = createCoroutineScope();
        this.scopeLock = new Object();
        reactContext.addLifecycleEventListener(this);
        Log.d(getLogTag(), "Module initialized with resource management");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupResources() {
        try {
            if (!this._executor.isShutdown()) {
                this._executor.shutdown();
                Log.d(getLogTag(), "ExecutorService shutdown initiated");
            }
            try {
                D.i(this._moduleScope, D.a("Module destroyed", null));
                Log.d(getLogTag(), "CoroutineScope cancelled");
            } catch (Exception e10) {
                Log.e(getLogTag(), "Error cancelling CoroutineScope: " + e10.getMessage());
            }
            onModuleCleanup();
            Log.d(getLogTag(), "All resources cleaned up successfully");
        } catch (Exception e11) {
            Log.e(getLogTag(), "Error during cleanup: " + e11.getMessage());
        }
    }

    private final B createCoroutineScope() {
        return D.c(G2.a.H(L.f35055b, D.e()));
    }

    private final void ensureCoroutineScopeAvailable() {
        kotlin.coroutines.h hVarJ = this._moduleScope.J();
        C2134x c2134x = C2134x.f35418b;
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) hVarJ.get(c2134x);
        if (interfaceC2117g0 == null || !interfaceC2117g0.isActive()) {
            synchronized (this.scopeLock) {
                try {
                    InterfaceC2117g0 interfaceC2117g1 = (InterfaceC2117g0) this._moduleScope.J().get(c2134x);
                    if (interfaceC2117g1 == null || !interfaceC2117g1.isActive()) {
                        this._moduleScope = createCoroutineScope();
                        Log.d(getLogTag(), "CoroutineScope was cancelled, recreated a new one");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void ensureExecutorAvailable() {
        if (this._executor.isShutdown() || this._executor.isTerminated()) {
            synchronized (this.executorLock) {
                try {
                    if (this._executor.isShutdown() || this._executor.isTerminated()) {
                        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                        kotlin.jvm.internal.h.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
                        this._executor = executorServiceNewCachedThreadPool;
                        Log.d(getLogTag(), "ExecutorService was terminated, recreated a new one");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final ExecutorService getExecutor() {
        ensureExecutorAvailable();
        return this._executor;
    }

    public String getLogTag() {
        String name = getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        return name;
    }

    public final B getModuleScope() {
        ensureCoroutineScopeAvailable();
        return this._moduleScope;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public final void onCatalystInstanceDestroy() {
        super.onCatalystInstanceDestroy();
        cleanupResources();
        getReactApplicationContext().removeLifecycleEventListener(this);
        Log.d(getLogTag(), "onCatalystInstanceDestroy: Module destroyed, all resources cleaned up");
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        D.A(cleanupScope, null, null, new AnonymousClass1(null), 3);
        Log.d(getLogTag(), "onHostDestroy: cleanup scheduled on background");
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        onModulePause();
        Log.d(getLogTag(), "onHostPause: No cleanup, keeping resources alive");
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ensureExecutorAvailable();
        ensureCoroutineScopeAvailable();
        onModuleResume();
        Log.d(getLogTag(), "onHostResume: Resources ensured available");
    }

    public abstract void onModuleCleanup();

    public final void showLog(String tag, String message) {
        kotlin.jvm.internal.h.g(tag, "tag");
        kotlin.jvm.internal.h.g(message, "message");
        boolean z10 = com.ugreen.common.l.f27667a;
        com.tencent.mars.xlog.Log.i(tag, message);
    }

    public void onModuleDestroy() {
    }

    public void onModulePause() {
    }

    public void onModuleResume() {
    }
}
