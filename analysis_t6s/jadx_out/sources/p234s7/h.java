package p234s7;

import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37625a;

    static {
        int[] iArr = new int[RefreshState.values().length];
        f37625a = iArr;
        try {
            iArr[RefreshState.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f37625a[RefreshState.PullDownToRefresh.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f37625a[RefreshState.PullUpToLoad.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f37625a[RefreshState.PullDownCanceled.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f37625a[RefreshState.PullUpCanceled.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f37625a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f37625a[RefreshState.ReleaseToLoad.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f37625a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f37625a[RefreshState.RefreshReleased.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f37625a[RefreshState.LoadReleased.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f37625a[RefreshState.Refreshing.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f37625a[RefreshState.Loading.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
