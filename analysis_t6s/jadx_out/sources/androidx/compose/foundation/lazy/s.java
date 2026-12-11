package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.I;
import java.util.Map;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f9027b;

    public s(int i3) {
        this.f9026a = i3;
        switch (i3) {
            case 1:
                this.f9027b = E.J();
                break;
            case 2:
                this.f9027b = E.J();
                break;
            case 3:
                this.f9027b = E.J();
                break;
            default:
                this.f9027b = E.J();
                break;
        }
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        switch (this.f9026a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f9027b;
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        int i3 = this.f9026a;
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        switch (this.f9026a) {
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        switch (this.f9026a) {
        }
        return 0;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void f() {
    }

    private final void g() {
    }
}
