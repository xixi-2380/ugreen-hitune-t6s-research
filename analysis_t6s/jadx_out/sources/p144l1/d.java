package p144l1;

import androidx.appcompat.widget.d1;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35462b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f35463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f35465f;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BleFileInfo{fileSize=");
        sb2.append(this.f35461a);
        sb2.append(", CRC=");
        sb2.append(this.f35462b);
        sb2.append(", fileType=");
        sb2.append(b.f(b.h(this.c, 1)));
        sb2.append(", fileTypeStr='");
        sb2.append(this.f35463d);
        sb2.append("', fileName='");
        return d1.p(this.f35464e, "'}", sb2);
    }
}
