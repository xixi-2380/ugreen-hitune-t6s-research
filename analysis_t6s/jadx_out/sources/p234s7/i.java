package p234s7;

import android.os.Handler;
import android.view.animation.AnimationUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import y7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37627b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f37629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37630f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37626a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f37628d = CropImageView.DEFAULT_ASPECT_RATIO;
    public long c = AnimationUtils.currentAnimationTimeMillis();

    public i(float f10, int i3, SmartRefreshLayout smartRefreshLayout) {
        this.f37630f = smartRefreshLayout;
        this.f37629e = f10;
        this.f37627b = i3;
        Handler handler = smartRefreshLayout.f25956v0;
        g gVar = smartRefreshLayout.f25917b1;
        handler.postDelayed(this, 10);
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
            gVar.g(RefreshState.PullDownToRefresh);
        } else {
            gVar.g(RefreshState.PullUpToLoad);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.f37630f;
        g gVar = smartRefreshLayout.f25917b1;
        if (smartRefreshLayout.f25901L1 != this || smartRefreshLayout.f25931i1.isFinishing) {
            return;
        }
        int iAbs = Math.abs(smartRefreshLayout.f25915b);
        int i3 = this.f37627b;
        if (iAbs < Math.abs(i3)) {
            double d10 = this.f37629e;
            int i10 = this.f37626a + 1;
            this.f37626a = i10;
            this.f37629e = (float) (Math.pow(0.949999988079071d, i10 * 2) * d10);
        } else if (i3 != 0) {
            double d11 = this.f37629e;
            int i11 = this.f37626a + 1;
            this.f37626a = i11;
            this.f37629e = (float) (Math.pow(0.44999998807907104d, i11 * 2) * d11);
        } else {
            double d12 = this.f37629e;
            int i12 = this.f37626a + 1;
            this.f37626a = i12;
            this.f37629e = (float) (Math.pow(0.8500000238418579d, i12 * 2) * d12);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f10 = this.f37629e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
        if (Math.abs(f10) >= 1.0f) {
            this.c = jCurrentAnimationTimeMillis;
            float f11 = this.f37628d + f10;
            this.f37628d = f11;
            smartRefreshLayout.p(f11);
            smartRefreshLayout.f25956v0.postDelayed(this, 10);
            return;
        }
        RefreshState refreshState = smartRefreshLayout.f25933k1;
        boolean z10 = refreshState.isDragging;
        if (z10 && refreshState.isHeader) {
            gVar.g(RefreshState.PullDownCanceled);
        } else if (z10 && refreshState.isFooter) {
            gVar.g(RefreshState.PullUpCanceled);
        }
        smartRefreshLayout.f25901L1 = null;
        if (Math.abs(smartRefreshLayout.f25915b) >= Math.abs(i3)) {
            smartRefreshLayout.g(i3, 0, smartRefreshLayout.f25959z, Math.min(Math.max((int) (Math.abs(smartRefreshLayout.f25915b - i3) / a.f39364a), 30), 100) * 10);
        }
    }
}
