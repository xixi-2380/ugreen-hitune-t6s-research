package F8;

import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
    public static FcACKTypeInfo a(int i3) {
        for (FcACKTypeInfo fcACKTypeInfo : FcACKTypeInfo.values()) {
            if (fcACKTypeInfo.getValue() == i3) {
                if (fcACKTypeInfo == null) {
                    return FcACKTypeInfo.OTA_ACK_OTHER_ERROR;
                }
                return fcACKTypeInfo;
            }
        }
        fcACKTypeInfo = null;
        if (fcACKTypeInfo == null) {
            return FcACKTypeInfo.OTA_ACK_OTHER_ERROR;
        }
        return fcACKTypeInfo;
    }
}
