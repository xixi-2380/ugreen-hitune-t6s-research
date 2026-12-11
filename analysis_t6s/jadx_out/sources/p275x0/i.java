package p275x0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f38358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f38359b;
    public boolean c = true;

    public i(EditText editText) {
        this.f38358a = editText;
    }

    public static void a(EditText editText, int i3) {
        int length;
        if (i3 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            p268w0.i iVarA = p268w0.i.a();
            if (editableText == null) {
                length = 0;
            } else {
                iVarA.getClass();
                length = editableText.length();
            }
            iVarA.f(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i10, int i11) throws Throwable {
        EditText editText = this.f38358a;
        if (!editText.isInEditMode() && this.c && p268w0.i.c() && i10 <= i11 && (charSequence instanceof Spannable)) {
            int iB = p268w0.i.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    p268w0.i.a().f(i3, i11 + i3, (Spannable) charSequence);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            p268w0.i iVarA = p268w0.i.a();
            if (this.f38359b == null) {
                this.f38359b = new h(editText);
            }
            iVarA.g(this.f38359b);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
    }
}
