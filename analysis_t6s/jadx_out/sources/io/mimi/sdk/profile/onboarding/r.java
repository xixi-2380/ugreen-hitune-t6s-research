package io.mimi.sdk.profile.onboarding;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31831b;
    public final int c;

    public r(int i3, int i10, int i11) {
        this.f31830a = i3;
        this.f31831b = i10;
        this.c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f31830a == rVar.f31830a && this.f31831b == rVar.f31831b && this.c == rVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f31831b, Integer.hashCode(this.f31830a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("YearOfBirthConfiguration(minYear=");
        sb2.append(this.f31830a);
        sb2.append(", defaultYear=");
        sb2.append(this.f31831b);
        sb2.append(", maxYear=");
        return D0.c.m(sb2, this.c, ')');
    }
}
