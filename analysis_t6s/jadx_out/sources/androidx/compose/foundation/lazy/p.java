package androidx.compose.foundation.lazy;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0676f0 f8998b;
    public final C0676f0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f9001f;

    public p(int i3, int i10, int i11) {
        this.f8997a = i11;
        switch (i11) {
            case 1:
                this.f8998b = C0663c.I(i3);
                this.c = C0663c.I(i10);
                this.f9001f = new z(i3, 90, 200);
                break;
            default:
                this.f8998b = C0663c.I(i3);
                this.c = C0663c.I(i10);
                this.f9001f = new z(i3, 30, 100);
                break;
        }
    }

    public final void a(int i3, int i10) {
        switch (this.f8997a) {
            case 0:
                if (i3 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new IllegalArgumentException(d1.o("Index should be non-negative (", i3, ')').toString());
                }
                this.f8998b.l(i3);
                this.f9001f.b(i3);
                this.c.l(i10);
                return;
            default:
                if (i3 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new IllegalArgumentException(d1.o("Index should be non-negative (", i3, ')').toString());
                }
                this.f8998b.l(i3);
                this.f9001f.b(i3);
                this.c.l(i10);
                return;
        }
    }
}
