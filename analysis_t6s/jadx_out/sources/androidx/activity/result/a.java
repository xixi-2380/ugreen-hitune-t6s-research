package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.C0336l;
import androidx.appcompat.widget.P;
import androidx.fragment.app.C0905b;
import androidx.fragment.app.C0907c;
import androidx.fragment.app.C0914f0;
import androidx.fragment.app.C0928m0;
import androidx.fragment.app.q0;
import com.airbnb.lottie.C1032h;
import com.google.android.exoplayer2.C1155y;
import com.google.android.material.datepicker.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7482a;

    public /* synthetic */ a(int i3) {
        this.f7482a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        p054e.b bVar = null;
        switch (this.f7482a) {
            case 0:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new b(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 1:
                kotlin.jvm.internal.h.g(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                kotlin.jvm.internal.h.d(parcelable);
                return new m((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 2:
                C0336l c0336l = new C0336l();
                c0336l.f7888a = parcel.readInt();
                return c0336l;
            case 3:
                P p3 = new P(parcel);
                p3.f7702a = parcel.readByte() != 0;
                return p3;
            case 4:
                return new C0905b(parcel);
            case 5:
                return new C0907c(parcel);
            case 6:
                C0914f0 c0914f0 = new C0914f0();
                c0914f0.f12986a = parcel.readString();
                c0914f0.f12987b = parcel.readInt();
                return c0914f0;
            case 7:
                C0928m0 c0928m0 = new C0928m0();
                c0928m0.f13047e = null;
                c0928m0.f13048f = new ArrayList();
                c0928m0.f13049g = new ArrayList();
                c0928m0.f13044a = parcel.createStringArrayList();
                c0928m0.f13045b = parcel.createStringArrayList();
                c0928m0.c = (C0905b[]) parcel.createTypedArray(C0905b.CREATOR);
                c0928m0.f13046d = parcel.readInt();
                c0928m0.f13047e = parcel.readString();
                c0928m0.f13048f = parcel.createStringArrayList();
                c0928m0.f13049g = parcel.createTypedArrayList(C0907c.CREATOR);
                c0928m0.f13050h = parcel.createTypedArrayList(C0914f0.CREATOR);
                return c0928m0;
            case 8:
                return new q0(parcel);
            case 9:
                return new androidx.swiperefreshlayout.widget.k(parcel);
            case 10:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new p022b9.g(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 11:
                C1032h c1032h = new C1032h(parcel);
                c1032h.f14596a = parcel.readString();
                c1032h.c = parcel.readFloat();
                c1032h.f14598d = parcel.readInt() == 1;
                c1032h.f14599e = parcel.readString();
                c1032h.f14600f = parcel.readInt();
                c1032h.f14601g = parcel.readInt();
                return c1032h;
            case 12:
                return new C1155y(parcel);
            case 13:
                return new com.google.android.material.datepicker.b((p) parcel.readParcelable(p.class.getClassLoader()), (p) parcel.readParcelable(p.class.getClassLoader()), (com.google.android.material.datepicker.d) parcel.readParcelable(com.google.android.material.datepicker.d.class.getClassLoader()), (p) parcel.readParcelable(p.class.getClassLoader()), parcel.readInt());
            case 14:
                return new com.google.android.material.datepicker.d(parcel.readLong());
            case 15:
                return p.a(parcel.readInt(), parcel.readInt());
            case 16:
                com.realsil.sdk.core.bluetooth.connection.d dVar = new com.realsil.sdk.core.bluetooth.connection.d();
                dVar.f25829a = 0;
                dVar.f25830b = 0;
                dVar.f25829a = parcel.readInt();
                dVar.f25830b = parcel.readInt();
                dVar.c = parcel.readInt();
                return dVar;
            case 17:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.d();
            case 18:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.e();
            case 19:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.f();
            case 20:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.g();
            case 21:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.h();
            case 22:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new com.ugreen.common.dialog.i();
            case 23:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return com.ugreen.commonui.dialog.b.f27722a;
            case 24:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return com.ugreen.commonui.dialog.c.f27723a;
            case 25:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return com.ugreen.commonui.dialog.d.f27724a;
            case 26:
                com.ugreen.unisdk.h6magic.customdial.a aVar = new com.ugreen.unisdk.h6magic.customdial.a();
                aVar.c = parcel.readLong();
                aVar.f29898d = parcel.readString();
                aVar.f29899e = parcel.readString();
                aVar.f29896a = parcel.readString();
                aVar.f29897b = parcel.readString();
                aVar.f29900f = parcel.readLong();
                return aVar;
            case 27:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i10 = 0; i10 != i3; i10++) {
                    arrayList.add(p048d9.b.CREATOR.createFromParcel(parcel));
                }
                return new p048d9.a(string, string2, arrayList, parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
            case 28:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new p048d9.b(parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt());
            default:
                p054e.d dVar2 = new p054e.d();
                IBinder strongBinder = parcel.readStrongBinder();
                int i11 = p054e.c.f30144b;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(p054e.b.f30143g);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p054e.b)) {
                        p054e.a aVar2 = new p054e.a();
                        aVar2.f30142a = strongBinder;
                        bVar = aVar2;
                    } else {
                        bVar = (p054e.b) iInterfaceQueryLocalInterface;
                    }
                }
                dVar2.f30146a = bVar;
                return dVar2;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f7482a) {
            case 0:
                return new b[i3];
            case 1:
                return new m[i3];
            case 2:
                return new C0336l[i3];
            case 3:
                return new P[i3];
            case 4:
                return new C0905b[i3];
            case 5:
                return new C0907c[i3];
            case 6:
                return new C0914f0[i3];
            case 7:
                return new C0928m0[i3];
            case 8:
                return new q0[i3];
            case 9:
                return new androidx.swiperefreshlayout.widget.k[i3];
            case 10:
                return new p022b9.g[i3];
            case 11:
                return new C1032h[i3];
            case 12:
                return new C1155y[i3];
            case 13:
                return new com.google.android.material.datepicker.b[i3];
            case 14:
                return new com.google.android.material.datepicker.d[i3];
            case 15:
                return new p[i3];
            case 16:
                return new com.realsil.sdk.core.bluetooth.connection.d[i3];
            case 17:
                return new com.ugreen.common.dialog.d[i3];
            case 18:
                return new com.ugreen.common.dialog.e[i3];
            case 19:
                return new com.ugreen.common.dialog.f[i3];
            case 20:
                return new com.ugreen.common.dialog.g[i3];
            case 21:
                return new com.ugreen.common.dialog.h[i3];
            case 22:
                return new com.ugreen.common.dialog.i[i3];
            case 23:
                return new com.ugreen.commonui.dialog.b[i3];
            case 24:
                return new com.ugreen.commonui.dialog.c[i3];
            case 25:
                return new com.ugreen.commonui.dialog.d[i3];
            case 26:
                return new com.ugreen.unisdk.h6magic.customdial.a[i3];
            case 27:
                return new p048d9.a[i3];
            case 28:
                return new p048d9.b[i3];
            default:
                return new p054e.d[i3];
        }
    }
}
