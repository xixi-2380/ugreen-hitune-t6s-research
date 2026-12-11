package com.baidu.xclient.gdid.d;

import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.e.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f19216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f19217b;
    public final /* synthetic */ b c;

    public c(b bVar, Intent intent, Context context) {
        this.c = bVar;
        this.f19216a = intent;
        this.f19217b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Intent intent = this.f19216a;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (b.f19214a.equals(action)) {
                com.baidu.xclient.gdid.c.a().a(false, true);
                return;
            }
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                if (this.c.f19215b) {
                    this.c.f19215b = false;
                } else if (d.a(this.f19217b)) {
                    com.baidu.xclient.gdid.c.a().a(false, false);
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
