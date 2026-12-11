package p190p0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputContentInfo f36952a;

    public e(Object obj) {
        this.f36952a = (InputContentInfo) obj;
    }

    @Override // p190p0.f
    public final Object a() {
        return this.f36952a;
    }

    @Override // p190p0.f
    public final Uri b() {
        return this.f36952a.getContentUri();
    }

    @Override // p190p0.f
    public final void c() {
        this.f36952a.requestPermission();
    }

    @Override // p190p0.f
    public final Uri d() {
        return this.f36952a.getLinkUri();
    }

    @Override // p190p0.f
    public final ClipDescription getDescription() {
        return this.f36952a.getDescription();
    }

    public e(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f36952a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
