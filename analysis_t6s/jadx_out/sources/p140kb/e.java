package p140kb;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33813a;

    public e(float f10) {
        this.f33813a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f33813a, ((e) obj).f33813a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33813a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("OutputGainModuleState(gain="), this.f33813a, ')');
    }
}
