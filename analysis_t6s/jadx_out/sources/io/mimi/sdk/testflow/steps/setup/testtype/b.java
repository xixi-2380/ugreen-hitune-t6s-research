package io.mimi.sdk.testflow.steps.setup.testtype;

import androidx.compose.foundation.text.o;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32452b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f32453d;

    public b(int[] iArr, int i3, int i10, int i11) {
        this.f32451a = i3;
        this.f32452b = i10;
        this.c = i11;
        this.f32453d = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32451a == bVar.f32451a && this.f32452b == bVar.f32452b && this.c == bVar.c && this.f32453d.equals(bVar.f32453d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f32453d) + o.c(this.c, o.c(this.f32452b, Integer.hashCode(this.f32451a) * 31, 31), 31);
    }

    public final String toString() {
        return "Specs(title=" + this.f32451a + ", subtitle=" + this.f32452b + ", exlainer=" + this.c + ", customViews=" + Arrays.toString(this.f32453d) + ')';
    }
}
