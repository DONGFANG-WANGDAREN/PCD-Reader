package W2;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Matrix f2597f = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.d f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2600c;
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2601e;

    public a(io.flutter.embedding.engine.renderer.j jVar, boolean z4) {
        this.f2598a = jVar;
        if (T2.d.n == null) {
            T2.d.n = new T2.d(16);
        }
        this.f2599b = T2.d.n;
        this.f2600c = z4;
    }

    public static int b(int i4) {
        if (i4 == 0) {
            return 4;
        }
        if (i4 != 1) {
            if (i4 == 5) {
                return 4;
            }
            if (i4 != 6) {
                if (i4 == 2) {
                    return 5;
                }
                if (i4 != 7) {
                    if (i4 == 3) {
                        return 0;
                    }
                    if (i4 != 8) {
                        return -1;
                    }
                }
                return 3;
            }
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r11 == (-1)) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, int i4, int i5, int i6, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i7;
        int i8;
        long j4;
        long buttonState;
        int i9;
        long jIncrementAndGet;
        double min;
        double max;
        MotionEvent motionEvent2;
        double d;
        double d5;
        double scaledVerticalScrollFactor;
        a aVar;
        float fC;
        InputDevice.MotionRange motionRange;
        if (i5 != -1) {
            int i10 = 3;
            int pointerId = (motionEvent.getPointerId(i4) << 3) | (motionEvent.getToolType(i4) & 7);
            int toolType = motionEvent.getToolType(i4);
            if (toolType == 1) {
                i10 = 0;
            } else if (toolType == 2) {
                i10 = 2;
            } else if (toolType == 3) {
                i10 = 1;
            } else if (toolType != 4) {
                i10 = 5;
            }
            float[] fArr = {motionEvent.getX(i4), motionEvent.getY(i4)};
            matrix.mapPoints(fArr);
            HashMap map = this.d;
            if (i10 == 1) {
                i7 = 0;
                j4 = 0;
                buttonState = motionEvent.getButtonState() & 31;
                if (buttonState == 0) {
                    i8 = 1;
                    if (motionEvent.getSource() == 8194 && i5 == 4) {
                        map.put(Integer.valueOf(pointerId), fArr);
                    }
                } else {
                    i8 = 1;
                }
            } else {
                i7 = 0;
                i8 = 1;
                j4 = 0;
                buttonState = i10 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
            }
            boolean zContainsKey = map.containsKey(Integer.valueOf(pointerId));
            if (!zContainsKey) {
                i9 = -1;
            } else if (i5 == 4) {
                i9 = 7;
            } else if (i5 == 5) {
                i9 = 8;
            } else {
                i9 = (i5 == 6 || i5 == 0) ? 9 : -1;
            }
            if (this.f2600c) {
                T2.d dVar = this.f2599b;
                dVar.getClass();
                jIncrementAndGet = z.f2676b.incrementAndGet();
                ((LongSparseArray) dVar.f2005l).put(jIncrementAndGet, MotionEvent.obtain(motionEvent));
                ((PriorityQueue) dVar.f2006m).add(Long.valueOf(jIncrementAndGet));
            } else {
                jIncrementAndGet = j4;
            }
            int i11 = motionEvent.getActionMasked() == 8 ? i8 : i7;
            long eventTime = motionEvent.getEventTime() * 1000;
            byteBuffer.putLong(jIncrementAndGet);
            byteBuffer.putLong(eventTime);
            if (zContainsKey != 0) {
                byteBuffer.putLong(i9);
                byteBuffer.putLong(4L);
            } else {
                byteBuffer.putLong(i5);
                byteBuffer.putLong(i10);
            }
            byteBuffer.putLong(i11);
            byteBuffer.putLong(pointerId);
            byteBuffer.putLong(j4);
            if (zContainsKey != 0) {
                float[] fArr2 = (float[]) map.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr2[i7]);
                byteBuffer.putDouble(fArr2[i8]);
            } else {
                byteBuffer.putDouble(fArr[i7]);
                byteBuffer.putDouble(fArr[i8]);
            }
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putLong(buttonState);
            byteBuffer.putLong(0L);
            byteBuffer.putLong(0L);
            byteBuffer.putDouble(motionEvent.getPressure(i4));
            if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
                min = 0.0d;
                max = 1.0d;
            } else {
                min = motionRange.getMin();
                max = motionRange.getMax();
            }
            byteBuffer.putDouble(min);
            byteBuffer.putDouble(max);
            if (i10 == 2) {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(motionEvent2.getAxisValue(24, i4));
                byteBuffer.putDouble(0.0d);
            } else {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(motionEvent.getSize(i4));
            byteBuffer.putDouble(motionEvent.getToolMajor(i4));
            byteBuffer.putDouble(motionEvent.getToolMinor(i4));
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(motionEvent2.getAxisValue(8, i4));
            if (i10 == 2) {
                byteBuffer.putDouble(motionEvent2.getAxisValue(25, i4));
            } else {
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putLong(i6);
            if (i11 == i8) {
                if (context != null) {
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 26) {
                        fC = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                        aVar = this;
                    } else {
                        aVar = this;
                        fC = aVar.c(context);
                    }
                    d5 = fC;
                    scaledVerticalScrollFactor = i12 >= 26 ? ViewConfiguration.get(context).getScaledVerticalScrollFactor() : aVar.c(context);
                } else {
                    d5 = 48.0d;
                    scaledVerticalScrollFactor = 48.0d;
                }
                double d6 = d5 * ((double) (-motionEvent2.getAxisValue(10, i4)));
                double d7 = scaledVerticalScrollFactor * ((double) (-motionEvent2.getAxisValue(9, i4)));
                byteBuffer.putDouble(d6);
                byteBuffer.putDouble(d7);
            } else {
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            if (zContainsKey != 0) {
                float[] fArr3 = (float[]) map.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr[i7] - fArr3[i7]);
                byteBuffer.putDouble(fArr[1] - fArr3[1]);
                d = 0.0d;
            } else {
                d = 0.0d;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(d);
            byteBuffer.putDouble(d);
            byteBuffer.putDouble(1.0d);
            byteBuffer.putDouble(d);
            byteBuffer.putLong(0L);
            if (zContainsKey && i9 == 9) {
                map.remove(Integer.valueOf(pointerId));
            }
        }
    }

    public final int c(Context context) {
        if (this.f2601e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.f2601e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f2601e;
    }

    public final void d(MotionEvent motionEvent, Matrix matrix) {
        int actionMasked = motionEvent.getActionMasked();
        int iB = b(motionEvent.getActionMasked());
        char c5 = 5;
        boolean z4 = actionMasked == 0 || actionMasked == 5;
        boolean z5 = !z4 && (actionMasked == 1 || actionMasked == 6);
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType == 1) {
            c5 = 0;
        } else if (toolType == 2) {
            c5 = 2;
        } else if (toolType == 3) {
            c5 = 1;
        } else if (toolType == 4) {
            c5 = 3;
        }
        int i4 = (z5 && c5 == 0) ? 1 : 0;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((pointerCount + i4) * 288);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z4) {
            a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect, null);
        } else if (z5) {
            for (int i5 = 0; i5 < pointerCount; i5++) {
                if (i5 != motionEvent.getActionIndex() && motionEvent.getToolType(i5) == 1) {
                    a(motionEvent, i5, 5, 1, matrix, byteBufferAllocateDirect, null);
                }
            }
            a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect, null);
            if (i4 != 0) {
                a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, byteBufferAllocateDirect, null);
            }
        } else {
            for (int i6 = 0; i6 < pointerCount; i6++) {
                a(motionEvent, i6, iB, (pointerCount << 8) | 2, matrix, byteBufferAllocateDirect, null);
            }
        }
        if (byteBufferAllocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.f2598a.f6252a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
    }
}
