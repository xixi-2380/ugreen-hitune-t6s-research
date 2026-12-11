package androidx.compose.foundation.text2.input.internal;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import com.realsil.sdk.dfu.DfuException;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.reflect.x f9612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9613b;
    public final androidx.compose.runtime.collection.d c = new androidx.compose.runtime.collection.d(new Function1[16]);

    public n(com.google.common.reflect.x xVar) {
        this.f9612a = xVar;
    }

    public final void a(Function1 function1) {
        this.f9613b++;
        try {
            this.c.b(function1);
        } finally {
            b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    public final boolean b() {
        int i3 = this.f9613b - 1;
        this.f9613b = i3;
        if (i3 == 0) {
            androidx.compose.runtime.collection.d dVar = this.c;
            if (dVar.k()) {
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$endBatchEditInternal$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((h) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(h hVar) {
                        androidx.compose.runtime.collection.d dVar2 = this.this$0.c;
                        int i10 = dVar2.c;
                        if (i10 > 0) {
                            Object[] objArr = dVar2.f10719a;
                            int i11 = 0;
                            do {
                                ((Function1) objArr[i11]).invoke(hVar);
                                i11++;
                            } while (i11 < i10);
                        }
                    }
                };
                C c = (C) this.f9612a.f22065b;
                androidx.compose.foundation.text2.input.o oVar = c.f9558a;
                androidx.compose.foundation.text2.input.e eVar = c.f9559b;
                TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                androidx.compose.foundation.text2.input.i iVarB = oVar.b();
                oVar.f9713b.f9594b.t();
                function1.invoke(oVar.f9713b);
                h hVar = oVar.f9713b;
                if (((androidx.compose.runtime.collection.d) hVar.f9594b.f5600b).c == 0) {
                    androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
                    if (!androidx.compose.ui.text.A.b(jVar.f9709b, hVar.e()) || !kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, false, textFieldEditUndoBehavior);
                    }
                } else {
                    androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, false, textFieldEditUndoBehavior);
                }
                dVar.f();
            }
        }
        return this.f9613b > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f9613b++;
        return true;
    }

    public final androidx.compose.foundation.text2.input.i c() {
        return ((C) this.f9612a.f22065b).c();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i3) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.c.f();
        this.f9613b = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(final CharSequence charSequence, final int i3) {
        Objects.toString(charSequence);
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$commitText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                AbstractC0529c.c(hVar, String.valueOf(charSequence), i3);
            }
        });
        return true;
    }

    public final void d(int i3) {
        sendKeyEvent(new KeyEvent(0, i3));
        sendKeyEvent(new KeyEvent(1, i3));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(final int i3, final int i10) {
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$deleteSurroundingText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                int i11 = i3;
                int i12 = i10;
                if (i11 < 0 || i12 < 0) {
                    throw new IllegalArgumentException(d1.l(i11, i12, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
                }
                int i13 = hVar.f9595d;
                l lVar = hVar.f9593a;
                int length = i13 + i12;
                if (((i12 ^ length) & (i13 ^ length)) < 0) {
                    length = lVar.length();
                }
                hVar.c(hVar.f9595d, Math.min(length, lVar.length()));
                int i14 = hVar.c;
                int i15 = i14 - i11;
                if (((i11 ^ i14) & (i14 ^ i15)) < 0) {
                    i15 = 0;
                }
                hVar.c(Math.max(0, i15), hVar.c);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int i3, final int i10) {
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$deleteSurroundingTextInCodePoints$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0032  */
            /* JADX WARN: Code duplicated, block: B:27:0x0069  */
            public final void invoke(h hVar) {
                int i11 = i3;
                int i12 = i10;
                if (i11 < 0 || i12 < 0) {
                    throw new IllegalArgumentException(d1.l(i11, i12, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
                }
                int i13 = 0;
                for (int i14 = 0; i14 < i11; i14++) {
                    int i15 = i13 + 1;
                    int i16 = hVar.c;
                    l lVar = hVar.f9593a;
                    if (i16 > i15) {
                        char cCharAt = lVar.charAt((i16 - i15) - 1);
                        char cCharAt2 = lVar.charAt(hVar.c - i15);
                        if (Character.isHighSurrogate(cCharAt) && Character.isLowSurrogate(cCharAt2)) {
                            i13 += 2;
                        } else {
                            i13 = i15;
                        }
                    } else {
                        i13 = i15;
                    }
                    if (i13 == hVar.c) {
                        break;
                    }
                }
                int i17 = 0;
                for (int i18 = 0; i18 < i12; i18++) {
                    int i19 = i17 + 1;
                    int i20 = hVar.f9595d;
                    l lVar2 = hVar.f9593a;
                    if (i20 + i19 < lVar2.length()) {
                        char cCharAt3 = lVar2.charAt((hVar.f9595d + i19) - 1);
                        char cCharAt4 = lVar2.charAt(hVar.f9595d + i19);
                        if (Character.isHighSurrogate(cCharAt3) && Character.isLowSurrogate(cCharAt4)) {
                            i17 += 2;
                        } else {
                            i17 = i19;
                        }
                    } else {
                        i17 = i19;
                    }
                    if (hVar.f9595d + i17 == lVar2.length()) {
                        break;
                    }
                }
                int i21 = hVar.f9595d;
                hVar.c(i21, i17 + i21);
                int i22 = hVar.c;
                hVar.c(i22 - i13, i22);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$finishComposingText$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                hVar.b();
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i3) {
        return TextUtils.getCapsMode(c(), androidx.compose.ui.text.A.f(((androidx.compose.foundation.text2.input.j) c()).f9709b), i3);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i3) {
        Objects.toString(extractedTextRequest);
        androidx.compose.foundation.text2.input.i iVarC = c();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = iVarC;
        extractedText.startOffset = 0;
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarC;
        extractedText.partialEndOffset = jVar.f9708a.length();
        extractedText.partialStartOffset = -1;
        long j = jVar.f9709b;
        extractedText.selectionStart = androidx.compose.ui.text.A.f(j);
        extractedText.selectionEnd = androidx.compose.ui.text.A.e(j);
        extractedText.flags = !kotlin.text.q.A0(iVarC, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i3) {
        if (androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) c()).f9709b)) {
            return null;
        }
        return com.facebook.imagepipeline.nativecode.b.E(c()).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i3, int i10) {
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) c();
        return jVar.f9708a.subSequence(androidx.compose.ui.text.A.e(jVar.f9709b), Math.min(androidx.compose.ui.text.A.e(jVar.f9709b) + i3, jVar.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i3, int i10) {
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) c();
        return jVar.f9708a.subSequence(Math.max(0, androidx.compose.ui.text.A.f(jVar.f9709b) - i3), androidx.compose.ui.text.A.f(jVar.f9709b)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i3) {
        switch (i3) {
            case R.id.selectAll:
                a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$performContextMenuAction$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((h) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(h hVar) {
                        hVar.h(0, ((androidx.compose.foundation.text2.input.j) this.this$0.c()).f9708a.length());
                    }
                });
                break;
            case R.id.cut:
                d(DfuException.ERROR_READ_REMOTE_MAC_ADDR);
                break;
            case R.id.copy:
                d(278);
                break;
            case R.id.paste:
                d(DfuException.ERROR_SEND_COMMAND_FAIL);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0006  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i3) {
        int i10;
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
                    i10 = 1;
                    break;
            }
        } else {
            i10 = 1;
        }
        Function1 function1 = (Function1) this.f9612a.f22066d;
        if (function1 != null) {
            function1.invoke(new androidx.compose.ui.text.input.k(i10));
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i3) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        ((e) this.f9612a.c).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(final int i3, final int i10) {
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$setComposingRegion$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                int i11 = i3;
                int i12 = i10;
                boolean z10 = hVar.f9596e != -1;
                l lVar = hVar.f9593a;
                if (z10) {
                    hVar.b();
                }
                int iP = p000a.a.p(i11, 0, lVar.length());
                int iP2 = p000a.a.p(i12, 0, lVar.length());
                if (iP != iP2) {
                    if (iP < iP2) {
                        hVar.g(iP, iP2);
                    } else {
                        hVar.g(iP2, iP);
                    }
                }
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(final CharSequence charSequence, final int i3) {
        Objects.toString(charSequence);
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$setComposingText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                String strValueOf = String.valueOf(charSequence);
                int i10 = i3;
                int i11 = hVar.f9596e;
                if (i11 != -1) {
                    hVar.f(i11, hVar.f9597f, strValueOf);
                    if (strValueOf.length() > 0) {
                        hVar.g(i11, strValueOf.length() + i11);
                    }
                } else {
                    int i12 = hVar.c;
                    hVar.f(i12, hVar.f9595d, strValueOf);
                    if (strValueOf.length() > 0) {
                        hVar.g(i12, strValueOf.length() + i12);
                    }
                }
                int i13 = hVar.c;
                int i14 = hVar.f9595d;
                int i15 = i13 == i14 ? i14 : -1;
                int iP = p000a.a.p(i10 > 0 ? (i15 + i10) - 1 : (i15 + i10) - strValueOf.length(), 0, hVar.f9593a.length());
                hVar.h(iP, iP);
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(final int i3, final int i10) {
        a(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.StatelessInputConnection$setSelection$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(h hVar) {
                hVar.h(i3, i10);
            }
        });
        return true;
    }
}
