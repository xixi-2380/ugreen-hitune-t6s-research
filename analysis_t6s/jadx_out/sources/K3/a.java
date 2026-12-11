package K3;

import com.github.barteksc.pdfviewer.util.FitPolicy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3053a;

    static {
        int[] iArr = new int[FitPolicy.values().length];
        f3053a = iArr;
        try {
            iArr[FitPolicy.HEIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3053a[FitPolicy.BOTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
