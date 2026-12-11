package p085g5;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f30591b;
    public final /* synthetic */ TextInputLayout c;

    public w(EditText editText, TextInputLayout textInputLayout) {
        this.c = textInputLayout;
        this.f30591b = editText;
        this.f30590a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.c;
        textInputLayout.u(!textInputLayout.v1, false);
        if (textInputLayout.k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f21456s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f30591b;
        int lineCount = editText.getLineCount();
        int i3 = this.f30590a;
        if (lineCount != i3) {
            if (lineCount < i3) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                int minimumHeight = editText.getMinimumHeight();
                int i10 = textInputLayout.f21459t0;
                if (minimumHeight != i10) {
                    editText.setMinimumHeight(i10);
                }
            }
            this.f30590a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
    }
}
