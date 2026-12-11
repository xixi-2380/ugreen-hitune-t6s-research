package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f12551d = new c(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f12552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f12553b;
    public c c;

    public c(Runnable runnable, Executor executor) {
        this.f12552a = runnable;
        this.f12553b = executor;
    }
}
