package org.apache.commons.lang3.time;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f36471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36472b;

    public i(h hVar, int i3) {
        this.f36471a = hVar;
        this.f36472b = i3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StrategyAndWidth [strategy=");
        sb2.append(this.f36471a);
        sb2.append(", width=");
        return androidx.compose.foundation.text.o.p(sb2, this.f36472b, "]");
    }
}
