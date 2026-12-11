package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class U extends AbstractC0734q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Shader f11144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11145b = F.f.c;

    @Override // androidx.compose.ui.graphics.AbstractC0734q
    public final void a(float f10, long j, C4.u uVar) {
        Shader shaderB = this.f11144a;
        if (shaderB == null || !F.f.a(this.f11145b, j)) {
            if (F.f.e(j)) {
                shaderB = null;
                this.f11144a = null;
                this.f11145b = F.f.c;
            } else {
                shaderB = b(j);
                this.f11144a = shaderB;
                this.f11145b = j;
            }
        }
        long color = ((long) ((Paint) uVar.f638b).getColor()) << 32;
        long j2 = C0737u.f11260b;
        if (!C0737u.c(color, j2)) {
            uVar.p(j2);
        }
        if (!kotlin.jvm.internal.h.b((Shader) uVar.f640e, shaderB)) {
            uVar.t(shaderB);
        }
        if (((Paint) uVar.f638b).getAlpha() / 255.0f == f10) {
            return;
        }
        uVar.l(f10);
    }

    public abstract Shader b(long j);
}
