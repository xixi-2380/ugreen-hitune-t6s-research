package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import android.os.StatFs;
import androidx.appcompat.widget.d1;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.luck.picture.lib.config.FileSizeUnit;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.ear.model.CancelDownloadTaskData;
import com.ugreen.rnmodule.ear.model.DownloadBusinessType;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.NativeDownloadEventData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.care.repo.download.c f29585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DeviceEventManagerModule.RCTDeviceEventEmitter f29586b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f29587d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f29588e = new ConcurrentHashMap();

    public z(com.ugreen.care.repo.download.c cVar) {
        this.f29585a = cVar;
    }

    public static final boolean a(z zVar, Context context, DownloadBusinessType downloadBusinessType) {
        long availableBlocksLong;
        zVar.getClass();
        if (y.f29584a[downloadBusinessType.ordinal()] != 1) {
            return true;
        }
        try {
            kotlin.jvm.internal.h.g(context, "context");
            try {
                StatFs statFs = new StatFs(context.getFilesDir().getAbsolutePath());
                availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            } catch (Exception unused) {
                availableBlocksLong = Long.MAX_VALUE;
            }
            f("White noise download storage check, available: " + e(availableBlocksLong) + ", required greater than: " + e(524288000L));
            return availableBlocksLong > 524288000;
        } catch (Exception e10) {
            f("checkWhiteNoiseStorageSpace error: " + e10.getMessage());
            return true;
        }
    }

    public static final void b(z zVar, String str, long j, long j2, p281x9.l lVar, String str2) {
        zVar.getClass();
        NativeDownloadEventData nativeDownloadEventData = new NativeDownloadEventData(str, j, j2, lVar.f38445a);
        boolean z10 = zVar.f29586b == null;
        StringBuilder sbO = androidx.media3.common.d.o("sendProgressEvent from [", str2, "]: requestId=", str, ", contentLength=");
        sbO.append(j);
        d1.C(sbO, ", bytesWritten=", j2, " eventEmitter=");
        sbO.append(z10);
        f(sbO.toString());
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = zVar.f29586b;
        if (rCTDeviceEventEmitter != null) {
            rCTDeviceEventEmitter.emit("downloadProgress", EarMappersKt.toWritableMap(nativeDownloadEventData));
        }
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

    public static void f(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UGRNDownloadController", str);
    }

    public final CancelDownloadTaskData c(String str) {
        ConcurrentHashMap concurrentHashMap = this.f29588e;
        String str2 = (String) concurrentHashMap.get(str);
        if (str2 == null) {
            str2 = "";
        }
        try {
            f("cancelDownload: ".concat(str));
            com.ugreen.care.repo.download.c cVar = this.f29585a;
            if (!kotlin.text.q.N0(str)) {
                ((com.ugreen.care.repo.download.b) cVar.f27518a.getValue()).getClass();
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("CommonDownloadManager", "cancel download: ".concat(str));
                com.ugreen.download.a aVar = com.ugreen.download.a.f28198a;
                com.ugreen.download.a.c(str, true);
            }
            concurrentHashMap.remove(str);
            return new CancelDownloadTaskData(true, str2);
        } catch (Exception e10) {
            f("cancelDownload error: " + e10.getMessage());
            return new CancelDownloadTaskData(false, str2);
        }
    }

    public final Object d(ReactApplicationContext reactApplicationContext, kotlinx.coroutines.B b10, String str, String str2, String str3, String str4, DownloadBusinessType downloadBusinessType, Continuation continuation) {
        return D.N(L.f35055b, new UGRNDownloadController$downloadFile$2(this, reactApplicationContext, downloadBusinessType, str, str2, str3, str4, b10, null), continuation);
    }
}
