package v;

import androidx.compose.foundation.text2.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text2.input.internal.undo.TextEditType;
import androidx.compose.ui.text.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37893b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextEditType f37898h;

    public a(int i3, String str, String str2, long j, long j2, long j3, boolean z10, int i10) {
        j3 = (i10 & 32) != 0 ? System.currentTimeMillis() : j3;
        z10 = (i10 & 64) != 0 ? true : z10;
        this.f37892a = i3;
        this.f37893b = str;
        this.c = str2;
        this.f37894d = j;
        this.f37895e = j2;
        this.f37896f = j3;
        this.f37897g = z10;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.f37898h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? TextEditType.Replace : TextEditType.Delete : TextEditType.Insert;
    }

    public final TextDeleteType a() {
        if (this.f37898h != TextEditType.Delete) {
            return TextDeleteType.NotByUser;
        }
        long j = this.f37895e;
        if (!A.c(j)) {
            return TextDeleteType.NotByUser;
        }
        long j2 = this.f37894d;
        if (A.c(j2)) {
            return ((int) (j2 >> 32)) > ((int) (j >> 32)) ? TextDeleteType.Start : TextDeleteType.End;
        }
        return (((int) (j2 >> 32)) == ((int) (j >> 32)) && ((int) (j2 >> 32)) == this.f37892a) ? TextDeleteType.Inner : TextDeleteType.NotByUser;
    }
}
