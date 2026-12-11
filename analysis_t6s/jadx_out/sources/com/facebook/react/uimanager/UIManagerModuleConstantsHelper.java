package com.facebook.react.uimanager;

import androidx.media3.common.d;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u001d\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010Je\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f2\u001c\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\b\u0000\u0012\u00020\u0013\u0012\u0006\b\u0000\u0012\u00020\u00130\u00120\u00112\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0001¢\u0006\u0004\b\b\u0010\u0017J\u008b\u0001\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f2\u0016\u0010\u0018\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\u0013\u0012\u0006\b\u0000\u0012\u00020\u00130\u00122\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010\"\u001a\u00020\u000e2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010)R&\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0003\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/facebook/react/uimanager/UIManagerModuleConstantsHelper;", "", "<init>", "()V", "Lcom/facebook/react/uimanager/ViewManagerResolver;", "resolver", "", "", "internal_createConstants", "(Lcom/facebook/react/uimanager/ViewManagerResolver;)Ljava/util/Map;", "createConstants", "viewManagerName", "", "directEvents", "Lkotlin/m;", "validateDirectEventNames", "(Ljava/lang/String;Ljava/util/Map;)V", "", "Lcom/facebook/react/uimanager/ViewManager;", "", "viewManagers", "allBubblingEventTypes", "allDirectEventTypes", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "viewManager", "defaultBubblingEvents", "defaultDirectEvents", "cumulativeBubblingEventTypes", "cumulativeDirectEventTypes", "internal_createConstantsForViewManager", "(Lcom/facebook/react/uimanager/ViewManager;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "createConstantsForViewManager", "dest", "source", "recursiveMerge", "(Ljava/util/Map;Ljava/util/Map;)V", "eventsToNormalize", "normalizeEventTypes$ReactAndroid_release", "(Ljava/util/Map;)Ljava/util/Map;", "normalizeEventTypes", "TAG", "Ljava/lang/String;", "BUBBLING_EVENTS_KEY", "DIRECT_EVENTS_KEY", "getDefaultExportableEventTypes", "()Ljava/util/Map;", "getDefaultExportableEventTypes$annotations", "defaultExportableEventTypes", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIManagerModuleConstantsHelper {
    private static final String BUBBLING_EVENTS_KEY = "bubblingEventTypes";
    private static final String DIRECT_EVENTS_KEY = "directEventTypes";
    public static final UIManagerModuleConstantsHelper INSTANCE = new UIManagerModuleConstantsHelper();
    private static final String TAG = "UIManagerModuleConstantsHelper";

    private UIManagerModuleConstantsHelper() {
    }

    public static final Map<String, Object> getDefaultExportableEventTypes() {
        return E.O(new Pair(BUBBLING_EVENTS_KEY, UIManagerModuleConstants.bubblingEventTypeConstants), new Pair(DIRECT_EVENTS_KEY, UIManagerModuleConstants.directEventTypeConstants));
    }

    public static final Map<String, Object> internal_createConstants(ViewManagerResolver resolver) {
        h.g(resolver, "resolver");
        return E.Q(UIManagerModuleConstants.constants, E.O(new Pair("ViewManagerNames", new ArrayList(resolver.getViewManagerNames())), new Pair("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    public static final Map<String, Object> internal_createConstantsForViewManager(ViewManager viewManager, Map<String, Object> defaultBubblingEvents, Map<String, Object> defaultDirectEvents, Map<String, Object> cumulativeBubblingEventTypes, Map<String, Object> cumulativeDirectEventTypes) {
        h.g(viewManager, "viewManager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer() && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
                exportedCustomBubblingEventTypeConstants = INSTANCE.normalizeEventTypes$ReactAndroid_release(exportedCustomBubblingEventTypeConstants);
            }
            UIManagerModuleConstantsHelper uIManagerModuleConstantsHelper = INSTANCE;
            uIManagerModuleConstantsHelper.recursiveMerge(cumulativeBubblingEventTypes, exportedCustomBubblingEventTypeConstants);
            uIManagerModuleConstantsHelper.recursiveMerge(exportedCustomBubblingEventTypeConstants, defaultBubblingEvents);
            linkedHashMap.put(BUBBLING_EVENTS_KEY, exportedCustomBubblingEventTypeConstants);
        } else if (defaultBubblingEvents != null) {
            linkedHashMap.put(BUBBLING_EVENTS_KEY, defaultBubblingEvents);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        UIManagerModuleConstantsHelper uIManagerModuleConstantsHelper2 = INSTANCE;
        String name = viewManager.getName();
        h.f(name, "getName(...)");
        uIManagerModuleConstantsHelper2.validateDirectEventNames(name, exportedCustomDirectEventTypeConstants);
        if (exportedCustomDirectEventTypeConstants != null) {
            if (ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer() && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
                exportedCustomDirectEventTypeConstants = uIManagerModuleConstantsHelper2.normalizeEventTypes$ReactAndroid_release(exportedCustomDirectEventTypeConstants);
            }
            uIManagerModuleConstantsHelper2.recursiveMerge(cumulativeDirectEventTypes, exportedCustomDirectEventTypeConstants);
            uIManagerModuleConstantsHelper2.recursiveMerge(exportedCustomDirectEventTypeConstants, defaultDirectEvents);
            linkedHashMap.put(DIRECT_EVENTS_KEY, exportedCustomDirectEventTypeConstants);
        } else if (defaultDirectEvents != null) {
            linkedHashMap.put(DIRECT_EVENTS_KEY, defaultDirectEvents);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    private final void recursiveMerge(Map<String, Object> dest, Map<String, Object> source) {
        if (dest == null || source == null || source.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : source.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Object obj = dest.get(key);
            if (obj != null && n.g(value) && n.g(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map = new HashMap((Map) obj);
                    dest.replace(key, n.c(map));
                    obj = map;
                }
                Map<String, Object> mapC = n.c(obj);
                h.e(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                recursiveMerge(mapC, n.c(value));
            } else {
                dest.put(key, value);
            }
        }
    }

    private final void validateDirectEventNames(String viewManagerName, Map<String, Object> directEvents) {
        String str;
        if (!ReactBuildConfig.DEBUG || directEvents == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : directEvents.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (n.g(value) && (str = (String) ((Map) value).get("registrationName")) != null && x.v0(key, ViewProps.TOP, false) && x.v0(str, ViewProps.ON, false)) {
                String strSubstring = key.substring(3);
                h.f(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(2);
                h.f(strSubstring2, "substring(...)");
                if (!strSubstring.equals(strSubstring2)) {
                    StringBuilder sbO = d.o("Direct event name for '", viewManagerName, "' doesn't correspond to the naming convention, expected 'topEventName'->'onEventName', got '", key, "'->'");
                    sbO.append(str);
                    sbO.append("'");
                    p252u2.a.f(TAG, sbO.toString());
                }
            }
        }
    }

    public final Map<String, Object> normalizeEventTypes$ReactAndroid_release(Map<String, Object> eventsToNormalize) {
        String strConcat;
        h.g(eventsToNormalize, "eventsToNormalize");
        HashSet<String> hashSet = new HashSet();
        for (String str : eventsToNormalize.keySet()) {
            if (!x.v0(str, ViewProps.TOP, false)) {
                hashSet.add(str);
            }
        }
        if (!(eventsToNormalize instanceof HashMap)) {
            eventsToNormalize = new HashMap(eventsToNormalize);
        }
        for (String str2 : hashSet) {
            Object obj = eventsToNormalize.get(str2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (x.v0(str2, ViewProps.ON, false)) {
                strConcat = str2.substring(2);
                h.f(strConcat, "substring(...)");
            } else {
                String strSubstring = str2.substring(0, 1);
                h.f(strSubstring, "substring(...)");
                Locale locale = Locale.getDefault();
                h.f(locale, "getDefault(...)");
                String upperCase = strSubstring.toUpperCase(locale);
                h.f(upperCase, "toUpperCase(...)");
                String strSubstring2 = str2.substring(1);
                h.f(strSubstring2, "substring(...)");
                strConcat = upperCase.concat(strSubstring2);
            }
            eventsToNormalize.put(ViewProps.TOP + strConcat, obj);
        }
        return eventsToNormalize;
    }

    public static final Map<String, Object> internal_createConstants(List<? extends ViewManager> viewManagers, Map<String, Object> allBubblingEventTypes, Map<String, Object> allDirectEventTypes) {
        h.g(viewManagers, "viewManagers");
        LinkedHashMap linkedHashMapU = E.U(UIManagerModuleConstants.constants);
        Map<String, Object> map = UIManagerModuleConstants.bubblingEventTypeConstants;
        Map<String, Object> map2 = UIManagerModuleConstants.directEventTypeConstants;
        if (allBubblingEventTypes != null) {
            allBubblingEventTypes.putAll(map);
        }
        if (allDirectEventTypes != null) {
            allDirectEventTypes.putAll(map2);
        }
        for (ViewManager viewManager : viewManagers) {
            String name = viewManager.getName();
            h.f(name, "getName(...)");
            Map<String, Object> mapInternal_createConstantsForViewManager = internal_createConstantsForViewManager(viewManager, null, null, allBubblingEventTypes, allDirectEventTypes);
            if (!mapInternal_createConstantsForViewManager.isEmpty()) {
                linkedHashMapU.put(name, mapInternal_createConstantsForViewManager);
            }
        }
        linkedHashMapU.put("genericBubblingEventTypes", map);
        linkedHashMapU.put("genericDirectEventTypes", map2);
        return linkedHashMapU;
    }

    public static /* synthetic */ void getDefaultExportableEventTypes$annotations() {
    }
}
