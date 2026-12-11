package p209q7;

import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37427a;

    static {
        int[] iArr = new int[RefreshState.values().length];
        f37427a = iArr;
        try {
            iArr[RefreshState.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f37427a[RefreshState.PullUpToLoad.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f37427a[RefreshState.Loading.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f37427a[RefreshState.LoadReleased.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f37427a[RefreshState.ReleaseToLoad.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f37427a[RefreshState.Refreshing.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
