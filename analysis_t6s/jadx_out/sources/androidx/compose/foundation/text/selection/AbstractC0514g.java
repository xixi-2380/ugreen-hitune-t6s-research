package androidx.compose.foundation.text.selection;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0514g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9444a;

    static {
        int[] iArr = new int[CrossStatus.values().length];
        try {
            iArr[CrossStatus.COLLAPSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CrossStatus.NOT_CROSSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CrossStatus.CROSSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f9444a = iArr;
    }
}
