package com.tencent.bugly.proguard;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Thread f26358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26359b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f26361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f26362f;

    public Z(Thread thread, int i3, String str, String str2, String str3, Map map) {
        this.f26358a = thread;
        this.f26359b = i3;
        this.c = str;
        this.f26360d = str2;
        this.f26361e = str3;
        this.f26362f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (au.f26537a == null) {
                al.e("[ExtraCrashManager] Extra crash manager has not been initialized.", new Object[0]);
            } else {
                au.a(au.f26537a, this.f26358a, this.f26359b, this.c, this.f26360d, this.f26361e, this.f26362f);
            }
        } catch (Throwable th) {
            if (!al.b(th)) {
                th.printStackTrace();
            }
            al.e("[ExtraCrashManager] Crash error %s %s %s", this.c, this.f26360d, this.f26361e);
        }
    }
}
