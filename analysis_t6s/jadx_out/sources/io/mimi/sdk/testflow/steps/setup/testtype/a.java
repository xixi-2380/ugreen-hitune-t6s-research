package io.mimi.sdk.testflow.steps.setup.testtype;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32450b;
    public final int c;

    public a(int i3, int i10, int i11) {
        this.f32449a = i3;
        this.f32450b = i10;
        this.c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f32449a == aVar.f32449a && this.f32450b == aVar.f32450b && this.c == aVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + o.c(this.f32450b, Integer.hashCode(this.f32449a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Spec(title=");
        sb2.append(this.f32449a);
        sb2.append(", subtitle=");
        sb2.append(this.f32450b);
        sb2.append(", icon=");
        return D0.c.m(sb2, this.c, ')');
    }
}
