package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q3 extends a4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21730b;
    public final /* synthetic */ Synchronized$SynchronizedCollection c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q3(Synchronized$SynchronizedCollection synchronized$SynchronizedCollection, Iterator it, int i3) {
        super(it);
        this.f21730b = i3;
        this.c = synchronized$SynchronizedCollection;
    }

    @Override // com.google.common.collect.a4
    public final Object a(Object obj) {
        switch (this.f21730b) {
            case 0:
                return new C1189b(this, (Map.Entry) obj, 1);
            default:
                return AbstractC1187a2.d((Collection) obj, ((Synchronized$SynchronizedAsMapValues) this.c).mutex);
        }
    }
}
