package androidx.compose.foundation;

import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.graphics.C0737u;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.foundation.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0535z implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q0 f9725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q0 f9726b;
    public final Q0 c;

    public C0535z(InterfaceC0662b0 interfaceC0662b0, InterfaceC0662b0 interfaceC0662b1, InterfaceC0662b0 interfaceC0662b2) {
        this.f9725a = interfaceC0662b0;
        this.f9726b = interfaceC0662b1;
        this.c = interfaceC0662b2;
    }

    @Override // androidx.compose.foundation.P
    public final void a(androidx.compose.ui.node.D d10) {
        d10.a();
        G.b bVar = d10.f11578a;
        if (((Boolean) this.f9725a.getValue()).booleanValue()) {
            G.e.m0(d10, C0737u.b(0.3f, C0737u.f11260b), 0L, bVar.c(), CropImageView.DEFAULT_ASPECT_RATIO, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
        } else if (((Boolean) this.f9726b.getValue()).booleanValue() || ((Boolean) this.c.getValue()).booleanValue()) {
            G.e.m0(d10, C0737u.b(0.1f, C0737u.f11260b), 0L, bVar.c(), CropImageView.DEFAULT_ASPECT_RATIO, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
        }
    }
}
