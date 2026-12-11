package androidx.appcompat.widget;

import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.ugreen.iot.ui.user.EnvActivity;
import com.ugreen.iot.viewModel.C1640y;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class R0 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7711b;

    public /* synthetic */ R0(Object obj, int i3) {
        this.f7710a = i3;
        this.f7711b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable s10) {
        Function1 function1;
        p051dc.a aVar;
        int i3 = this.f7710a;
        Object obj = this.f7711b;
        switch (i3) {
            case 0:
            case 1:
                break;
            case 2:
                String strValueOf = String.valueOf(s10);
                int i10 = EnvActivity.f28878l;
                ((C1640y) ((EnvActivity) obj).j.getValue()).o(strValueOf);
                break;
            case 3:
                UStateInputView uStateInputView = (UStateInputView) obj;
                boolean z10 = s10 == null || s10.length() == 0;
                boolean z11 = !z10;
                if (uStateInputView.f29853y && z10 && (aVar = uStateInputView.f29831B) != null) {
                    aVar.invoke();
                }
                uStateInputView.f29853y = z11;
                uStateInputView.d();
                if (!uStateInputView.f29854z && (function1 = uStateInputView.f29830A) != null) {
                    function1.invoke(s10);
                    break;
                }
                break;
            default:
                kotlin.jvm.internal.h.g(s10, "s");
                ((Lambda) obj).invoke(s10);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence s10, int i3, int i10, int i11) {
        switch (this.f7710a) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                kotlin.jvm.internal.h.g(s10, "s");
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s10, int i3, int i10, int i11) {
        switch (this.f7710a) {
            case 0:
                AbstractC0319c1 abstractC0319c1 = (AbstractC0319c1) this.f7711b;
                Editable text = abstractC0319c1.f7833p.getText();
                abstractC0319c1.f7825b0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                abstractC0319c1.w(!zIsEmpty);
                int i12 = 8;
                if (abstractC0319c1.f7823W && !abstractC0319c1.f7817P && zIsEmpty) {
                    abstractC0319c1.f7838u.setVisibility(8);
                    i12 = 0;
                }
                abstractC0319c1.w.setVisibility(i12);
                abstractC0319c1.s();
                abstractC0319c1.v();
                if (abstractC0319c1.f7812K != null && !TextUtils.equals(s10, abstractC0319c1.f7824a0)) {
                    Y0 y6 = abstractC0319c1.f7812K;
                    String string = s10.toString();
                    com.swmansion.rnscreens.Z z10 = (com.swmansion.rnscreens.Z) ((com.swmansion.rnscreens.Y) y6).f26121b;
                    z10.j(new com.swmansion.rnscreens.events.e(z10.f26131m, z10.getId(), string, 0));
                }
                abstractC0319c1.f7824a0 = s10.toString();
                break;
            case 1:
                com.ugreen.iot.ui.dialog.i iVar = (com.ugreen.iot.ui.dialog.i) this.f7711b;
                EditText editText = iVar.f28614b;
                Editable text2 = editText != null ? editText.getText() : null;
                String string2 = kotlin.text.q.l1(String.valueOf(text2)).toString();
                int selectionEnd = Selection.getSelectionEnd(text2);
                int length = string2.length();
                int i13 = 0;
                for (int i14 = 0; i14 < length; i14++) {
                    if (' ' <= string2.charAt(i14)) {
                    }
                    i13++;
                    if (i13 > iVar.f28619h) {
                        String strSubstring = string2.substring(0, i14);
                        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                        EditText editText2 = iVar.f28614b;
                        if (editText2 != null) {
                            editText2.setText(strSubstring);
                        }
                        EditText editText3 = iVar.f28614b;
                        Editable text3 = editText3 != null ? editText3.getText() : null;
                        kotlin.jvm.internal.h.d(text3);
                        if (selectionEnd > text3.length()) {
                            selectionEnd = text3.length();
                        }
                        Selection.setSelection(text3, selectionEnd);
                    }
                    break;
                }
                break;
            case 2:
            case 3:
                break;
            default:
                kotlin.jvm.internal.h.g(s10, "s");
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public R0(Function1 function1) {
        this.f7710a = 4;
        this.f7711b = (Lambda) function1;
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void e(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void f(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void g(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void h(int i3, int i10, int i11, CharSequence charSequence) {
    }
}
