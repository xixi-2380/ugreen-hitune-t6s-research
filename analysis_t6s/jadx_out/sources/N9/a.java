package N9;

import android.os.AsyncTask;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import com.ugreen.qrcode.CaptureActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3804b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f3803a = i3;
        this.f3804b = obj;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object... objArr) {
        int i3 = this.f3803a;
        Object obj = this.f3804b;
        switch (i3) {
            case 0:
                try {
                    Thread.sleep(2000L);
                    break;
                } catch (InterruptedException unused) {
                }
                ((b) obj).b();
                break;
            default:
                try {
                    Thread.sleep(300000L);
                    Log.i(az.aF, "Finishing activity due to inactivity");
                    ((CaptureActivity) ((E4.c) obj).f1246b).finish();
                } catch (InterruptedException unused2) {
                }
                break;
        }
        return null;
    }
}
