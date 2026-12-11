package Sc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4713a;

    public final boolean isEmpty() {
        return this.f4713a.a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4713a.iterator();
    }
}
