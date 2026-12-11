package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.database.Cursor;
import android.os.Handler;
import android.os.Message;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f14532a;

    public p(t tVar) {
        this.f14532a = tVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        t tVar = this.f14532a;
        String str = tVar.f14542b;
        if (message.what == 1314 && message.getData().getLong("downloadManagerId") == tVar.k) {
            DownloadManager downloadManager = (DownloadManager) n.f14523b.getApplicationContext().getSystemService("download");
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(tVar.k);
            Cursor cursorQuery = downloadManager.query(query);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                long j = cursorQuery.getInt(cursorQuery.getColumnIndex("bytes_so_far"));
                long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("total_size"));
                cursorQuery.close();
                HashMap map = t.f14540z;
                o oVar = !map.containsKey(str) ? null : (o) map.get(str);
                float f10 = j2 > 0 ? j / j2 : CropImageView.DEFAULT_ASPECT_RATIO;
                if (oVar != null && oVar.a(f10)) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("taskId", String.valueOf(str));
                    writableMapCreateMap.putString("written", String.valueOf(j));
                    writableMapCreateMap.putString("total", String.valueOf(j2));
                    writableMapCreateMap.putString("chunk", "");
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) n.f14523b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
                }
                if (j2 == j) {
                    tVar.f14559v.cancel(true);
                }
            }
        }
        return true;
    }
}
