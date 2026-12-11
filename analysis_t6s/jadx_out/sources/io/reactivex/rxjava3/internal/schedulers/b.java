package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c[] f33028b;
    public long c;

    public b(int i3, ThreadFactory threadFactory) {
        this.f33027a = i3;
        this.f33028b = new c[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            this.f33028b[i10] = new c(threadFactory);
        }
    }

    public final c a() {
        int i3 = this.f33027a;
        if (i3 == 0) {
            return d.f33032g;
        }
        long j = this.c;
        this.c = 1 + j;
        return this.f33028b[(int) (j % ((long) i3))];
    }

    public final void b() {
        for (c cVar : this.f33028b) {
            cVar.dispose();
        }
    }
}
