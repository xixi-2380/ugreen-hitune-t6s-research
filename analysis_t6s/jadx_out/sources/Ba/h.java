package Ba;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f391a;

    public h(d dVar) {
        this.f391a = dVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        p169n2.a.b("HttpClientManage", "onReceiveValue--value--" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strReplaceAll = str.replaceAll("[\"\\[ \\]]", "");
        p169n2.a.b("HttpClientManage", "onReceiveValue--data--" + strReplaceAll);
        if (TextUtils.isEmpty(strReplaceAll) || strReplaceAll.equals(TmpConstant.GROUP_ROLE_UNKNOWN) || strReplaceAll.length() < 10) {
            return;
        }
        i iVarF = p000a.b.f(p078fc.b.r(strReplaceAll.substring(2, strReplaceAll.length())));
        d dVar = this.f391a;
        iVarF.f397g = ((i) dVar.f380b.f386g).f397g;
        p169n2.a.b("HttpClientManage", "js result--" + iVarF.toString());
        dVar.f380b.d(iVarF);
    }
}
