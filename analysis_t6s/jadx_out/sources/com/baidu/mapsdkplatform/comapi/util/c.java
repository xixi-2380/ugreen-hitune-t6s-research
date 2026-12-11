package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f18321a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f18322b = -1;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f18323d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f18324a = new c(null);
    }

    public /* synthetic */ c(d dVar) {
        this();
    }

    public boolean c() {
        int i3 = this.c;
        return i3 >= 0 && (i3 & 1024) == 1024;
    }

    public boolean d() {
        int i3 = this.c;
        return i3 >= 0 && (i3 & DataUtil.SIZE_64K) == 65536;
    }

    private c() {
    }

    public static c a() {
        return a.f18324a;
    }

    public boolean b() {
        int i3 = this.c;
        return i3 >= 0 && (i3 & 1) == 1;
    }

    public void a(Context context) {
        this.f18323d = context;
    }

    public void a(int i3) {
        if (i3 == -1 && (i3 = a("ad_key")) == -101) {
            return;
        }
        this.c = i3;
        a("ad_key", i3);
    }

    private int a(String str) {
        if (this.f18323d == null) {
            return -101;
        }
        if (f18322b == -1) {
            f18321a.execute(new d(this, str));
        }
        return f18322b;
    }

    private void a(String str, int i3) {
        if (this.f18323d == null) {
            return;
        }
        f18322b = i3;
        f18321a.execute(new e(this, str, i3));
    }
}
