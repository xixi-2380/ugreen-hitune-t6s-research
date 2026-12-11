package androidx.compose.ui.platform;

import android.view.ActionMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActionMode f11862b;
    public final He.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextToolbarStatus f11863d;

    public P(r rVar) {
        this.f11861a = rVar;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m335invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m335invoke() {
                this.this$0.f11862b = null;
            }
        };
        He.d dVar = new He.d();
        dVar.f2552a = aVar;
        dVar.f2553b = F.d.f1554e;
        dVar.c = null;
        dVar.f2554d = null;
        dVar.f2555e = null;
        dVar.f2556f = null;
        this.c = dVar;
        this.f11863d = TextToolbarStatus.Hidden;
    }

    @Override // androidx.compose.ui.platform.J0
    public final void a(F.d dVar, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3, p051dc.a aVar4) {
        He.d dVar2 = this.c;
        dVar2.f2553b = dVar;
        dVar2.c = aVar;
        dVar2.f2555e = aVar3;
        dVar2.f2554d = aVar2;
        dVar2.f2556f = aVar4;
        ActionMode actionMode = this.f11862b;
        if (actionMode != null) {
            actionMode.invalidate();
            return;
        }
        this.f11863d = TextToolbarStatus.Shown;
        this.f11862b = K0.f11847a.b(this.f11861a, new M.a(dVar2), 1);
    }

    @Override // androidx.compose.ui.platform.J0
    public final TextToolbarStatus getStatus() {
        return this.f11863d;
    }

    @Override // androidx.compose.ui.platform.J0
    public final void hide() {
        this.f11863d = TextToolbarStatus.Hidden;
        ActionMode actionMode = this.f11862b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f11862b = null;
    }
}
