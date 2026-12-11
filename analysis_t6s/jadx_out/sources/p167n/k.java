package p167n;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f36047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterfaceC1755h f36048b;
    public f c;

    @Override // p167n.u
    public final void b(j jVar, boolean z10) {
        DialogInterfaceC1755h dialogInterfaceC1755h;
        if ((z10 || jVar == this.f36047a) && (dialogInterfaceC1755h = this.f36048b) != null) {
            dialogInterfaceC1755h.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        C c = this.f36047a;
        f fVar = this.c;
        if (fVar.f36021f == null) {
            fVar.f36021f = new e(fVar);
        }
        c.q(fVar.f36021f.getItem(i3), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.b(this.f36047a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        C c = this.f36047a;
        if (i3 == 82 || i3 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f36048b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f36048b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                c.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return c.performShortcut(i3, keyEvent, 0);
    }

    @Override // p167n.u
    public final boolean p(j jVar) {
        return false;
    }
}
