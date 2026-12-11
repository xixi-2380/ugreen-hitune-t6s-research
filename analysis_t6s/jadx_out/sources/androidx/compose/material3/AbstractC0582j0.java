package androidx.compose.material3;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0582j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f10296a = new androidx.compose.runtime.internal.a(-927355320, new Function2() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-1$1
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
            D.f9836a.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 196608, 31, 0L, interfaceC0683j, null, null);
        }
    }, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f10297b = new androidx.compose.runtime.internal.a(923568898, new p051dc.o() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-2$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((X2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            return kotlin.m.f33901a;
        }

        public final void invoke(X2 x8, InterfaceC0683j interfaceC0683j, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= ((C0691n) interfaceC0683j).f(x8) ? 4 : 2;
            }
            if ((i3 & 19) == 18) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                    return;
                }
            }
            AbstractC0581j.o(x8, null, null, interfaceC0683j, i3 & 14, 6);
        }
    }, false);
}
