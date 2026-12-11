package G1;

import com.airbnb.lottie.network.FileExtension;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2103a;

    static {
        int[] iArr = new int[FileExtension.values().length];
        f2103a = iArr;
        try {
            iArr[FileExtension.ZIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2103a[FileExtension.GZIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
