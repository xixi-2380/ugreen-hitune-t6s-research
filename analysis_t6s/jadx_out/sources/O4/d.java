package O4;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends O3.a {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f3888d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CarouselLayoutManager carouselLayoutManager, int i3) {
        super(1, 1);
        this.c = i3;
        switch (i3) {
            case 1:
                this.f3888d = carouselLayoutManager;
                super(0, 1);
                break;
            default:
                this.f3888d = carouselLayoutManager;
                break;
        }
    }

    @Override // O3.a
    public final int c() {
        switch (this.c) {
            case 0:
                return this.f3888d.getHeight();
            default:
                CarouselLayoutManager carouselLayoutManager = this.f3888d;
                return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
        }
    }

    @Override // O3.a
    public final int d() {
        switch (this.c) {
            case 0:
                return this.f3888d.getPaddingLeft();
            default:
                return 0;
        }
    }

    @Override // O3.a
    public final int f() {
        switch (this.c) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f3888d;
                return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
            default:
                return this.f3888d.getWidth();
        }
    }

    @Override // O3.a
    public final int g() {
        switch (this.c) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f3888d;
                if (carouselLayoutManager.e()) {
                    return carouselLayoutManager.getWidth();
                }
                return 0;
        }
    }

    @Override // O3.a
    public final int i() {
        switch (this.c) {
            case 0:
                return 0;
            default:
                return this.f3888d.getPaddingTop();
        }
    }
}
