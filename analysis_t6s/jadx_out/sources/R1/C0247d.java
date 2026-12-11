package R1;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: R1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0247d implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4391b;

    public /* synthetic */ C0247d(Object obj, int i3) {
        this.f4390a = i3;
        this.f4391b = obj;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        int i3 = this.f4390a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f4390a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f4391b.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i3 = this.f4390a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final DataSource d() {
        switch (this.f4390a) {
            case 0:
                break;
        }
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(Priority priority, com.bumptech.glide.load.data.d dVar) {
        switch (this.f4390a) {
            case 0:
                try {
                    dVar.f(p071f2.a.a((File) this.f4391b));
                } catch (IOException e10) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
                    }
                    dVar.c(e10);
                    return;
                }
                break;
            default:
                dVar.f(this.f4391b);
                break;
        }
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
