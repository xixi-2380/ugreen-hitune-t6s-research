package com.ReactNativeBlobUtil;

import android.os.Bundle;
import android.os.Message;
import android.os.StatFs;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14512b;

    public /* synthetic */ i(Object obj, int i3) {
        this.f14511a = i3;
        this.f14512b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14511a) {
            case 0:
                Callback callback = (Callback) this.f14512b;
                ReactApplicationContext reactApplicationContext = n.f14523b;
                StatFs statFs = new StatFs(reactApplicationContext.getFilesDir().getPath());
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("internal_free", String.valueOf(statFs.getFreeBytes()));
                writableMapCreateMap.putString("internal_total", String.valueOf(statFs.getTotalBytes()));
                File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    StatFs statFs2 = new StatFs(externalFilesDir.getPath());
                    writableMapCreateMap.putString("external_free", String.valueOf(statFs2.getFreeBytes()));
                    writableMapCreateMap.putString("external_total", String.valueOf(statFs2.getTotalBytes()));
                } else {
                    writableMapCreateMap.putString("external_free", "-1");
                    writableMapCreateMap.putString("external_total", "-1");
                }
                callback.invoke(null, writableMapCreateMap);
                break;
            default:
                t tVar = (t) this.f14512b;
                Message messageObtainMessage = tVar.w.obtainMessage();
                Bundle bundle = new Bundle();
                bundle.putLong("downloadManagerId", tVar.k);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.what = 1314;
                tVar.w.sendMessage(messageObtainMessage);
                break;
        }
    }
}
