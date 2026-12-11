package p275x0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import androidx.compose.ui.text.platform.e;
import p268w0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f38348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f38349b;

    public c(TextView textView) {
        this.f38348a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i3, int i10, Spanned spanned, int i11, int i12) {
        TextView textView = this.f38348a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = i.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i12 == 0 && i11 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i3 != 0 || i10 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i3, i10);
                }
                return i.a().f(0, charSequence.length(), charSequence);
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        i iVarA = i.a();
        if (this.f38349b == null) {
            this.f38349b = new e(textView, this);
        }
        iVarA.g(this.f38349b);
        return charSequence;
    }
}
