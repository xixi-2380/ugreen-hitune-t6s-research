package p022b9;

import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lb9/e;", "", "", "ssid", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "password", az.av, "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class e {

    @SerializedName("p")
    private final String password;

    @SerializedName("s")
    private final String ssid;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.b(this.ssid, eVar.ssid) && h.b(this.password, eVar.password);
    }

    public final int hashCode() {
        return this.password.hashCode() + (this.ssid.hashCode() * 31);
    }

    public final String toString() {
        return d.i("LocalWifiInfo(ssid=", this.ssid, ", password=", this.password, ")");
    }
}
