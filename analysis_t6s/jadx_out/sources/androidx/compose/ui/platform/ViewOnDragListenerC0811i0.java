package androidx.compose.ui.platform;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.C0366b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC0811i0 implements View.OnDragListener, androidx.compose.ui.draganddrop.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.draganddrop.f f11961a = new androidx.compose.ui.draganddrop.f(new Function1() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$rootDragAndDropNode$1
        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.draganddrop.g invoke(androidx.compose.ui.draganddrop.b bVar) {
            return null;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.collection.g f11962b = new androidx.collection.g(0);
    public final DragAndDropModifierOnDragListener$modifier$1 c = new androidx.compose.ui.node.S() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // androidx.compose.ui.node.S
        public final androidx.compose.ui.o a() {
            return this.f11795a.f11961a;
        }

        @Override // androidx.compose.ui.node.S
        public final /* bridge */ /* synthetic */ void b(androidx.compose.ui.o oVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // androidx.compose.ui.node.S
        public final int hashCode() {
            return this.f11795a.f11961a.hashCode();
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        androidx.compose.ui.draganddrop.b bVar = new androidx.compose.ui.draganddrop.b(dragEvent);
        int action = dragEvent.getAction();
        androidx.compose.ui.draganddrop.f fVar = this.f11961a;
        switch (action) {
            case 1:
                boolean zM0 = fVar.M0(bVar);
                androidx.collection.g gVar = this.f11962b;
                gVar.getClass();
                C0366b c0366b = new C0366b(gVar);
                while (c0366b.hasNext()) {
                    ((androidx.compose.ui.draganddrop.f) ((androidx.compose.ui.draganddrop.d) c0366b.next())).T0(bVar);
                }
                return zM0;
            case 2:
                fVar.S0(bVar);
                return false;
            case 3:
                return fVar.O0(bVar);
            case 4:
                fVar.P0(bVar);
                return false;
            case 5:
                fVar.Q0(bVar);
                return false;
            case 6:
                fVar.R0(bVar);
                return false;
            default:
                return false;
        }
    }
}
