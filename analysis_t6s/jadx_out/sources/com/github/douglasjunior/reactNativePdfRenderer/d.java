package com.github.douglasjunior.reactNativePdfRenderer;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static Map a() {
        return new HashMap<String, Object>() { // from class: com.github.douglasjunior.reactNativePdfRenderer.PdfRendererViewManagerImpl$1
            {
                put("onPageChange", new HashMap<Object, Object>() { // from class: com.github.douglasjunior.reactNativePdfRenderer.PdfRendererViewManagerImpl$1.1
                    {
                        put("phasedRegistrationNames", new HashMap<String, String>() { // from class: com.github.douglasjunior.reactNativePdfRenderer.PdfRendererViewManagerImpl.1.1.1
                            {
                                put("bubbled", "onPageChange");
                            }
                        });
                    }
                });
                put("onError", new HashMap<Object, Object>() { // from class: com.github.douglasjunior.reactNativePdfRenderer.PdfRendererViewManagerImpl$1.2
                    {
                        put("phasedRegistrationNames", new HashMap<String, String>() { // from class: com.github.douglasjunior.reactNativePdfRenderer.PdfRendererViewManagerImpl.1.2.1
                            {
                                put("bubbled", "onError");
                            }
                        });
                    }
                });
            }
        };
    }
}
