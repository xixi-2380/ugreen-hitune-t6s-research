package androidx.compose.ui.graphics.painter;

import C4.u;
import G.e;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f11255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0738v f11256b;
    public float c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LayoutDirection f11257d = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f11258e = new Function1() { // from class: androidx.compose.ui.graphics.painter.Painter$drawLambda$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((e) obj);
            return m.f33901a;
        }

        public final void invoke(e eVar) {
            this.this$0.d(eVar);
        }
    };

    public abstract void a(float f10);

    public abstract void b(AbstractC0738v abstractC0738v);

    public abstract long c();

    public abstract void d(e eVar);
}
