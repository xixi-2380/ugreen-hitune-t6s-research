package androidx.compose.ui.input.pointer;

import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11442a = new h(EmptyList.INSTANCE, null);

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, Object obj, Function2 function2) {
        return pVar.f0(new SuspendPointerInputElement(obj, null, null, function2, 6));
    }
}
