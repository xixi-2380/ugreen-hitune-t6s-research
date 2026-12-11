package F8;

import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1728a;

    static {
        int[] iArr = new int[FcACKTypeInfo.values().length];
        try {
            iArr[FcACKTypeInfo.OTA_UPGRADE_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FcACKTypeInfo.OTA_UPGRADE_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FcACKTypeInfo.OTA_UPGRADE_ING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f1728a = iArr;
    }
}
