package com.baidu.location.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f16188a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f16189b;
    private int c = -1;

    public static d a() {
        d dVar;
        synchronized (f16188a) {
            try {
                if (f16189b == null) {
                    f16189b = new d();
                }
                dVar = f16189b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public void b() {
        this.c = -1;
    }

    public void a(int i3, int i10, String str) {
        if (i10 != this.c) {
            this.c = i10;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i3);
            bundle.putInt("diagtype", i10);
            bundle.putByteArray("diagmessage", str.getBytes());
            b.a().a(bundle, 303);
        }
    }
}
