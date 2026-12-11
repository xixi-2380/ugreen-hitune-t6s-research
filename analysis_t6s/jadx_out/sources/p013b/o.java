package p013b;

import Ba.b;
import Ba.c;
import android.content.Context;
import com.startburst.sdk.api.IFileAsrCallback;
import com.startburst.sdk.req.LanguageType;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static o f13777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final MediaType f13778m = MediaType.parse("application/json;charset=utf-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f13779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f13780b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OkHttpClient f13782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f13783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFileAsrCallback f13785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13786i;
    public LanguageType j;
    public LanguageType k;

    public static o a() {
        if (f13777l == null) {
            o oVar = new o();
            oVar.c = 0;
            oVar.f13781d = false;
            oVar.f13786i = false;
            oVar.j = LanguageType.ZH_CN;
            f13777l = oVar;
        }
        return f13777l;
    }

    public final void b(String str) {
        a.c("upLoadFail---", str, "FileAsrManager");
        IFileAsrCallback iFileAsrCallback = this.f13785h;
        if (iFileAsrCallback != null) {
            iFileAsrCallback.onError(str);
        }
        this.f13781d = false;
    }
}
