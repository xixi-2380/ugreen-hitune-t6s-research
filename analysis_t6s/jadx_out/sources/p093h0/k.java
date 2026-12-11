package p093h0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.facebook.imagepipeline.nativecode.b;
import com.facebook.react.common.assets.ReactFontManager;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p081g0.e;
import p081g0.f;
import p143l0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends b {
    public static Font s0(FontFamily fontFamily, int i3) {
        FontStyle fontStyle = new FontStyle((i3 & 1) != 0 ? ReactFontManager.TypefaceStyle.BOLD : 400, (i3 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iU0 = u0(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            Font font2 = fontFamily.getFont(i10);
            int iU1 = u0(fontStyle, font2.getStyle());
            if (iU1 < iU0) {
                font = font2;
                iU0 = iU1;
            }
        }
        return font;
    }

    public static FontFamily t0(h[] hVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (h hVar : hVarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(hVar.f35440a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.c).setSlant(hVar.f35442d ? 1 : 0).setTtcIndex(hVar.f35441b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException e10) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int u0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface p(Context context, e eVar, Resources resources, int i3) {
        try {
            FontFamily.Builder builder = null;
            for (f fVar : eVar.f30430a) {
                try {
                    Font fontBuild = new Font.Builder(resources, fVar.f30435f).setWeight(fVar.f30432b).setSlant(fVar.c ? 1 : 0).setTtcIndex(fVar.f30434e).setFontVariationSettings(fVar.f30433d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(s0(fontFamilyBuild, i3).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface q(Context context, h[] hVarArr, int i3) {
        try {
            FontFamily fontFamilyT0 = t0(hVarArr, context.getContentResolver());
            if (fontFamilyT0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyT0).setStyle(s0(fontFamilyT0, i3).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface r(List list, Context context, int i3) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyT0 = t0((h[]) list.get(0), contentResolver);
            if (fontFamilyT0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyT0);
            for (int i10 = 1; i10 < list.size(); i10++) {
                FontFamily fontFamilyT1 = t0((h[]) list.get(i10), contentResolver);
                if (fontFamilyT1 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyT1);
                }
            }
            return customFallbackBuilder.setStyle(s0(fontFamilyT0, i3).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface s(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface t(Context context, Resources resources, int i3, String str, int i10) {
        try {
            Font fontBuild = new Font.Builder(resources, i3).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final h z(h[] hVarArr, int i3) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
