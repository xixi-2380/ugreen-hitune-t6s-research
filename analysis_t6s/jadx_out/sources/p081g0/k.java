package p081g0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.collection.m;
import com.jieli.jl_bt_ota.impl.e;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p093h0.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f30444a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f30445b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(int i3, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i3, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public static Typeface b(Context context, int i3, TypedValue typedValue, int i10, b bVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i3) + "\" (" + Integer.toHexString(i3) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i11 = typedValue.assetCookie;
            m mVar = f.f30722b;
            Typeface typeface = (Typeface) mVar.g(f.b(resources, i3, string, i11, i10));
            if (typeface != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new e(10, bVar, typeface));
                }
                typefaceA = typeface;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d dVarI = b.i(resources.getXml(i3), resources);
                        if (dVarI == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (bVar != null) {
                                bVar.a(-3);
                            }
                        } else {
                            typefaceA = f.a(context, dVarI, resources, i3, string, typedValue.assetCookie, i10, bVar, z10);
                        }
                    } else {
                        int i12 = typedValue.assetCookie;
                        Typeface typefaceT = f.f30721a.t(context, resources, i3, string, i10);
                        if (typefaceT != null) {
                            mVar.k(f.b(resources, i3, string, i12, i10), typefaceT);
                        }
                        if (bVar != null) {
                            if (typefaceT != null) {
                                new Handler(Looper.getMainLooper()).post(new e(10, bVar, typefaceT));
                            } else {
                                bVar.a(-3);
                            }
                        }
                        typefaceA = typefaceT;
                    }
                } catch (IOException e10) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e10);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                } catch (XmlPullParserException e11) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e11);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                }
            }
        } else if (bVar != null) {
            bVar.a(-3);
        }
        if (typefaceA != null || bVar != null || z11) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i3) + " could not be retrieved.");
    }
}
