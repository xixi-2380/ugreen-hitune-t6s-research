package io.mimi.sdk.core.internal.processing.recommendation.detection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31499a;

    public x(int i3) {
        this.f31499a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f31499a == ((x) obj).f31499a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31499a);
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("UserWithYoB(year="), this.f31499a, ')');
    }
}
