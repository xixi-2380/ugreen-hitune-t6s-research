package com.baidu.mshield.x6.e.a;

import android.annotation.TargetApi;
import com.baidu.mshield.x6.e.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(9)
public abstract class a implements e<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18566d;

    public a() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        try {
            return aVar.f18566d - this.f18566d;
        } catch (Throwable th) {
            f.a(th);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public a(int i3) {
        this.f18566d = i3;
    }
}
