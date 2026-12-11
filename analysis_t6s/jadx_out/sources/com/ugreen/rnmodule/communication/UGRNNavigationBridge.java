package com.ugreen.rnmodule.communication;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\u000eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/ugreen/rnmodule/communication/UGRNNavigationBridge;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/app/Activity;", "getCurrentActivityInstance", "()Landroid/app/Activity;", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "goBack", "()V", "routerUrl", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "navigataionPage", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "openImagePicker", "(Lcom/facebook/react/bridge/Promise;)V", "takeImage", "Landroid/net/Uri;", "uri", "startCrop", "(Landroid/net/Uri;)V", "", "success", "imagePath", com.quick.qt.analytics.pro.j.ai, "handleImagePickerResult", "(ZLjava/lang/String;Ljava/lang/String;)V", "onModuleCleanup", "", "navigationHistory", "Ljava/util/List;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/facebook/react/bridge/Callback;", "routeCallbacks", "Ljava/util/concurrent/ConcurrentHashMap;", "imagePickerPromise", "Lcom/facebook/react/bridge/Promise;", "Companion", "com/ugreen/rnmodule/communication/f", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNNavigationBridge extends BaseRNBridge {
    public static final f Companion = new f();
    private static final String MODULE_NAME = "UGRNNavigationBridge";
    private static final String TAG = "UGRNNavigationBridge";
    private Promise imagePickerPromise;
    private final List<String> navigationHistory;
    private final ConcurrentHashMap<String, Callback> routeCallbacks;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.UGRNNavigationBridge$openImagePicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.communication.UGRNNavigationBridge$openImagePicker$1", f = "UGRNNavigationBridge.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ UGRNNavigationBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, UGRNNavigationBridge uGRNNavigationBridge, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = uGRNNavigationBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            if (T4.c.a(this.$activity, PermissionConfig.READ_EXTERNAL_STORAGE) == 0) {
                this.this$0.takeImage();
            } else {
                p055e0.b.n(this.$activity, new String[]{PermissionConfig.READ_EXTERNAL_STORAGE}, 1001);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNNavigationBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.navigationHistory = new ArrayList();
        this.routeCallbacks = new ConcurrentHashMap<>();
    }

    private final Activity getCurrentActivityInstance() {
        return getReactApplicationContext().getCurrentActivity();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME;
    }

    @ReactMethod
    public final void goBack() {
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance != null) {
            currentActivityInstance.runOnUiThread(new e(currentActivityInstance, 0));
        }
    }

    public final void handleImagePickerResult(boolean success, String imagePath, String error) {
        Promise promise = this.imagePickerPromise;
        if (promise != null) {
            if (!success || imagePath == null) {
                if (error == null) {
                    error = "图片选择失败";
                }
                promise.reject("IMAGE_PICKER_ERROR", error);
            } else {
                try {
                    File file = new File(imagePath);
                    if (file.exists()) {
                        promise.resolve(Base64.encodeToString(kotlin.io.j.I0(file), 0));
                        file.delete();
                    } else {
                        promise.reject("FILE_NOT_FOUND", "图片文件不存在");
                    }
                } catch (Exception e10) {
                    promise.reject("FILE_READ_ERROR", "读取图片文件失败: " + e10.getMessage());
                }
            }
            this.imagePickerPromise = null;
        }
    }

    @ReactMethod
    public final void navigataionPage(String routerUrl, Promise promise) {
        kotlin.jvm.internal.h.g(routerUrl, "routerUrl");
        kotlin.jvm.internal.h.g(promise, "promise");
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            try {
                if (routerUrl.equals("ugreen://bleScan")) {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.ugreen.iot", "com.ugreen.iot.ui.dev.ScanDeviceActivity"));
                    currentActivity.startActivity(intent);
                } else if (routerUrl.equals("ugreen://imageCropper")) {
                    openImagePicker(promise);
                }
            } catch (Exception e10) {
                Log.e(com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME, "Failed to start ScanDeviceActivity: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        this.routeCallbacks.clear();
        this.navigationHistory.clear();
        this.imagePickerPromise = null;
        Log.d(com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME, "UGRNNavigationBridge specific resources cleaned up");
    }

    @ReactMethod
    public final void openImagePicker(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            promise.reject("NO_ACTIVITY", "未找到页面控制器");
        } else {
            this.imagePickerPromise = promise;
            D.A(getModuleScope(), null, null, new AnonymousClass1(currentActivityInstance, this, null), 3);
        }
    }

    public final void startCrop(Uri uri) {
        kotlin.jvm.internal.h.g(uri, "uri");
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            Promise promise = this.imagePickerPromise;
            if (promise != null) {
                promise.reject("NO_ACTIVITY", "未找到页面控制器");
            }
            this.imagePickerPromise = null;
            return;
        }
        UCrop.Options options = new UCrop.Options();
        options.setToolbarColor(0);
        options.setStatusBarColor(0);
        UCrop.of(uri, Uri.fromFile(new File(currentActivityInstance.getExternalFilesDir(null), o.j(System.currentTimeMillis(), "cropped_image_", PictureMimeType.JPG)))).withAspectRatio(1.0f, 1.0f).withMaxResultSize(172, 172).withOptions(options).start(currentActivityInstance);
    }

    public final void takeImage() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(SelectMimeType.SYSTEM_IMAGE);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE});
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance != null) {
            currentActivityInstance.startActivityForResult(intent, 101);
        }
    }
}
