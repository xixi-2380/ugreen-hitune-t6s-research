package com.baidu.mshield;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f18366b;

    public a(Context context, HashMap map) {
        this.f18365a = context;
        this.f18366b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.baidu.mshield.b.c.a.b("===pre isUserAuthPrv===");
        com.baidu.sec.privacy.a.b.a(this.f18365a, "mshield", new b(this));
        com.baidu.mshield.b.a.a.f18367a = "985050001";
        if (MH.initAppkey(this.f18365a)) {
            com.baidu.mshield.utility.b.a(this.f18365a).a();
            String[] strArrB = com.baidu.mshield.utility.a.b(this.f18365a);
            if (strArrB.length == 2) {
                MH.registerSDKReceiver(this.f18365a);
                String str = strArrB[0];
                com.baidu.mshield.b.a.a.f18367a = str;
                com.baidu.mshield.core.a.a(this.f18365a, str, strArrB[1], this.f18366b, 0);
            }
        }
    }
}
