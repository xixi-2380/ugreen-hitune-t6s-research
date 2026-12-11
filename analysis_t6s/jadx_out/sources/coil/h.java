package coil;

import android.util.Log;
import com.ugreen.common.dbmigr.j;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2135y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.coroutines.a implements InterfaceC2135y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14310b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(j jVar) {
        C2134x c2134x = C2134x.f35417a;
        this.c = jVar;
        super(c2134x);
    }

    @Override // kotlinx.coroutines.InterfaceC2135y
    public final void F(Throwable exception, kotlin.coroutines.h context) {
        switch (this.f14310b) {
            case 0:
                ((i) this.c).getClass();
                break;
            case 1:
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(exception, "exception");
                j.a((j) this.c, exception);
                break;
            case 2:
                ((Function2) this.c).invoke(context, exception);
                Log.e("SafeCoroutine", "Unhandled coroutine exception: " + exception.getMessage(), exception);
                break;
            default:
                for (InterfaceC2135y interfaceC2135y : (InterfaceC2135y[]) this.c) {
                    interfaceC2135y.F(exception, context);
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(i iVar) {
        C2134x c2134x = C2134x.f35417a;
        this.c = iVar;
        super(c2134x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Function2 function2) {
        C2134x c2134x = C2134x.f35417a;
        this.c = function2;
        super(c2134x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(InterfaceC2135y[] interfaceC2135yArr) {
        C2134x c2134x = C2134x.f35417a;
        this.c = interfaceC2135yArr;
        super(c2134x);
    }
}
