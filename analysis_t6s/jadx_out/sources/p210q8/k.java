package p210q8;

import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f37458b;

    static {
        int[] iArr = new int[FcDfuManager$DfuMode.values().length];
        try {
            iArr[FcDfuManager$DfuMode.MODE_8762C.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FcDfuManager$DfuMode.MODE_6621.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FcDfuManager$DfuMode.MODE_TP_OTA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f37457a = iArr;
        int[] iArr2 = new int[FcDfuManager$DfuType.values().length];
        try {
            iArr2[FcDfuManager$DfuType.FIRMWARE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FcDfuManager$DfuType.UI.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[FcDfuManager$DfuType.GPS.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[FcDfuManager$DfuType.DIAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[FcDfuManager$DfuType.SPORT.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[FcDfuManager$DfuType.GAME.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        f37458b = iArr2;
    }
}
