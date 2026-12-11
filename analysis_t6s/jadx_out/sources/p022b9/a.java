package p022b9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lb9/a;", "", "", TmpConstant.DEVICE_IOTID, "Ljava/lang/String;", "getIotId", "()Ljava/lang/String;", "productKey", "getProductKey", "deviceName", "getDeviceName", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class a {

    @SerializedName("deviceName")
    private final String deviceName;

    @SerializedName(TmpConstant.DEVICE_IOTID)
    private final String iotId;

    @SerializedName("productKey")
    private final String productKey;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.iotId, aVar.iotId) && h.b(this.productKey, aVar.productKey) && h.b(this.deviceName, aVar.deviceName);
    }

    public final int hashCode() {
        return this.deviceName.hashCode() + o.d(this.iotId.hashCode() * 31, 31, this.productKey);
    }

    public final String toString() {
        return d1.p(this.deviceName, ")", d.o("BindSuccess(iotId=", this.iotId, ", productKey=", this.productKey, ", deviceName="));
    }
}
