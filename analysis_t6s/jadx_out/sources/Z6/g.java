package Z6;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new B8.a(17);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public e f6684D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public O6.a f6685E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p086g7.a f6686F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public K6.a f6687G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public c f6688H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public f f6689I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f6690J;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f6694N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f6695O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f6696P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f6698R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public i f6699S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f6700T;
    public int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6704e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f6712o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6701a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6702b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6703d = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6705f = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6706g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6707h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6708i = false;
    public boolean j = false;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Long f6709l = 0L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6710m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6711n = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6713p = 20;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6714q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6715r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6716s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6717t = 50;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6718u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6719v = 30;
    public int w = 0;
    public int x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f6720y = 32000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6721z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6681A = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f6682B = 6;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6683C = 93;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6691K = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f6692L = 6;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f6693M = true;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f6697Q = OkHttpUtils.DEFAULT_MILLISECONDS;

    public g() {
        this.c = 0;
        this.c = 0;
        F6.b.i(String.format(Locale.US, "\tmaxInterval=%d(0x%04X),minInterval=%d(0x%04X),latency=%d(0x%04X),timeout=%d(0x%04X),\n", 17, 17, 6, 6, 0, 0, 500, 500));
        e eVar = new e();
        eVar.f6676a = 17;
        eVar.f6677b = 6;
        eVar.c = 0;
        eVar.f6678d = 500;
        this.f6684D = eVar;
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        O6.a aVar = new O6.a();
        aVar.c = 0;
        aVar.f3893d = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        aVar.f3894e = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        aVar.f3895f = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        aVar.f3891a = true;
        aVar.f3892b = false;
        aVar.c = 0;
        aVar.f3893d = parcelUuidFromString;
        aVar.f3894e = parcelUuidFromString2;
        aVar.f3895f = parcelUuidFromString3;
        aVar.f3896g = parcelUuidFromString4;
        aVar.f3897h = false;
        aVar.f3898i = 2;
        this.f6685E = aVar;
        c cVar = new c();
        cVar.f6668a = 0;
        cVar.f6669b = null;
        cVar.c = "BIN";
        cVar.f6670d = false;
        cVar.f6671e = null;
        cVar.f6672f = false;
        cVar.f6673g = null;
        this.f6688H = cVar;
        f fVar = new f();
        fVar.f6679a = 2;
        fVar.f6680b = 20;
        fVar.c = 0L;
        this.f6689I = fVar;
    }

    public final p086g7.a a() {
        if (this.f6686F == null) {
            ParcelUuid parcelUuid = new ParcelUuid(SppTransportConnParams.RTK_VENDOR_SPP_UUID);
            p086g7.a aVar = new p086g7.a();
            aVar.f30620a = parcelUuid;
            aVar.f30621b = 0;
            aVar.c = 2;
            this.f6686F = aVar;
        }
        return this.f6686F;
    }

    public final boolean b(int i3) {
        return (this.f6711n & i3) == i3;
    }

    public final boolean c() {
        return (this.f6705f & 1) == 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean f() {
        return (this.f6705f & 4) == 4;
    }

    public final boolean g() {
        return (this.f6705f & 2) == 2;
    }

    public final String toString() {
        String strB;
        p086g7.a aVar;
        i iVar = this.f6699S;
        StringBuilder sb2 = new StringBuilder("DfuConfig {");
        Integer numValueOf = Integer.valueOf(this.f6683C);
        int i3 = this.f6703d;
        if (i3 <= 3) {
            strB = "Bee1";
        } else if (i3 == 4) {
            strB = "RTL87x3B";
        } else if (i3 == 5) {
            strB = "RTL8762C";
        } else if (i3 == 6) {
            strB = "BBLite ANC";
        } else if (i3 == 7) {
            strB = "BBPro2";
        } else if (i3 == 8) {
            strB = "BBLite";
        } else if (i3 == 9) {
            strB = "RTL8762D";
        } else if (i3 == 10) {
            strB = "RTL87x3D";
        } else if (i3 == 11) {
            strB = "RTL87x3E";
        } else if (i3 == 12) {
            strB = "RTL8762E";
        } else if (i3 == 13) {
            strB = "BBLITE_2";
        } else if (i3 == 14) {
            strB = "BEE3_PRO";
        } else if (i3 == 15) {
            strB = "RTL87x2G";
        } else if (i3 == 16) {
            strB = "BEE3_PLUS";
        } else if (i3 == 17) {
            strB = "BB2_PLUS";
        } else if (i3 == 18) {
            strB = "BEE5";
        } else if (i3 == 19) {
            strB = "BB2_ULTRA";
        } else {
            strB = i3 == 20 ? "BB3" : B.b(i3, "Unknown IC ");
        }
        sb2.append(String.format("manufacturerId=0x%04X, icType=%s, productType=%d\n", numValueOf, strB, Integer.valueOf(this.f6700T)));
        String strJ = p058e3.a.j(this.f6704e);
        String str = this.f6690J;
        boolean z10 = this.f6694N;
        StringBuilder sbO = androidx.media3.common.d.o("address==", strJ, ", localName=", str, ", isHid=");
        sbO.append(z10);
        sbO.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(sbO.toString());
        Locale locale = Locale.US;
        sb2.append("logLevel=" + this.f6691K + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(String.format("mProtocolType=0x%04X, mChannelType=0x%02x, workMode=0x%04X\n", Integer.valueOf(this.f6702b), Integer.valueOf(this.f6701a), Integer.valueOf(this.c)));
        int i10 = this.f6701a;
        if (i10 == 0) {
            e eVar = this.f6684D;
            if (eVar != null) {
                sb2.append("\t" + eVar.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            } else {
                F6.b.i("not set connectionParameters");
            }
            O6.a aVar2 = this.f6685E;
            if (aVar2 != null) {
                sb2.append("\t" + aVar2.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        } else if (i10 == 2) {
            K6.a aVar3 = this.f6687G;
            if (aVar3 != null) {
                sb2.append("\t" + aVar3.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        } else if (i10 == 1 && (aVar = this.f6686F) != null) {
            sb2.append("\t" + aVar.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        c cVar = this.f6688H;
        if (cVar != null) {
            sb2.append("\t" + cVar.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } else {
            F6.b.i("not set binParameters");
        }
        if (this.c == 24) {
            sb2.append(String.format("\n\tvpId=0x%04X", Integer.valueOf(this.f6698R)));
        }
        sb2.append("handoverTimeout=" + this.f6692L + "s, notificationTimeout=" + this.f6697Q + "ms\n");
        sb2.append(String.format("\timageVerifyIndicator=0x%08x\n", Integer.valueOf(this.f6705f)));
        sb2.append("\tversionCheck=" + g() + ", mode=" + this.f6706g + ", icCheck=" + c() + ", sectionSizeCheck=" + f() + "\n, batteryCheck=" + this.f6718u + ", connectBack=" + this.f6695O + ", checkOtaResult=" + this.f6696P + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        boolean z11 = this.f6681A;
        int i11 = this.f6682B;
        StringBuilder sb3 = new StringBuilder("conParamUpdateLatency=");
        sb3.append(z11);
        sb3.append(", latencyTimeout=");
        sb3.append(i11);
        sb2.append(sb3.toString());
        if (this.f6718u) {
            sb2.append("\nlowBatteryThreshold=" + this.f6719v + ", batteryLevelFormat=" + this.w);
        }
        sb2.append("\nmtuUpdate=" + this.f6714q + ",primaryMtuSize=" + this.f6713p);
        sb2.append("\n\t");
        sb2.append(this.f6689I.toString());
        sb2.append(String.format("\nthroughput=%b, breakpointResume=%b,waitActiveCmdAck=%b, activeImageDelayTime=%d", Boolean.valueOf(this.f6708i), Boolean.valueOf(this.j), Boolean.valueOf(this.k), this.f6709l));
        if (this.f6715r) {
            sb2.append(d1.l(this.f6716s, this.f6717t, ", flowControl: interval=", ", unit=", "ms"));
        }
        sb2.append(String.format("\ncompleteAction=0x%04X, ", Integer.valueOf(this.f6710m)));
        sb2.append(String.format("\nerrorAction=0x%04X, ERROR_ACTION_DISCONNECT=%b, ERROR_ACTION_REFRESH_DEVICE=%b, EA_CLOSE_GATT=%b", Integer.valueOf(this.f6711n), Boolean.valueOf(b(1)), Boolean.valueOf(b(2)), Boolean.valueOf(b(4))));
        sb2.append("\nretransConnectTimes=" + this.x + ", connectionTimeout=" + this.f6720y);
        if (iVar != null) {
            sb2.append("\n\t" + iVar.toString());
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6701a);
        parcel.writeInt(this.f6702b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f6703d);
        parcel.writeString(this.f6704e);
        parcel.writeInt(this.f6705f);
        parcel.writeInt(this.f6706g);
        parcel.writeByte(this.f6707h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6708i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        Long l3 = this.f6709l;
        if (l3 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(l3.longValue());
        }
        parcel.writeInt(this.f6710m);
        parcel.writeInt(this.f6711n);
        parcel.writeByteArray(this.f6712o);
        parcel.writeInt(this.f6713p);
        parcel.writeByte(this.f6714q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6715r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6716s);
        parcel.writeInt(this.f6717t);
        parcel.writeByte(this.f6718u ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6719v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeLong(this.f6720y);
        parcel.writeByte(this.f6721z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6681A ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6682B);
        parcel.writeInt(this.f6683C);
        parcel.writeParcelable(this.f6684D, i3);
        parcel.writeParcelable(this.f6685E, i3);
        parcel.writeParcelable(this.f6686F, i3);
        parcel.writeParcelable(this.f6687G, i3);
        parcel.writeParcelable(this.f6688H, i3);
        parcel.writeParcelable(this.f6689I, i3);
        parcel.writeString(this.f6690J);
        parcel.writeInt(this.f6691K);
        parcel.writeInt(this.f6692L);
        parcel.writeByte(this.f6693M ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6694N ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6695O ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6696P ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f6697Q);
        parcel.writeInt(this.f6698R);
        parcel.writeParcelable(this.f6699S, i3);
        parcel.writeInt(this.f6700T);
    }
}
