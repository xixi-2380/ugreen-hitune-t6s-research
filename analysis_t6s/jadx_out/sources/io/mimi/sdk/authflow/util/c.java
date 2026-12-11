package io.mimi.sdk.authflow.util;

import android.text.Editable;
import android.widget.EditText;
import androidx.appcompat.widget.R0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.Regex;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final void a(final EditText editText) {
        editText.addTextChangedListener(new R0(new Function1() { // from class: io.mimi.sdk.authflow.util.UtilsKt$disallowSpaces$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Editable) obj);
                return m.f33901a;
            }

            public final void invoke(Editable it) {
                h.g(it, "it");
                String string = editText.getText().toString();
                if (q.z0(string, " ", false)) {
                    editText.setText(new Regex("\\s").replace(string, ""));
                    EditText editText2 = editText;
                    editText2.setSelection(editText2.getText().length());
                }
            }
        }));
    }
}
