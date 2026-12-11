package com.baidu.location.d;

import android.location.OnNmeaMessageListener;

/* JADX INFO: loaded from: classes.dex */
class h implements OnNmeaMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f16685a;

    public h(g gVar) {
        this.f16685a = gVar;
    }

    @Override // android.location.OnNmeaMessageListener
    public void onNmeaMessage(String str, long j) {
        if (this.f16685a.f16651R != null) {
            this.f16685a.f16651R.sendMessage(this.f16685a.f16651R.obtainMessage(5, str));
        }
    }
}
