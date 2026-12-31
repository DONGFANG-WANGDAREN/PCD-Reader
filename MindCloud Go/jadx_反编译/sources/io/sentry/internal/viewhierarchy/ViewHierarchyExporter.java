package io.sentry.internal.viewhierarchy;

import io.sentry.protocol.ViewHierarchyNode;

/* JADX INFO: loaded from: classes.dex */
public interface ViewHierarchyExporter {
    boolean export(ViewHierarchyNode viewHierarchyNode, Object obj);
}
