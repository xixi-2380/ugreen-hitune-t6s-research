package p017b4;

import D0.c;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13863a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13864b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f13868g;

    public /* synthetic */ e() {
    }

    public int a() {
        return this.f13865d;
    }

    public String toString() {
        switch (this.f13863a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("BleHeader{version='");
                sb2.append((String) this.f13868g);
                sb2.append("', encrypt=");
                sb2.append(this.f13864b);
                sb2.append(", msgSplit=");
                sb2.append(this.c);
                sb2.append(", msgId=");
                sb2.append(this.f13865d);
                sb2.append(", frameTotal=");
                sb2.append(this.f13866e);
                sb2.append(", frameSeq=");
                return c.m(sb2, this.f13867f, '}');
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i3, int i10, int i11, int i12, int i13, byte[] bArr) {
        this.f13864b = i3;
        this.c = i10;
        this.f13865d = i11;
        this.f13866e = i12;
        this.f13867f = i13;
        this.f13868g = bArr;
    }
}
