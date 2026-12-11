package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends Nb.x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RxThreadFactory f33060d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));
    public final ThreadFactory c = f33060d;

    @Override // Nb.x
    public final Nb.w b() {
        return new p(this.c);
    }
}
