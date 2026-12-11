package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0674e0 f9934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0674e0 f9935b;
    public final C0674e0 c;

    static {
        androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public final L3 invoke(List<Float> list) {
                return new L3(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue());
            }
        }, new Function2() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final List<Float> invoke(androidx.compose.runtime.saveable.l lVar, L3 l3) {
                return kotlin.collections.t.b0(Float.valueOf(l3.f9934a.k()), Float.valueOf(l3.c.k()), Float.valueOf(l3.f9935b.k()));
            }
        });
    }

    public L3(float f10, float f11, float f12) {
        this.f9934a = C0663c.H(f10);
        this.f9935b = C0663c.H(f12);
        this.c = C0663c.H(f11);
    }
}
