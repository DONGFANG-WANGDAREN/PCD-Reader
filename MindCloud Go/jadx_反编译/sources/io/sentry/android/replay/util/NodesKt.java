package io.sentry.android.replay.util;

import K3.i;
import T3.o;
import android.graphics.Rect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.node.LayoutNode;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NodesKt {
    public static final Rect boundsInWindow(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        i.e(layoutCoordinates, "<this>");
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = layoutCoordinates2 == null ? LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates) : layoutCoordinates2;
        float f3 = (int) (layoutCoordinatesFindRootCoordinates.getSize-YbymL2g() >> 32);
        float f5 = (int) (layoutCoordinatesFindRootCoordinates.getSize-YbymL2g() & 4294967295L);
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf$default = LayoutCoordinates.localBoundingBoxOf$default(layoutCoordinatesFindRootCoordinates, layoutCoordinates, false, 2, (Object) null);
        float left = rectLocalBoundingBoxOf$default.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > f3) {
            left = f3;
        }
        float top = rectLocalBoundingBoxOf$default.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > f5) {
            top = f5;
        }
        float right = rectLocalBoundingBoxOf$default.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= f3) {
            f3 = right;
        }
        float bottom = rectLocalBoundingBoxOf$default.getBottom();
        float f6 = bottom >= 0.0f ? bottom : 0.0f;
        if (f6 <= f5) {
            f5 = f6;
        }
        if (left == f3 || top == f5) {
            return new Rect();
        }
        long j4 = layoutCoordinatesFindRootCoordinates.localToWindow-MK-Hz9U(Offset.constructor-impl((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L)));
        long j5 = layoutCoordinatesFindRootCoordinates.localToWindow-MK-Hz9U(Offset.constructor-impl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L)));
        long j6 = layoutCoordinatesFindRootCoordinates.localToWindow-MK-Hz9U(Offset.constructor-impl((((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32)));
        long j7 = layoutCoordinatesFindRootCoordinates.localToWindow-MK-Hz9U(Offset.constructor-impl((((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(left)) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j6 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        return new Rect((int) fMin, (int) Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), (int) fMax, (int) Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    private static final float fastCoerceAtLeast(float f3, float f5) {
        return f3 < f5 ? f5 : f3;
    }

    private static final float fastCoerceAtMost(float f3, float f5) {
        return f3 > f5 ? f5 : f3;
    }

    private static final float fastCoerceIn(float f3, float f5, float f6) {
        if (f3 < f5) {
            f3 = f5;
        }
        return f3 > f6 ? f6 : f3;
    }

    private static final float fastMaxOf(float f3, float f5, float f6, float f7) {
        return Math.max(f3, Math.max(f5, Math.max(f6, f7)));
    }

    private static final float fastMinOf(float f3, float f5, float f6, float f7) {
        return Math.min(f3, Math.min(f5, Math.min(f6, f7)));
    }

    public static final Painter findPainter(LayoutNode layoutNode) {
        i.e(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i4 = 0; i4 < size; i4++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i4)).getModifier();
            if (o.R(modifier.getClass().getName(), "Painter", false)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("painter");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
        return null;
    }

    public static final Color findTextColor(LayoutNode layoutNode) {
        i.e(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i4 = 0; i4 < size; i4++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i4)).getModifier();
            if (o.R(modifier.getClass().getName(), "Text", false)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("color");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    ColorProducer colorProducer = obj instanceof ColorProducer ? (ColorProducer) obj : null;
                    if (colorProducer == null) {
                        break;
                    }
                    return Color.box-impl(colorProducer.invoke-0d7_KjU());
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static final boolean isMaskable(Painter painter) {
        i.e(painter, "<this>");
        String name = painter.getClass().getName();
        return (o.R(name, "Vector", false) || o.R(name, "Color", false) || o.R(name, "Brush", false)) ? false : true;
    }
}
