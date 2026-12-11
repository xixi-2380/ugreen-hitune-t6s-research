package p154m;

import T4.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.widget.AbstractC0343o0;
import com.baidu.platform.comapi.map.MapController;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p092h.a;
import p167n.j;
import p167n.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f35816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f35817f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f35818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f35819b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f35820d;

    static {
        Class[] clsArr = {Context.class};
        f35816e = clsArr;
        f35817f = clsArr;
    }

    public i(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f35818a = objArr;
        this.f35819b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i3;
        ColorStateList colorStateList;
        int resourceId;
        h hVar = new h(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i3 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i3) {
                if (!z11) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f30703p);
                        hVar.f35796b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        hVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        hVar.f35797d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        hVar.f35798e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        hVar.f35799f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        hVar.f35800g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals(MapController.ITEM_LAYER_TAG)) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.f30704q);
                        hVar.f35802i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        hVar.j = (typedArrayObtainStyledAttributes2.getInt(5, hVar.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, hVar.f35797d) & 65535);
                        hVar.k = typedArrayObtainStyledAttributes2.getText(7);
                        hVar.f35803l = typedArrayObtainStyledAttributes2.getText(8);
                        hVar.f35804m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        hVar.f35805n = string == null ? (char) 0 : string.charAt(0);
                        hVar.f35806o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        hVar.f35807p = string2 == null ? (char) 0 : string2.charAt(0);
                        hVar.f35808q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            hVar.f35809r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            hVar.f35809r = hVar.f35798e;
                        }
                        hVar.f35810s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        hVar.f35811t = typedArrayObtainStyledAttributes2.getBoolean(4, hVar.f35799f);
                        hVar.f35812u = typedArrayObtainStyledAttributes2.getBoolean(1, hVar.f35800g);
                        hVar.f35813v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        hVar.f35814y = typedArrayObtainStyledAttributes2.getString(12);
                        hVar.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        hVar.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z12 = string3 != null;
                        if (z12 && hVar.w == 0 && hVar.x == null) {
                            hVar.f35815z = (m) hVar.a(string3, f35817f, this.f35819b);
                        } else {
                            if (z12) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            hVar.f35815z = null;
                        }
                        hVar.f35790A = typedArrayObtainStyledAttributes2.getText(17);
                        hVar.f35791B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            hVar.f35793D = AbstractC0343o0.c(typedArrayObtainStyledAttributes2.getInt(19, -1), hVar.f35793D);
                        } else {
                            hVar.f35793D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = c.d(resourceId, context)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            hVar.f35792C = colorStateList;
                        } else {
                            hVar.f35792C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        hVar.f35801h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        hVar.f35801h = true;
                        SubMenu subMenuAddSubMenu = hVar.f35795a.addSubMenu(hVar.f35796b, hVar.f35802i, hVar.j, hVar.k);
                        hVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z11 = true;
                    }
                }
                z10 = z10;
            } else if (eventType != 3) {
                z10 = z10;
            } else {
                String name3 = xmlPullParser.getName();
                if (z11 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        hVar.f35796b = 0;
                        hVar.c = 0;
                        hVar.f35797d = 0;
                        hVar.f35798e = 0;
                        hVar.f35799f = true;
                        hVar.f35800g = true;
                    } else if (name3.equals(MapController.ITEM_LAYER_TAG)) {
                        if (!hVar.f35801h) {
                            m mVar = hVar.f35815z;
                            if (mVar == null || !mVar.f36074b.hasSubMenu()) {
                                hVar.f35801h = true;
                                hVar.b(hVar.f35795a.add(hVar.f35796b, hVar.f35802i, hVar.j, hVar.k));
                            } else {
                                hVar.f35801h = true;
                                hVar.b(hVar.f35795a.addSubMenu(hVar.f35796b, hVar.f35802i, hVar.j, hVar.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z10 = true;
                    }
                    z10 = z10;
                }
            }
            eventType = xmlPullParser.next();
            i3 = 2;
            z10 = z10;
            z11 = z11;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i3, Menu menu) {
        if (!(menu instanceof j)) {
            super.inflate(i3, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i3);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof j) {
                    j jVar = (j) menu;
                    if (!jVar.f36040p) {
                        jVar.w();
                        z10 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((j) menu).v();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((j) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
