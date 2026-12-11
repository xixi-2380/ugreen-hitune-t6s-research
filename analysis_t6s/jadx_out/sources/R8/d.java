package R8;

import coil.request.i;
import coil.request.j;
import coil.request.p;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import com.turboimage.TurboImageModule;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f4563b;
    public final /* synthetic */ ReadableArray c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Promise f4564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f4565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ReadableArray f4566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Promise f4567g;

    public /* synthetic */ d(Ref$IntRef ref$IntRef, ReadableArray readableArray, Promise promise, Ref$IntRef ref$IntRef2, ReadableArray readableArray2, Promise promise2, int i3) {
        this.f4562a = i3;
        this.f4563b = ref$IntRef;
        this.c = readableArray;
        this.f4564d = promise;
        this.f4565e = ref$IntRef2;
        this.f4566f = readableArray2;
        this.f4567g = promise2;
    }

    @Override // coil.request.i
    public final void a(j jVar) {
        int i3 = this.f4562a;
    }

    @Override // coil.request.i
    public final void b(j jVar, coil.request.e eVar) {
        switch (this.f4562a) {
            case 0:
                TurboImageModule.prefetch$handleRequestCount(this.f4563b, this.c, this.f4564d);
                break;
            default:
                TurboImageModule.prefetch$handleRequestCount(this.f4563b, this.c, this.f4564d);
                break;
        }
    }

    @Override // coil.request.i
    public final void c(j jVar, p pVar) {
        switch (this.f4562a) {
            case 0:
                TurboImageModule.prefetch$handleRequestCount(this.f4565e, this.f4566f, this.f4567g);
                break;
            default:
                TurboImageModule.prefetch$handleRequestCount(this.f4565e, this.f4566f, this.f4567g);
                break;
        }
    }

    private final void d(j jVar) {
    }

    private final void e(j jVar) {
    }
}
