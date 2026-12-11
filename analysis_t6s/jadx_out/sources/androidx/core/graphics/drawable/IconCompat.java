package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.core.os.a;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12668b;
    public String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12667a = -1;
    public byte[] c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f12669d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12670e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12671f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f12672g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f12673h = k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12674i = null;

    public final String toString() {
        String str;
        int iIntValue;
        if (this.f12667a == -1) {
            return String.valueOf(this.f12668b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f12667a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f12667a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f12668b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f12668b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.j);
                sb2.append(" id=");
                int i3 = this.f12667a;
                if (i3 == -1) {
                    int i10 = Build.VERSION.SDK_INT;
                    Object obj = this.f12668b;
                    if (i10 >= 28) {
                        iIntValue = a.d(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException e10) {
                            Log.e("IconCompat", "Unable to get icon resource", e10);
                            iIntValue = 0;
                        } catch (NoSuchMethodException e11) {
                            Log.e("IconCompat", "Unable to get icon resource", e11);
                            iIntValue = 0;
                        } catch (InvocationTargetException e12) {
                            Log.e("IconCompat", "Unable to get icon resource", e12);
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f12670e;
                }
                sb2.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f12670e);
                if (this.f12671f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f12671f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f12668b);
                break;
        }
        if (this.f12672g != null) {
            sb2.append(" tint=");
            sb2.append(this.f12672g);
        }
        if (this.f12673h != k) {
            sb2.append(" mode=");
            sb2.append(this.f12673h);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
