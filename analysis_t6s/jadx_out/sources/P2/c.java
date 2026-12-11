package P2;

import com.facebook.fresco.ui.common.ImageLoadStatus;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4006a;

    static {
        int[] iArr = new int[ImageLoadStatus.values().length];
        try {
            iArr[ImageLoadStatus.REQUESTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageLoadStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ImageLoadStatus.INTERMEDIATE_AVAILABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ImageLoadStatus.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ImageLoadStatus.RELEASED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f4006a = iArr;
    }
}
