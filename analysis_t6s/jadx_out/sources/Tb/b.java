package Tb;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f4926a = new Gson();

    public static ArrayList a(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = new JsonParser().parse(str).getAsJsonArray().iterator();
        while (it.hasNext()) {
            arrayList.add(f4926a.fromJson(it.next(), cls));
        }
        return arrayList;
    }

    public static Object b(Class cls, String str) {
        try {
            return f4926a.fromJson(str, cls);
        } catch (Exception e10) {
            Log.e("jsonUtil", "Exception---stringToObject--fail--" + e10.getMessage());
            return null;
        }
    }
}
