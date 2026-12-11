package F3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import io.legere.pdfiumandroid.PdfDocument;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.wonday.pdf.a f1681a;

    @Override // F3.b
    public final void a(H3.a aVar) {
        org.wonday.pdf.a aVar2 = this.f1681a;
        PdfDocument.Link link = aVar.f2411a;
        String uri = link.getUri();
        Integer destPageIdx = link.getDestPageIdx();
        if (uri == null || uri.isEmpty()) {
            if (destPageIdx != null) {
                aVar2.l(destPageIdx.intValue());
            }
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
            Context context = aVar2.getContext();
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                Log.w(az.av, "No activity found for URI: ".concat(uri));
            }
        }
    }
}
