package I1;

import com.airbnb.lottie.utils.OffscreenLayer$RenderStrategy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2582a;

    static {
        int[] iArr = new int[OffscreenLayer$RenderStrategy.values().length];
        f2582a = iArr;
        try {
            iArr[OffscreenLayer$RenderStrategy.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2582a[OffscreenLayer$RenderStrategy.SAVE_LAYER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2582a[OffscreenLayer$RenderStrategy.BITMAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2582a[OffscreenLayer$RenderStrategy.RENDER_NODE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
