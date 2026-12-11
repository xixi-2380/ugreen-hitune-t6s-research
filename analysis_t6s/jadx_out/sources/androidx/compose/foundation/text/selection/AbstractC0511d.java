package androidx.compose.foundation.text.selection;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0511d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9441a;

    static {
        int[] iArr = new int[HandleReferencePoint.values().length];
        try {
            iArr[HandleReferencePoint.TopLeft.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HandleReferencePoint.TopMiddle.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HandleReferencePoint.TopRight.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f9441a = iArr;
    }
}
