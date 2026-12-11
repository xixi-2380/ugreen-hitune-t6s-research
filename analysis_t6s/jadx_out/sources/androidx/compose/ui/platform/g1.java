package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.compose.runtime.AbstractC0695p;
import com.ugreen.iot.R;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.AbstractC2086k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f11954a = new LinkedHashMap();

    public static final kotlinx.coroutines.flow.T0 a(Context context) {
        kotlinx.coroutines.flow.T0 t3;
        LinkedHashMap linkedHashMap = f11954a;
        synchronized (linkedHashMap) {
            try {
                Object objR = linkedHashMap.get(context);
                if (objR == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(-1, 6, null);
                    kotlinx.coroutines.flow.H0 h10 = new kotlinx.coroutines.flow.H0(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new f1(cVarA, com.bumptech.glide.d.u(Looper.getMainLooper())), cVarA, context, null));
                    kotlinx.coroutines.y0 y0VarE = kotlinx.coroutines.D.e();
                    Zc.e eVar = kotlinx.coroutines.L.f35054a;
                    objR = AbstractC2086k.r(h10, new kotlinx.coroutines.internal.e(G2.a.H(kotlinx.coroutines.internal.m.f35302a, y0VarE)), new kotlinx.coroutines.flow.S0(0L), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objR);
                }
                t3 = (kotlinx.coroutines.flow.T0) objR;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t3;
    }

    public static final AbstractC0695p b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC0695p) {
            return (AbstractC0695p) tag;
        }
        return null;
    }
}
