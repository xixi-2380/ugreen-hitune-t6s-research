package M9;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.ugreen.iot.R;
import com.ugreen.qrcode.CaptureActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f3460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CaptureActivity f3461b;

    public a(CaptureActivity captureActivity, AppCompatImageView appCompatImageView) {
        this.f3461b = captureActivity;
        this.f3460a = appCompatImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CaptureActivity captureActivity = this.f3461b;
        boolean z10 = !captureActivity.f29398n;
        captureActivity.f29398n = z10;
        captureActivity.f29388a.f(z10);
        boolean z11 = captureActivity.f29398n;
        AppCompatImageView appCompatImageView = this.f3460a;
        if (z11) {
            appCompatImageView.setImageResource(R.mipmap.icon_light_on);
        } else {
            appCompatImageView.setImageResource(R.mipmap.icon_light_off);
        }
    }
}
