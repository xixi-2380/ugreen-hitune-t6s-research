package C3;

import com.facebook.yoga.YogaEdge;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f560a;

    static {
        int[] iArr = new int[YogaEdge.values().length];
        f560a = iArr;
        try {
            iArr[YogaEdge.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f560a[YogaEdge.TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f560a[YogaEdge.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f560a[YogaEdge.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f560a[YogaEdge.START.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f560a[YogaEdge.END.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
