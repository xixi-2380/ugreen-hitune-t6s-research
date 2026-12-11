package R1;

import android.content.res.Resources;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* JADX INFO: renamed from: R1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0248e implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f4392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f4393b;
    public final InterfaceC0249f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4395e;

    public C0248e(Resources.Theme theme, Resources resources, InterfaceC0249f interfaceC0249f, int i3) {
        this.f4392a = theme;
        this.f4393b = resources;
        this.c = interfaceC0249f;
        this.f4394d = i3;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        Object obj = this.f4395e;
        if (obj != null) {
            try {
                this.c.close(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return this.c.b();
    }

    @Override // com.bumptech.glide.load.data.e
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(Priority priority, com.bumptech.glide.load.data.d dVar) {
        try {
            Object objF = this.c.F(this.f4394d, this.f4392a, this.f4393b);
            this.f4395e = objF;
            dVar.f(objF);
        } catch (Resources.NotFoundException e10) {
            dVar.c(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
    }
}
