package io.sentry.android.replay.viewhierarchy;

import K3.f;
import K3.i;
import K3.j;
import T3.o;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.SentryMaskingOptions;
import io.sentry.android.replay.R;
import io.sentry.android.replay.util.AndroidTextLayout;
import io.sentry.android.replay.util.TextLayout;
import io.sentry.android.replay.util.ViewsKt;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p097w3.c;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseRequiresApi"})
@TargetApi(26)
public abstract class ViewHierarchyNode {
    private static final String SENTRY_MASK_TAG = "sentry-mask";
    private static final String SENTRY_UNMASK_TAG = "sentry-unmask";
    private List<? extends ViewHierarchyNode> children;
    private final int distance;
    private final float elevation;
    private final int height;
    private boolean isImportantForContentCapture;
    private final boolean isVisible;
    private final ViewHierarchyNode parent;
    private final boolean shouldMask;
    private final Rect visibleRect;
    private final int width;
    private final float x;
    private final float y;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final boolean isAssignableFrom(Class<?> cls, Set<String> set) {
            while (cls != null) {
                if (set.contains(cls.getName())) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        private final boolean isMaskContainer(View view, SentryMaskingOptions sentryMaskingOptions) {
            String maskViewContainerClass = sentryMaskingOptions.getMaskViewContainerClass();
            if (maskViewContainerClass == null) {
                return false;
            }
            return view.getClass().getName().equals(maskViewContainerClass);
        }

        private final boolean isUnmaskContainer(ViewParent viewParent, SentryMaskingOptions sentryMaskingOptions) {
            String unmaskViewContainerClass = sentryMaskingOptions.getUnmaskViewContainerClass();
            if (unmaskViewContainerClass == null) {
                return false;
            }
            return viewParent.getClass().getName().equals(unmaskViewContainerClass);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0025  */
        /* JADX WARN: Code duplicated, block: B:15:0x0037  */
        /* JADX WARN: Code duplicated, block: B:17:0x003f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0044  */
        /* JADX WARN: Code duplicated, block: B:22:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x006e  */
        /* JADX WARN: Code duplicated, block: B:33:0x0084  */
        /* JADX WARN: Code duplicated, block: B:36:0x0098  */
        private final boolean shouldMask(View view, SentryMaskingOptions sentryMaskingOptions) {
            String str;
            Class<?> cls;
            Set<String> unmaskViewClasses;
            String lowerCase;
            Object tag = view.getTag();
            String str2 = tag instanceof String ? (String) tag : null;
            if (str2 != null) {
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                i.d(lowerCase2, "toLowerCase(...)");
                if (!o.R(lowerCase2, ViewHierarchyNode.SENTRY_UNMASK_TAG, false)) {
                    if (!i.a(view.getTag(R.id.sentry_privacy), "unmask")) {
                        Object tag2 = view.getTag();
                        str = tag2 instanceof String ? (String) tag2 : null;
                        if (str != null) {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            i.d(lowerCase, "toLowerCase(...)");
                            if (!o.R(lowerCase, ViewHierarchyNode.SENTRY_MASK_TAG, false)) {
                                if (!i.a(view.getTag(R.id.sentry_privacy), "mask")) {
                                    if (!isMaskContainer(view, sentryMaskingOptions) || view.getParent() == null) {
                                        cls = view.getClass();
                                        unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                        i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                        if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                            Class<?> cls2 = view.getClass();
                                            Set<String> maskViewClasses = sentryMaskingOptions.getMaskViewClasses();
                                            i.d(maskViewClasses, "getMaskViewClasses(...)");
                                            return isAssignableFrom(cls2, maskViewClasses);
                                        }
                                    } else {
                                        ViewParent parent = view.getParent();
                                        i.d(parent, "getParent(...)");
                                        if (!isUnmaskContainer(parent, sentryMaskingOptions)) {
                                            cls = view.getClass();
                                            unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                            i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                            if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                                Class<?> cls3 = view.getClass();
                                                Set<String> maskViewClasses2 = sentryMaskingOptions.getMaskViewClasses();
                                                i.d(maskViewClasses2, "getMaskViewClasses(...)");
                                                return isAssignableFrom(cls3, maskViewClasses2);
                                            }
                                        }
                                    }
                                    return false;
                                }
                            }
                        } else if (!i.a(view.getTag(R.id.sentry_privacy), "mask")) {
                            if (isMaskContainer(view, sentryMaskingOptions)) {
                                cls = view.getClass();
                                unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                    Class<?> cls4 = view.getClass();
                                    Set<String> maskViewClasses3 = sentryMaskingOptions.getMaskViewClasses();
                                    i.d(maskViewClasses3, "getMaskViewClasses(...)");
                                    return isAssignableFrom(cls4, maskViewClasses3);
                                }
                            } else {
                                cls = view.getClass();
                                unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                    Class<?> cls5 = view.getClass();
                                    Set<String> maskViewClasses4 = sentryMaskingOptions.getMaskViewClasses();
                                    i.d(maskViewClasses4, "getMaskViewClasses(...)");
                                    return isAssignableFrom(cls5, maskViewClasses4);
                                }
                            }
                            return false;
                        }
                        sentryMaskingOptions.trackCustomMasking();
                        return true;
                    }
                }
            } else if (!i.a(view.getTag(R.id.sentry_privacy), "unmask")) {
                Object tag3 = view.getTag();
                if (tag3 instanceof String) {
                }
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    i.d(lowerCase, "toLowerCase(...)");
                    if (!o.R(lowerCase, ViewHierarchyNode.SENTRY_MASK_TAG, false)) {
                        if (!i.a(view.getTag(R.id.sentry_privacy), "mask")) {
                            if (isMaskContainer(view, sentryMaskingOptions)) {
                                cls = view.getClass();
                                unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                    Class<?> cls6 = view.getClass();
                                    Set<String> maskViewClasses5 = sentryMaskingOptions.getMaskViewClasses();
                                    i.d(maskViewClasses5, "getMaskViewClasses(...)");
                                    return isAssignableFrom(cls6, maskViewClasses5);
                                }
                            } else {
                                cls = view.getClass();
                                unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                                i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                                if (!isAssignableFrom(cls, unmaskViewClasses)) {
                                    Class<?> cls7 = view.getClass();
                                    Set<String> maskViewClasses6 = sentryMaskingOptions.getMaskViewClasses();
                                    i.d(maskViewClasses6, "getMaskViewClasses(...)");
                                    return isAssignableFrom(cls7, maskViewClasses6);
                                }
                            }
                            return false;
                        }
                    }
                } else if (!i.a(view.getTag(R.id.sentry_privacy), "mask")) {
                    if (isMaskContainer(view, sentryMaskingOptions)) {
                        cls = view.getClass();
                        unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                        i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                        if (!isAssignableFrom(cls, unmaskViewClasses)) {
                            Class<?> cls8 = view.getClass();
                            Set<String> maskViewClasses7 = sentryMaskingOptions.getMaskViewClasses();
                            i.d(maskViewClasses7, "getMaskViewClasses(...)");
                            return isAssignableFrom(cls8, maskViewClasses7);
                        }
                    } else {
                        cls = view.getClass();
                        unmaskViewClasses = sentryMaskingOptions.getUnmaskViewClasses();
                        i.d(unmaskViewClasses, "getUnmaskViewClasses(...)");
                        if (!isAssignableFrom(cls, unmaskViewClasses)) {
                            Class<?> cls9 = view.getClass();
                            Set<String> maskViewClasses8 = sentryMaskingOptions.getMaskViewClasses();
                            i.d(maskViewClasses8, "getMaskViewClasses(...)");
                            return isAssignableFrom(cls9, maskViewClasses8);
                        }
                    }
                    return false;
                }
                sentryMaskingOptions.trackCustomMasking();
                return true;
            }
            sentryMaskingOptions.trackCustomMasking();
            return false;
        }

        public final ViewHierarchyNode fromView(View view, ViewHierarchyNode viewHierarchyNode, int i4, SentryMaskingOptions sentryMaskingOptions) {
            Drawable drawable;
            i.e(view, "view");
            i.e(sentryMaskingOptions, RRWebOptionsEvent.EVENT_TAG);
            c cVarIsVisibleToUser = ViewsKt.isVisibleToUser(view);
            boolean zBooleanValue = ((Boolean) cVarIsVisibleToUser.f9080k).booleanValue();
            Rect rect = (Rect) cVarIsVisibleToUser.f9081l;
            boolean z4 = zBooleanValue && shouldMask(view, sentryMaskingOptions);
            if (!(view instanceof TextView)) {
                if (!(view instanceof ImageView)) {
                    return new GenericViewHierarchyNode(view.getX(), view.getY(), view.getWidth(), view.getHeight(), (viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f) + view.getElevation(), i4, viewHierarchyNode, z4, false, zBooleanValue, rect);
                }
                if (viewHierarchyNode != null) {
                    viewHierarchyNode.setImportantForCaptureToAncestors(true);
                }
                ImageView imageView = (ImageView) view;
                return new ImageViewHierarchyNode(imageView.getX(), imageView.getY(), imageView.getWidth(), imageView.getHeight(), imageView.getElevation() + (viewHierarchyNode != null ? viewHierarchyNode.getElevation() : 0.0f), i4, viewHierarchyNode, z4 && (drawable = imageView.getDrawable()) != null && ViewsKt.isMaskable(drawable), true, zBooleanValue, rect);
            }
            if (viewHierarchyNode != null) {
                viewHierarchyNode.setImportantForCaptureToAncestors(true);
            }
            TextView textView = (TextView) view;
            Layout layout = textView.getLayout();
            AndroidTextLayout androidTextLayout = layout != null ? new AndroidTextLayout(layout) : null;
            int opaque = ViewsKt.toOpaque(textView.getCurrentTextColor());
            int totalPaddingLeft = textView.getTotalPaddingLeft();
            int totalPaddingTopSafe = ViewsKt.getTotalPaddingTopSafe(textView);
            float x = textView.getX();
            float y = textView.getY();
            int width = textView.getWidth();
            float elevation = 0.0f;
            int height = textView.getHeight();
            if (viewHierarchyNode != null) {
                elevation = viewHierarchyNode.getElevation();
            }
            return new TextViewHierarchyNode(androidTextLayout, Integer.valueOf(opaque), totalPaddingLeft, totalPaddingTopSafe, x, y, width, height, elevation + textView.getElevation(), i4, viewHierarchyNode, z4, true, zBooleanValue, rect);
        }

        private Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class GenericViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;

        public /* synthetic */ GenericViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect, int i7, f fVar) {
            this(f3, f5, i4, i5, f6, i6, (i7 & 64) != 0 ? null : viewHierarchyNode, (i7 & 128) != 0 ? false : z4, (i7 & 256) != 0 ? false : z5, (i7 & 512) != 0 ? false : z6, (i7 & 1024) != 0 ? null : rect);
        }

        public GenericViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect) {
            super(f3, f5, i4, i5, f6, i6, viewHierarchyNode, z4, z5, z6, rect, null);
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class ImageViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;

        public /* synthetic */ ImageViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect, int i7, f fVar) {
            this(f3, f5, i4, i5, f6, i6, (i7 & 64) != 0 ? null : viewHierarchyNode, (i7 & 128) != 0 ? false : z4, (i7 & 256) != 0 ? false : z5, (i7 & 512) != 0 ? false : z6, (i7 & 1024) != 0 ? null : rect);
        }

        public ImageViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect) {
            super(f3, f5, i4, i5, f6, i6, viewHierarchyNode, z4, z5, z6, rect, null);
        }
    }

    public static final class LCAResult {
        private final ViewHierarchyNode lca;
        private ViewHierarchyNode nodeSubtree;
        private ViewHierarchyNode otherNodeSubtree;

        public LCAResult(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3) {
            this.lca = viewHierarchyNode;
            this.nodeSubtree = viewHierarchyNode2;
            this.otherNodeSubtree = viewHierarchyNode3;
        }

        public static /* synthetic */ LCAResult copy$default(LCAResult lCAResult, ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                viewHierarchyNode = lCAResult.lca;
            }
            if ((i4 & 2) != 0) {
                viewHierarchyNode2 = lCAResult.nodeSubtree;
            }
            if ((i4 & 4) != 0) {
                viewHierarchyNode3 = lCAResult.otherNodeSubtree;
            }
            return lCAResult.copy(viewHierarchyNode, viewHierarchyNode2, viewHierarchyNode3);
        }

        public final ViewHierarchyNode component1() {
            return this.lca;
        }

        public final ViewHierarchyNode component2() {
            return this.nodeSubtree;
        }

        public final ViewHierarchyNode component3() {
            return this.otherNodeSubtree;
        }

        public final LCAResult copy(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2, ViewHierarchyNode viewHierarchyNode3) {
            return new LCAResult(viewHierarchyNode, viewHierarchyNode2, viewHierarchyNode3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LCAResult)) {
                return false;
            }
            LCAResult lCAResult = (LCAResult) obj;
            return i.a(this.lca, lCAResult.lca) && i.a(this.nodeSubtree, lCAResult.nodeSubtree) && i.a(this.otherNodeSubtree, lCAResult.otherNodeSubtree);
        }

        public final ViewHierarchyNode getLca() {
            return this.lca;
        }

        public final ViewHierarchyNode getNodeSubtree() {
            return this.nodeSubtree;
        }

        public final ViewHierarchyNode getOtherNodeSubtree() {
            return this.otherNodeSubtree;
        }

        public int hashCode() {
            ViewHierarchyNode viewHierarchyNode = this.lca;
            int iHashCode = (viewHierarchyNode == null ? 0 : viewHierarchyNode.hashCode()) * 31;
            ViewHierarchyNode viewHierarchyNode2 = this.nodeSubtree;
            int iHashCode2 = (iHashCode + (viewHierarchyNode2 == null ? 0 : viewHierarchyNode2.hashCode())) * 31;
            ViewHierarchyNode viewHierarchyNode3 = this.otherNodeSubtree;
            return iHashCode2 + (viewHierarchyNode3 != null ? viewHierarchyNode3.hashCode() : 0);
        }

        public final void setNodeSubtree(ViewHierarchyNode viewHierarchyNode) {
            this.nodeSubtree = viewHierarchyNode;
        }

        public final void setOtherNodeSubtree(ViewHierarchyNode viewHierarchyNode) {
            this.otherNodeSubtree = viewHierarchyNode;
        }

        public String toString() {
            return "LCAResult(lca=" + this.lca + ", nodeSubtree=" + this.nodeSubtree + ", otherNodeSubtree=" + this.otherNodeSubtree + ')';
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class TextViewHierarchyNode extends ViewHierarchyNode {
        public static final int $stable = 8;
        private final Integer dominantColor;
        private final TextLayout layout;
        private final int paddingLeft;
        private final int paddingTop;

        public /* synthetic */ TextViewHierarchyNode(TextLayout textLayout, Integer num, int i4, int i5, float f3, float f5, int i6, int i7, float f6, int i8, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect, int i9, f fVar) {
            this((i9 & 1) != 0 ? null : textLayout, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? 0 : i4, (i9 & 8) != 0 ? 0 : i5, f3, f5, i6, i7, f6, i8, (i9 & 1024) != 0 ? null : viewHierarchyNode, (i9 & 2048) != 0 ? false : z4, (i9 & 4096) != 0 ? false : z5, (i9 & 8192) != 0 ? false : z6, (i9 & 16384) != 0 ? null : rect);
        }

        public final Integer getDominantColor() {
            return this.dominantColor;
        }

        public final TextLayout getLayout() {
            return this.layout;
        }

        public final int getPaddingLeft() {
            return this.paddingLeft;
        }

        public final int getPaddingTop() {
            return this.paddingTop;
        }

        public TextViewHierarchyNode(TextLayout textLayout, Integer num, int i4, int i5, float f3, float f5, int i6, int i7, float f6, int i8, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect) {
            super(f3, f5, i6, i7, f6, i8, viewHierarchyNode, z4, z5, z6, rect, null);
            this.layout = textLayout;
            this.dominantColor = num;
            this.paddingLeft = i4;
            this.paddingTop = i5;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$isObscured$2, reason: invalid class name */
    public static final class AnonymousClass2 extends j implements Function1 {
        final /* synthetic */ K3.o $isObscured;
        final /* synthetic */ ViewHierarchyNode $node;
        final /* synthetic */ ViewHierarchyNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(K3.o oVar, ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2) {
            super(1);
            this.$isObscured = oVar;
            this.$node = viewHierarchyNode;
            this.this$0 = viewHierarchyNode2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ViewHierarchyNode viewHierarchyNode) {
            i.e(viewHierarchyNode, "otherNode");
            if (viewHierarchyNode.getVisibleRect() == null || this.$isObscured.f897k) {
                return Boolean.FALSE;
            }
            if (!viewHierarchyNode.isVisible() || !viewHierarchyNode.isImportantForContentCapture() || !viewHierarchyNode.getVisibleRect().contains(this.$node.getVisibleRect())) {
                return Boolean.FALSE;
            }
            if (viewHierarchyNode.getElevation() > this.$node.getElevation()) {
                this.$isObscured.f897k = true;
                return Boolean.FALSE;
            }
            if (viewHierarchyNode.getElevation() == this.$node.getElevation()) {
                LCAResult lCAResultFindLCA = this.this$0.findLCA(this.$node, viewHierarchyNode);
                ViewHierarchyNode viewHierarchyNodeComponent1 = lCAResultFindLCA.component1();
                ViewHierarchyNode viewHierarchyNodeComponent2 = lCAResultFindLCA.component2();
                ViewHierarchyNode viewHierarchyNodeComponent3 = lCAResultFindLCA.component3();
                if (!i.a(viewHierarchyNodeComponent1, viewHierarchyNode) && viewHierarchyNodeComponent3 != null && viewHierarchyNodeComponent2 != null) {
                    this.$isObscured.f897k = viewHierarchyNodeComponent3.getDistance() > viewHierarchyNodeComponent2.getDistance();
                    return Boolean.valueOf(!this.$isObscured.f897k);
                }
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ ViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect, f fVar) {
        this(f3, f5, i4, i5, f6, i6, viewHierarchyNode, z4, z5, z6, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LCAResult findLCA(ViewHierarchyNode viewHierarchyNode, ViewHierarchyNode viewHierarchyNode2) {
        ViewHierarchyNode viewHierarchyNode3 = null;
        ViewHierarchyNode viewHierarchyNode4 = equals(viewHierarchyNode) ? this : null;
        ViewHierarchyNode viewHierarchyNode5 = equals(viewHierarchyNode2) ? this : null;
        List<? extends ViewHierarchyNode> list = this.children;
        if (list != null) {
            i.b(list);
            for (ViewHierarchyNode viewHierarchyNode6 : list) {
                LCAResult lCAResultFindLCA = viewHierarchyNode6.findLCA(viewHierarchyNode, viewHierarchyNode2);
                if (lCAResultFindLCA.getLca() != null) {
                    return lCAResultFindLCA;
                }
                if (lCAResultFindLCA.getNodeSubtree() != null) {
                    viewHierarchyNode4 = viewHierarchyNode6;
                }
                if (lCAResultFindLCA.getOtherNodeSubtree() != null) {
                    viewHierarchyNode5 = viewHierarchyNode6;
                }
            }
        }
        if (viewHierarchyNode4 != null && viewHierarchyNode5 != null) {
            viewHierarchyNode3 = this;
        }
        return new LCAResult(viewHierarchyNode3, viewHierarchyNode4, viewHierarchyNode5);
    }

    public static final ViewHierarchyNode fromView(View view, ViewHierarchyNode viewHierarchyNode, int i4, SentryMaskingOptions sentryMaskingOptions) {
        return Companion.fromView(view, viewHierarchyNode, i4, sentryMaskingOptions);
    }

    public final List<ViewHierarchyNode> getChildren() {
        return this.children;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final float getElevation() {
        return this.elevation;
    }

    public final int getHeight() {
        return this.height;
    }

    public final ViewHierarchyNode getParent() {
        return this.parent;
    }

    public final boolean getShouldMask() {
        return this.shouldMask;
    }

    public final Rect getVisibleRect() {
        return this.visibleRect;
    }

    public final int getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final boolean isImportantForContentCapture() {
        return this.isImportantForContentCapture;
    }

    public final boolean isObscured(ViewHierarchyNode viewHierarchyNode) {
        i.e(viewHierarchyNode, "node");
        if (this.parent != null) {
            throw new IllegalArgumentException("This method should be called on the root node of the view hierarchy.");
        }
        if (viewHierarchyNode.visibleRect == null) {
            return false;
        }
        K3.o oVar = new K3.o();
        traverse(new AnonymousClass2(oVar, viewHierarchyNode, this));
        return oVar.f897k;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setChildren(List<? extends ViewHierarchyNode> list) {
        this.children = list;
    }

    public final void setImportantForCaptureToAncestors(boolean z4) {
        for (ViewHierarchyNode viewHierarchyNode = this.parent; viewHierarchyNode != null; viewHierarchyNode = viewHierarchyNode.parent) {
            viewHierarchyNode.isImportantForContentCapture = z4;
        }
    }

    public final void setImportantForContentCapture(boolean z4) {
        this.isImportantForContentCapture = z4;
    }

    public final void traverse(Function1 function1) {
        List<? extends ViewHierarchyNode> list;
        i.e(function1, "callback");
        if (!((Boolean) function1.invoke(this)).booleanValue() || (list = this.children) == null) {
            return;
        }
        i.b(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ViewHierarchyNode) it.next()).traverse(function1);
        }
    }

    private ViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect) {
        this.x = f3;
        this.y = f5;
        this.width = i4;
        this.height = i5;
        this.elevation = f6;
        this.distance = i6;
        this.parent = viewHierarchyNode;
        this.shouldMask = z4;
        this.isImportantForContentCapture = z5;
        this.isVisible = z6;
        this.visibleRect = rect;
    }

    public /* synthetic */ ViewHierarchyNode(float f3, float f5, int i4, int i5, float f6, int i6, ViewHierarchyNode viewHierarchyNode, boolean z4, boolean z5, boolean z6, Rect rect, int i7, f fVar) {
        this(f3, f5, i4, i5, f6, i6, (i7 & 64) != 0 ? null : viewHierarchyNode, (i7 & 128) != 0 ? false : z4, (i7 & 256) != 0 ? false : z5, (i7 & 512) != 0 ? false : z6, (i7 & 1024) != 0 ? null : rect, null);
    }
}
