package G2;

import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2120a;

    static {
        int[] iArr = new int[AbstractDraweeControllerBuilder$CacheLevel.values().length];
        f2120a = iArr;
        try {
            iArr[AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2120a[AbstractDraweeControllerBuilder$CacheLevel.DISK_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2120a[AbstractDraweeControllerBuilder$CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
