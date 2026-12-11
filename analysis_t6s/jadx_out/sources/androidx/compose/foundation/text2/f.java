package androidx.compose.foundation.text2;

import D4.k;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.m;
import androidx.compose.ui.p;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X1.b f9538a = new X1.b(new SecureTextFieldController$passwordRevealFilter$1(this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f9539b = new k(this, 8);
    public final p c = AbstractC0716a.u(m.f11532a, new Function1() { // from class: androidx.compose.foundation.text2.SecureTextFieldController$focusChangeModifier$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((t) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(t tVar) {
            if (tVar.isFocused()) {
                return;
            }
            this.this$0.f9538a.K(-1);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f9540d = l.a(Integer.MAX_VALUE, 6, null);

    public f(kotlinx.coroutines.internal.e eVar) {
        D.A(eVar, null, null, new SecureTextFieldController$1(this, null), 3);
    }
}
