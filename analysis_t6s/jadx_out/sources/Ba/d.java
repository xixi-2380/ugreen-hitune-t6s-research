package Ba;

import android.content.Context;
import android.os.AsyncTask;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f380b;

    public /* synthetic */ d(e eVar, int i3) {
        this.f379a = i3;
        this.f380b = eVar;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        switch (this.f379a) {
            case 0:
                break;
            default:
                break;
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        switch (this.f379a) {
            case 0:
                e eVar = this.f380b;
                super.onPostExecute((Void) obj);
                try {
                    p169n2.a.b("HttpClientManage", "init reqWeb");
                    new WebView((Context) eVar.c).destroy();
                } catch (Exception e10) {
                    p169n2.a.b("HttpClientManage", "init reqWeb error==> " + e10.getMessage());
                    e10.printStackTrace();
                }
                WebView webView = new WebView((Context) eVar.c);
                eVar.f388i = webView;
                webView.loadUrl("file:///android_asset/httpbyjs.html");
                ((WebView) eVar.f388i).getSettings().setAllowFileAccess(true);
                ((WebView) eVar.f388i).getSettings().setAllowFileAccessFromFileURLs(true);
                ((WebView) eVar.f388i).getSettings().setJavaScriptEnabled(true);
                ((WebView) eVar.f388i).setWebChromeClient(new g(this, 0));
                break;
            default:
                super.onPostExecute((Void) obj);
                e eVar2 = this.f380b;
                ((WebView) eVar2.f388i).evaluateJavascript("javascript:doJsHttp('" + p078fc.b.f((byte[]) eVar2.f387h) + "')", new h(this));
                break;
        }
    }
}
