package p060e5;

import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends f {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f30239B = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final AccessibilityManager f30240A;

    public h(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f30240A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    public final int g() {
        int i3 = this.k;
        if (i3 == -2) {
            return -2;
        }
        return Build.VERSION.SDK_INT >= 29 ? this.f30240A.getRecommendedTimeoutMillis(i3, 3) : i3;
    }
}
