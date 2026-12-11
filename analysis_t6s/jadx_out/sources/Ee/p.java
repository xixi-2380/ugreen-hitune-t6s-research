package Ee;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.req.LanguageType;
import java.util.ArrayList;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.internal.sse.RealEventSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static p f1536i;
    public static final MediaType j = MediaType.parse("application/json;charset=utf-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OkHttpClient f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f1538b;
    public ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LanguageType f1540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LanguageType f1541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RealEventSource f1542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ISplitRequestCallback f1543h;

    public static p a() {
        if (f1536i == null) {
            p pVar = new p();
            pVar.c = new ArrayList();
            pVar.f1539d = 0;
            f1536i = pVar;
        }
        return f1536i;
    }

    public final void b(String str, LanguageType languageType, LanguageType languageType2, ISplitRequestCallback iSplitRequestCallback) {
        int i3;
        String str2;
        int iIndexOf;
        this.f1543h = iSplitRequestCallback;
        if (TextUtils.isEmpty(str)) {
            ISplitRequestCallback iSplitRequestCallback2 = this.f1543h;
            if (iSplitRequestCallback2 != null) {
                iSplitRequestCallback2.onError(1004, "text is null");
                return;
            }
            return;
        }
        String strReplace = str.replaceAll("\\s+", "").replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "");
        this.f1540e = languageType;
        this.f1541f = languageType2;
        if (languageType.getLanguage().equals("zh-CN")) {
            i3 = 20;
            str2 = "。";
        } else {
            i3 = 50;
            str2 = ".";
        }
        if (strReplace.length() < i3) {
            this.c.add(strReplace);
        } else {
            ArrayList arrayList = new ArrayList();
            int length = strReplace.length();
            int i10 = 0;
            while (i10 < length) {
                int i11 = 0;
                int length2 = i10;
                while (length2 < length) {
                    i11++;
                    if (i11 > i3 && (iIndexOf = strReplace.indexOf(str2, length2)) != -1) {
                        length2 = str2.length() + iIndexOf;
                        break;
                    }
                    length2++;
                }
                if (length2 == length) {
                    length2 = length;
                }
                arrayList.add(strReplace.substring(i10, length2));
                i10 = length2;
            }
            this.c = arrayList;
        }
        String str3 = (String) this.c.get(this.f1539d);
        p058e3.a.c(D0.c.s("doTransLate ==> ", str3, "==>"), this.f1539d, "HttpRequestManager");
        J.c.c(this.f1538b, new e(this, str3));
    }
}
