package p271w8;

import Ne.b;
import Ne.d;
import Ob.g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f38199b = new c(0);
    public static final c c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f38200d = new c(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38201a;

    public /* synthetic */ c(int i3) {
        this.f38201a = i3;
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        switch (this.f38201a) {
            case 0:
                Throwable it = (Throwable) obj;
                h.g(it, "it");
                break;
            case 1:
                byte[] it2 = (byte[]) obj;
                h.g(it2, "it");
                break;
            default:
                Throwable it3 = (Throwable) obj;
                h.g(it3, "it");
                b bVar = d.f3853a;
                bVar.o("Fc#PreviewImpl feat");
                bVar.n(it3, "unknown error", new Object[0]);
                break;
        }
    }
}
