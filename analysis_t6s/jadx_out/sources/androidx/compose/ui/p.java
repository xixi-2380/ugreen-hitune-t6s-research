package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface p {
    default p f0(p pVar) {
        return pVar == m.f11532a ? this : new j(this, pVar);
    }

    Object j(Object obj, Function2 function2);

    boolean m(Function1 function1);
}
