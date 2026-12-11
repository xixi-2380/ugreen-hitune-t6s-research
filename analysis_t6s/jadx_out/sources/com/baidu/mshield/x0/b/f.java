package com.baidu.mshield.x0.b;

import android.content.Context;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements com.baidu.mshield.x0.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18472a;

    public f(Context context) {
        this.f18472a = context;
    }

    @Override // com.baidu.mshield.x0.c.b
    public boolean a() {
        return true;
    }

    @Override // com.baidu.mshield.x0.c.b
    public void a(String str) {
        try {
            if (str.contains("mshield")) {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("0", "mshield");
                jSONObject.put("1", str.replaceAll("\t", ";").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ";"));
                jSONArray.put(jSONObject);
                d.a(this.f18472a, new c(), jSONArray, "1003138");
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
