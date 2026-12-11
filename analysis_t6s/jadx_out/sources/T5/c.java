package T5;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f4834b;

    public c(String str, JSONObject jSONObject) {
        super(str);
        if (jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.get(next).toString();
                } catch (AssertionError e10) {
                    jSONObject.remove(next);
                    com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Messages", "Removing people profile property from update (see https://github.com/mixpanel/mixpanel-android/issues/567)", e10);
                } catch (JSONException unused) {
                }
            }
        }
        this.f4834b = jSONObject;
    }
}
