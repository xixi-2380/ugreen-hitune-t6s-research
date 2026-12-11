package V9;

import androidx.media3.common.d;
import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5365b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f5366d;

    public a(String str, String str2, int i3, byte[] bArr) {
        this.f5364a = str;
        this.f5365b = str2;
        this.c = i3;
        this.f5366d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return h.b(this.f5364a, ((a) obj).f5364a);
    }

    public final int hashCode() {
        return this.f5364a.hashCode();
    }

    public final String toString() {
        String string = Arrays.toString(this.f5366d);
        StringBuilder sbO = d.o("ScannedDevice(macAddress=", this.f5364a, ", deviceName=", this.f5365b, ", rssi=");
        sbO.append(this.c);
        sbO.append(", broadcastData=");
        sbO.append(string);
        sbO.append(")");
        return sbO.toString();
    }
}
