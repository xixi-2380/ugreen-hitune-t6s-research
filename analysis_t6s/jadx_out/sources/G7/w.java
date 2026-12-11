package G7;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2293b;
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f2294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2295e;

    public /* synthetic */ w() {
        this(0.0d, 0.0d, 0.0d, 0.0d, -1.0d);
    }

    public final WritableMap a() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("tiltX", this.f2292a);
        writableMapCreateMap.putDouble("tiltY", this.f2293b);
        writableMapCreateMap.putDouble("altitudeAngle", this.c);
        writableMapCreateMap.putDouble("azimuthAngle", this.f2294d);
        writableMapCreateMap.putDouble("pressure", this.f2295e);
        return writableMapCreateMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Double.compare(this.f2292a, wVar.f2292a) == 0 && Double.compare(this.f2293b, wVar.f2293b) == 0 && Double.compare(this.c, wVar.c) == 0 && Double.compare(this.f2294d, wVar.f2294d) == 0 && Double.compare(this.f2295e, wVar.f2295e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f2295e) + ((Double.hashCode(this.f2294d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.f2293b) + (Double.hashCode(this.f2292a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StylusData(tiltX=" + this.f2292a + ", tiltY=" + this.f2293b + ", altitudeAngle=" + this.c + ", azimuthAngle=" + this.f2294d + ", pressure=" + this.f2295e + ")";
    }

    public w(double d10, double d11, double d12, double d13, double d14) {
        this.f2292a = d10;
        this.f2293b = d11;
        this.c = d12;
        this.f2294d = d13;
        this.f2295e = d14;
    }
}
