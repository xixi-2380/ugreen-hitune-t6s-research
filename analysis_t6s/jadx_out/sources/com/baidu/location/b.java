package com.baidu.location;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;

/* JADX INFO: loaded from: classes.dex */
class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LocationClient f16128a;

    public b(LocationClient locationClient) {
        this.f16128a = locationClient;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f16128a.f16101g = new Messenger(iBinder);
        if (this.f16128a.f16101g == null) {
            return;
        }
        this.f16128a.f16099e = true;
        if (this.f16128a.f16086C) {
            this.f16128a.f16102h.obtainMessage(2).sendToTarget();
            return;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 11);
            messageObtain.replyTo = this.f16128a.f16103i;
            messageObtain.setData(this.f16128a.e());
            this.f16128a.f16101g.send(messageObtain);
            this.f16128a.f16099e = true;
            if (this.f16128a.c != null) {
                this.f16128a.f16089F.getClass();
                this.f16128a.f16102h.obtainMessage(4).sendToTarget();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f16128a.f16101g = null;
        this.f16128a.f16099e = false;
    }
}
