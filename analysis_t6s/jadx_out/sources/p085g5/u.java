package p085g5;

import J7.b;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f30580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f30581g;

    public u(n nVar, int i3) {
        super(nVar);
        this.f30579e = R.drawable.design_password_eye;
        this.f30581g = new b(this, 18);
        if (i3 != 0) {
            this.f30579e = i3;
        }
    }

    @Override // p085g5.o
    public final void b() {
        p();
    }

    @Override // p085g5.o
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // p085g5.o
    public final int d() {
        return this.f30579e;
    }

    @Override // p085g5.o
    public final View.OnClickListener f() {
        return this.f30581g;
    }

    @Override // p085g5.o
    public final boolean j() {
        return true;
    }

    @Override // p085g5.o
    public final boolean k() {
        EditText editText = this.f30580f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p085g5.o
    public final void l(EditText editText) {
        this.f30580f = editText;
        p();
    }

    @Override // p085g5.o
    public final void q() {
        EditText editText = this.f30580f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f30580f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p085g5.o
    public final void r() {
        EditText editText = this.f30580f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
