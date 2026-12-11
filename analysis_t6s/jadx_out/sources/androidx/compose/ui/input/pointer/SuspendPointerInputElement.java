package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.S;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/input/pointer/A;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SuspendPointerInputElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11383b;
    public final Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f11384d;

    public SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, Function2 function2, int i3) {
        obj = (i3 & 1) != 0 ? null : obj;
        obj2 = (i3 & 2) != 0 ? null : obj2;
        objArr = (i3 & 4) != 0 ? null : objArr;
        this.f11382a = obj;
        this.f11383b = obj2;
        this.c = objArr;
        this.f11384d = function2;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new A(this.f11384d);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        A a2 = (A) oVar;
        a2.P0();
        a2.f11375n = this.f11384d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        Object[] objArr = suspendPointerInputElement.c;
        if (!kotlin.jvm.internal.h.b(this.f11382a, suspendPointerInputElement.f11382a) || !kotlin.jvm.internal.h.b(this.f11383b, suspendPointerInputElement.f11383b)) {
            return false;
        }
        Object[] objArr2 = this.c;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return true;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        Object obj = this.f11382a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f11383b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.c;
        return iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0);
    }
}
