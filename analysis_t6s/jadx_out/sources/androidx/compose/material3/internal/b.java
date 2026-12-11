package androidx.compose.material3.internal;

import androidx.compose.ui.layout.H;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f10278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutDirection f10279b;

    public b(g gVar, LayoutDirection layoutDirection) {
        this.f10278a = gVar;
        this.f10279b = layoutDirection;
    }

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        this.f10278a.f10286n = this.f10279b;
        return j.S(0, 0, E.J(), new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1$1
            public final void invoke(U u3) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return m.f33901a;
            }
        });
    }
}
