package ga;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30649a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f30649a) {
            case 0:
                kotlin.jvm.internal.h.g(source, "source");
                h hVar = new h(source);
                hVar.f30650a = source.readInt() == 1;
                return hVar;
            default:
                kotlin.jvm.internal.h.g(source, "source");
                i iVar = new i(source);
                iVar.f30662o = true;
                iVar.f30665r = true;
                iVar.f30667t = 1;
                iVar.f30669v = 6;
                iVar.w = -1;
                iVar.f30651a = source.readString();
                iVar.f30652b = source.readInt();
                iVar.c = source.readInt();
                iVar.f30653d = source.readInt();
                iVar.f30654e = source.readInt() == 1;
                iVar.f30655f = source.readInt() == 1;
                iVar.f30656g = source.readInt();
                iVar.f30657h = source.readInt() == 1 ? Integer.valueOf(source.readInt()) : null;
                iVar.f30658i = source.readInt() == 1;
                iVar.j = source.readString();
                iVar.k = source.readInt() == 1;
                iVar.f30659l = source.readInt() == 1;
                iVar.f30660m = source.readInt();
                iVar.f30661n = source.readInt() == 1 ? Integer.valueOf(source.readInt()) : null;
                iVar.f30662o = source.readInt() == 1;
                iVar.f30663p = source.readString();
                iVar.f30664q = source.readString();
                iVar.f30665r = source.readInt() == 1;
                iVar.f30666s = source.readString();
                iVar.f30667t = source.readInt();
                iVar.f30668u = source.readInt() == 1;
                iVar.f30669v = source.readInt();
                iVar.w = source.readInt();
                return iVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f30649a) {
            case 0:
                return new h[i3];
            default:
                return new i[i3];
        }
    }
}
