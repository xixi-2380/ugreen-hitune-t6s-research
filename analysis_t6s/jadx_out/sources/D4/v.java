package D4;

import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f917b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f918d;

    public v(int i3, int i10, int i11, float f10) {
        this.f916a = i3;
        this.f917b = i10;
        this.c = i11;
        this.f918d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f916a == vVar.f916a && this.f917b == vVar.f917b && this.c == vVar.c && this.f918d == vVar.f918d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f918d) + ((((((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f916a) * 31) + this.f917b) * 31) + this.c) * 31);
    }
}
