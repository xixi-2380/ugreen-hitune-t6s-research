package B8;

import B8.a;
import C8.e;
import X4.f;
import Z6.g;
import Z6.i;
import Z6.j;
import Z6.m;
import android.bluetooth.BluetoothDevice;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f347a;

    public /* synthetic */ a(int i3) {
        this.f347a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        switch (this.f347a) {
            case 0:
                h.g(parcel, "parcel");
                int i3 = parcel.readInt();
                b bVar = new b();
                bVar.f348a = i3;
                bVar.f349b = parcel.readInt();
                bVar.c = parcel.readInt();
                bVar.f350d = parcel.readInt();
                bVar.f351e = parcel.readInt();
                bVar.f352f = parcel.readInt();
                bVar.f353g = parcel.readInt();
                bVar.f354h = parcel.readInt() != 0;
                bVar.f355i = parcel.readString();
                return bVar;
            case 1:
                h.g(parcel, "parcel");
                return new e(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 2:
                return new D4.b(parcel);
            case 3:
                I4.b bVar2 = new I4.b();
                bVar2.f2640i = 255;
                bVar2.k = -2;
                bVar2.f2641l = -2;
                bVar2.f2642m = -2;
                bVar2.f2649t = Boolean.TRUE;
                bVar2.f2633a = parcel.readInt();
                bVar2.f2634b = (Integer) parcel.readSerializable();
                bVar2.c = (Integer) parcel.readSerializable();
                bVar2.f2635d = (Integer) parcel.readSerializable();
                bVar2.f2636e = (Integer) parcel.readSerializable();
                bVar2.f2637f = (Integer) parcel.readSerializable();
                bVar2.f2638g = (Integer) parcel.readSerializable();
                bVar2.f2639h = (Integer) parcel.readSerializable();
                bVar2.f2640i = parcel.readInt();
                bVar2.j = parcel.readString();
                bVar2.k = parcel.readInt();
                bVar2.f2641l = parcel.readInt();
                bVar2.f2642m = parcel.readInt();
                bVar2.f2644o = parcel.readString();
                bVar2.f2645p = parcel.readString();
                bVar2.f2646q = parcel.readInt();
                bVar2.f2648s = (Integer) parcel.readSerializable();
                bVar2.f2650u = (Integer) parcel.readSerializable();
                bVar2.f2651v = (Integer) parcel.readSerializable();
                bVar2.w = (Integer) parcel.readSerializable();
                bVar2.x = (Integer) parcel.readSerializable();
                bVar2.f2652y = (Integer) parcel.readSerializable();
                bVar2.f2653z = (Integer) parcel.readSerializable();
                bVar2.f2631C = (Integer) parcel.readSerializable();
                bVar2.f2629A = (Integer) parcel.readSerializable();
                bVar2.f2630B = (Integer) parcel.readSerializable();
                bVar2.f2649t = (Boolean) parcel.readSerializable();
                bVar2.f2643n = (Locale) parcel.readSerializable();
                bVar2.f2632D = (Boolean) parcel.readSerializable();
                return bVar2;
            case 4:
                K6.a aVar = new K6.a();
                aVar.f3076a = 130;
                aVar.f3077b = 2;
                aVar.c = 2;
                aVar.f3076a = parcel.readInt();
                aVar.f3077b = parcel.readInt();
                aVar.c = parcel.readInt();
                return aVar;
            case 5:
                N5.b bVar3 = new N5.b();
                new HashSet();
                bVar3.f3748a = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
                bVar3.f3749b = parcel.createByteArray();
                bVar3.c = parcel.readInt();
                bVar3.f3750d = parcel.readLong();
                return bVar3;
            case 6:
                O6.a aVar2 = new O6.a();
                aVar2.c = 0;
                aVar2.f3893d = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
                aVar2.f3894e = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
                aVar2.f3895f = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
                aVar2.f3896g = ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
                aVar2.f3897h = false;
                aVar2.f3898i = 2;
                aVar2.f3891a = parcel.readByte() != 0;
                aVar2.f3892b = parcel.readByte() != 0;
                aVar2.c = parcel.readInt();
                aVar2.f3893d = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                aVar2.f3894e = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                aVar2.f3895f = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                aVar2.f3896g = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                aVar2.f3897h = parcel.readByte() != 0;
                aVar2.f3898i = parcel.readInt();
                return aVar2;
            case 7:
                P4.a aVar3 = new P4.a(parcel);
                aVar3.f4009a = ((Integer) parcel.readValue(P4.a.class.getClassLoader())).intValue();
                return aVar3;
            case 8:
                U6.b bVar4 = new U6.b();
                bVar4.f5232n = 15;
                bVar4.j = parcel.readInt();
                bVar4.k = parcel.readInt();
                bVar4.f5222a = parcel.readInt();
                bVar4.f5223b = parcel.readLong();
                bVar4.f5230l = parcel.readInt();
                bVar4.f5231m = parcel.readInt();
                bVar4.f5232n = parcel.readInt();
                bVar4.f5233o = parcel.readInt();
                bVar4.f5234p = parcel.readInt();
                bVar4.f5235q = parcel.readInt();
                bVar4.f5236r = parcel.readInt();
                bVar4.c = parcel.readInt();
                bVar4.f5224d = parcel.readInt();
                bVar4.f5225e = parcel.readInt();
                bVar4.f5226f = parcel.readInt();
                bVar4.f5227g = parcel.readString();
                bVar4.f5228h = parcel.readString();
                bVar4.f5229i = parcel.readString();
                return bVar4;
            case 9:
                return new UserInfoBean(parcel);
            case 10:
                f fVar = new f();
                fVar.f5731a = parcel.readInt();
                fVar.f5732b = (com.google.android.material.internal.f) parcel.readParcelable(f.class.getClassLoader());
                return fVar;
            case 11:
                return new PlugInBean(parcel);
            case 12:
                return new StrategyBean(parcel);
            case 13:
                Z6.c cVar = new Z6.c();
                cVar.f6668a = 0;
                cVar.c = "BIN";
                cVar.f6670d = false;
                cVar.f6672f = false;
                cVar.f6668a = parcel.readInt();
                cVar.f6669b = parcel.readString();
                cVar.c = parcel.readString();
                cVar.f6670d = parcel.readByte() != 0;
                cVar.f6671e = parcel.createByteArray();
                cVar.f6672f = parcel.readByte() != 0;
                cVar.f6673g = parcel.createIntArray();
                return cVar;
            case 14:
                Z6.d dVar = new Z6.d();
                dVar.f6674a = parcel.readInt();
                dVar.f6675b = parcel.createByteArray();
                return dVar;
            case 15:
                Z6.e eVar = new Z6.e();
                eVar.f6676a = 17;
                eVar.f6677b = 6;
                eVar.c = 0;
                eVar.f6678d = 500;
                eVar.f6676a = parcel.readInt();
                eVar.f6677b = parcel.readInt();
                eVar.c = parcel.readInt();
                eVar.f6678d = parcel.readInt();
                return eVar;
            case 16:
                Z6.f fVar2 = new Z6.f();
                fVar2.f6679a = 2;
                fVar2.f6680b = 20;
                fVar2.c = 0L;
                fVar2.f6679a = parcel.readInt();
                fVar2.f6680b = parcel.readInt();
                fVar2.c = parcel.readLong();
                return fVar2;
            case 17:
                g gVar = new g();
                gVar.f6701a = 0;
                gVar.f6702b = 0;
                gVar.c = 0;
                gVar.f6703d = 3;
                gVar.f6705f = 7;
                gVar.f6706g = 0;
                gVar.f6707h = true;
                gVar.f6708i = false;
                gVar.j = false;
                gVar.k = false;
                gVar.f6709l = 0L;
                gVar.f6710m = 0;
                gVar.f6711n = 7;
                gVar.f6713p = 20;
                gVar.f6714q = false;
                gVar.f6715r = false;
                gVar.f6716s = 0;
                gVar.f6717t = 50;
                gVar.f6718u = false;
                gVar.f6719v = 30;
                gVar.w = 0;
                gVar.x = 2;
                gVar.f6720y = 32000L;
                gVar.f6721z = false;
                gVar.f6681A = true;
                gVar.f6682B = 6;
                gVar.f6683C = 93;
                gVar.f6691K = 0;
                gVar.f6692L = 6;
                gVar.f6693M = true;
                gVar.f6697Q = OkHttpUtils.DEFAULT_MILLISECONDS;
                gVar.f6701a = parcel.readInt();
                gVar.f6702b = parcel.readInt();
                gVar.c = parcel.readInt();
                gVar.f6703d = parcel.readInt();
                gVar.f6704e = parcel.readString();
                gVar.f6705f = parcel.readInt();
                gVar.f6706g = parcel.readInt();
                gVar.f6707h = parcel.readByte() != 0;
                gVar.f6708i = parcel.readByte() != 0;
                gVar.j = parcel.readByte() != 0;
                gVar.k = parcel.readByte() != 0;
                if (parcel.readByte() == 0) {
                    gVar.f6709l = null;
                } else {
                    gVar.f6709l = Long.valueOf(parcel.readLong());
                }
                gVar.f6710m = parcel.readInt();
                gVar.f6711n = parcel.readInt();
                gVar.f6712o = parcel.createByteArray();
                gVar.f6713p = parcel.readInt();
                gVar.f6714q = parcel.readByte() != 0;
                gVar.f6715r = parcel.readByte() != 0;
                gVar.f6716s = parcel.readInt();
                gVar.f6717t = parcel.readInt();
                gVar.f6718u = parcel.readByte() != 0;
                gVar.f6719v = parcel.readInt();
                gVar.w = parcel.readInt();
                gVar.x = parcel.readInt();
                gVar.f6720y = parcel.readLong();
                gVar.f6721z = parcel.readByte() != 0;
                gVar.f6681A = parcel.readByte() != 0;
                gVar.f6682B = parcel.readInt();
                gVar.f6683C = parcel.readInt();
                gVar.f6684D = (Z6.e) parcel.readParcelable(Z6.e.class.getClassLoader());
                gVar.f6685E = (O6.a) parcel.readParcelable(O6.a.class.getClassLoader());
                gVar.f6686F = (p086g7.a) parcel.readParcelable(p086g7.a.class.getClassLoader());
                gVar.f6687G = (K6.a) parcel.readParcelable(K6.a.class.getClassLoader());
                gVar.f6688H = (Z6.c) parcel.readParcelable(Z6.c.class.getClassLoader());
                gVar.f6689I = (Z6.f) parcel.readParcelable(Z6.f.class.getClassLoader());
                gVar.f6690J = parcel.readString();
                gVar.f6691K = parcel.readInt();
                gVar.f6692L = parcel.readInt();
                gVar.f6693M = parcel.readByte() != 0;
                gVar.f6694N = parcel.readByte() != 0;
                gVar.f6695O = parcel.readByte() != 0;
                gVar.f6696P = parcel.readByte() != 0;
                gVar.f6697Q = parcel.readLong();
                gVar.f6698R = parcel.readInt();
                gVar.f6699S = (i) parcel.readParcelable(i.class.getClassLoader());
                gVar.f6700T = parcel.readInt();
                return gVar;
            case 18:
                Z6.h hVar = new Z6.h();
                hVar.c = 0;
                hVar.f6724d = 0;
                hVar.f6725e = 0;
                hVar.f6726f = 0;
                hVar.f6727g = 0;
                hVar.f6722a = parcel.readInt();
                hVar.f6723b = parcel.readInt();
                hVar.c = parcel.readInt();
                hVar.f6724d = parcel.readInt();
                hVar.f6725e = parcel.readInt();
                hVar.f6726f = parcel.readInt();
                hVar.f6727g = parcel.readInt();
                hVar.f6729i = parcel.readInt();
                hVar.j = parcel.readLong();
                hVar.k = parcel.readInt();
                hVar.f6730l = parcel.readInt();
                hVar.f6731m = parcel.readLong();
                hVar.f6732n = parcel.readLong();
                hVar.f6733o = parcel.readLong();
                hVar.f6734p = parcel.readLong();
                hVar.f6735q = (m) parcel.readParcelable(m.class.getClassLoader());
                hVar.f6736r = parcel.readByte() != 0;
                return hVar;
            case 19:
                i iVar = new i();
                iVar.f6737a = parcel.readInt();
                return iVar;
            case 20:
                j jVar = new j();
                jVar.f6740d = 4294967295L;
                jVar.f6741e = 0;
                jVar.f6738a = parcel.readInt();
                jVar.f6739b = parcel.readInt();
                jVar.c = parcel.readInt();
                jVar.f6740d = parcel.readLong();
                jVar.f6741e = parcel.readInt();
                return jVar;
            case 21:
                m mVar = new m();
                mVar.f6794a = parcel.readLong();
                mVar.f6795b = parcel.readLong();
                mVar.c = parcel.readLong();
                mVar.f6796d = parcel.readFloat();
                mVar.f6797e = parcel.readFloat();
                return mVar;
            case 22:
                return new CrashDetailBean(parcel);
            case 23:
                return new ParcelImpl(parcel);
            case 24:
                h.g(parcel, "parcel");
                return new p008a9.a(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : p022b9.g.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.createByteArray(), parcel.readInt() != 0, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 25:
                h.g(parcel, "parcel");
                return new p008a9.b(parcel.readString(), parcel.readString(), p022b9.g.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            case 26:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new a(26);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final int f7384a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final MediaDescriptionCompat f7385b;

                    {
                        this.f7384a = parcel.readInt();
                        this.f7385b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f7384a + ", mDescription=" + this.f7385b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i10) {
                        parcel2.writeInt(this.f7384a);
                        this.f7385b.writeToParcel(parcel2, i10);
                    }
                };
            case 27:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras = android.support.v4.media.session.b.a(extras);
                }
                Uri mediaUri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (mediaUri == null) {
                    bundle = extras;
                } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    bundle = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = extras;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.f7393i = mediaDescription;
                return mediaDescriptionCompat;
            case 28:
                return new MediaMetadataCompat(parcel);
            default:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f347a) {
            case 0:
                return new b[i3];
            case 1:
                return new e[i3];
            case 2:
                return new D4.b[i3];
            case 3:
                return new I4.b[i3];
            case 4:
                return new K6.a[i3];
            case 5:
                return new N5.b[i3];
            case 6:
                return new O6.a[i3];
            case 7:
                return new P4.a[i3];
            case 8:
                return new U6.b[i3];
            case 9:
                return new UserInfoBean[i3];
            case 10:
                return new f[i3];
            case 11:
                return new PlugInBean[i3];
            case 12:
                return new StrategyBean[i3];
            case 13:
                return new Z6.c[i3];
            case 14:
                return new Z6.d[i3];
            case 15:
                return new Z6.e[i3];
            case 16:
                return new Z6.f[i3];
            case 17:
                return new g[i3];
            case 18:
                return new Z6.h[i3];
            case 19:
                return new i[i3];
            case 20:
                return new j[i3];
            case 21:
                return new m[i3];
            case 22:
                return new CrashDetailBean[i3];
            case 23:
                return new ParcelImpl[i3];
            case 24:
                return new p008a9.a[i3];
            case 25:
                return new p008a9.b[i3];
            case 26:
                return new MediaBrowserCompat$MediaItem[i3];
            case 27:
                return new MediaDescriptionCompat[i3];
            case 28:
                return new MediaMetadataCompat[i3];
            default:
                return new RatingCompat[i3];
        }
    }
}
