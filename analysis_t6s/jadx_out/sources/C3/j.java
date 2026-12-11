package C3;

import com.facebook.yoga.YogaUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f561a;

    static {
        int[] iArr = new int[YogaUnit.values().length];
        try {
            iArr[YogaUnit.UNDEFINED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[YogaUnit.POINT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[YogaUnit.PERCENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[YogaUnit.AUTO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f561a = iArr;
    }
}
