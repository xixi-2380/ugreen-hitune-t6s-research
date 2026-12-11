package io.mimi.sdk.ux.flow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32579a;

    public j(int i3) {
        this.f32579a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f32579a == ((j) obj).f32579a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32579a);
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("Step(idx="), this.f32579a, ')');
    }
}
