package io.mimi.sdk.testflow.activity.usecase;

import io.mimi.sdk.core.model.tests.MimiSupportedTestConfigurations;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import io.mimi.sdk.core.model.tests.MimiTestType;
import io.mimi.sdk.core.model.tests.MimiTestTypeConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ y[] f32060a = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(j.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    public final MimiTestConfiguration a(MimiSupportedTestConfigurations mimiSupportedTestConfigurations, MimiTestType mimiTestType) {
        MimiTestConfiguration ptt;
        int i3 = i.f32059a[mimiTestType.ordinal()];
        if (i3 == 1) {
            ptt = mimiSupportedTestConfigurations.getPtt();
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ptt = mimiSupportedTestConfigurations.getMt();
        }
        if (ptt == null) {
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, f32060a[0]).f4320a, 5, "Inconsistent data: test type " + mimiTestType + " has no associated supported configuration in " + mimiSupportedTestConfigurations + '.', null);
        }
        return ptt;
    }

    public final n b(MimiTestTypeConfiguration configuration) {
        n kVar;
        kotlin.jvm.internal.h.g(configuration, "configuration");
        MimiSupportedTestConfigurations supported = configuration.getSupported();
        MimiTestConfiguration.Mt mt = supported.getMt();
        l lVar = l.f32062a;
        if (mt != null || supported.getPtt() != null) {
            MimiTestType selected = configuration.getSelected();
            if (selected != null) {
                MimiTestConfiguration mimiTestConfigurationA = a(configuration.getSupported(), selected);
                kVar = mimiTestConfigurationA != null ? new k(mimiTestConfigurationA) : lVar;
            } else {
                kVar = null;
            }
            if (kVar != null) {
                return kVar;
            }
            List<MimiTestType> order = configuration.getOrder();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = order.iterator();
            while (it.hasNext()) {
                MimiTestConfiguration mimiTestConfigurationA2 = a(configuration.getSupported(), (MimiTestType) it.next());
                if (mimiTestConfigurationA2 != null) {
                    arrayList.add(mimiTestConfigurationA2);
                }
            }
            if (arrayList.size() == 1) {
                return new k((MimiTestConfiguration) s.C0(arrayList));
            }
            if (!arrayList.isEmpty()) {
                return new m(arrayList);
            }
        }
        return lVar;
    }
}
