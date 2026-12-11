package V1;

import N1.g;
import N1.h;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.A;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5283a;

    public /* synthetic */ f(int i3) {
        this.f5283a = i3;
    }

    @Override // N1.h
    public final A a(Object obj, int i3, int i10, g gVar) {
        switch (this.f5283a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new d(drawable, 0);
                }
                return null;
            case 1:
                return new U1.b((File) obj);
            default:
                return new U1.b((Bitmap) obj);
        }
    }

    @Override // N1.h
    public final /* bridge */ /* synthetic */ boolean b(Object obj, g gVar) {
        switch (this.f5283a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
