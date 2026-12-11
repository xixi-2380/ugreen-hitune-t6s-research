package androidx.core.graphics.drawable;

import a1.a;
import a1.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f12667a = aVar.f(iconCompat.f12667a, 1);
        byte[] bArr = iconCompat.c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f7103e;
            int i3 = parcel.readInt();
            if (i3 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i3];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.f12669d = aVar.g(iconCompat.f12669d, 3);
        iconCompat.f12670e = aVar.f(iconCompat.f12670e, 4);
        iconCompat.f12671f = aVar.f(iconCompat.f12671f, 5);
        iconCompat.f12672g = (ColorStateList) aVar.g(iconCompat.f12672g, 6);
        String string = iconCompat.f12674i;
        if (aVar.e(7)) {
            string = ((b) aVar).f7103e.readString();
        }
        iconCompat.f12674i = string;
        String string2 = iconCompat.j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f7103e.readString();
        }
        iconCompat.j = string2;
        iconCompat.f12673h = PorterDuff.Mode.valueOf(iconCompat.f12674i);
        switch (iconCompat.f12667a) {
            case -1:
                Parcelable parcelable = iconCompat.f12669d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f12668b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f12669d;
                if (parcelable2 != null) {
                    iconCompat.f12668b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.f12668b = bArr3;
                iconCompat.f12667a = 3;
                iconCompat.f12670e = 0;
                iconCompat.f12671f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName(CharEncoding.UTF_16));
                iconCompat.f12668b = str;
                if (iconCompat.f12667a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f12668b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f12674i = iconCompat.f12673h.name();
        switch (iconCompat.f12667a) {
            case -1:
                iconCompat.f12669d = (Parcelable) iconCompat.f12668b;
                break;
            case 1:
            case 5:
                iconCompat.f12669d = (Parcelable) iconCompat.f12668b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.f12668b).getBytes(Charset.forName(CharEncoding.UTF_16));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.f12668b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.f12668b.toString().getBytes(Charset.forName(CharEncoding.UTF_16));
                break;
        }
        int i3 = iconCompat.f12667a;
        if (-1 != i3) {
            aVar.j(i3, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            aVar.i(2);
            Parcel parcel = ((b) aVar).f7103e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f12669d;
        if (parcelable != null) {
            aVar.k(parcelable, 3);
        }
        int i10 = iconCompat.f12670e;
        if (i10 != 0) {
            aVar.j(i10, 4);
        }
        int i11 = iconCompat.f12671f;
        if (i11 != 0) {
            aVar.j(i11, 5);
        }
        ColorStateList colorStateList = iconCompat.f12672g;
        if (colorStateList != null) {
            aVar.k(colorStateList, 6);
        }
        String str = iconCompat.f12674i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f7103e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f7103e.writeString(str2);
        }
    }
}
