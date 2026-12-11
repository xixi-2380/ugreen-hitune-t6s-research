package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18258a = "t";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f18259b;

    public void a(s sVar) {
        this.f18259b = sVar;
    }

    public void b(s sVar) {
        this.f18259b = null;
    }

    public void a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i3 = message.arg1;
        if (i3 != 12 && i3 != 101 && i3 != 102) {
            switch (i3) {
            }
        }
        s sVar = this.f18259b;
        if (sVar != null) {
            sVar.a(i3, message.arg2);
        }
    }
}
