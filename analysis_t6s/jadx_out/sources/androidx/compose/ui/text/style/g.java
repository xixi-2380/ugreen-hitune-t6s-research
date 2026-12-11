package androidx.compose.ui.text.style;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g c = new g(f.f12410b, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12412b;

    public g(float f10, int i3) {
        this.f12411a = f10;
        this.f12412b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        float f10 = gVar.f12411a;
        float f11 = f.f12409a;
        return Float.compare(this.f12411a, f10) == 0 && this.f12412b == gVar.f12412b;
    }

    public final int hashCode() {
        float f10 = f.f12409a;
        return Integer.hashCode(this.f12412b) + (Float.hashCode(this.f12411a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        float f10 = this.f12411a;
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            float f11 = f.f12409a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f10 == f.f12409a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f10 == f.f12410b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f10 == f.c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }
        sb2.append((Object) str);
        sb2.append(", trim=");
        int i3 = this.f12412b;
        if (i3 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i3 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i3 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i3 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb2.append((Object) str2);
        sb2.append(')');
        return sb2.toString();
    }
}
