package com.ugreen.iot.ui.dialog;

import android.content.res.Resources;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.ugreen.uikit.dialog.C1703b;
import com.ugreen.uikit.dialog.C1718q;
import com.ugreen.uikit.dialog.Y;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28655b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f28657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f28658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f28659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f28660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f28661i;

    public w(AbstractC0924k0 abstractC0924k0, M m2, Resources resources, p051dc.a aVar, com.ugreen.iot.ui.fragment.home.i iVar) {
        this.f28654a = abstractC0924k0;
        this.f28655b = m2;
        this.c = resources;
        this.f28656d = aVar;
        this.f28657e = iVar;
        WeakHashMap weakHashMap = C1718q.f29777i;
        this.f28658f = com.bumptech.glide.c.H(abstractC0924k0);
        this.f28660h = kotlin.collections.E.J();
        this.f28661i = new p192p2.d(17);
    }

    public w a(InterfaceC1969j interfaceC1969j, List typeParameterProtos, Dc.f nameResolver, G1.d dVar, Dc.k versionRequirementTable, Dc.a metadataVersion) {
        kotlin.jvm.internal.h.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f28654a;
        int i3 = metadataVersion.f1053b;
        if ((i3 != 1 || metadataVersion.c < 4) && i3 <= 1) {
            versionRequirementTable = (Dc.k) this.f28657e;
        }
        return new w(lVar, nameResolver, interfaceC1969j, dVar, versionRequirementTable, metadataVersion, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k) this.f28659g, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.E) this.f28660h, typeParameterProtos);
    }

    public void c() {
        Y y6 = (Y) this.f28659g;
        String str = "HomeDeviceFoundDialog";
        if (y6 == null) {
            H hE = ((AbstractC0924k0) this.f28654a).E("HomeDeviceFoundDialog");
            y6 = hE instanceof Y ? (Y) hE : null;
        }
        this.f28659g = null;
        C1718q c1718q = (C1718q) this.f28658f;
        c1718q.getClass();
        c1718q.d(new C1703b(3, c1718q, str));
        if (y6 != null) {
            y6.dismissAllowingStateLoss();
        }
    }

    public w(kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar, Dc.f nameResolver, InterfaceC1969j containingDeclaration, G1.d dVar, Dc.k versionRequirementTable, Dc.a metadataVersion, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k kVar, kotlin.reflect.jvm.internal.impl.serialization.deserialization.E e10, List typeParameters) {
        String strB;
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.h.g(typeParameters, "typeParameters");
        this.f28654a = lVar;
        this.f28655b = nameResolver;
        this.c = containingDeclaration;
        this.f28656d = dVar;
        this.f28657e = versionRequirementTable;
        this.f28658f = metadataVersion;
        this.f28659g = kVar;
        this.f28660h = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.E(this, e10, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + StringUtil.DOUBLE_QUOTE, (kVar == null || (strB = kVar.b()) == null) ? "[container not found]" : strB);
        this.f28661i = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.v(this);
    }
}
