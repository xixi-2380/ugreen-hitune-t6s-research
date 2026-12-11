package p111i4;

import p044d4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31067a;

    public i(String str) {
        this.f31067a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f31067a;
    }
}
