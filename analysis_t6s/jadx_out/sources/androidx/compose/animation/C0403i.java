package androidx.compose.animation;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.animation.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0403i implements androidx.compose.ui.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8280a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0403i) && this.f8280a == ((C0403i) obj).f8280a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8280a);
    }

    public final String toString() {
        return d1.u(new StringBuilder("ChildData(isTarget="), this.f8280a, ')');
    }
}
