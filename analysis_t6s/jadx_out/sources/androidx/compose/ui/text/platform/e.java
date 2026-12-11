package androidx.compose.ui.text.platform;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.compose.runtime.C0682i0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p268w0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12387a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12388b;
    public final Object c;

    public e(TextView textView, p275x0.c cVar) {
        this.f12388b = new WeakReference(textView);
        this.c = new WeakReference(cVar);
    }

    @Override // p268w0.g
    public void a() {
        switch (this.f12387a) {
            case 0:
                ((Ac.e) this.c).f161b = h.f12392a;
                break;
        }
    }

    @Override // p268w0.g
    public final void b() throws Throwable {
        InputFilter[] filters;
        int length;
        switch (this.f12387a) {
            case 0:
                ((C0682i0) this.f12388b).setValue(Boolean.TRUE);
                ((Ac.e) this.c).f161b = new i(true);
                break;
            default:
                TextView textView = (TextView) ((WeakReference) this.f12388b).get();
                InputFilter inputFilter = (InputFilter) ((WeakReference) this.c).get();
                if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 == inputFilter) {
                            if (textView.isAttachedToWindow()) {
                                CharSequence text = textView.getText();
                                p268w0.i iVarA = p268w0.i.a();
                                if (text == null) {
                                    length = 0;
                                } else {
                                    iVarA.getClass();
                                    length = text.length();
                                }
                                CharSequence charSequenceF = iVarA.f(0, length, text);
                                if (text != charSequenceF) {
                                    int selectionStart = Selection.getSelectionStart(charSequenceF);
                                    int selectionEnd = Selection.getSelectionEnd(charSequenceF);
                                    textView.setText(charSequenceF);
                                    if (charSequenceF instanceof Spannable) {
                                        Spannable spannable = (Spannable) charSequenceF;
                                        if (selectionStart >= 0 && selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                                        } else if (selectionStart >= 0) {
                                            Selection.setSelection(spannable, selectionStart);
                                        } else if (selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionEnd);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public e(C0682i0 c0682i0, Ac.e eVar) {
        this.f12388b = c0682i0;
        this.c = eVar;
    }
}
