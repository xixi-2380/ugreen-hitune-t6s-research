package com.reactnativecommunity.webview;

import android.view.ActionMode;
import android.view.MenuItem;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuItem f25161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WritableMap f25162b;
    public final /* synthetic */ ActionMode c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f25163d;

    public d(e eVar, MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
        this.f25163d = eVar;
        this.f25161a = menuItem;
        this.f25162b = writableMap;
        this.c = actionMode;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String string;
        String str = (String) obj;
        g gVar = this.f25163d.f25165b;
        Map map = (Map) gVar.f25177n.get(this.f25161a.getItemId());
        String str2 = (String) map.get(AnnotatedPrivateKey.LABEL);
        WritableMap writableMap = this.f25162b;
        writableMap.putString(AnnotatedPrivateKey.LABEL, str2);
        writableMap.putString("key", (String) map.get("key"));
        try {
            string = new JSONObject(str).getString("selection");
        } catch (JSONException unused) {
            string = "";
        }
        writableMap.putString("selectedText", string);
        gVar.a(gVar, new De.a(writableMap, r.a(gVar), 7));
        this.c.finish();
    }
}
