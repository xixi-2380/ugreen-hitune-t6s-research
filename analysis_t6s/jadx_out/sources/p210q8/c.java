package p210q8;

import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.model.config.FcDeviceInfo$IcType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f37433b;

    static {
        int[] iArr = new int[FcDeviceInfo$IcType.values().length];
        try {
            iArr[FcDeviceInfo$IcType.IC_8762C.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FcDeviceInfo$IcType.IC_8773.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FcDeviceInfo$IcType.IC_6621.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f37432a = iArr;
        int[] iArr2 = new int[FcDfuManager$DfuMode.values().length];
        try {
            iArr2[FcDfuManager$DfuMode.MODE_8762C.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FcDfuManager$DfuMode.MODE_6621.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[FcDfuManager$DfuMode.MODE_TP_OTA.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        f37433b = iArr2;
    }
}
