package androidx.compose.material3;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.ugreen.iot.R;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0626s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f10484a = new androidx.compose.runtime.internal.a(-505750804, new Function2() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
            return kotlin.m.f33901a;
        }

        public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
            if ((i3 & 3) == 2) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                    return;
                }
            }
            androidx.compose.ui.graphics.vector.e eVarB = R5.a.f4494b;
            if (eVarB == null) {
                androidx.compose.ui.graphics.vector.d dVar = new androidx.compose.ui.graphics.vector.d("Filled.Close", false);
                EmptyList emptyList = androidx.compose.ui.graphics.vector.v.f11349a;
                androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(C0737u.f11260b);
                Ac.e eVar = new Ac.e(23);
                eVar.G(19.0f, 6.41f);
                eVar.E(17.59f, 5.0f);
                eVar.E(12.0f, 10.59f);
                eVar.E(6.41f, 5.0f);
                eVar.E(5.0f, 6.41f);
                eVar.E(10.59f, 12.0f);
                eVar.E(5.0f, 17.59f);
                eVar.E(6.41f, 19.0f);
                eVar.E(12.0f, 13.41f);
                eVar.E(17.59f, 19.0f);
                eVar.E(19.0f, 17.59f);
                eVar.E(13.41f, 12.0f);
                eVar.v();
                androidx.compose.ui.graphics.vector.d.a(dVar, (ArrayList) eVar.f161b, y6);
                eVarB = dVar.b();
                R5.a.f4494b = eVarB;
            }
            AbstractC0613p1.b(eVarB, AbstractC0581j.L(interfaceC0683j, R.string.m3c_snackbar_dismiss), null, 0L, interfaceC0683j, 0, 12);
        }
    }, false);
}
