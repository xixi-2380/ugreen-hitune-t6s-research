package M8;

import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$d;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3415b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3416d;

    public /* synthetic */ a(int i3, Object obj, Object obj2, Object obj3) {
        this.f3414a = i3;
        this.f3415b = obj;
        this.c = obj2;
        this.f3416d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ob.a
    public final void run() throws InterruptedException {
        int i3 = this.f3414a;
        Object obj = this.f3416d;
        Object obj2 = this.c;
        Object obj3 = this.f3415b;
        switch (i3) {
            case 0:
                p019b6.d rxBleDevice = (p019b6.d) obj;
                kotlin.jvm.internal.h.g(rxBleDevice, "$rxBleDevice");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(((j) obj3).f3443i);
                bVar.e("rxPrepare doFinally", new Object[0]);
                p115i8.b bVar2 = (p115i8.b) ((Ref$ObjectRef) obj2).element;
                if (bVar2 != null) {
                    AtomicInteger atomicInteger = j.f3435z;
                    bVar2.b(p195p6.a.d(rxBleDevice));
                }
                break;
            default:
                SpeechAigcFeature$f$d.a((String) obj3, (SpeechAigcFeature) obj2, (Ref$IntRef) obj);
                break;
        }
    }
}
