package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9486a;

    static {
        int[] iArr = new int[Direction.values().length];
        try {
            iArr[Direction.BEFORE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Direction.ON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Direction.AFTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f9486a = iArr;
    }
}
