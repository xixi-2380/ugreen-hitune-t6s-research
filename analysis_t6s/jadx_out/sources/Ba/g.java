package Ba;

import android.content.Intent;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;
import com.luck.picture.lib.config.SelectMimeType;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.ui.user.UserWebViewActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f390b;

    public /* synthetic */ g(Object obj, int i3) {
        this.f389a = i3;
        this.f390b = obj;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i3, String str2) {
        switch (this.f389a) {
            case 0:
                p169n2.a.e("HttpClientManage", "httpJS---" + str);
                break;
            default:
                super.onConsoleMessage(str, i3, str2);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i3) {
        switch (this.f389a) {
            case 0:
                e eVar = ((d) this.f390b).f380b;
                super.onProgressChanged(webView, i3);
                if (i3 == 100 && !eVar.f381a) {
                    p169n2.a.b("HttpClientManage", "reqWeb--addScript--");
                    eVar.f381a = true;
                    ((WebView) eVar.f388i).evaluateJavascript(d1.p((String) eVar.f385f, "')", new StringBuilder("javascript:addScript('file://")), new f());
                    break;
                }
                break;
            default:
                super.onProgressChanged(webView, i3);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intent intentCreateIntent;
        switch (this.f389a) {
            case 1:
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.d("UserWebViewActivity", "onShowFileChooser called");
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) this.f390b;
                ValueCallback valueCallback2 = userWebViewActivity.k;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                }
                userWebViewActivity.k = valueCallback;
                if (fileChooserParams != null) {
                    try {
                        intentCreateIntent = fileChooserParams.createIntent();
                    } catch (Exception e10) {
                        boolean z11 = com.ugreen.common.l.f27667a;
                        AbstractC1141j.z("onShowFileChooser error: ", e10.getMessage(), "UserWebViewActivity");
                        ValueCallback valueCallback3 = userWebViewActivity.k;
                        if (valueCallback3 != null) {
                            valueCallback3.onReceiveValue(null);
                        }
                        userWebViewActivity.k = null;
                        return false;
                    }
                } else {
                    intentCreateIntent = null;
                }
                if (intentCreateIntent != null) {
                    Intent intentCreateChooser = Intent.createChooser(intentCreateIntent, "选择文件");
                    kotlin.jvm.internal.h.f(intentCreateChooser, "createChooser(...)");
                    userWebViewActivity.startActivityForResult(intentCreateChooser, 1001);
                    return true;
                }
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType(SelectMimeType.SYSTEM_IMAGE);
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                Intent intentCreateChooser2 = Intent.createChooser(intent, "选择图片");
                kotlin.jvm.internal.h.f(intentCreateChooser2, "createChooser(...)");
                userWebViewActivity.startActivityForResult(intentCreateChooser2, 1001);
                return true;
            default:
                return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
    }
}
