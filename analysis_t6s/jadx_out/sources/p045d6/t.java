package p045d6;

import com.polidea.rxandroidble3.NotificationSetupMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30079a;

    static {
        int[] iArr = new int[NotificationSetupMode.values().length];
        f30079a = iArr;
        try {
            iArr[NotificationSetupMode.COMPAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f30079a[NotificationSetupMode.QUICK_SETUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f30079a[NotificationSetupMode.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
