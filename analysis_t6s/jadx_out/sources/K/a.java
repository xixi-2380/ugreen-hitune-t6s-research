package K;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3022b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3021a == aVar.f3021a && Float.compare(this.f3022b, aVar.f3022b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3022b) + (Long.hashCode(this.f3021a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f3021a);
        sb2.append(", dataPoint=");
        return d1.q(sb2, this.f3022b, ')');
    }
}
