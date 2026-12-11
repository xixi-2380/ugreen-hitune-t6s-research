package U1;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.A;
import java.io.File;
import p071f2.f;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5071a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5072b;

    public b(byte[] bArr) {
        f.c(bArr, "Argument must not be null");
        this.f5072b = bArr;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        switch (this.f5071a) {
            case 0:
                return ((byte[]) this.f5072b).length;
            case 1:
                return 1;
            default:
                return n.c((Bitmap) this.f5072b);
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        switch (this.f5071a) {
            case 0:
                return byte[].class;
            case 1:
                return ((File) this.f5072b).getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        switch (this.f5071a) {
            case 0:
                return (byte[]) this.f5072b;
            case 1:
                return (File) this.f5072b;
            default:
                return (Bitmap) this.f5072b;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final void recycle() {
        int i3 = this.f5071a;
    }

    public b(File file) {
        f.c(file, "Argument must not be null");
        this.f5072b = file;
    }

    public b(Bitmap bitmap) {
        this.f5072b = bitmap;
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void e() {
    }
}
