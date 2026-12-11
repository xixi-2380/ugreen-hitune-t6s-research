package p085g5;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f30520a;

    public m(n nVar) {
        this.f30520a = nVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        n nVar = this.f30520a;
        l lVar = nVar.f30539v;
        if (nVar.f30536s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = nVar.f30536s;
        if (editText != null) {
            editText.removeTextChangedListener(lVar);
            if (nVar.f30536s.getOnFocusChangeListener() == nVar.b().e()) {
                nVar.f30536s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        nVar.f30536s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(lVar);
        }
        nVar.b().l(nVar.f30536s);
        nVar.j(nVar.b());
    }
}
