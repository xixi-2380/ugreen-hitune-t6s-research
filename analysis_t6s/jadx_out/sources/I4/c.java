package I4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2655b = new b();
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2661i;
    public final int j;
    public final int k;

    public c(Context context, b bVar) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        b bVar2 = bVar == null ? new b() : bVar;
        int i3 = bVar2.f2633a;
        if (i3 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i3);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i3));
                notFoundException.initCause(e10);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayH = k.h(context, attributeSet, F4.a.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayH.getDimensionPixelSize(4, -1);
        this.f2661i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f2656d = typedArrayH.getDimensionPixelSize(14, -1);
        this.f2657e = typedArrayH.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f2659g = typedArrayH.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f2658f = typedArrayH.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f2660h = typedArrayH.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayH.getInt(24, 1);
        b bVar3 = this.f2655b;
        int i10 = bVar2.f2640i;
        bVar3.f2640i = i10 == -2 ? 255 : i10;
        int i11 = bVar2.k;
        if (i11 != -2) {
            bVar3.k = i11;
        } else if (typedArrayH.hasValue(23)) {
            this.f2655b.k = typedArrayH.getInt(23, 0);
        } else {
            this.f2655b.k = -1;
        }
        String str = bVar2.j;
        if (str != null) {
            this.f2655b.j = str;
        } else if (typedArrayH.hasValue(7)) {
            this.f2655b.j = typedArrayH.getString(7);
        }
        b bVar4 = this.f2655b;
        bVar4.f2644o = bVar2.f2644o;
        CharSequence charSequence = bVar2.f2645p;
        bVar4.f2645p = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        b bVar5 = this.f2655b;
        int i12 = bVar2.f2646q;
        bVar5.f2646q = i12 == 0 ? R.plurals.mtrl_badge_content_description : i12;
        int i13 = bVar2.f2647r;
        bVar5.f2647r = i13 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i13;
        Boolean bool = bVar2.f2649t;
        bVar5.f2649t = Boolean.valueOf(bool == null || bool.booleanValue());
        b bVar6 = this.f2655b;
        int i14 = bVar2.f2641l;
        bVar6.f2641l = i14 == -2 ? typedArrayH.getInt(21, -2) : i14;
        b bVar7 = this.f2655b;
        int i15 = bVar2.f2642m;
        bVar7.f2642m = i15 == -2 ? typedArrayH.getInt(22, -2) : i15;
        b bVar8 = this.f2655b;
        Integer num = bVar2.f2636e;
        bVar8.f2636e = Integer.valueOf(num == null ? typedArrayH.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        b bVar9 = this.f2655b;
        Integer num2 = bVar2.f2637f;
        bVar9.f2637f = Integer.valueOf(num2 == null ? typedArrayH.getResourceId(6, 0) : num2.intValue());
        b bVar10 = this.f2655b;
        Integer num3 = bVar2.f2638g;
        bVar10.f2638g = Integer.valueOf(num3 == null ? typedArrayH.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        b bVar11 = this.f2655b;
        Integer num4 = bVar2.f2639h;
        bVar11.f2639h = Integer.valueOf(num4 == null ? typedArrayH.getResourceId(16, 0) : num4.intValue());
        b bVar12 = this.f2655b;
        Integer num5 = bVar2.f2634b;
        bVar12.f2634b = Integer.valueOf(num5 == null ? com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayH, 1).getDefaultColor() : num5.intValue());
        b bVar13 = this.f2655b;
        Integer num6 = bVar2.f2635d;
        bVar13.f2635d = Integer.valueOf(num6 == null ? typedArrayH.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = bVar2.c;
        if (num7 != null) {
            this.f2655b.c = num7;
        } else if (typedArrayH.hasValue(9)) {
            this.f2655b.c = Integer.valueOf(com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayH, 9).getDefaultColor());
        } else {
            int iIntValue = this.f2655b.f2635d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, F4.a.f1691J);
            typedArrayObtainStyledAttributes.getDimension(0, CropImageView.DEFAULT_ASPECT_RATIO);
            ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 3);
            com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 4);
            com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i16 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i16, 0);
            typedArrayObtainStyledAttributes.getString(i16);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, CropImageView.DEFAULT_ASPECT_RATIO);
            typedArrayObtainStyledAttributes.getFloat(8, CropImageView.DEFAULT_ASPECT_RATIO);
            typedArrayObtainStyledAttributes.getFloat(9, CropImageView.DEFAULT_ASPECT_RATIO);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, F4.a.f1714y);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, CropImageView.DEFAULT_ASPECT_RATIO);
            typedArrayObtainStyledAttributes2.recycle();
            this.f2655b.c = Integer.valueOf(colorStateListU.getDefaultColor());
        }
        b bVar14 = this.f2655b;
        Integer num8 = bVar2.f2648s;
        bVar14.f2648s = Integer.valueOf(num8 == null ? typedArrayH.getInt(2, 8388661) : num8.intValue());
        b bVar15 = this.f2655b;
        Integer num9 = bVar2.f2650u;
        bVar15.f2650u = Integer.valueOf(num9 == null ? typedArrayH.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        b bVar16 = this.f2655b;
        Integer num10 = bVar2.f2651v;
        bVar16.f2651v = Integer.valueOf(num10 == null ? typedArrayH.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        b bVar17 = this.f2655b;
        Integer num11 = bVar2.w;
        bVar17.w = Integer.valueOf(num11 == null ? typedArrayH.getDimensionPixelOffset(18, 0) : num11.intValue());
        b bVar18 = this.f2655b;
        Integer num12 = bVar2.x;
        bVar18.x = Integer.valueOf(num12 == null ? typedArrayH.getDimensionPixelOffset(25, 0) : num12.intValue());
        b bVar19 = this.f2655b;
        Integer num13 = bVar2.f2652y;
        bVar19.f2652y = Integer.valueOf(num13 == null ? typedArrayH.getDimensionPixelOffset(19, bVar19.w.intValue()) : num13.intValue());
        b bVar20 = this.f2655b;
        Integer num14 = bVar2.f2653z;
        bVar20.f2653z = Integer.valueOf(num14 == null ? typedArrayH.getDimensionPixelOffset(26, bVar20.x.intValue()) : num14.intValue());
        b bVar21 = this.f2655b;
        Integer num15 = bVar2.f2631C;
        bVar21.f2631C = Integer.valueOf(num15 == null ? typedArrayH.getDimensionPixelOffset(20, 0) : num15.intValue());
        b bVar22 = this.f2655b;
        Integer num16 = bVar2.f2629A;
        bVar22.f2629A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        b bVar23 = this.f2655b;
        Integer num17 = bVar2.f2630B;
        bVar23.f2630B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        b bVar24 = this.f2655b;
        Boolean bool2 = bVar2.f2632D;
        bVar24.f2632D = Boolean.valueOf(bool2 == null ? typedArrayH.getBoolean(0, false) : bool2.booleanValue());
        typedArrayH.recycle();
        Locale locale = bVar2.f2643n;
        if (locale == null) {
            this.f2655b.f2643n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f2655b.f2643n = locale;
        }
        this.f2654a = bVar2;
    }

    public final boolean a() {
        return this.f2655b.j != null;
    }
}
