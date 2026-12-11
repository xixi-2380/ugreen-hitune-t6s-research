package R1;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.C1042d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements s, Y1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f4431a;

    public /* synthetic */ y(Resources resources) {
        this.f4431a = resources;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new C0245b(this.f4431a, xVar.a(Uri.class, AssetFileDescriptor.class));
    }

    @Override // Y1.a
    public com.bumptech.glide.load.engine.A i(com.bumptech.glide.load.engine.A a2, N1.g gVar) {
        if (a2 == null) {
            return null;
        }
        return new C1042d(this.f4431a, a2);
    }
}
