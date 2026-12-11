package androidx.compose.ui.text.input;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f12346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f12347b = new AtomicReference(null);

    public x(r rVar) {
        this.f12346a = rVar;
    }

    public final void a() {
        A a2 = (A) this.f12346a;
        a2.getClass();
        a2.a(TextInputServiceAndroid$TextInputCommand.HideKeyboard);
    }

    public final void b() {
        if (((D) this.f12347b.get()) != null) {
            A a2 = (A) this.f12346a;
            a2.getClass();
            a2.a(TextInputServiceAndroid$TextInputCommand.ShowKeyboard);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final D c(w wVar, l lVar, Function1 function1, Function1 function2) {
        r rVar = this.f12346a;
        A a2 = (A) rVar;
        a2.f12280d = true;
        a2.f12283g = wVar;
        a2.f12284h = lVar;
        a2.f12281e = (Lambda) function1;
        a2.f12282f = function2;
        a2.a(TextInputServiceAndroid$TextInputCommand.StartInput);
        D d10 = new D(this, rVar);
        this.f12347b.set(d10);
        return d10;
    }

    public final void d() {
        A a2 = (A) this.f12346a;
        a2.getClass();
        a2.a(TextInputServiceAndroid$TextInputCommand.StartInput);
    }
}
