package com.ugreen.iot.ui.fragment.home;

import F9.F;
import androidx.recyclerview.widget.AbstractC1014x0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends AbstractC1014x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28769b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28772f;

    public o(DevicesFragment devicesFragment) {
        this.f28772f = devicesFragment;
        this.f28769b = devicesFragment.k(20);
        this.c = devicesFragment.k(50);
        this.f28770d = devicesFragment.k(100);
    }

    public final void a() {
        float f10;
        int i3 = this.f28768a;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i10 = this.c;
        int i11 = this.f28769b;
        if (i3 <= i11) {
            f10 = 1.0f;
        } else {
            f10 = i3 >= i10 ? 0.0f : 1.0f - ((i3 - i11) / (i10 - i11));
        }
        if (i3 > i10) {
            int i12 = this.f28770d;
            f11 = i3 >= i12 ? 1.0f : (i3 - i10) / (i12 - i10);
        }
        DevicesFragment devicesFragment = this.f28772f;
        DevicesFragment.q(devicesFragment).f1806i.setAlpha(f10);
        DevicesFragment.q(devicesFragment).f1805h.setAlpha(f11);
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrolled(RecyclerView recyclerView, int i3, int i10) {
        DevicesFragment devicesFragment = this.f28772f;
        int i11 = this.f28769b;
        if (i10 > 0) {
            int i12 = this.f28768a + i10;
            this.f28768a = i12;
            if (i12 >= i11) {
                if (!this.f28771e) {
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.e("onScrolledUpByDistance", "onScrolledUpByDistance");
                    p015b1.a aVar = devicesFragment.f28679b;
                    kotlin.jvm.internal.h.d(aVar);
                    ((F) aVar).c.setBackgroundResource(R.mipmap.bg_top_blur);
                }
                this.f28771e = true;
            }
            a();
            return;
        }
        if (i10 < 0) {
            int iMax = Math.max(0, this.f28768a + i10);
            this.f28768a = iMax;
            if (iMax < i11) {
                this.f28771e = false;
                p015b1.a aVar2 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar2);
                ((F) aVar2).c.setBackground(null);
                p015b1.a aVar3 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar3);
                ((F) aVar3).f1806i.setAlpha(1.0f);
                p015b1.a aVar4 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar4);
                ((F) aVar4).f1805h.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            a();
        }
    }
}
