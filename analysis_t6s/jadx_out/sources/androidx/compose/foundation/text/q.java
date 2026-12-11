package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9361b;

    public /* synthetic */ q(Object obj, int i3) {
        this.f9360a = i3;
        this.f9361b = obj;
    }

    public final KeyCommand a(KeyEvent keyEvent) {
        int i3 = this.f9360a;
        Object obj = this.f9361b;
        KeyCommand keyCommand = null;
        switch (i3) {
            case 0:
                Function1 function1 = (Function1) obj;
                if (((Boolean) function1.invoke(new J.b(keyEvent))).booleanValue() && keyEvent.isShiftPressed()) {
                    long j = p095h3.d.j(keyEvent.getKeyCode());
                    int i10 = x.f9523y;
                    if (J.a.a(j, x.f9509g)) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) function1.invoke(new J.b(keyEvent))).booleanValue()) {
                    long jD = J.c.D(keyEvent);
                    int i11 = x.f9523y;
                    if (J.a.a(jD, x.f9505b) ? true : J.a.a(jD, x.f9517q)) {
                        return KeyCommand.COPY;
                    }
                    if (J.a.a(jD, x.f9506d)) {
                        return KeyCommand.PASTE;
                    }
                    if (J.a.a(jD, x.f9508f)) {
                        return KeyCommand.CUT;
                    }
                    if (J.a.a(jD, x.f9504a)) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (J.a.a(jD, x.f9507e)) {
                        return KeyCommand.REDO;
                    }
                    if (J.a.a(jD, x.f9509g)) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (keyEvent.isCtrlPressed()) {
                    return null;
                }
                if (keyEvent.isShiftPressed()) {
                    long j2 = p095h3.d.j(keyEvent.getKeyCode());
                    int i12 = x.f9523y;
                    if (J.a.a(j2, x.f9511i)) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (J.a.a(j2, x.j)) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (J.a.a(j2, x.k)) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (J.a.a(j2, x.f9512l)) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (J.a.a(j2, x.f9513m)) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (J.a.a(j2, x.f9514n)) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (J.a.a(j2, x.f9515o)) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (J.a.a(j2, x.f9516p)) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (J.a.a(j2, x.f9517q)) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long j3 = p095h3.d.j(keyEvent.getKeyCode());
                int i13 = x.f9523y;
                if (J.a.a(j3, x.f9511i)) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (J.a.a(j3, x.j)) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (J.a.a(j3, x.k)) {
                    return KeyCommand.UP;
                }
                if (J.a.a(j3, x.f9512l)) {
                    return KeyCommand.DOWN;
                }
                if (J.a.a(j3, x.f9513m)) {
                    return KeyCommand.PAGE_UP;
                }
                if (J.a.a(j3, x.f9514n)) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (J.a.a(j3, x.f9515o)) {
                    return KeyCommand.LINE_START;
                }
                if (J.a.a(j3, x.f9516p)) {
                    return KeyCommand.LINE_END;
                }
                if (J.a.a(j3, x.f9518r)) {
                    return KeyCommand.NEW_LINE;
                }
                if (J.a.a(j3, x.f9519s)) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (J.a.a(j3, x.f9520t)) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (J.a.a(j3, x.f9521u)) {
                    return KeyCommand.PASTE;
                }
                if (J.a.a(j3, x.f9522v)) {
                    return KeyCommand.CUT;
                }
                if (J.a.a(j3, x.w)) {
                    return KeyCommand.COPY;
                }
                if (J.a.a(j3, x.x)) {
                    return KeyCommand.TAB;
                }
                return null;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long j9 = p095h3.d.j(keyEvent.getKeyCode());
                    if (J.a.a(j9, x.f9511i)) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (J.a.a(j9, x.j)) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (J.a.a(j9, x.k)) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (J.a.a(j9, x.f9512l)) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long j10 = p095h3.d.j(keyEvent.getKeyCode());
                    if (J.a.a(j10, x.f9511i)) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (J.a.a(j10, x.j)) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (J.a.a(j10, x.k)) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (J.a.a(j10, x.f9512l)) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (J.a.a(j10, x.c)) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (J.a.a(j10, x.f9520t)) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (J.a.a(j10, x.f9519s)) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (J.a.a(j10, x.f9510h)) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long j11 = p095h3.d.j(keyEvent.getKeyCode());
                    if (J.a.a(j11, x.f9515o)) {
                        keyCommand = KeyCommand.SELECT_LINE_LEFT;
                    } else if (J.a.a(j11, x.f9516p)) {
                        keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long j12 = p095h3.d.j(keyEvent.getKeyCode());
                    if (J.a.a(j12, x.f9519s)) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (J.a.a(j12, x.f9520t)) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? ((q) obj).a(keyEvent) : keyCommand;
        }
    }
}
