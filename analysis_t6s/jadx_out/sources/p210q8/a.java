package p210q8;

import M8.j;
import Ne.b;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import kotlin.jvm.internal.h;
import p019b6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f37429b;

    public /* synthetic */ a(i iVar, int i3) {
        this.f37428a = i3;
        this.f37429b = iVar;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f37428a) {
            case 0:
                i this$0 = this.f37429b;
                h.g(this$0, "this$0");
                this$0.f37451f.onNext(new b(FcDfuManager$DfuState.NONE, -1));
                return;
            case 1:
                i this$1 = this.f37429b;
                h.g(this$1, "this$0");
                this$1.f37451f.onNext(new b(FcDfuManager$DfuState.DFU_SUCCESS, -1));
                return;
            default:
                i this$2 = this.f37429b;
                h.g(this$2, "this$0");
                this$2.c.c(false);
                j jVar = this$2.c.f14163f;
                synchronized (jVar) {
                    d dVar = jVar.f3452t;
                    if (dVar != null) {
                        b bVar = Ne.d.f3853a;
                        bVar.o(jVar.f3443i);
                        bVar.e("reconnect rxBleDevice{%s}", dVar.f13884a.getAddress());
                        jVar.x = false;
                        jVar.e(dVar);
                    }
                    break;
                }
                return;
        }
    }
}
