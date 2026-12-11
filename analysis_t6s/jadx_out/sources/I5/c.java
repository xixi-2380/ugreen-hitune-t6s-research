package I5;

import com.jmesh.blebase.exception.BleException;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.text.q;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends L5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f2665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f2666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f2668h;

    public c(Function1 function1, p pVar, String str, String str2) {
        this.f2665e = function1;
        this.f2666f = pVar;
        this.f2667g = str;
        this.f2668h = str2;
    }

    public final void c(BleException bleException) {
        String str;
        String description = bleException.getDescription();
        if (description == null || !q.z0(description, "characteristic not support", true)) {
            String description2 = bleException.getDescription();
            if (description2 == null || !q.z0(description2, "gatt or characteristic", true)) {
                String description3 = bleException.getDescription();
                if (description3 == null || !q.z0(description3, "setCharacteristicNotification", true)) {
                    String description4 = bleException.getDescription();
                    if (description4 == null || !q.z0(description4, "descriptor equals null", true)) {
                        String description5 = bleException.getDescription();
                        if (description5 != null && q.z0(description5, "writeDescriptor", true)) {
                            str = "cccd_write_rejected";
                        } else if (bleException.getCode() == 100) {
                            str = "timeout";
                        } else {
                            str = bleException.getCode() == 101 ? "gatt_error" : "unknown";
                        }
                    } else {
                        str = "cccd_missing";
                    }
                } else {
                    str = "notification_registration_rejected";
                }
            } else {
                str = "gatt_or_characteristic_missing";
            }
        } else {
            str = "characteristic_missing_or_unsupported";
        }
        HashMap map = f.f2672a;
        String simpleName = bleException.getClass().getSimpleName();
        Integer numValueOf = Integer.valueOf(bleException.getCode());
        StringBuilder sbO = androidx.media3.common.d.o("setBLENotify failed reason=", str, ",errorType=", simpleName, ",errorCode=");
        sbO.append(numValueOf);
        f.g(sbO.toString());
        this.f2665e.invoke(Boolean.FALSE);
    }
}
