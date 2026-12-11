package p001a0;

import D0.c;
import X.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.uimanager.ViewProps;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.commons.codec.binary.BaseNCodec;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f7085d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f7086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseIntArray f7087f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7088a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7089b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7086e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f7087f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(GifError.ERR_D_NO_COLOR_MAP, 13);
        sparseIntArray.append(GifError.ERR_D_NOT_ENOUGH_MEM, 16);
        sparseIntArray.append(GifError.ERR_WRONG_RECORD, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(GifError.ERR_D_DATA_TOO_BIG, 15);
        sparseIntArray.append(GifError.ERR_NO_IMAG_DSCR, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(UMErrorCode.E_UM_BE_FILE_OVERSIZE, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(GifError.ERR_NO_IMAG_DSCR, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(GifError.ERR_D_NO_COLOR_MAP, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(GifError.ERR_WRONG_RECORD, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] d(Barrier barrier, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        int i10 = 0;
        while (i3 < strArrSplit.length) {
            String strTrim = strArrSplit[i3].trim();
            Object obj = null;
            try {
                iIntValue = p.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.f12639m;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.f12639m.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i10] = iIntValue;
            i3++;
            i10++;
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    public static i e(Context context, AttributeSet attributeSet, boolean z10) {
        int i3;
        int i10;
        i iVar = new i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? q.c : q.f7090a);
        l lVar = iVar.f6998b;
        m mVar = iVar.f7000e;
        k kVar = iVar.c;
        j jVar = iVar.f6999d;
        int[] iArr = f7085d;
        String[] strArr = a.f5592a;
        SparseIntArray sparseIntArray = f7086e;
        if (z10) {
            h hVar = new h();
            hVar.f6988a = new int[10];
            hVar.f6989b = new int[10];
            hVar.c = 0;
            hVar.f6990d = new int[10];
            hVar.f6991e = new float[10];
            hVar.f6992f = 0;
            hVar.f6993g = new int[5];
            hVar.f6994h = new String[5];
            hVar.f6995i = 0;
            hVar.j = new int[4];
            hVar.k = new boolean[4];
            hVar.f6996l = 0;
            kVar.getClass();
            jVar.getClass();
            mVar.getClass();
            int i11 = 0;
            for (int indexCount = typedArrayObtainStyledAttributes.getIndexCount(); i11 < indexCount; indexCount = i10) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = i11;
                switch (f7087f.get(index)) {
                    case 2:
                        i10 = indexCount;
                        hVar.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7011I));
                        continue;
                        i11 = i12 + 1;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case Opcodes.DUP /* 89 */:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i10 = indexCount;
                        sb2.append(Integer.toHexString(index));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 5:
                        i10 = indexCount;
                        hVar.c(5, typedArrayObtainStyledAttributes.getString(index));
                        continue;
                        i11 = i12 + 1;
                        break;
                    case 6:
                        i10 = indexCount;
                        hVar.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f7005C));
                        break;
                    case 7:
                        i10 = indexCount;
                        hVar.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f7006D));
                        break;
                    case 8:
                        i10 = indexCount;
                        hVar.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7012J));
                        break;
                    case 11:
                        i10 = indexCount;
                        hVar.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7018P));
                        break;
                    case 12:
                        i10 = indexCount;
                        hVar.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7019Q));
                        break;
                    case 13:
                        i10 = indexCount;
                        hVar.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7015M));
                        break;
                    case 14:
                        i10 = indexCount;
                        hVar.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7017O));
                        break;
                    case 15:
                        i10 = indexCount;
                        hVar.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7020R));
                        break;
                    case 16:
                        i10 = indexCount;
                        hVar.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7016N));
                        break;
                    case 17:
                        i10 = indexCount;
                        hVar.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f7033d));
                        break;
                    case 18:
                        i10 = indexCount;
                        hVar.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f7035e));
                        break;
                    case 19:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.f7037f), 19);
                        break;
                    case 20:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.w), 20);
                        break;
                    case 21:
                        i10 = indexCount;
                        hVar.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, jVar.c));
                        break;
                    case 22:
                        i10 = indexCount;
                        hVar.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, lVar.f7071a)]);
                        break;
                    case 23:
                        i10 = indexCount;
                        hVar.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, jVar.f7030b));
                        break;
                    case 24:
                        i10 = indexCount;
                        hVar.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7008F));
                        break;
                    case 27:
                        i10 = indexCount;
                        hVar.b(27, typedArrayObtainStyledAttributes.getInt(index, jVar.f7007E));
                        break;
                    case 28:
                        i10 = indexCount;
                        hVar.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7009G));
                        break;
                    case 31:
                        i10 = indexCount;
                        hVar.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7013K));
                        break;
                    case 34:
                        i10 = indexCount;
                        hVar.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7010H));
                        break;
                    case 37:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.x), 37);
                        break;
                    case 38:
                        i10 = indexCount;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, iVar.f6997a);
                        iVar.f6997a = resourceId;
                        hVar.b(38, resourceId);
                        break;
                    case 39:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.f7023U), 39);
                        break;
                    case 40:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.f7022T), 40);
                        break;
                    case 41:
                        i10 = indexCount;
                        hVar.b(41, typedArrayObtainStyledAttributes.getInt(index, jVar.V));
                        break;
                    case 42:
                        i10 = indexCount;
                        hVar.b(42, typedArrayObtainStyledAttributes.getInt(index, jVar.f7024W));
                        break;
                    case 43:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.c), 43);
                        break;
                    case 44:
                        i10 = indexCount;
                        hVar.d(44, true);
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.f7084m), 44);
                        break;
                    case 45:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f7076b), 45);
                        break;
                    case 46:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.c), 46);
                        break;
                    case 47:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f7077d), 47);
                        break;
                    case 48:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f7078e), 48);
                        break;
                    case 49:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.f7079f), 49);
                        break;
                    case 50:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.f7080g), 50);
                        break;
                    case 51:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.f7082i), 51);
                        break;
                    case 52:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.j), 52);
                        break;
                    case 53:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getDimension(index, mVar.k), 53);
                        break;
                    case 54:
                        i10 = indexCount;
                        hVar.b(54, typedArrayObtainStyledAttributes.getInt(index, jVar.f7025X));
                        break;
                    case 55:
                        i10 = indexCount;
                        hVar.b(55, typedArrayObtainStyledAttributes.getInt(index, jVar.f7026Y));
                        break;
                    case 56:
                        i10 = indexCount;
                        hVar.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7027Z));
                        break;
                    case 57:
                        i10 = indexCount;
                        hVar.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7029a0));
                        break;
                    case 58:
                        i10 = indexCount;
                        hVar.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7031b0));
                        break;
                    case 59:
                        i10 = indexCount;
                        hVar.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7032c0));
                        break;
                    case 60:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, mVar.f7075a), 60);
                        break;
                    case 62:
                        i10 = indexCount;
                        hVar.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7003A));
                        break;
                    case 63:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, jVar.f7004B), 63);
                        break;
                    case 64:
                        i10 = indexCount;
                        hVar.b(64, h(typedArrayObtainStyledAttributes, index, kVar.f7063a));
                        break;
                    case 65:
                        i10 = indexCount;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            hVar.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            hVar.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case 66:
                        i10 = indexCount;
                        hVar.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, kVar.f7066e), 67);
                        break;
                    case 68:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, lVar.f7073d), 68);
                        break;
                    case 69:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 69);
                        break;
                    case 70:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 70);
                        break;
                    case 71:
                        i10 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i10 = indexCount;
                        hVar.b(72, typedArrayObtainStyledAttributes.getInt(index, jVar.f7038f0));
                        break;
                    case 73:
                        i10 = indexCount;
                        hVar.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7040g0));
                        break;
                    case 74:
                        i10 = indexCount;
                        hVar.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i10 = indexCount;
                        hVar.d(75, typedArrayObtainStyledAttributes.getBoolean(index, jVar.f7051n0));
                        break;
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                        i10 = indexCount;
                        hVar.b(76, typedArrayObtainStyledAttributes.getInt(index, kVar.c));
                        break;
                    case 77:
                        i10 = indexCount;
                        hVar.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i10 = indexCount;
                        hVar.b(78, typedArrayObtainStyledAttributes.getInt(index, lVar.f7072b));
                        break;
                    case Opcodes.IASTORE /* 79 */:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, kVar.f7065d), 79);
                        break;
                    case 80:
                        i10 = indexCount;
                        hVar.d(80, typedArrayObtainStyledAttributes.getBoolean(index, jVar.f7047l0));
                        break;
                    case 81:
                        i10 = indexCount;
                        hVar.d(81, typedArrayObtainStyledAttributes.getBoolean(index, jVar.f7049m0));
                        break;
                    case 82:
                        i10 = indexCount;
                        hVar.b(82, typedArrayObtainStyledAttributes.getInteger(index, kVar.f7064b));
                        break;
                    case 83:
                        i10 = indexCount;
                        hVar.b(83, h(typedArrayObtainStyledAttributes, index, mVar.f7081h));
                        break;
                    case 84:
                        i10 = indexCount;
                        hVar.b(84, typedArrayObtainStyledAttributes.getInteger(index, kVar.f7068g));
                        break;
                    case 85:
                        i10 = indexCount;
                        hVar.a(typedArrayObtainStyledAttributes.getFloat(index, kVar.f7067f), 85);
                        break;
                    case 86:
                        i10 = indexCount;
                        int i13 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i13 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            kVar.f7070i = resourceId2;
                            hVar.b(89, resourceId2);
                            if (kVar.f7070i != -1) {
                                hVar.b(88, -2);
                            }
                        } else if (i13 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            kVar.f7069h = string;
                            hVar.c(90, string);
                            if (kVar.f7069h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                kVar.f7070i = resourceId3;
                                hVar.b(89, resourceId3);
                                hVar.b(88, -2);
                            } else {
                                hVar.b(88, -1);
                            }
                        } else {
                            hVar.b(88, typedArrayObtainStyledAttributes.getInteger(index, kVar.f7070i));
                        }
                        break;
                    case 87:
                        i10 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i10 = indexCount;
                        hVar.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7014L));
                        break;
                    case 94:
                        i10 = indexCount;
                        hVar.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f7021S));
                        break;
                    case 95:
                        i10 = indexCount;
                        i(hVar, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i10 = indexCount;
                        i(hVar, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i10 = indexCount;
                        hVar.b(97, typedArrayObtainStyledAttributes.getInt(index, jVar.f7053o0));
                        break;
                    case 98:
                        i10 = indexCount;
                        int i14 = androidx.constraintlayout.motion.widget.a.f12613q;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            iVar.f6997a = typedArrayObtainStyledAttributes.getResourceId(index, iVar.f6997a);
                        }
                        break;
                    case 99:
                        i10 = indexCount;
                        hVar.d(99, typedArrayObtainStyledAttributes.getBoolean(index, jVar.f7039g));
                        break;
                }
                i11 = i12 + 1;
            }
        } else {
            int i15 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i15 < indexCount2; indexCount2 = i3) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i15);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        kVar.getClass();
                        jVar.getClass();
                        mVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i3 = indexCount2;
                        jVar.f7054p = h(typedArrayObtainStyledAttributes, index2, jVar.f7054p);
                        continue;
                        i15++;
                        break;
                    case 2:
                        i3 = indexCount2;
                        jVar.f7011I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7011I);
                        continue;
                        i15++;
                        break;
                    case 3:
                        i3 = indexCount2;
                        jVar.f7052o = h(typedArrayObtainStyledAttributes, index2, jVar.f7052o);
                        continue;
                        i15++;
                        break;
                    case 4:
                        i3 = indexCount2;
                        jVar.f7050n = h(typedArrayObtainStyledAttributes, index2, jVar.f7050n);
                        continue;
                        i15++;
                        break;
                    case 5:
                        i3 = indexCount2;
                        jVar.f7061y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i15++;
                        break;
                    case 6:
                        i3 = indexCount2;
                        jVar.f7005C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, jVar.f7005C);
                        continue;
                        i15++;
                        break;
                    case 7:
                        i3 = indexCount2;
                        jVar.f7006D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, jVar.f7006D);
                        continue;
                        i15++;
                        break;
                    case 8:
                        i3 = indexCount2;
                        jVar.f7012J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7012J);
                        continue;
                        i15++;
                        break;
                    case 9:
                        i3 = indexCount2;
                        jVar.f7060v = h(typedArrayObtainStyledAttributes, index2, jVar.f7060v);
                        continue;
                        i15++;
                        break;
                    case 10:
                        i3 = indexCount2;
                        jVar.f7059u = h(typedArrayObtainStyledAttributes, index2, jVar.f7059u);
                        continue;
                        i15++;
                        break;
                    case 11:
                        i3 = indexCount2;
                        jVar.f7018P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7018P);
                        continue;
                        i15++;
                        break;
                    case 12:
                        i3 = indexCount2;
                        jVar.f7019Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7019Q);
                        continue;
                        i15++;
                        break;
                    case 13:
                        i3 = indexCount2;
                        jVar.f7015M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7015M);
                        continue;
                        i15++;
                        break;
                    case 14:
                        i3 = indexCount2;
                        jVar.f7017O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7017O);
                        continue;
                        i15++;
                        break;
                    case 15:
                        i3 = indexCount2;
                        jVar.f7020R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7020R);
                        continue;
                        i15++;
                        break;
                    case 16:
                        i3 = indexCount2;
                        jVar.f7016N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7016N);
                        continue;
                        i15++;
                        break;
                    case 17:
                        i3 = indexCount2;
                        jVar.f7033d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, jVar.f7033d);
                        continue;
                        i15++;
                        break;
                    case 18:
                        i3 = indexCount2;
                        jVar.f7035e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, jVar.f7035e);
                        continue;
                        i15++;
                        break;
                    case 19:
                        i3 = indexCount2;
                        jVar.f7037f = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f7037f);
                        continue;
                        i15++;
                        break;
                    case 20:
                        i3 = indexCount2;
                        jVar.w = typedArrayObtainStyledAttributes.getFloat(index2, jVar.w);
                        continue;
                        i15++;
                        break;
                    case 21:
                        i3 = indexCount2;
                        jVar.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, jVar.c);
                        continue;
                        i15++;
                        break;
                    case 22:
                        i3 = indexCount2;
                        int i16 = typedArrayObtainStyledAttributes.getInt(index2, lVar.f7071a);
                        lVar.f7071a = i16;
                        lVar.f7071a = iArr[i16];
                        continue;
                        i15++;
                        break;
                    case 23:
                        i3 = indexCount2;
                        jVar.f7030b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, jVar.f7030b);
                        continue;
                        i15++;
                        break;
                    case 24:
                        i3 = indexCount2;
                        jVar.f7008F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7008F);
                        continue;
                        i15++;
                        break;
                    case 25:
                        i3 = indexCount2;
                        jVar.f7041h = h(typedArrayObtainStyledAttributes, index2, jVar.f7041h);
                        continue;
                        i15++;
                        break;
                    case 26:
                        i3 = indexCount2;
                        jVar.f7043i = h(typedArrayObtainStyledAttributes, index2, jVar.f7043i);
                        continue;
                        i15++;
                        break;
                    case 27:
                        i3 = indexCount2;
                        jVar.f7007E = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7007E);
                        continue;
                        i15++;
                        break;
                    case 28:
                        i3 = indexCount2;
                        jVar.f7009G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7009G);
                        continue;
                        i15++;
                        break;
                    case 29:
                        i3 = indexCount2;
                        jVar.j = h(typedArrayObtainStyledAttributes, index2, jVar.j);
                        continue;
                        i15++;
                        break;
                    case 30:
                        i3 = indexCount2;
                        jVar.k = h(typedArrayObtainStyledAttributes, index2, jVar.k);
                        continue;
                        i15++;
                        break;
                    case 31:
                        i3 = indexCount2;
                        jVar.f7013K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7013K);
                        continue;
                        i15++;
                        break;
                    case 32:
                        i3 = indexCount2;
                        jVar.f7057s = h(typedArrayObtainStyledAttributes, index2, jVar.f7057s);
                        continue;
                        i15++;
                        break;
                    case 33:
                        i3 = indexCount2;
                        jVar.f7058t = h(typedArrayObtainStyledAttributes, index2, jVar.f7058t);
                        continue;
                        i15++;
                        break;
                    case 34:
                        i3 = indexCount2;
                        jVar.f7010H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7010H);
                        continue;
                        i15++;
                        break;
                    case 35:
                        i3 = indexCount2;
                        jVar.f7048m = h(typedArrayObtainStyledAttributes, index2, jVar.f7048m);
                        continue;
                        i15++;
                        break;
                    case 36:
                        i3 = indexCount2;
                        jVar.f7046l = h(typedArrayObtainStyledAttributes, index2, jVar.f7046l);
                        continue;
                        i15++;
                        break;
                    case 37:
                        i3 = indexCount2;
                        jVar.x = typedArrayObtainStyledAttributes.getFloat(index2, jVar.x);
                        continue;
                        i15++;
                        break;
                    case 38:
                        i3 = indexCount2;
                        iVar.f6997a = typedArrayObtainStyledAttributes.getResourceId(index2, iVar.f6997a);
                        continue;
                        i15++;
                        break;
                    case 39:
                        i3 = indexCount2;
                        jVar.f7023U = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f7023U);
                        continue;
                        i15++;
                        break;
                    case 40:
                        i3 = indexCount2;
                        jVar.f7022T = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f7022T);
                        continue;
                        i15++;
                        break;
                    case 41:
                        i3 = indexCount2;
                        jVar.V = typedArrayObtainStyledAttributes.getInt(index2, jVar.V);
                        continue;
                        i15++;
                        break;
                    case 42:
                        i3 = indexCount2;
                        jVar.f7024W = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7024W);
                        continue;
                        i15++;
                        break;
                    case 43:
                        i3 = indexCount2;
                        lVar.c = typedArrayObtainStyledAttributes.getFloat(index2, lVar.c);
                        continue;
                        i15++;
                        break;
                    case 44:
                        i3 = indexCount2;
                        mVar.f7083l = true;
                        mVar.f7084m = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f7084m);
                        continue;
                        i15++;
                        break;
                    case 45:
                        i3 = indexCount2;
                        mVar.f7076b = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f7076b);
                        continue;
                        i15++;
                        break;
                    case 46:
                        i3 = indexCount2;
                        mVar.c = typedArrayObtainStyledAttributes.getFloat(index2, mVar.c);
                        continue;
                        i15++;
                        break;
                    case 47:
                        i3 = indexCount2;
                        mVar.f7077d = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f7077d);
                        continue;
                        i15++;
                        break;
                    case 48:
                        i3 = indexCount2;
                        mVar.f7078e = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f7078e);
                        continue;
                        i15++;
                        break;
                    case 49:
                        i3 = indexCount2;
                        mVar.f7079f = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f7079f);
                        continue;
                        i15++;
                        break;
                    case 50:
                        i3 = indexCount2;
                        mVar.f7080g = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f7080g);
                        continue;
                        i15++;
                        break;
                    case 51:
                        i3 = indexCount2;
                        mVar.f7082i = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f7082i);
                        continue;
                        i15++;
                        break;
                    case 52:
                        i3 = indexCount2;
                        mVar.j = typedArrayObtainStyledAttributes.getDimension(index2, mVar.j);
                        continue;
                        i15++;
                        break;
                    case 53:
                        i3 = indexCount2;
                        mVar.k = typedArrayObtainStyledAttributes.getDimension(index2, mVar.k);
                        continue;
                        i15++;
                        break;
                    case 54:
                        i3 = indexCount2;
                        jVar.f7025X = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7025X);
                        continue;
                        i15++;
                        break;
                    case 55:
                        i3 = indexCount2;
                        jVar.f7026Y = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7026Y);
                        continue;
                        i15++;
                        break;
                    case 56:
                        i3 = indexCount2;
                        jVar.f7027Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7027Z);
                        continue;
                        i15++;
                        break;
                    case 57:
                        i3 = indexCount2;
                        jVar.f7029a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7029a0);
                        continue;
                        i15++;
                        break;
                    case 58:
                        i3 = indexCount2;
                        jVar.f7031b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7031b0);
                        continue;
                        i15++;
                        break;
                    case 59:
                        i3 = indexCount2;
                        jVar.f7032c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7032c0);
                        continue;
                        i15++;
                        break;
                    case 60:
                        i3 = indexCount2;
                        mVar.f7075a = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f7075a);
                        continue;
                        i15++;
                        break;
                    case 61:
                        i3 = indexCount2;
                        jVar.f7062z = h(typedArrayObtainStyledAttributes, index2, jVar.f7062z);
                        continue;
                        i15++;
                        break;
                    case 62:
                        i3 = indexCount2;
                        jVar.f7003A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7003A);
                        continue;
                        i15++;
                        break;
                    case 63:
                        i3 = indexCount2;
                        jVar.f7004B = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f7004B);
                        continue;
                        i15++;
                        break;
                    case 64:
                        i3 = indexCount2;
                        kVar.f7063a = h(typedArrayObtainStyledAttributes, index2, kVar.f7063a);
                        continue;
                        i15++;
                        break;
                    case 65:
                        i3 = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            kVar.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            kVar.getClass();
                        }
                        i15++;
                        break;
                    case 66:
                        i3 = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        kVar.getClass();
                        continue;
                        i15++;
                        break;
                    case 67:
                        i3 = indexCount2;
                        kVar.f7066e = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f7066e);
                        break;
                    case 68:
                        i3 = indexCount2;
                        lVar.f7073d = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f7073d);
                        break;
                    case 69:
                        i3 = indexCount2;
                        jVar.f7034d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i3 = indexCount2;
                        jVar.f7036e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i3 = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i3 = indexCount2;
                        jVar.f7038f0 = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7038f0);
                        break;
                    case 73:
                        i3 = indexCount2;
                        jVar.f7040g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7040g0);
                        break;
                    case 74:
                        i3 = indexCount2;
                        jVar.f7045j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i3 = indexCount2;
                        jVar.f7051n0 = typedArrayObtainStyledAttributes.getBoolean(index2, jVar.f7051n0);
                        break;
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                        i3 = indexCount2;
                        kVar.c = typedArrayObtainStyledAttributes.getInt(index2, kVar.c);
                        break;
                    case 77:
                        i3 = indexCount2;
                        jVar.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i3 = indexCount2;
                        lVar.f7072b = typedArrayObtainStyledAttributes.getInt(index2, lVar.f7072b);
                        break;
                    case Opcodes.IASTORE /* 79 */:
                        i3 = indexCount2;
                        kVar.f7065d = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f7065d);
                        break;
                    case 80:
                        i3 = indexCount2;
                        jVar.f7047l0 = typedArrayObtainStyledAttributes.getBoolean(index2, jVar.f7047l0);
                        break;
                    case 81:
                        i3 = indexCount2;
                        jVar.f7049m0 = typedArrayObtainStyledAttributes.getBoolean(index2, jVar.f7049m0);
                        break;
                    case 82:
                        i3 = indexCount2;
                        kVar.f7064b = typedArrayObtainStyledAttributes.getInteger(index2, kVar.f7064b);
                        break;
                    case 83:
                        i3 = indexCount2;
                        mVar.f7081h = h(typedArrayObtainStyledAttributes, index2, mVar.f7081h);
                        break;
                    case 84:
                        i3 = indexCount2;
                        kVar.f7068g = typedArrayObtainStyledAttributes.getInteger(index2, kVar.f7068g);
                        break;
                    case 85:
                        i3 = indexCount2;
                        kVar.f7067f = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f7067f);
                        break;
                    case 86:
                        i3 = indexCount2;
                        int i17 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i17 == 1) {
                            kVar.f7070i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i17 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            kVar.f7069h = string2;
                            if (string2.indexOf("/") > 0) {
                                kVar.f7070i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, kVar.f7070i);
                        }
                        break;
                    case 87:
                        i3 = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case Opcodes.DUP /* 89 */:
                    case 90:
                    default:
                        StringBuilder sb3 = new StringBuilder("Unknown attribute 0x");
                        i3 = indexCount2;
                        sb3.append(Integer.toHexString(index2));
                        sb3.append("   ");
                        sb3.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb3.toString());
                        break;
                    case 91:
                        i3 = indexCount2;
                        jVar.f7055q = h(typedArrayObtainStyledAttributes, index2, jVar.f7055q);
                        break;
                    case 92:
                        i3 = indexCount2;
                        jVar.f7056r = h(typedArrayObtainStyledAttributes, index2, jVar.f7056r);
                        break;
                    case 93:
                        i3 = indexCount2;
                        jVar.f7014L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7014L);
                        break;
                    case 94:
                        i3 = indexCount2;
                        jVar.f7021S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, jVar.f7021S);
                        break;
                    case 95:
                        i3 = indexCount2;
                        i(jVar, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i15++;
                        break;
                    case 96:
                        i3 = indexCount2;
                        i(jVar, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i3 = indexCount2;
                        jVar.f7053o0 = typedArrayObtainStyledAttributes.getInt(index2, jVar.f7053o0);
                        break;
                }
                i15++;
            }
            if (jVar.f7045j0 != null) {
                jVar.f7044i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return iVar;
    }

    public static int h(TypedArray typedArray, int i3, int i10) {
        int resourceId = typedArray.getResourceId(i3, i10);
        return resourceId == -1 ? typedArray.getInt(i3, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    public static void i(Object obj, TypedArray typedArray, int i3, int i10) {
        int dimensionPixelSize;
        h hVar;
        j jVar;
        e eVar;
        if (obj == null) {
            return;
        }
        int i11 = typedArray.peekValue(i3).type;
        boolean z10 = true;
        int i12 = 0;
        if (i11 != 3) {
            if (i11 != 5) {
                dimensionPixelSize = typedArray.getInt(i3, 0);
                if (dimensionPixelSize == -4) {
                    i12 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z10 = false;
                }
                if (obj instanceof e) {
                    eVar = (e) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) eVar).width = i12;
                        eVar.f6937W = z10;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar).height = i12;
                        eVar.f6938X = z10;
                        return;
                    }
                }
                if (obj instanceof j) {
                    jVar = (j) obj;
                    if (i10 == 0) {
                        jVar.f7030b = i12;
                        jVar.f7047l0 = z10;
                        return;
                    } else {
                        jVar.c = i12;
                        jVar.f7049m0 = z10;
                        return;
                    }
                }
                if (obj instanceof h) {
                    hVar = (h) obj;
                    if (i10 == 0) {
                        hVar.b(23, i12);
                        hVar.d(80, z10);
                        return;
                    } else {
                        hVar.b(21, i12);
                        hVar.d(81, z10);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i3, 0);
            z10 = false;
            i12 = dimensionPixelSize;
            if (obj instanceof e) {
                eVar = (e) obj;
                if (i10 == 0) {
                    ((ViewGroup.MarginLayoutParams) eVar).width = i12;
                    eVar.f6937W = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) eVar).height = i12;
                    eVar.f6938X = z10;
                    return;
                }
            }
            if (obj instanceof j) {
                jVar = (j) obj;
                if (i10 == 0) {
                    jVar.f7030b = i12;
                    jVar.f7047l0 = z10;
                    return;
                } else {
                    jVar.c = i12;
                    jVar.f7049m0 = z10;
                    return;
                }
            }
            if (obj instanceof h) {
                hVar = (h) obj;
                if (i10 == 0) {
                    hVar.b(23, i12);
                    hVar.d(80, z10);
                    return;
                } else {
                    hVar.b(21, i12);
                    hVar.d(81, z10);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i3);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if (MapBundleKey.OfflineMapKey.OFFLINE_RATION.equalsIgnoreCase(strTrim)) {
                if (obj instanceof e) {
                    e eVar2 = (e) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) eVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar2).height = 0;
                    }
                    j(eVar2, strTrim2);
                    return;
                }
                if (obj instanceof j) {
                    ((j) obj).f7061y = strTrim2;
                    return;
                } else {
                    if (obj instanceof h) {
                        ((h) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof e) {
                        e eVar3 = (e) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) eVar3).width = 0;
                            eVar3.f6923H = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) eVar3).height = 0;
                            eVar3.f6924I = f10;
                            return;
                        }
                    }
                    if (obj instanceof j) {
                        j jVar2 = (j) obj;
                        if (i10 == 0) {
                            jVar2.f7030b = 0;
                            jVar2.f7023U = f10;
                            return;
                        } else {
                            jVar2.c = 0;
                            jVar2.f7022T = f10;
                            return;
                        }
                    }
                    if (obj instanceof h) {
                        h hVar2 = (h) obj;
                        if (i10 == 0) {
                            hVar2.b(23, 0);
                            hVar2.a(f10, 39);
                            return;
                        } else {
                            hVar2.b(21, 0);
                            hVar2.a(f10, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof e) {
                        e eVar4 = (e) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) eVar4).width = 0;
                            eVar4.f6933R = fMax;
                            eVar4.f6927L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) eVar4).height = 0;
                            eVar4.f6934S = fMax;
                            eVar4.f6928M = 2;
                            return;
                        }
                    }
                    if (obj instanceof j) {
                        j jVar3 = (j) obj;
                        if (i10 == 0) {
                            jVar3.f7030b = 0;
                            jVar3.f7034d0 = fMax;
                            jVar3.f7025X = 2;
                            return;
                        } else {
                            jVar3.c = 0;
                            jVar3.f7036e0 = fMax;
                            jVar3.f7026Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof h) {
                        h hVar3 = (h) obj;
                        if (i10 == 0) {
                            hVar3.b(23, 0);
                            hVar3.b(54, 2);
                        } else {
                            hVar3.b(21, 0);
                            hVar3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void j(e eVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i3 = 0;
            int i10 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i3 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i10 = i3;
                i3 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i3);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i3, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
                            if (i10 == 1) {
                                Math.abs(f11 / f10);
                            } else {
                                Math.abs(f10 / f11);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        eVar.f6922G = str;
    }

    public static String k(int i3) {
        switch (i3) {
            case 1:
                return ViewProps.LEFT;
            case 2:
                return ViewProps.RIGHT;
            case 3:
                return ViewProps.TOP;
            case 4:
                return ViewProps.BOTTOM;
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return ViewProps.END;
            default:
                return "undefined";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i3;
        HashMap map;
        String resourceEntryName;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = nVar.c;
        HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id2))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb2.append(resourceEntryName);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (nVar.f7089b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (map2.containsKey(Integer.valueOf(id2))) {
                        hashSet2.remove(Integer.valueOf(id2));
                        i iVar = (i) map2.get(Integer.valueOf(id2));
                        if (iVar != null) {
                            l lVar = iVar.f6998b;
                            j jVar = iVar.f6999d;
                            m mVar = iVar.f7000e;
                            if (childAt instanceof Barrier) {
                                jVar.f7042h0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(jVar.f7038f0);
                                barrier.setMargin(jVar.f7040g0);
                                barrier.setAllowsGoneWidget(jVar.f7051n0);
                                int[] iArr = jVar.f7044i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = jVar.f7045j0;
                                    if (str != null) {
                                        int[] iArrD = d(barrier, str);
                                        jVar.f7044i0 = iArrD;
                                        barrier.setReferencedIds(iArrD);
                                    }
                                }
                            }
                            e eVar = (e) childAt.getLayoutParams();
                            eVar.a();
                            iVar.a(eVar);
                            HashMap map3 = iVar.f7001f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                a aVar = (a) map3.get(str2);
                                HashSet hashSet3 = hashSet2;
                                String strK = !aVar.f6902a ? c.k(TmpConstant.PROPERTY_IDENTIFIER_SET, str2) : str2;
                                int i11 = i10;
                                try {
                                    int iOrdinal = aVar.f6903b.ordinal();
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (iOrdinal) {
                                        case 0:
                                            map = map3;
                                            cls.getMethod(strK, cls3).invoke(childAt, Integer.valueOf(aVar.c));
                                            break;
                                        case 1:
                                            map = map3;
                                            cls.getMethod(strK, cls2).invoke(childAt, Float.valueOf(aVar.f6904d));
                                            break;
                                        case 2:
                                            map = map3;
                                            cls.getMethod(strK, cls3).invoke(childAt, Integer.valueOf(aVar.f6907g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(strK, Drawable.class);
                                            map = map3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(aVar.f6907g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e10) {
                                                e = e10;
                                                StringBuilder sbS = c.s(" Custom Attribute \"", str2, "\" not found on ");
                                                sbS.append(cls.getName());
                                                Log.e("TransitionLayout", sbS.toString(), e);
                                            } catch (NoSuchMethodException e11) {
                                                e = e11;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strK, e);
                                            } catch (InvocationTargetException e12) {
                                                e = e12;
                                                StringBuilder sbS2 = c.s(" Custom Attribute \"", str2, "\" not found on ");
                                                sbS2.append(cls.getName());
                                                Log.e("TransitionLayout", sbS2.toString(), e);
                                            }
                                            break;
                                        case 4:
                                            cls.getMethod(strK, CharSequence.class).invoke(childAt, aVar.f6905e);
                                            map = map3;
                                            break;
                                        case 5:
                                            cls.getMethod(strK, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar.f6906f));
                                            map = map3;
                                            break;
                                        case 6:
                                            cls.getMethod(strK, cls2).invoke(childAt, Float.valueOf(aVar.f6904d));
                                            map = map3;
                                            break;
                                        case 7:
                                            cls.getMethod(strK, cls3).invoke(childAt, Integer.valueOf(aVar.c));
                                            map = map3;
                                            break;
                                        default:
                                            map = map3;
                                            break;
                                    }
                                } catch (IllegalAccessException e13) {
                                    e = e13;
                                    map = map3;
                                } catch (NoSuchMethodException e14) {
                                    e = e14;
                                    map = map3;
                                } catch (InvocationTargetException e15) {
                                    e = e15;
                                    map = map3;
                                }
                                hashSet2 = hashSet3;
                                i10 = i11;
                                map3 = map;
                            }
                            hashSet = hashSet2;
                            i3 = i10;
                            childAt.setLayoutParams(eVar);
                            if (lVar.f7072b == 0) {
                                childAt.setVisibility(lVar.f7071a);
                            }
                            childAt.setAlpha(lVar.c);
                            childAt.setRotation(mVar.f7075a);
                            childAt.setRotationX(mVar.f7076b);
                            childAt.setRotationY(mVar.c);
                            childAt.setScaleX(mVar.f7077d);
                            childAt.setScaleY(mVar.f7078e);
                            if (mVar.f7081h != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(mVar.f7081h);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(mVar.f7079f)) {
                                    childAt.setPivotX(mVar.f7079f);
                                }
                                if (!Float.isNaN(mVar.f7080g)) {
                                    childAt.setPivotY(mVar.f7080g);
                                }
                            }
                            childAt.setTranslationX(mVar.f7082i);
                            childAt.setTranslationY(mVar.j);
                            childAt.setTranslationZ(mVar.k);
                            if (mVar.f7083l) {
                                childAt.setElevation(mVar.f7084m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i3 = i10;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
                i10 = i3 + 1;
                nVar = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i3 = i10;
            i10 = i3 + 1;
            nVar = this;
            hashSet2 = hashSet;
        }
        for (Integer num : hashSet2) {
            i iVar2 = (i) map2.get(num);
            if (iVar2 != null) {
                j jVar2 = iVar2.f6999d;
                if (jVar2.f7042h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = jVar2.f7044i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str3 = jVar2.f7045j0;
                        if (str3 != null) {
                            int[] iArrD2 = d(barrier2, str3);
                            jVar2.f7044i0 = iArrD2;
                            barrier2.setReferencedIds(iArrD2);
                        }
                    }
                    barrier2.setType(jVar2.f7038f0);
                    barrier2.setMargin(jVar2.f7040g0);
                    e eVarA = ConstraintLayout.a();
                    barrier2.k();
                    iVar2.a(eVarA);
                    constraintLayout.addView(barrier2, eVarA);
                }
                if (jVar2.f7028a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    e eVarA2 = ConstraintLayout.a();
                    iVar2.a(eVarA2);
                    constraintLayout.addView(guideline, eVarA2);
                }
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = constraintLayout.getChildAt(i12);
            if (childAt2 instanceof b) {
                ((b) childAt2).f(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i3;
        HashMap map;
        int i10;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = nVar.c;
        map2.clear();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = constraintLayout.getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (nVar.f7089b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map2.containsKey(Integer.valueOf(id2))) {
                map2.put(Integer.valueOf(id2), new i());
            }
            i iVar = (i) map2.get(Integer.valueOf(id2));
            if (iVar == null) {
                i3 = childCount;
                map = map2;
                i10 = i11;
            } else {
                l lVar = iVar.f6998b;
                j jVar = iVar.f6999d;
                m mVar = iVar.f7000e;
                i3 = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i10 = i11;
                HashMap map4 = nVar.f7088a;
                for (String str : map4.keySet()) {
                    a aVar = (a) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e10) {
                        StringBuilder sbS = c.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS.append(cls.getName());
                        Log.e("TransitionLayout", sbS.toString(), e10);
                    } catch (NoSuchMethodException e11) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e11);
                    } catch (InvocationTargetException e12) {
                        StringBuilder sbS2 = c.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS2.append(cls.getName());
                        Log.e("TransitionLayout", sbS2.toString(), e12);
                    }
                    map4 = map5;
                }
                iVar.f7001f = map3;
                iVar.f6997a = id2;
                jVar.f7041h = eVar.f6948e;
                jVar.f7043i = eVar.f6950f;
                jVar.j = eVar.f6952g;
                jVar.k = eVar.f6954h;
                jVar.f7046l = eVar.f6956i;
                jVar.f7048m = eVar.j;
                jVar.f7050n = eVar.k;
                jVar.f7052o = eVar.f6959l;
                jVar.f7054p = eVar.f6961m;
                jVar.f7055q = eVar.f6963n;
                jVar.f7056r = eVar.f6965o;
                jVar.f7057s = eVar.f6971s;
                jVar.f7058t = eVar.f6972t;
                jVar.f7059u = eVar.f6973u;
                jVar.f7060v = eVar.f6974v;
                jVar.w = eVar.f6920E;
                jVar.x = eVar.f6921F;
                jVar.f7061y = eVar.f6922G;
                jVar.f7062z = eVar.f6967p;
                jVar.f7003A = eVar.f6969q;
                jVar.f7004B = eVar.f6970r;
                jVar.f7005C = eVar.f6935T;
                jVar.f7006D = eVar.f6936U;
                jVar.f7007E = eVar.V;
                jVar.f7037f = eVar.c;
                jVar.f7033d = eVar.f6941a;
                jVar.f7035e = eVar.f6943b;
                jVar.f7030b = ((ViewGroup.MarginLayoutParams) eVar).width;
                jVar.c = ((ViewGroup.MarginLayoutParams) eVar).height;
                jVar.f7008F = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                jVar.f7009G = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
                jVar.f7010H = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                jVar.f7011I = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                jVar.f7014L = eVar.f6919D;
                jVar.f7022T = eVar.f6924I;
                jVar.f7023U = eVar.f6923H;
                jVar.f7024W = eVar.f6926K;
                jVar.V = eVar.f6925J;
                jVar.f7047l0 = eVar.f6937W;
                jVar.f7049m0 = eVar.f6938X;
                jVar.f7025X = eVar.f6927L;
                jVar.f7026Y = eVar.f6928M;
                jVar.f7027Z = eVar.f6931P;
                jVar.f7029a0 = eVar.f6932Q;
                jVar.f7031b0 = eVar.f6929N;
                jVar.f7032c0 = eVar.f6930O;
                jVar.f7034d0 = eVar.f6933R;
                jVar.f7036e0 = eVar.f6934S;
                jVar.k0 = eVar.f6939Y;
                jVar.f7016N = eVar.x;
                jVar.f7018P = eVar.f6976z;
                jVar.f7015M = eVar.w;
                jVar.f7017O = eVar.f6975y;
                jVar.f7020R = eVar.f6916A;
                jVar.f7019Q = eVar.f6917B;
                jVar.f7021S = eVar.f6918C;
                jVar.f7053o0 = eVar.f6940Z;
                jVar.f7012J = eVar.getMarginEnd();
                jVar.f7013K = eVar.getMarginStart();
                lVar.f7071a = childAt.getVisibility();
                lVar.c = childAt.getAlpha();
                mVar.f7075a = childAt.getRotation();
                mVar.f7076b = childAt.getRotationX();
                mVar.c = childAt.getRotationY();
                mVar.f7077d = childAt.getScaleX();
                mVar.f7078e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    mVar.f7079f = pivotX;
                    mVar.f7080g = pivotY;
                }
                mVar.f7082i = childAt.getTranslationX();
                mVar.j = childAt.getTranslationY();
                mVar.k = childAt.getTranslationZ();
                if (mVar.f7083l) {
                    mVar.f7084m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    jVar.f7051n0 = barrier.getAllowsGoneWidget();
                    jVar.f7044i0 = barrier.getReferencedIds();
                    jVar.f7038f0 = barrier.getType();
                    jVar.f7040g0 = barrier.getMargin();
                }
            }
            i11 = i10 + 1;
            nVar = this;
            childCount = i3;
            map2 = map;
        }
    }

    public final void c(int i3, int i10, int i11) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.c;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i3), new i());
        }
        i iVar = (i) map.get(Integer.valueOf(i3));
        if (iVar == null) {
            return;
        }
        j jVar = iVar.f6999d;
        switch (i10) {
            case 1:
                if (i11 == 1) {
                    jVar.f7041h = 0;
                    jVar.f7043i = -1;
                    return;
                } else if (i11 == 2) {
                    jVar.f7043i = 0;
                    jVar.f7041h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + k(i11) + " undefined");
                }
            case 2:
                if (i11 == 1) {
                    jVar.j = 0;
                    jVar.k = -1;
                    return;
                } else if (i11 == 2) {
                    jVar.k = 0;
                    jVar.j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
            case 3:
                if (i11 == 3) {
                    jVar.f7046l = 0;
                    jVar.f7048m = -1;
                    jVar.f7054p = -1;
                    jVar.f7055q = -1;
                    jVar.f7056r = -1;
                    return;
                }
                if (i11 != 4) {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
                jVar.f7048m = 0;
                jVar.f7046l = -1;
                jVar.f7054p = -1;
                jVar.f7055q = -1;
                jVar.f7056r = -1;
                return;
            case 4:
                if (i11 == 4) {
                    jVar.f7052o = 0;
                    jVar.f7050n = -1;
                    jVar.f7054p = -1;
                    jVar.f7055q = -1;
                    jVar.f7056r = -1;
                    return;
                }
                if (i11 != 3) {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
                jVar.f7050n = 0;
                jVar.f7052o = -1;
                jVar.f7054p = -1;
                jVar.f7055q = -1;
                jVar.f7056r = -1;
                return;
            case 5:
                if (i11 == 5) {
                    jVar.f7054p = 0;
                    jVar.f7052o = -1;
                    jVar.f7050n = -1;
                    jVar.f7046l = -1;
                    jVar.f7048m = -1;
                    return;
                }
                if (i11 == 3) {
                    jVar.f7055q = 0;
                    jVar.f7052o = -1;
                    jVar.f7050n = -1;
                    jVar.f7046l = -1;
                    jVar.f7048m = -1;
                    return;
                }
                if (i11 != 4) {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
                jVar.f7056r = 0;
                jVar.f7052o = -1;
                jVar.f7050n = -1;
                jVar.f7046l = -1;
                jVar.f7048m = -1;
                return;
            case 6:
                if (i11 == 6) {
                    jVar.f7058t = 0;
                    jVar.f7057s = -1;
                    return;
                } else if (i11 == 7) {
                    jVar.f7057s = 0;
                    jVar.f7058t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
            case 7:
                if (i11 == 7) {
                    jVar.f7060v = 0;
                    jVar.f7059u = -1;
                    return;
                } else if (i11 == 6) {
                    jVar.f7059u = 0;
                    jVar.f7060v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + k(i11) + " undefined");
                }
            default:
                throw new IllegalArgumentException(k(i10) + " to " + k(i11) + " unknown");
        }
    }

    public final i f(int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.c;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i3), new i());
        }
        return (i) map.get(Integer.valueOf(i3));
    }

    public final void g(int i3, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    i iVarE = e(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        iVarE.f6999d.f7028a = true;
                    }
                    this.c.put(Integer.valueOf(iVarE.f6997a), iVarE);
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintSet", "Error parsing resource: " + i3, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintSet", "Error parsing resource: " + i3, e11);
        }
    }
}
