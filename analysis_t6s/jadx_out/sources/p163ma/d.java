package p163ma;

import D1.e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f35941b;

    public /* synthetic */ d(i iVar, int i3) {
        this.f35940a = i3;
        this.f35941b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35940a) {
            case 0:
                ((e) this.f35941b.f34681a).H();
                break;
            case 1:
                ((e) this.f35941b.f34681a).getClass();
                break;
            case 2:
                ((e) this.f35941b.f34681a).H();
                break;
            default:
                ((e) this.f35941b.f34681a).I();
                break;
        }
    }
}
