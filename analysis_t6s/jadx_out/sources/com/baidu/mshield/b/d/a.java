package com.baidu.mshield.b.d;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f18371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f18372b;

    public a(Context context, Handler handler) {
        try {
            this.f18372b = context;
            this.f18371a = new b(context, handler);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }

    public String a() {
        return this.f18371a.a();
    }

    public String a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !com.baidu.mshield.b.e.a.c(this.f18372b) ? "" : this.f18371a.a(str, bArr);
        }
        throw new IllegalArgumentException("postToServerForm request null");
    }
}
