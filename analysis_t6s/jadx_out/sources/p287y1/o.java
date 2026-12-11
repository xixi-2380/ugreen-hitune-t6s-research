package p287y1;

import com.airbnb.lottie.model.content.PolystarShape$Type;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39247a;

    static {
        int[] iArr = new int[PolystarShape$Type.values().length];
        f39247a = iArr;
        try {
            iArr[PolystarShape$Type.STAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f39247a[PolystarShape$Type.POLYGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
