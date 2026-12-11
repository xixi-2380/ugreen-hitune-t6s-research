package com.caverock.androidsvg;

import android.util.Log;
import androidx.compose.runtime.P0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f19797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P0 f19798b;
    public HashMap c;

    /* JADX WARN: Multi-variable type inference failed */
    public static W b(U u3, String str) {
        W wB;
        W w = (W) u3;
        if (str.equals(w.c)) {
            return w;
        }
        for (Object obj : u3.getChildren()) {
            if (obj instanceof W) {
                W w3 = (W) obj;
                if (str.equals(w3.c)) {
                    return w3;
                }
                if ((obj instanceof U) && (wB = b((U) obj, str)) != null) {
                    return wB;
                }
            }
        }
        return null;
    }

    public static p0 c(InputStream inputStream) {
        I0 i3 = new I0();
        i3.f19662a = null;
        i3.f19663b = null;
        i3.c = false;
        i3.f19665e = false;
        i3.f19666f = null;
        i3.f19667g = null;
        i3.f19668h = false;
        i3.f19669i = null;
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i10 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i10 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            i3.B(inputStream);
            return i3.f19662a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    public final F.b a() {
        SVG$Unit sVG$Unit;
        SVG$Unit sVG$Unit2;
        SVG$Unit sVG$Unit3;
        SVG$Unit sVG$Unit4;
        float fD;
        SVG$Unit sVG$Unit5;
        Q q3 = this.f19797a;
        B b10 = q3.f19721r;
        B b11 = q3.f19722s;
        if (b10 == null || b10.h() || (sVG$Unit = b10.f19635b) == (sVG$Unit2 = SVG$Unit.percent) || sVG$Unit == (sVG$Unit3 = SVG$Unit.em) || sVG$Unit == (sVG$Unit4 = SVG$Unit.ex)) {
            return new F.b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fD2 = b10.d();
        if (b11 == null) {
            F.b bVar = this.f19797a.f19756o;
            fD = bVar != null ? (bVar.f1549e * fD2) / bVar.f1548d : fD2;
        } else {
            if (b11.h() || (sVG$Unit5 = b11.f19635b) == sVG$Unit2 || sVG$Unit5 == sVG$Unit3 || sVG$Unit5 == sVG$Unit4) {
                return new F.b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fD = b11.d();
        }
        return new F.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fD2, fD);
    }

    public final W d(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        String strReplace = str.replace("\\\n", "").replace("\\A", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        if (strReplace.length() <= 1 || !strReplace.startsWith(MqttTopic.MULTI_LEVEL_WILDCARD)) {
            return null;
        }
        String strSubstring = strReplace.substring(1);
        HashMap map = this.c;
        if (strSubstring == null || strSubstring.length() == 0) {
            return null;
        }
        if (strSubstring.equals(this.f19797a.c)) {
            return this.f19797a;
        }
        if (map.containsKey(strSubstring)) {
            return (W) map.get(strSubstring);
        }
        W wB = b(this.f19797a, strSubstring);
        map.put(strSubstring, wB);
        return wB;
    }
}
