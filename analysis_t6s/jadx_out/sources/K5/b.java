package K5;

import androidx.compose.foundation.text.o;
import com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData$DeviceColor;
import com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData$DeviceStatus;
import com.jmesh.blebase.bluetooth.broadcast.UgProductModel;
import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3063b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final UgBroadcastData$DeviceStatus f3068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3069i;
    public final byte[] j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final UgBroadcastData$DeviceColor f3070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UgProductModel f3071m;

    public b(int i3, int i10, int i11, String macAddress, int i12, boolean z10, boolean z11, UgBroadcastData$DeviceStatus deviceStatus, boolean z12, byte[] bArr, boolean z13, UgBroadcastData$DeviceColor ugBroadcastData$DeviceColor) {
        h.g(macAddress, "macAddress");
        h.g(deviceStatus, "deviceStatus");
        this.f3062a = i3;
        this.f3063b = i10;
        this.c = i11;
        this.f3064d = macAddress;
        this.f3065e = i12;
        this.f3066f = z10;
        this.f3067g = z11;
        this.f3068h = deviceStatus;
        this.f3069i = z12;
        this.j = bArr;
        this.k = z13;
        this.f3070l = ugBroadcastData$DeviceColor;
        UgProductModel.Companion.getClass();
        UgProductModel ugProductModel = (UgProductModel) UgProductModel.ID_TO_MODEL.get(Integer.valueOf(i12));
        this.f3071m = ugProductModel == null ? UgProductModel.UNKNOWN : ugProductModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData");
        b bVar = (b) obj;
        return this.f3062a == bVar.f3062a && h.b(this.f3064d, bVar.f3064d) && Arrays.equals(this.j, bVar.j);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3062a), this.f3064d, Integer.valueOf(Arrays.hashCode(this.j)));
    }

    public final String toString() {
        String string = Arrays.toString(this.j);
        h.f(string, "toString(...)");
        UgProductModel ugProductModel = UgProductModel.UNKNOWN;
        UgProductModel ugProductModel2 = this.f3071m;
        boolean z10 = ugProductModel2 != ugProductModel;
        StringBuilder sbL = androidx.media3.common.d.l(this.f3062a, this.f3063b, "UgBroadcastData(cid=", ", broadcastProtocolVersion=", ", communicationProtocolVersion=");
        o.z(this.c, ", macAddress='", this.f3064d, "', productId=", sbL);
        sbL.append(this.f3065e);
        sbL.append(", requiresEncryption=");
        sbL.append(this.f3066f);
        sbL.append(", supportsCTKD=");
        sbL.append(this.f3067g);
        sbL.append(", deviceStatus=");
        sbL.append(this.f3068h);
        sbL.append(", supportsSPP=");
        sbL.append(this.f3069i);
        sbL.append(", originalBytes=");
        sbL.append(string);
        sbL.append(", isFilterDevice=");
        sbL.append(this.k);
        sbL.append(", deviceColor=");
        sbL.append(this.f3070l);
        sbL.append(", productModel=");
        sbL.append(ugProductModel2);
        sbL.append(", isKnownProduct=");
        sbL.append(z10);
        sbL.append(")");
        return sbL.toString();
    }
}
