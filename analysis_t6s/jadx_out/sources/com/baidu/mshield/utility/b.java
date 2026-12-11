package com.baidu.mshield.utility;

import android.content.Context;
import android.os.Message;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Lock f18437a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f18438b = null;
    public com.baidu.mshield.rp.e.a c;

    public b(Context context) {
        this.c = new com.baidu.mshield.rp.e.a(context);
    }

    public static b a(Context context) {
        b bVar = f18438b;
        if (bVar != null) {
            return bVar;
        }
        try {
            f18437a.lock();
            if (f18438b == null) {
                f18438b = new b(context);
            }
            return f18438b;
        } finally {
            f18437a.unlock();
        }
    }

    public void b() {
        Message message = new Message();
        message.what = 2;
        this.c.a(message);
    }

    public void c() {
        Message message = new Message();
        message.what = 8;
        this.c.a(message);
    }

    public void d() {
        Message message = new Message();
        message.what = 6;
        this.c.a(message);
    }

    public void e() {
        Message message = new Message();
        message.what = 9;
        this.c.a(message);
    }

    public void a() {
        this.c.a();
    }

    public void a(boolean z10) {
        this.c.a(z10);
    }

    public void a(com.baidu.mshield.rp.c.a aVar) {
        Message message = new Message();
        message.what = 1;
        message.obj = aVar;
        this.c.a(message);
    }

    public void a(com.baidu.mshield.rp.a.a aVar) {
        Message message = new Message();
        message.what = 3;
        message.obj = aVar;
        this.c.a(message);
    }

    public void a(String str) {
        Message message = new Message();
        message.what = 11;
        message.obj = str;
        this.c.a(message);
    }
}
