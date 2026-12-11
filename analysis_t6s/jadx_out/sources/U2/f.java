package U2;

import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5094a;

    static {
        int[] iArr = new int[ImageRequest$CacheChoice.values().length];
        try {
            iArr[ImageRequest$CacheChoice.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageRequest$CacheChoice.SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ImageRequest$CacheChoice.DYNAMIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5094a = iArr;
    }
}
