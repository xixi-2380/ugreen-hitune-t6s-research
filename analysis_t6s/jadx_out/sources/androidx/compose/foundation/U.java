package androidx.compose.foundation;

import android.os.Build;
import androidx.compose.ui.platform.AbstractC0825p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.semantics.u f8384a = new androidx.compose.ui.semantics.u("MagnifierPositionInRoot");

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static androidx.compose.ui.p b(Function1 function1, Function1 function2, f0 f0Var) {
        long j = T.g.c;
        if (a()) {
            return new MagnifierElement(function1, function2, j, f0Var);
        }
        Function1 function3 = AbstractC0825p0.f11982a;
        androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
        return AbstractC0825p0.a(mVar, function3, mVar);
    }
}
