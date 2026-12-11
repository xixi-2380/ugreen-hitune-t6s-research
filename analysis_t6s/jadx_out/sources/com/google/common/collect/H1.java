package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class H1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f21673b;

    public /* synthetic */ H1(Iterator it, int i3) {
        this.f21672a = i3;
        this.f21673b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21672a) {
            case 0:
                break;
        }
        return this.f21673b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21672a) {
            case 0:
                return this.f21673b.next();
            default:
                Map.Entry entry = (Map.Entry) this.f21673b.next();
                entry.getClass();
                return new J2(entry);
        }
    }
}
