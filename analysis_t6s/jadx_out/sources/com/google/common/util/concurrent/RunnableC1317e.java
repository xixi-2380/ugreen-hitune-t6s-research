package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC1317e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1327o f22094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f22095b;

    public RunnableC1317e(AbstractC1327o abstractC1327o, N n6) {
        this.f22094a = abstractC1327o;
        this.f22095b = n6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f22094a.f22107a != this) {
            return;
        }
        if (AbstractC1327o.f22105f.b(this.f22094a, this, AbstractC1327o.h(this.f22095b))) {
            AbstractC1327o.d(this.f22094a, false);
        }
    }
}
