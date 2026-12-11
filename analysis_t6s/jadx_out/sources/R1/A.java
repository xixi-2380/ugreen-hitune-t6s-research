package R1;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f4377b;

    public /* synthetic */ A(r rVar, int i3) {
        this.f4376a = i3;
        this.f4377b = rVar;
    }

    @Override // R1.r
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.f4376a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        Uri uriFromFile;
        switch (this.f4376a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null) {
                    return null;
                }
                r rVar = this.f4377b;
                if (rVar.a(uriFromFile)) {
                    return rVar.b(uriFromFile, i3, i10, gVar);
                }
                return null;
            default:
                return this.f4377b.b(new h((URL) obj), i3, i10, gVar);
        }
    }
}
