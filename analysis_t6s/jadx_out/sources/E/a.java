package E;

import android.view.autofill.AutofillManager;
import androidx.compose.ui.platform.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1160b;
    public final AutofillManager c;

    public a(r rVar, g gVar) {
        this.f1159a = rVar;
        this.f1160b = gVar;
        AutofillManager autofillManager = (AutofillManager) rVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.c = autofillManager;
        rVar.setImportantForAutofill(1);
    }
}
