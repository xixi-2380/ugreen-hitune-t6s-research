package androidx.compose.ui.text;

import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f12372b = new p(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12373a;

    public p() {
        this.f12373a = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return this.f12373a == ((p) obj).f12373a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Boolean.hashCode(this.f12373a) * 31);
    }

    public final String toString() {
        return AbstractC1141j.q(new StringBuilder("PlatformParagraphStyle(includeFontPadding="), this.f12373a, ", emojiSupportMatch=EmojiSupportMatch.Default)");
    }

    public p(boolean z10) {
        this.f12373a = z10;
    }
}
