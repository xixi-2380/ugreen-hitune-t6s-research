package p043d3;

import android.graphics.Bitmap;
import androidx.appcompat.widget.d1;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.quick.qt.analytics.pro.az;
import p192p2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.facebook.imagepipeline.request.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30000b;
    public e c;

    public a(int i3) {
        if (!(i3 > 0)) {
            throw new IllegalArgumentException();
        }
        this.f29999a = 2;
        this.f30000b = i3;
    }

    @Override // com.facebook.imagepipeline.request.a, com.facebook.imagepipeline.request.d
    public final p192p2.a getPostprocessorCacheKey() {
        if (this.c == null) {
            this.c = new e(d1.k(this.f29999a, this.f30000b, az.aC, "r"));
        }
        return this.c;
    }

    @Override // com.facebook.imagepipeline.request.a
    public final void process(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.f29999a, this.f30000b);
    }
}
