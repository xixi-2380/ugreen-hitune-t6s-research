package androidx.compose.runtime;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10599a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2122k f10600b;
    public final /* synthetic */ Function1 c;

    public A(Function1 function1, C2122k c2122k) {
        this.f10600b = c2122k;
        this.c = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        int i3 = this.f10599a;
        Function1 function1 = this.c;
        C2122k c2122k = this.f10600b;
        switch (i3) {
            case 0:
                B b10 = B.f10603a;
                try {
                    objM708constructorimpl2 = Result.m708constructorimpl(function1.invoke(Long.valueOf(j)));
                } catch (Throwable th) {
                    objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
                }
                c2122k.resumeWith(objM708constructorimpl2);
                break;
            default:
                try {
                    objM708constructorimpl = Result.m708constructorimpl(function1.invoke(Long.valueOf(j)));
                } catch (Throwable th2) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
                }
                c2122k.resumeWith(objM708constructorimpl);
                break;
        }
    }

    public A(C2122k c2122k, androidx.compose.ui.platform.T t3, Function1 function1) {
        this.f10600b = c2122k;
        this.c = function1;
    }
}
