package com.facebook.react.modules.statusbar;

import G1.b;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f20315b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(Activity activity, int i3, String str) {
        this.f20314a = i3;
        this.f20315b = activity;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0880j0 n6;
        switch (this.f20314a) {
            case 0:
                StatusBarModule.setStyle$lambda$2(this.f20315b, this.c);
                break;
            default:
                Activity activity = this.f20315b;
                View decorView = activity.getWindow().getDecorView();
                h.f(decorView, "getDecorView(...)");
                Window window = activity.getWindow();
                b bVar = new b(decorView);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    n6 = new P0(window, bVar);
                } else if (i3 >= 30) {
                    n6 = new O0(window, bVar);
                } else {
                    n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
                }
                n6.j(this.c.equals("dark"));
                break;
        }
    }
}
