package com.ugreen.aiaudio.core;

import java.util.List;
import kotlinx.coroutines.C2128q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2128q f27138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f27139b;

    public l(C2128q c2128q, List resources) {
        kotlin.jvm.internal.h.g(resources, "resources");
        this.f27138a = c2128q;
        this.f27139b = resources;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f27138a.equals(lVar.f27138a) && kotlin.jvm.internal.h.b(this.f27139b, lVar.f27139b);
    }

    public final int hashCode() {
        return this.f27139b.hashCode() + (this.f27138a.hashCode() * 31);
    }

    public final String toString() {
        return "Leader(completion=" + this.f27138a + ", resources=" + this.f27139b + ")";
    }
}
