package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.appcompat.widget.d1;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.core.view.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0871f implements InterfaceC0869e, InterfaceC0873g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12740a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ClipData f12741b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f12743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f12744f;

    public /* synthetic */ C0871f() {
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void a(Uri uri) {
        this.f12743e = uri;
    }

    @Override // androidx.core.view.InterfaceC0873g
    public int b() {
        return this.c;
    }

    @Override // androidx.core.view.InterfaceC0869e
    public C0875h build() {
        return new C0875h(new C0871f(this));
    }

    @Override // androidx.core.view.InterfaceC0873g
    public ContentInfo c() {
        return null;
    }

    @Override // androidx.core.view.InterfaceC0873g
    public ClipData d() {
        return this.f12741b;
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void e(int i3) {
        this.f12742d = i3;
    }

    @Override // androidx.core.view.InterfaceC0873g
    public int f() {
        return this.f12742d;
    }

    @Override // androidx.core.view.InterfaceC0869e
    public void setExtras(Bundle bundle) {
        this.f12744f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f12740a) {
            case 1:
                Uri uri = this.f12743e;
                StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
                sb2.append(this.f12741b.getDescription());
                sb2.append(", source=");
                int i3 = this.c;
                if (i3 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i3 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i3 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i3 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i3 != 4) {
                    strValueOf = i3 != 5 ? String.valueOf(i3) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb2.append(strValueOf);
                sb2.append(", flags=");
                int i10 = this.f12742d;
                sb2.append((i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb2.append(str);
                return d1.p(this.f12744f != null ? ", hasExtras" : "", "}", sb2);
            default:
                return super.toString();
        }
    }

    public C0871f(C0871f c0871f) {
        ClipData clipData = c0871f.f12741b;
        clipData.getClass();
        this.f12741b = clipData;
        int i3 = c0871f.c;
        if (i3 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i3 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.c = i3;
        int i10 = c0871f.f12742d;
        if ((i10 & 1) == i10) {
            this.f12742d = i10;
            this.f12743e = c0871f.f12743e;
            this.f12744f = c0871f.f12744f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i10) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
