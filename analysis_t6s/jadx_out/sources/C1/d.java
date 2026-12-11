package C1;

import androidx.compose.foundation.text.o;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f543b;
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f545e;

    public d(ArrayList arrayList, char c, double d10, String str, String str2) {
        this.f542a = arrayList;
        this.f543b = c;
        this.c = d10;
        this.f544d = str;
        this.f545e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + o.d(c * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.f543b, this.f545e, this.f544d);
    }
}
