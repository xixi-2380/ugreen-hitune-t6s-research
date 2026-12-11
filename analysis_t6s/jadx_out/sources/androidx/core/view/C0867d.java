package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: renamed from: androidx.core.view.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0867d implements InterfaceC0869e, InterfaceC0873g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12735a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12736b;

    public C0867d(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.f12736b = contentInfo;
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void a(Uri uri) {
        ((ContentInfo.Builder) this.f12736b).setLinkUri(uri);
    }

    @Override // androidx.core.view.InterfaceC0873g
    public int b() {
        return ((ContentInfo) this.f12736b).getSource();
    }

    @Override // androidx.core.view.InterfaceC0869e
    public C0875h build() {
        return new C0875h(new C0867d(((ContentInfo.Builder) this.f12736b).build()));
    }

    @Override // androidx.core.view.InterfaceC0873g
    public ContentInfo c() {
        return (ContentInfo) this.f12736b;
    }

    @Override // androidx.core.view.InterfaceC0873g
    public ClipData d() {
        return ((ContentInfo) this.f12736b).getClip();
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void e(int i3) {
        ((ContentInfo.Builder) this.f12736b).setFlags(i3);
    }

    @Override // androidx.core.view.InterfaceC0873g
    public int f() {
        return ((ContentInfo) this.f12736b).getFlags();
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f12736b).setExtras(bundle);
    }

    public String toString() {
        switch (this.f12735a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.f12736b) + "}";
            default:
                return super.toString();
        }
    }

    public C0867d(ClipData clipData, int i3) {
        this.f12736b = AbstractC0865c.a(clipData, i3);
    }
}
