package F1;

import com.airbnb.lottie.model.layer.Layer$MatteType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1596a;

    static {
        int[] iArr = new int[Layer$MatteType.values().length];
        f1596a = iArr;
        try {
            iArr[Layer$MatteType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1596a[Layer$MatteType.INVERT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
