package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f16013a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LBSAuthManager lBSAuthManager, Looper looper) {
        super(looper);
        this.f16013a = lBSAuthManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        b.a("handleMessage !!");
        if (message.what == 0) {
            this.f16013a.a((JSONObject) message.obj);
        }
        LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.f15992f.get(message.getData().getString("listenerKey"));
        b.a("handleMessage listener = " + lBSAuthManagerListener);
        if (lBSAuthManagerListener != null) {
            lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
        }
    }
}
