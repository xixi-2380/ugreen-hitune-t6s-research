package I1;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.S;
import java.nio.ByteBuffer;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2606a;

    public /* synthetic */ k(int i3) {
        this.f2606a = i3;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f2606a) {
            case 0:
                return new PathMeasure();
            case 1:
                return new Path();
            case 2:
                return new Path();
            case 3:
                return new float[4];
            case 4:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                S s10 = new S(choreographer, com.bumptech.glide.d.u(looperMyLooper));
                return G2.a.H(s10.f11873l, s10);
            case 5:
                return new Random();
            case 6:
                return Boolean.FALSE;
            case 7:
                k kVar = w2.a.f38072a;
                return ByteBuffer.allocate(16384);
            default:
                return new we.c();
        }
    }
}
