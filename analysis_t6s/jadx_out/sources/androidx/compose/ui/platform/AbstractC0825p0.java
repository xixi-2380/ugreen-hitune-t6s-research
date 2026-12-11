package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0825p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f11982a = new Function1() { // from class: androidx.compose.ui.platform.InspectableValueKt$NoInspectorInfo$1
        public final void invoke(AbstractC0827q0 abstractC0827q0) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            if (obj != null) {
                throw new ClassCastException();
            }
            invoke((AbstractC0827q0) null);
            return kotlin.m.f33901a;
        }
    };

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, Function1 function1, androidx.compose.ui.p pVar2) {
        C0823o0 c0823o0 = new C0823o0(function1);
        return pVar.f0(c0823o0).f0(pVar2).f0(c0823o0.c);
    }
}
