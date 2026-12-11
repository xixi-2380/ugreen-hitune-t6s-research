package com.aliyun.alink.linksdk.alcs.coap.resources;

import java.util.Collection;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Resource {
    void add(Resource resource);

    boolean delete(Resource resource);

    ResourceAttributes getAttributes();

    Resource getChild(String str);

    Collection<Resource> getChildren();

    ExecutorService getExecutor();

    String getName();

    Resource getParent();

    String getPath();

    String getURI();

    boolean isCachable();

    boolean isObservable();

    boolean isVisible();

    void setName(String str);

    void setParent(Resource resource);

    void setPath(String str);
}
