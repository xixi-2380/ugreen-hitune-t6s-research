package androidx.compose.animation;

import androidx.compose.animation.core.InterfaceC0394w;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f8115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0394w f8116b;

    /* JADX WARN: Multi-variable type inference failed */
    public O(InterfaceC0394w interfaceC0394w, Function1 function1) {
        this.f8115a = (Lambda) function1;
        this.f8116b = interfaceC0394w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return this.f8115a.equals(o3.f8115a) && this.f8116b.equals(o3.f8116b);
    }

    public final int hashCode() {
        return this.f8116b.hashCode() + (this.f8115a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f8115a + ", animationSpec=" + this.f8116b + ')';
    }
}
