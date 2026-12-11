package Ba;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f393b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f397g;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HttpRequestBean{dataType=");
        sb2.append(this.f392a);
        sb2.append(", method='");
        sb2.append(this.f393b);
        sb2.append("', url='");
        sb2.append(this.c);
        sb2.append("', head='null', body='null', fileName='");
        sb2.append(this.f394d);
        sb2.append("', filePath='");
        sb2.append(this.f395e);
        sb2.append("', datas=");
        sb2.append(Arrays.toString(this.f396f));
        sb2.append(", id=");
        return D0.c.m(sb2, this.f397g, '}');
    }
}
