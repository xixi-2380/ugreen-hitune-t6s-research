package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z1.p f11404b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11405d;

    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    public h(List list, Z1.p pVar) {
        this.f11403a = list;
        this.f11404b = pVar;
        MotionEvent motionEvent = pVar != null ? (MotionEvent) ((X1.b) pVar.f6473d).c : null;
        int i3 = 0;
        this.c = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = pVar != null ? (MotionEvent) ((X1.b) pVar.f6473d).c : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = pVar != null ? (MotionEvent) ((X1.b) pVar.f6473d).c : null;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i3 = 1;
            } else if (actionMasked == 1) {
                i3 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i3 = 1;
                        break;
                    case 6:
                        i3 = 2;
                        break;
                    case 7:
                        i3 = 3;
                        break;
                    case 8:
                        i3 = 6;
                        break;
                    case 9:
                        i3 = 4;
                        break;
                    case 10:
                        i3 = 5;
                        break;
                }
            } else {
                i3 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i3 < size) {
                    o oVar = (o) list.get(i3);
                    if (m.c(oVar)) {
                        i3 = 2;
                    } else if (m.a(oVar)) {
                        i3 = 1;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = 3;
                }
            }
        }
        this.f11405d = i3;
    }
}
