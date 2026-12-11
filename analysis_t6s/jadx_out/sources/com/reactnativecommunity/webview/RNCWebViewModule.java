package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@ReactModule(name = NativeRNCWebViewModuleSpec.NAME)
public class RNCWebViewModule extends NativeRNCWebViewModuleSpec {
    private final q mRNCWebViewModuleImpl;

    public RNCWebViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mRNCWebViewModuleImpl = new q(reactApplicationContext);
    }

    public void downloadFile(String str) {
        this.mRNCWebViewModuleImpl.b(str);
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeRNCWebViewModuleSpec.NAME;
    }

    public boolean grantFileDownloaderPermissions(String str, String str2) {
        q qVar = this.mRNCWebViewModuleImpl;
        ReactApplicationContext reactApplicationContext = qVar.f25199a;
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (Build.VERSION.SDK_INT > 28) {
            return true;
        }
        boolean z10 = T4.c.a(currentActivity, PermissionConfig.WRITE_EXTERNAL_STORAGE) == 0;
        if (z10) {
            return z10;
        }
        ComponentCallbacks2 currentActivity2 = reactApplicationContext.getCurrentActivity();
        if (currentActivity2 == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (!(currentActivity2 instanceof PermissionAwareActivity)) {
            throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
        }
        ((PermissionAwareActivity) currentActivity2).requestPermissions(new String[]{PermissionConfig.WRITE_EXTERNAL_STORAGE}, 1, new com.ugreen.unisdk.h6magic.jl.operate.c(qVar, str, str2, 22, false));
        return z10;
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec
    public void isFileUploadSupported(Promise promise) {
        this.mRNCWebViewModuleImpl.getClass();
        promise.resolve(Boolean.TRUE);
    }

    public void setDownloadRequest(DownloadManager.Request request) {
        this.mRNCWebViewModuleImpl.f25200b = request;
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec
    public void shouldStartLoadWithLockIdentifier(boolean z10, double d10) {
        AtomicReference atomicReference;
        this.mRNCWebViewModuleImpl.getClass();
        p pVar = q.f25198g;
        Double dValueOf = Double.valueOf(d10);
        synchronized (pVar) {
            atomicReference = (AtomicReference) pVar.f25197b.get(dValueOf);
        }
        if (atomicReference != null) {
            synchronized (atomicReference) {
                try {
                    atomicReference.set(z10 ? RNCWebViewModuleImpl$ShouldOverrideUrlLoadingLock$ShouldOverrideCallbackState.DO_NOT_OVERRIDE : RNCWebViewModuleImpl$ShouldOverrideUrlLoadingLock$ShouldOverrideCallbackState.SHOULD_OVERRIDE);
                    atomicReference.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void startPhotoPickerIntent(ValueCallback<Uri> valueCallback, String str) {
        String mimeTypeFromExtension;
        Intent intentF;
        Intent intentG;
        q qVar = this.mRNCWebViewModuleImpl;
        qVar.c = valueCallback;
        Activity currentActivity = qVar.f25199a.getCurrentActivity();
        String mimeTypeFromExtension2 = str.isEmpty() ? RNCWebViewModuleImpl$MimeType.DEFAULT.value : str;
        if (str.matches("\\.\\w+")) {
            String strReplace = str.replace(".", "");
            mimeTypeFromExtension2 = strReplace != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strReplace) : null;
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(mimeTypeFromExtension2);
        Intent intentCreateChooser = Intent.createChooser(intent, "");
        ArrayList arrayList = new ArrayList();
        if (str.matches("\\.\\w+")) {
            String strReplace2 = str.replace(".", "");
            mimeTypeFromExtension = strReplace2 != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strReplace2) : null;
        } else {
            mimeTypeFromExtension = str;
        }
        if ((mimeTypeFromExtension.isEmpty() || mimeTypeFromExtension.toLowerCase().contains(RNCWebViewModuleImpl$MimeType.IMAGE.value)) && (intentF = qVar.f()) != null) {
            arrayList.add(intentF);
        }
        if (str.matches("\\.\\w+")) {
            String strReplace3 = str.replace(".", "");
            str = strReplace3 != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strReplace3) : null;
        }
        if ((str.isEmpty() || str.toLowerCase().contains(RNCWebViewModuleImpl$MimeType.VIDEO.value)) && (intentG = qVar.g()) != null) {
            arrayList.add(intentG);
        }
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        if (intentCreateChooser.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentCreateChooser, 3);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
    }

    public boolean startPhotoPickerIntent(ValueCallback<Uri[]> valueCallback, String[] strArr, boolean z10, boolean z11) {
        Intent intentG;
        q qVar = this.mRNCWebViewModuleImpl;
        qVar.f25201d = valueCallback;
        ReactApplicationContext reactApplicationContext = qVar.f25199a;
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Activity currentActivity2 = reactApplicationContext.getCurrentActivity();
        Intent intentF = null;
        try {
            if (!Arrays.asList(currentActivity2.getPackageManager().getPackageInfo(currentActivity2.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA") || T4.c.a(currentActivity2, "android.permission.CAMERA") == 0) {
                String[] strArrC = q.c(strArr);
                RNCWebViewModuleImpl$MimeType rNCWebViewModuleImpl$MimeType = RNCWebViewModuleImpl$MimeType.DEFAULT;
                if ((q.a(rNCWebViewModuleImpl$MimeType.value, strArrC).booleanValue() || q.a(RNCWebViewModuleImpl$MimeType.IMAGE.value, strArrC).booleanValue()) && (intentF = qVar.f()) != null) {
                    arrayList.add(intentF);
                }
                String[] strArrC2 = q.c(strArr);
                if ((q.a(rNCWebViewModuleImpl$MimeType.value, strArrC2).booleanValue() || q.a(RNCWebViewModuleImpl$MimeType.VIDEO.value, strArrC2).booleanValue()) && (intentG = qVar.g()) != null) {
                    arrayList.add(intentG);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Intent intent = new Intent("android.intent.action.CHOOSER");
        if (!z11) {
            Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
            intent2.addCategory("android.intent.category.OPENABLE");
            intent2.setType(RNCWebViewModuleImpl$MimeType.DEFAULT.value);
            intent2.putExtra("android.intent.extra.MIME_TYPES", q.c(strArr));
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", z10);
            intent.putExtra("android.intent.extra.INTENT", intent2);
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intentF = intent;
        }
        if (intentF == null) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Camera permission");
        } else if (intentF.resolveActivity(currentActivity.getPackageManager()) == null) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        } else {
            currentActivity.startActivityForResult(intentF, 1);
        }
        return true;
    }
}
