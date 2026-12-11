package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import com.realsil.sdk.dfu.DfuException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G1.d f12330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12331b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f12332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12335g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12336h = true;

    public s(w wVar, G1.d dVar, boolean z10) {
        this.f12330a = dVar;
        this.f12331b = z10;
        this.f12332d = wVar;
    }

    public final void a(h hVar) {
        this.c++;
        try {
            this.f12335g.add(hVar);
        } finally {
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final boolean b() {
        int i3 = this.c - 1;
        this.c = i3;
        if (i3 == 0) {
            ArrayList arrayList = this.f12335g;
            if (!arrayList.isEmpty()) {
                ((A) this.f12330a.f2105b).f12281e.invoke(kotlin.collections.s.g1(arrayList));
                arrayList.clear();
            }
        }
        return this.c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        this.c++;
        return true;
    }

    public final void c(int i3) {
        sendKeyEvent(new KeyEvent(0, i3));
        sendKeyEvent(new KeyEvent(1, i3));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i3) {
        boolean z10 = this.f12336h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f12335g.clear();
        this.c = 0;
        this.f12336h = false;
        ArrayList arrayList = ((A) this.f12330a.f2105b).f12285i;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (kotlin.jvm.internal.h.b(((WeakReference) arrayList.get(i3)).get(), this)) {
                arrayList.remove(i3);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f12336h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        boolean z10 = this.f12336h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f12336h;
        return z10 ? this.f12331b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i3) {
        boolean z10 = this.f12336h;
        if (z10) {
            a(new C0854a(String.valueOf(charSequence), i3));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i3, int i10) {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        a(new C0859f(i3, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i3, int i10) {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        a(new C0860g(i3, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        a(new j());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i3) {
        w wVar = this.f12332d;
        return TextUtils.getCapsMode(wVar.f12344a.f12237a, androidx.compose.ui.text.A.f(wVar.f12345b), i3);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i3) {
        boolean z10 = (i3 & 1) != 0;
        this.f12334f = z10;
        if (z10) {
            this.f12333e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return J.c.d0(this.f12332d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i3) {
        if (androidx.compose.ui.text.A.c(this.f12332d.f12345b)) {
            return null;
        }
        return R5.a.y(this.f12332d).f12237a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i3, int i10) {
        return R5.a.z(this.f12332d, i3).f12237a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i3, int i10) {
        return R5.a.A(this.f12332d, i3).f12237a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i3) {
        boolean z10 = this.f12336h;
        if (z10) {
            z10 = false;
            switch (i3) {
                case R.id.selectAll:
                    a(new v(0, this.f12332d.f12344a.f12237a.length()));
                    break;
                case R.id.cut:
                    c(DfuException.ERROR_READ_REMOTE_MAC_ADDR);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(DfuException.ERROR_SEND_COMMAND_FAIL);
                    return false;
                default:
                    return false;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i3) {
        int i10;
        boolean z10 = this.f12336h;
        if (z10) {
            z10 = true;
            if (i3 != 0) {
                switch (i3) {
                    case 2:
                        i10 = 2;
                        break;
                    case 3:
                        i10 = 3;
                        break;
                    case 4:
                        i10 = 4;
                        break;
                    case 5:
                        i10 = 6;
                        break;
                    case 6:
                        i10 = 7;
                        break;
                    case 7:
                        i10 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i3);
                        i10 = 1;
                        break;
                }
            } else {
                i10 = 1;
            }
            ((A) this.f12330a.f2105b).f12282f.invoke(new k(i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f12336h;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i3) {
        boolean z10;
        boolean z11;
        boolean z12;
        C0857d c0857d;
        boolean z13 = this.f12336h;
        if (!z13) {
            return z13;
        }
        boolean z14 = false;
        boolean z15 = (i3 & 1) != 0;
        boolean z16 = (i3 & 2) != 0;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            z11 = (i3 & 16) != 0;
            z12 = (i3 & 8) != 0;
            boolean z17 = (i3 & 4) != 0;
            if (i10 >= 34 && (i3 & 32) != 0) {
                z14 = true;
            }
            if (z11 || z12 || z17 || z14) {
                z10 = z14;
                z14 = z17;
            } else {
                if (i10 >= 34) {
                    z10 = true;
                    z14 = true;
                } else {
                    z10 = z14;
                    z14 = true;
                }
                z11 = z14;
            }
            c0857d = ((A) this.f12330a.f2105b).f12286l;
            synchronized (c0857d.c) {
                try {
                    c0857d.f12302f = z11;
                    c0857d.f12303g = z12;
                    c0857d.f12304h = z14;
                    c0857d.f12305i = z10;
                    if (z15) {
                        c0857d.f12301e = true;
                        if (c0857d.j != null) {
                            c0857d.a();
                        }
                    }
                    c0857d.f12300d = z16;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z10 = false;
        z11 = true;
        z12 = z11;
        c0857d = ((A) this.f12330a.f2105b).f12286l;
        synchronized (c0857d.c) {
            c0857d.f12302f = z11;
            c0857d.f12303g = z12;
            c0857d.f12304h = z14;
            c0857d.f12305i = z10;
            if (z15) {
                c0857d.f12301e = true;
                if (c0857d.j != null) {
                    c0857d.a();
                }
            }
            c0857d.f12300d = z16;
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        ((BaseInputConnection) ((A) this.f12330a.f2105b).j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i3, int i10) {
        boolean z10 = this.f12336h;
        if (z10) {
            a(new t(i3, i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i3) {
        boolean z10 = this.f12336h;
        if (z10) {
            a(new u(String.valueOf(charSequence), i3));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i3, int i10) {
        boolean z10 = this.f12336h;
        if (!z10) {
            return z10;
        }
        a(new v(i3, i10));
        return true;
    }
}
