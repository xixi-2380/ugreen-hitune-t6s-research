package coil.p039size;

import android.view.ViewTreeObserver;
import kotlin.Result;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f14452b;
    public final /* synthetic */ ViewTreeObserver c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2122k f14453d;

    public h(i iVar, ViewTreeObserver viewTreeObserver, C2122k c2122k) {
        this.f14452b = iVar;
        this.c = viewTreeObserver;
        this.f14453d = c2122k;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        i iVar = this.f14452b;
        f fVarA = iVar.a();
        if (fVarA != null) {
            ViewTreeObserver viewTreeObserver = this.c;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                ((e) iVar).f14448a.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.f14451a) {
                this.f14451a = true;
                this.f14453d.resumeWith(Result.m708constructorimpl(fVarA));
            }
        }
        return true;
    }
}
