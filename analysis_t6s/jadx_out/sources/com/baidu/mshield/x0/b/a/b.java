package com.baidu.mshield.x0.b.a;

import android.annotation.TargetApi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(9)
public abstract class b implements a<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18456b;

    public b() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        try {
            return bVar.f18456b - this.f18456b;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public b(int i3) {
        this.f18456b = i3;
    }
}
