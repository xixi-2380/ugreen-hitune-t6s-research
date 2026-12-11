package S2;

import G1.d;
import android.graphics.Bitmap;
import b3.e;
import kotlin.jvm.internal.h;
import p276x2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ac.e f4647b;

    public a(e eVar, Ac.e closeableReferenceFactory) {
        h.g(closeableReferenceFactory, "closeableReferenceFactory");
        this.f4646a = eVar;
        this.f4647b = closeableReferenceFactory;
    }

    @Override // S2.b
    public final p276x2.b a(int i3, int i10, Bitmap.Config bitmapConfig) {
        h.g(bitmapConfig, "bitmapConfig");
        int iC = p095h3.b.c(i3, i10, bitmapConfig);
        e eVar = this.f4646a;
        Bitmap bitmap = (Bitmap) eVar.mo510get(iC);
        if (bitmap.getAllocationByteCount() < p095h3.b.b(bitmapConfig) * i3 * i10) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i3, i10, bitmapConfig);
        c cVarB = p276x2.b.B(bitmap, eVar, (d) this.f4647b.f161b);
        h.f(cVarB, "create(...)");
        return cVarB;
    }
}
