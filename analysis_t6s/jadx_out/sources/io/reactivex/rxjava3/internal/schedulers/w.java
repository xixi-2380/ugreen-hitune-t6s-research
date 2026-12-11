package io.reactivex.rxjava3.internal.schedulers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f33071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33072b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f33073d;

    public w(Runnable runnable, Long l3, int i3) {
        this.f33071a = runnable;
        this.f33072b = l3.longValue();
        this.c = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        w wVar = (w) obj;
        int iCompare = Long.compare(this.f33072b, wVar.f33072b);
        return iCompare == 0 ? Integer.compare(this.c, wVar.c) : iCompare;
    }
}
