package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.StatFs;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.luck.picture.lib.config.FileSizeUnit;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import com.ugreen.rnmodule.ear.model.LanguagePackDownloadEventData;
import com.ugreen.rnmodule.ear.model.LanguageResourceParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.care.repo.languagepack.f f29579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29580b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.e f29581d = new D1.e(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f29582e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f29583f = new ConcurrentHashMap();

    public x(com.ugreen.care.repo.languagepack.f fVar) {
        this.f29579a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(x xVar, Context context, LanguagePackDetailParams languagePackDetailParams, ContinuationImpl continuationImpl) {
        UGRNAiController$checkStorageSpace$1 uGRNAiController$checkStorageSpace$1;
        Context context2;
        long j;
        long availableBlocksLong;
        xVar.getClass();
        if (continuationImpl instanceof UGRNAiController$checkStorageSpace$1) {
            uGRNAiController$checkStorageSpace$1 = (UGRNAiController$checkStorageSpace$1) continuationImpl;
            int i3 = uGRNAiController$checkStorageSpace$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAiController$checkStorageSpace$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAiController$checkStorageSpace$1 = new UGRNAiController$checkStorageSpace$1(xVar, continuationImpl);
            }
        } else {
            uGRNAiController$checkStorageSpace$1 = new UGRNAiController$checkStorageSpace$1(xVar, continuationImpl);
        }
        Object objE = uGRNAiController$checkStorageSpace$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAiController$checkStorageSpace$1.label;
        boolean z10 = true;
        try {
            if (i10 == 0) {
                kotlin.f.b(objE);
                Iterator<T> it = languagePackDetailParams.getSoftwareDtoList().iterator();
                long fileSize = 0;
                while (it.hasNext()) {
                    fileSize += ((LanguageResourceParams) it.next()).getFileSize();
                }
                com.ugreen.care.repo.languagepack.f fVar = xVar.f29579a;
                String softwarePackageSerialNo = languagePackDetailParams.getSoftwarePackageSerialNo();
                uGRNAiController$checkStorageSpace$1.L$0 = context;
                uGRNAiController$checkStorageSpace$1.J$0 = fileSize;
                uGRNAiController$checkStorageSpace$1.label = 1;
                objE = fVar.e(softwarePackageSerialNo, uGRNAiController$checkStorageSpace$1);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                context2 = context;
                j = fileSize;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = uGRNAiController$checkStorageSpace$1.J$0;
                context2 = (Context) uGRNAiController$checkStorageSpace$1.L$0;
                kotlin.f.b(objE);
            }
            long jLongValue = ((Number) objE).longValue();
            long j2 = j + jLongValue;
            kotlin.jvm.internal.h.g(context2, "context");
            try {
                StatFs statFs = new StatFs(context2.getFilesDir().getAbsolutePath());
                availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            } catch (Exception unused) {
                availableBlocksLong = Long.MAX_VALUE;
            }
            long j3 = (long) (j2 * 1.5d);
            h("Current package size: " + e(j) + ", Downloading packages size: " + e(jLongValue) + ", Total required: " + e(j3) + ", Available: " + e(availableBlocksLong));
            if (j3 >= availableBlocksLong) {
                z10 = false;
            }
        } catch (Exception e10) {
            h("checkStorageSpace error: " + e10.getMessage());
        }
        return Boolean.valueOf(z10);
    }

    public static final p048d9.a b(x xVar, LanguagePackDetailParams languagePackDetailParams) {
        xVar.getClass();
        String softwarePackageSerialNo = languagePackDetailParams.getSoftwarePackageSerialNo();
        String name = languagePackDetailParams.getName();
        List<LanguageResourceParams> softwareDtoList = languagePackDetailParams.getSoftwareDtoList();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(softwareDtoList));
        for (LanguageResourceParams languageResourceParams : softwareDtoList) {
            arrayList.add(new p048d9.b(languageResourceParams.getSoftwareSerialNo(), languageResourceParams.getFileSize(), languageResourceParams.getFileMd5(), languageResourceParams.getETag(), languageResourceParams.getFileUrl(), languageResourceParams.getResourceType(), languageResourceParams.getVersionCode(), 0L, 0));
        }
        return new p048d9.a(name, softwarePackageSerialNo, arrayList, 0, 0, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(x xVar, ContinuationImpl continuationImpl) {
        UGRNAiController$correctDownloadingState$1 uGRNAiController$correctDownloadingState$1;
        xVar.getClass();
        if (continuationImpl instanceof UGRNAiController$correctDownloadingState$1) {
            uGRNAiController$correctDownloadingState$1 = (UGRNAiController$correctDownloadingState$1) continuationImpl;
            int i3 = uGRNAiController$correctDownloadingState$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAiController$correctDownloadingState$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAiController$correctDownloadingState$1 = new UGRNAiController$correctDownloadingState$1(xVar, continuationImpl);
            }
        } else {
            uGRNAiController$correctDownloadingState$1 = new UGRNAiController$correctDownloadingState$1(xVar, continuationImpl);
        }
        Object objC = uGRNAiController$correctDownloadingState$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAiController$correctDownloadingState$1.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            com.ugreen.care.repo.languagepack.f fVar = xVar.f29579a;
            uGRNAiController$correctDownloadingState$1.label = 1;
            objC = fVar.c(uGRNAiController$correctDownloadingState$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objC);
        }
        List list = (List) objC;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xVar.f29581d.T((String) it.next(), p281x9.k.f38444f);
            }
            h("Corrected " + list.size() + " package(s) state from Downloading to Paused");
        }
        return kotlin.m.f33901a;
    }

    public static final void d(x xVar, String str, String str2, int i3, String str3, String str4, p281x9.l lVar, String str5) {
        boolean z10;
        Long l3;
        ReactApplicationContext reactApplicationContext;
        Object objM708constructorimpl;
        xVar.getClass();
        LanguagePackDownloadEventData languagePackDownloadEventData = new LanguagePackDownloadEventData(i3, str, str2, str3, str4, lVar.f38445a);
        Object obj = AbstractC1687a.f29517b;
        synchronized (obj) {
            ReactApplicationContext reactApplicationContext2 = AbstractC1687a.f29518d;
            z10 = false;
            if (reactApplicationContext2 != null && AbstractC1687a.c(reactApplicationContext2)) {
                z10 = true;
            }
        }
        StringBuilder sbO = androidx.media3.common.d.o("sendProgressEvent from [", str5, "]: softwarePackageSerialNo=", str, ", progress=");
        sbO.append(i3);
        sbO.append(" reactContextActive=");
        sbO.append(z10);
        h(sbO.toString());
        synchronized (obj) {
            l3 = AbstractC1687a.c;
            reactApplicationContext = AbstractC1687a.f29518d;
        }
        if (reactApplicationContext == null || l3 == null) {
            boolean z11 = com.ugreen.common.l.f27667a;
            String softwarePackageSerialNo = languagePackDownloadEventData.getSoftwarePackageSerialNo();
            int progress = languagePackDownloadEventData.getProgress();
            int state = languagePackDownloadEventData.getState();
            StringBuilder sbO2 = androidx.media3.common.d.o("drop progress event without react context, from=", str5, ", softwarePackageSerialNo=", softwarePackageSerialNo, ", progress=");
            sbO2.append(progress);
            sbO2.append(", state=");
            sbO2.append(state);
            Log.i("LanguagePackDownloadEventDispatcher", sbO2.toString());
            return;
        }
        long jLongValue = l3.longValue();
        if (!AbstractC1687a.c(reactApplicationContext)) {
            AbstractC1687a.b(jLongValue, "inactive before emit");
            boolean z12 = com.ugreen.common.l.f27667a;
            String softwarePackageSerialNo2 = languagePackDownloadEventData.getSoftwarePackageSerialNo();
            int progress2 = languagePackDownloadEventData.getProgress();
            int state2 = languagePackDownloadEventData.getState();
            StringBuilder sbO3 = androidx.media3.common.d.o("drop progress event because react context inactive, from=", str5, ", softwarePackageSerialNo=", softwarePackageSerialNo2, ", progress=");
            sbO3.append(progress2);
            sbO3.append(", state=");
            sbO3.append(state2);
            Log.i("LanguagePackDownloadEventDispatcher", sbO3.toString());
            return;
        }
        try {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("progress_update", EarMappersKt.toWritableMap(languagePackDownloadEventData));
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            AbstractC1687a.b(jLongValue, "emit failed");
            boolean z13 = com.ugreen.common.l.f27667a;
            String softwarePackageSerialNo3 = languagePackDownloadEventData.getSoftwarePackageSerialNo();
            int progress3 = languagePackDownloadEventData.getProgress();
            int state3 = languagePackDownloadEventData.getState();
            String message = thM711exceptionOrNullimpl.getMessage();
            StringBuilder sbO4 = androidx.media3.common.d.o("emit progress event failed, from=", str5, ", softwarePackageSerialNo=", softwarePackageSerialNo3, ", progress=");
            androidx.media3.common.d.B(sbO4, progress3, ", state=", state3, ", error=");
            sbO4.append(message);
            Log.e("LanguagePackDownloadEventDispatcher", sbO4.toString());
        }
        Result.m715isSuccessimpl(objM708constructorimpl);
    }

    public static String e(long j) {
        if (j < 1024) {
            return j + "B";
        }
        if (j < FileSizeUnit.MB) {
            return ((long) Math.rint(j / 1024.0d)) + "KB";
        }
        if (j < FileSizeUnit.GB) {
            return ((long) Math.rint(j / 1048576.0d)) + "MB";
        }
        return ((long) Math.rint(j / 1.073741824E9d)) + "GB";
    }

    public static void h(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UGRNAiController", str);
    }

    public final Object f(String str, String str2, String str3, Continuation continuation) {
        return D.N(L.f35055b, new UGRNAiController$getLanguagePackList$2(this, str, str2, str3, null), continuation);
    }

    public final boolean g(String userId, String deviceUniqueCode, String softwarePackageSerialNo) {
        kotlin.jvm.internal.h.g(userId, "userId");
        kotlin.jvm.internal.h.g(deviceUniqueCode, "deviceUniqueCode");
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        try {
            h("Pause download package: ".concat(softwarePackageSerialNo));
            D1.e eVar = this.f29581d;
            eVar.getClass();
            ((ConcurrentHashMap) eVar.f802d).put(softwarePackageSerialNo, p281x9.k.f38444f);
            this.f29579a.i(softwarePackageSerialNo);
            return true;
        } catch (Exception e10) {
            h("pauseDownload error: " + e10.getMessage());
            return false;
        }
    }

    public final Object i(ReactApplicationContext reactApplicationContext, kotlinx.coroutines.B b10, String str, String str2, LanguagePackDetailParams languagePackDetailParams, Continuation continuation) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Object systemService = reactApplicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        boolean zHasTransport = false;
        if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            zHasTransport = networkCapabilities.hasTransport(1);
        }
        this.f29580b = zHasTransport;
        return D.N(L.f35055b, new UGRNAiController$startDownload$2(this, languagePackDetailParams, reactApplicationContext, str, str2, b10, null), continuation);
    }
}
