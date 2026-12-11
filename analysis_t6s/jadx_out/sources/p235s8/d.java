package p235s8;

import A8.a;
import Ne.b;
import Ob.g;
import Ob.i;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements g, i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f37638b = new d(0);
    public static final d c = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f37639d = new d(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f37640e = new d(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f37641f = new d(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f37642g = new d(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f37643h = new d(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f37644i = new d(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37645a;

    public /* synthetic */ d(int i3) {
        this.f37645a = i3;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f37645a) {
            case 0:
                Throwable it = (Throwable) obj;
                h.g(it, "it");
                b bVar = Ne.d.f3853a;
                bVar.o("Fc#OpusFeature");
                bVar.n(it, "failed to sendReplyInfo", new Object[0]);
                break;
            case 1:
                Throwable it2 = (Throwable) obj;
                h.g(it2, "it");
                b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#OpusFeature");
                bVar2.m(it2);
                break;
            case 2:
            default:
                Throwable it3 = (Throwable) obj;
                h.g(it3, "it");
                b bVar3 = Ne.d.f3853a;
                bVar3.o("gomore");
                bVar3.f(it3);
                break;
            case 3:
                h.g((m) obj, "it");
                b bVar4 = Ne.d.f3853a;
                bVar4.o("Fc#ConfigFeature");
                bVar4.e("refresh success", new Object[0]);
                break;
            case 4:
                Throwable it4 = (Throwable) obj;
                h.g(it4, "it");
                b bVar5 = Ne.d.f3853a;
                bVar5.o("Fc#ConfigFeature");
                bVar5.n(it4, "refresh failed", new Object[0]);
                break;
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f37645a) {
            case 2:
                a it = (a) obj;
                h.g(it, "it");
                return it.f135a == 10001;
            case 3:
            case 4:
            default:
                return ((Number) obj).byteValue() == 17;
            case 5:
                a it2 = (a) obj;
                h.g(it2, "it");
                return it2.f135a == 41;
            case 6:
                a it3 = (a) obj;
                h.g(it3, "it");
                return it3.f135a < 10000;
        }
    }
}
