package I8;

import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$Position;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2723a;

    static {
        int[] iArr = new int[DialDrawer$Position.values().length];
        f2723a = iArr;
        try {
            iArr[DialDrawer$Position.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2723a[DialDrawer$Position.LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2723a[DialDrawer$Position.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2723a[DialDrawer$Position.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
