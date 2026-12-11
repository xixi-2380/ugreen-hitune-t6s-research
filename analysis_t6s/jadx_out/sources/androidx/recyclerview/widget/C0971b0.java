package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0971b0 extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q0 f13454b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0971b0(Q0 q3, Context context, int i3) {
        super(context);
        this.f13453a = i3;
        this.f13454b = q3;
    }

    @Override // androidx.recyclerview.widget.U
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        int i3;
        switch (this.f13453a) {
            case 0:
                i3 = displayMetrics.densityDpi;
                break;
            default:
                i3 = displayMetrics.densityDpi;
                break;
        }
        return 100.0f / i3;
    }

    @Override // androidx.recyclerview.widget.U
    public int calculateTimeForScrolling(int i3) {
        switch (this.f13453a) {
            case 0:
                return Math.min(100, super.calculateTimeForScrolling(i3));
            default:
                return super.calculateTimeForScrolling(i3);
        }
    }

    @Override // androidx.recyclerview.widget.U, androidx.recyclerview.widget.H0
    public final void onTargetFound(View view, I0 i3, F0 f10) {
        switch (this.f13453a) {
            case 0:
                C0973c0 c0973c0 = (C0973c0) this.f13454b;
                int[] iArrCalculateDistanceToFinalSnap = c0973c0.calculateDistanceToFinalSnap(c0973c0.mRecyclerView.getLayoutManager(), view);
                int i10 = iArrCalculateDistanceToFinalSnap[0];
                int i11 = iArrCalculateDistanceToFinalSnap[1];
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
                if (iCalculateTimeForDeceleration > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.mDecelerateInterpolator;
                    f10.f13284a = i10;
                    f10.f13285b = i11;
                    f10.c = iCalculateTimeForDeceleration;
                    f10.f13287e = decelerateInterpolator;
                    f10.f13288f = true;
                }
                break;
            default:
                Q0 q3 = this.f13454b;
                RecyclerView recyclerView = q3.mRecyclerView;
                if (recyclerView != null) {
                    int[] iArrCalculateDistanceToFinalSnap2 = q3.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
                    int i12 = iArrCalculateDistanceToFinalSnap2[0];
                    int i13 = iArrCalculateDistanceToFinalSnap2[1];
                    int iCalculateTimeForDeceleration2 = calculateTimeForDeceleration(Math.max(Math.abs(i12), Math.abs(i13)));
                    if (iCalculateTimeForDeceleration2 > 0) {
                        DecelerateInterpolator decelerateInterpolator2 = this.mDecelerateInterpolator;
                        f10.f13284a = i12;
                        f10.f13285b = i13;
                        f10.c = iCalculateTimeForDeceleration2;
                        f10.f13287e = decelerateInterpolator2;
                        f10.f13288f = true;
                    }
                    break;
                }
                break;
        }
    }
}
