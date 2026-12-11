package Tb;

import com.quick.qt.analytics.pro.az;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import org.json.JSONStringer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4925a = 0;

    static {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
    }

    public static byte[] a(String str, String str2) {
        try {
            String string = new JSONStringer().object().key(az.bq).value(str).key("data").value(str2).key("ver").value(1L).endObject().toString();
            p169n2.a.b("DataUtils", "target to bt data json ==> " + string);
            return string.getBytes(StandardCharsets.UTF_8);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
