package io.mimi.sdk.profile.cards;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31760a;

    public m(List list) {
        this.f31760a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && kotlin.jvm.internal.h.b(this.f31760a, ((m) obj).f31760a);
    }

    public final int hashCode() {
        return this.f31760a.hashCode();
    }

    public final String toString() {
        return D0.c.o(new StringBuilder("Shown(levels="), this.f31760a, ')');
    }
}
