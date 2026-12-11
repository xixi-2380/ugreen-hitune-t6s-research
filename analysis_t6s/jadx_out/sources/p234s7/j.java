package p234s7;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import y7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37632b;
    public long c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f37633d = AnimationUtils.currentAnimationTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37634e;

    public j(SmartRefreshLayout smartRefreshLayout, float f10) {
        this.f37634e = smartRefreshLayout;
        this.f37632b = f10;
        this.f37631a = smartRefreshLayout.f25915b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.f37634e;
        g gVar = smartRefreshLayout.f25917b1;
        if (smartRefreshLayout.f25901L1 != this || smartRefreshLayout.f25931i1.isFinishing) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = jCurrentAnimationTimeMillis - this.f37633d;
        float fPow = (float) (Math.pow(0.98f, (jCurrentAnimationTimeMillis - this.c) / (1000.0f / 10)) * ((double) this.f37632b));
        this.f37632b = fPow;
        float f10 = ((j * 1.0f) / 1000.0f) * fPow;
        if (Math.abs(f10) <= 1.0f) {
            smartRefreshLayout.f25901L1 = null;
            return;
        }
        this.f37633d = jCurrentAnimationTimeMillis;
        int i3 = (int) (this.f37631a + f10);
        this.f37631a = i3;
        if (smartRefreshLayout.f25915b * i3 > 0) {
            gVar.d(i3, true);
            smartRefreshLayout.f25956v0.postDelayed(this, 10);
            return;
        }
        smartRefreshLayout.f25901L1 = null;
        gVar.d(0, true);
        View view = smartRefreshLayout.f25952t0.c;
        int i10 = (int) (-this.f37632b);
        float f11 = a.f39364a;
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i10);
        } else if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i10);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i10);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).e(i10);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i10);
        }
        if (!smartRefreshLayout.f25886C1 || f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        smartRefreshLayout.f25886C1 = false;
    }
}
