package U1;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.f;
import com.bumptech.glide.load.data.g;
import com.bumptech.glide.load.data.h;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5070a;

    public /* synthetic */ a(int i3) {
        this.f5070a = i3;
    }

    @Override // com.bumptech.glide.load.data.f
    public final g a(Object obj) {
        switch (this.f5070a) {
            case 0:
                return new G1.b((ByteBuffer) obj, 12);
            case 1:
                return new h(obj);
            default:
                return new h((ParcelFileDescriptor) obj);
        }
    }

    @Override // com.bumptech.glide.load.data.f
    public final Class b() {
        switch (this.f5070a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }
}
