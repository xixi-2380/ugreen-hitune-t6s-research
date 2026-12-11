package B2;

import com.facebook.common.util.TriState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f200a;

    static {
        int[] iArr = new int[TriState.values().length];
        f200a = iArr;
        try {
            iArr[TriState.YES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f200a[TriState.NO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f200a[TriState.UNSET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
