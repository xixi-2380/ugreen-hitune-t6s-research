package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f7504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f7505b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f7509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RunnableC0310m f7510h;

    public w(InterfaceExecutorC0307j executor, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(executor, "executor");
        this.f7504a = executor;
        this.f7505b = aVar;
        this.c = new Object();
        this.f7509g = new ArrayList();
        this.f7510h = new RunnableC0310m(this, 4);
    }

    public final void a() {
        synchronized (this.c) {
            try {
                this.f7508f = true;
                Iterator it = this.f7509g.iterator();
                while (it.hasNext()) {
                    ((p051dc.a) it.next()).invoke();
                }
                this.f7509g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        int i3;
        synchronized (this.c) {
            if (!this.f7508f && (i3 = this.f7506d) > 0) {
                int i10 = i3 - 1;
                this.f7506d = i10;
                if (!this.f7507e && i10 == 0) {
                    this.f7507e = true;
                    this.f7504a.execute(this.f7510h);
                }
            }
        }
    }
}
