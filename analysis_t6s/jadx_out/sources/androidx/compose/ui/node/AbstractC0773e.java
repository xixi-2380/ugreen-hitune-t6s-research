package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.node.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0773e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0772d f11714a = new C0772d(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Function1 f11715b = null;
    public static final Function1 c;

    static {
        BackwardsCompatNodeKt$onDrawCacheReadsChanged$1 backwardsCompatNodeKt$onDrawCacheReadsChanged$1 = new Function1() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1
            public final void invoke(C0771c c0771c) {
                c0771c.getClass();
                E.s(c0771c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0771c) obj);
                return kotlin.m.f33901a;
            }
        };
        c = new Function1() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0771c) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(C0771c c0771c) {
                c0771c.P0();
            }
        };
    }

    public static final boolean a(C0771c c0771c) {
        m0 m0Var = (m0) E.z(c0771c).f11577z.f11668e;
        kotlin.jvm.internal.h.e(m0Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return m0Var.f11736n;
    }
}
