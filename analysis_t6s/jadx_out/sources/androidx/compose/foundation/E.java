package androidx.compose.foundation;

import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.platform.C0823o0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FocusableKt$FocusableInNonTouchModeElement$1 f8340a;

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        new C0823o0(AbstractC0825p0.f11982a);
        f8340a = new androidx.compose.ui.node.S() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            @Override // androidx.compose.ui.node.S
            public final androidx.compose.ui.o a() {
                return new C();
            }

            @Override // androidx.compose.ui.node.S
            public final /* bridge */ /* synthetic */ void b(androidx.compose.ui.o oVar) {
            }

            public final boolean equals(Object obj) {
                return this == obj;
            }

            @Override // androidx.compose.ui.node.S
            public final int hashCode() {
                return System.identityHashCode(this);
            }
        };
    }

    public static final androidx.compose.ui.p a(androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.p pVar, boolean z10) {
        return pVar.f0(z10 ? new FocusableElement(mVar).f0(new androidx.compose.ui.node.S() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
            @Override // androidx.compose.ui.node.S
            public final androidx.compose.ui.o a() {
                return new w();
            }

            @Override // androidx.compose.ui.node.S
            public final /* bridge */ /* synthetic */ void b(androidx.compose.ui.o oVar) {
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // androidx.compose.ui.node.S
            public final int hashCode() {
                return 1739042953;
            }
        }) : androidx.compose.ui.m.f11532a);
    }
}
