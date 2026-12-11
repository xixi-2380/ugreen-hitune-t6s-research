package w2;

import I1.k;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.core.util.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f38072a = new k(7);

    @Override // androidx.core.util.d
    public final Object acquire() {
        return (ByteBuffer) f38072a.get();
    }

    @Override // androidx.core.util.d
    public final /* bridge */ /* synthetic */ boolean release(Object obj) {
        return true;
    }
}
