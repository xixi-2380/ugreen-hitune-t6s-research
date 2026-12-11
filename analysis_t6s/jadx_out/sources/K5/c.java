package K5;

import com.ugreen.aiaudio.contract.A0;
import com.ugreen.aiaudio.contract.C1468s0;
import com.ugreen.rnmodule.ear.ai.s;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3073b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ c(Serializable serializable, int i3, int i10) {
        this.f3072a = i10;
        this.c = serializable;
        this.f3073b = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3072a) {
            case 0:
                return String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf((((byte[]) this.c)[((Integer) obj).intValue()] & 255) ^ (this.f3073b & 255))}, 1));
            default:
                AtomicReference atomicReference = (AtomicReference) this.c;
                A0 event = (A0) obj;
                h.g(event, "event");
                if (event.equals(C1468s0.f27094a)) {
                    String str = (String) atomicReference.getAndSet(null);
                    if (str == null) {
                        str = "";
                    }
                    s.a(this.f3073b, str);
                }
                return m.f33901a;
        }
    }
}
