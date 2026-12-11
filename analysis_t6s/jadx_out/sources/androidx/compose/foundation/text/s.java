package androidx.compose.foundation.text;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final KeyCommand a(KeyEvent keyEvent) {
        KeyCommand keyCommand = null;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long j = p095h3.d.j(keyEvent.getKeyCode());
            if (J.a.a(j, x.f9511i)) {
                keyCommand = KeyCommand.SELECT_LINE_LEFT;
            } else if (J.a.a(j, x.j)) {
                keyCommand = KeyCommand.SELECT_LINE_RIGHT;
            } else if (J.a.a(j, x.k)) {
                keyCommand = KeyCommand.SELECT_HOME;
            } else if (J.a.a(j, x.f9512l)) {
                keyCommand = KeyCommand.SELECT_END;
            }
        } else if (keyEvent.isAltPressed()) {
            long j2 = p095h3.d.j(keyEvent.getKeyCode());
            if (J.a.a(j2, x.f9511i)) {
                keyCommand = KeyCommand.LINE_LEFT;
            } else if (J.a.a(j2, x.j)) {
                keyCommand = KeyCommand.LINE_RIGHT;
            } else if (J.a.a(j2, x.k)) {
                keyCommand = KeyCommand.HOME;
            } else if (J.a.a(j2, x.f9512l)) {
                keyCommand = KeyCommand.END;
            }
        }
        return keyCommand == null ? r.f9362a.a(keyEvent) : keyCommand;
    }
}
