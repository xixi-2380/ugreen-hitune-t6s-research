package coil.util;

import coil.p039size.Scale;
import coil.transform.PixelOpacity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14454a;

    static {
        int[] iArr = new int[PixelOpacity.values().length];
        try {
            iArr[PixelOpacity.UNCHANGED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PixelOpacity.TRANSLUCENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PixelOpacity.OPAQUE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[Scale.values().length];
        try {
            iArr2[Scale.FILL.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[Scale.FIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f14454a = iArr2;
    }
}
