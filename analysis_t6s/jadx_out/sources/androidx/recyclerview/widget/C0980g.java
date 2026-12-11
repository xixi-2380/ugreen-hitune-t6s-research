package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0980g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ExecutorC0978f f13463h = new ExecutorC0978f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0972c f13464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f13465b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f13467e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13469g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f13466d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f13468f = Collections.EMPTY_LIST;
    public final ExecutorC0978f c = f13463h;

    public C0980g(C0972c c0972c, X1.b bVar) {
        this.f13464a = c0972c;
        this.f13465b = bVar;
    }

    public final void a(Runnable runnable) {
        Iterator it = this.f13466d.iterator();
        while (it.hasNext()) {
            X x = ((W) it.next()).f13433a;
        }
        runnable.run();
    }
}
