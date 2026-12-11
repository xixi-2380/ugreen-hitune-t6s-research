package com.caverock.androidsvg;

import org.xml.sax.Attributes;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H0 implements Attributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public XmlPullParser f19661a;

    @Override // org.xml.sax.Attributes
    public final int getIndex(String str) {
        return -1;
    }

    @Override // org.xml.sax.Attributes
    public final int getLength() {
        return this.f19661a.getAttributeCount();
    }

    @Override // org.xml.sax.Attributes
    public final String getLocalName(int i3) {
        return this.f19661a.getAttributeName(i3);
    }

    @Override // org.xml.sax.Attributes
    public final String getQName(int i3) {
        XmlPullParser xmlPullParser = this.f19661a;
        String attributeName = xmlPullParser.getAttributeName(i3);
        if (xmlPullParser.getAttributePrefix(i3) == null) {
            return attributeName;
        }
        return xmlPullParser.getAttributePrefix(i3) + ':' + attributeName;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(int i3) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getURI(int i3) {
        return this.f19661a.getAttributeNamespace(i3);
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(String str) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final int getIndex(String str, String str2) {
        return -1;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(String str) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(String str, String str2) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(String str, String str2) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(int i3) {
        return this.f19661a.getAttributeValue(i3);
    }
}
