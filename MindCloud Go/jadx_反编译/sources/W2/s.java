package W2;

import U.C0088m;
import android.util.Log;
import android.view.KeyEvent;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s implements u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h3.f f2668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f2669l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f2670m;
    public final t n;

    public s(h3.f fVar) {
        HashMap map = new HashMap();
        this.f2670m = map;
        this.n = new t();
        this.f2668k = fVar;
        w wVar = y.f2673a;
        x xVar = new x();
        xVar.f2672a = false;
        x xVar2 = new x[]{xVar}[0];
        xVar2.getClass();
        map.put(4294967556L, xVar2);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x02d6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // W2.u
    public final void a(final KeyEvent keyEvent, C0088m c0088m) {
        Long lValueOf;
        boolean z4;
        Long l3;
        int i4;
        String str;
        int i5;
        int i6;
        x xVar;
        int i7;
        char cCharValue;
        String str2;
        HashMap map;
        int i8;
        final long j4;
        int i9;
        int i10;
        int i11;
        s sVar = this;
        if (keyEvent.getScanCode() != 0 || keyEvent.getKeyCode() != 0) {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                lValueOf = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            } else {
                lValueOf = (Long) y.f2673a.get(Long.valueOf(scanCode));
                if (lValueOf == null) {
                    lValueOf = Long.valueOf((((long) keyEvent.getScanCode()) & 4294967295L) | 73014444032L);
                }
            }
            Long l4 = lValueOf;
            Long lValueOf2 = (Long) y.f2674b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            }
            Long l5 = lValueOf2;
            ArrayList arrayList = new ArrayList();
            D.b[] bVarArr = y.f2675c;
            int length = bVarArr.length;
            int i12 = 0;
            while (true) {
                int i13 = 2;
                HashMap map2 = sVar.f2669l;
                if (i12 >= length) {
                    HashMap map3 = map2;
                    Long l6 = l5;
                    HashMap map4 = sVar.f2670m;
                    for (x xVar2 : map4.values()) {
                        int metaState = keyEvent.getMetaState();
                        xVar2.getClass();
                        boolean z5 = (metaState & 1048576) != 0;
                        if (4294967556L == l6.longValue() || xVar2.f2672a == z5) {
                            map = map3;
                        } else {
                            map = map3;
                            boolean zContainsKey = map.containsKey(458809L);
                            boolean z6 = !zContainsKey;
                            if (!zContainsKey) {
                                xVar2.f2672a = !xVar2.f2672a;
                            }
                            sVar.c(z6, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (zContainsKey) {
                                xVar2.f2672a = !xVar2.f2672a;
                            }
                            c(zContainsKey, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        sVar = this;
                        map3 = map;
                    }
                    HashMap map5 = map3;
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        z4 = true;
                    } else {
                        if (action != 1) {
                            sVar = this;
                            break;
                        }
                        z4 = false;
                    }
                    Long l7 = (Long) map5.get(l4);
                    if (!z4) {
                        sVar = this;
                        l3 = l4;
                        if (l7 == null) {
                            break;
                        }
                        i4 = 2;
                        str = null;
                        i5 = 1;
                        i6 = 3;
                    } else {
                        if (l7 == null) {
                            i7 = 1;
                        } else {
                            if (keyEvent.getRepeatCount() > 0) {
                                i7 = 3;
                            } else {
                                sVar = this;
                                l3 = l4;
                                sVar.c(false, l7, l3, keyEvent.getEventTime());
                                i7 = 1;
                            }
                            cCharValue = sVar.n.a(keyEvent.getUnicodeChar()).charValue();
                            if (cCharValue != 0) {
                                str2 = "" + cCharValue;
                            } else {
                                str2 = null;
                            }
                            i4 = i7;
                            str = str2;
                            i6 = 3;
                            i5 = 1;
                        }
                        sVar = this;
                        l3 = l4;
                        cCharValue = sVar.n.a(keyEvent.getUnicodeChar()).charValue();
                        if (cCharValue != 0) {
                            str2 = "" + cCharValue;
                        } else {
                            str2 = null;
                        }
                        i4 = i7;
                        str = str2;
                        i6 = 3;
                        i5 = 1;
                    }
                    if (i4 != i6) {
                        sVar.d(l3, z4 ? l6 : null);
                    }
                    if (i4 == i5 && (xVar = (x) map4.get(l6)) != null) {
                        xVar.f2672a = (xVar.f2672a ? 1 : 0) ^ i5;
                    }
                    p pVar = new p();
                    int source = keyEvent.getSource();
                    if (source == 513) {
                        pVar.f2662f = 2;
                    } else if (source == 1025) {
                        pVar.f2662f = i6;
                    } else if (source == 16777232) {
                        pVar.f2662f = 4;
                    } else if (source != 33554433) {
                        pVar.f2662f = 1;
                    } else {
                        pVar.f2662f = 5;
                    }
                    pVar.f2658a = keyEvent.getEventTime();
                    pVar.f2659b = i4;
                    pVar.d = l6.longValue();
                    pVar.f2660c = l3.longValue();
                    pVar.g = str;
                    pVar.f2661e = false;
                    sVar.b(pVar, c0088m);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                D.b bVar = bVarArr[i12];
                boolean z7 = (bVar.f226l & keyEvent.getMetaState()) != 0;
                long jLongValue = l5.longValue();
                long jLongValue2 = l4.longValue();
                T0.b[] bVarArr2 = (T0.b[]) bVar.f227m;
                boolean[] zArr = new boolean[2];
                Boolean[] boolArr = new Boolean[2];
                int i14 = 0;
                boolean z8 = false;
                while (i14 < i13) {
                    final T0.b bVar2 = bVarArr2[i14];
                    boolean[] zArr2 = zArr;
                    boolean zContainsKey2 = map2.containsKey(Long.valueOf(bVar2.f1838a));
                    zArr2[i14] = zContainsKey2;
                    Long l8 = l5;
                    if (bVar2.f1839b == jLongValue) {
                        boolean z9 = keyEvent.getRepeatCount() > 0;
                        int action2 = keyEvent.getAction();
                        if (action2 != 0) {
                            i10 = 1;
                            if (action2 != 1) {
                                throw new AssertionError("Unexpected event type");
                            }
                            i11 = 2;
                        } else {
                            i10 = 1;
                            i11 = z9 ? 3 : 1;
                        }
                        int iA = M.i.a(i11);
                        if (iA == 0) {
                            map2 = map2;
                            boolArr = boolArr;
                            i8 = i14;
                            j4 = jLongValue2;
                            i9 = 2;
                            i12 = i12;
                            boolArr[i8] = Boolean.FALSE;
                            if (!z7) {
                                final int i15 = 0;
                                arrayList.add(new Runnable(this) { // from class: W2.r

                                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                                    public final /* synthetic */ s f2665l;

                                    {
                                        this.f2665l = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i15) {
                                            case 0:
                                                s sVar2 = this.f2665l;
                                                sVar2.getClass();
                                                sVar2.c(false, Long.valueOf(bVar2.f1839b), Long.valueOf(j4), keyEvent.getEventTime());
                                                break;
                                            default:
                                                s sVar3 = this.f2665l;
                                                sVar3.getClass();
                                                sVar3.c(false, Long.valueOf(bVar2.f1839b), Long.valueOf(j4), keyEvent.getEventTime());
                                                break;
                                        }
                                    }
                                });
                            }
                        } else if (iA != i10) {
                            i9 = 2;
                            if (iA != 2) {
                                i12 = i12;
                                i9 = 2;
                                map2 = map2;
                                boolArr = boolArr;
                                i8 = i14;
                                j4 = jLongValue2;
                            } else {
                                if (z7) {
                                    i8 = i14;
                                    j4 = jLongValue2;
                                } else {
                                    int i16 = i14;
                                    final int i17 = 1;
                                    i8 = i16;
                                    j4 = jLongValue2;
                                    arrayList.add(new Runnable(this) { // from class: W2.r

                                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                                        public final /* synthetic */ s f2665l;

                                        {
                                            this.f2665l = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i17) {
                                                case 0:
                                                    s sVar2 = this.f2665l;
                                                    sVar2.getClass();
                                                    sVar2.c(false, Long.valueOf(bVar2.f1839b), Long.valueOf(j4), keyEvent.getEventTime());
                                                    break;
                                                default:
                                                    s sVar3 = this.f2665l;
                                                    sVar3.getClass();
                                                    sVar3.c(false, Long.valueOf(bVar2.f1839b), Long.valueOf(j4), keyEvent.getEventTime());
                                                    break;
                                            }
                                        }
                                    });
                                }
                                boolArr[i8] = Boolean.valueOf(zArr2[i8]);
                            }
                        } else {
                            i12 = i12;
                            map2 = map2;
                            boolArr = boolArr;
                            i8 = i14;
                            j4 = jLongValue2;
                            i9 = 2;
                            boolArr[i8] = Boolean.valueOf(zArr2[i8]);
                        }
                        z8 = true;
                    } else {
                        i12 = i12;
                        map2 = map2;
                        boolArr = boolArr;
                        i8 = i14;
                        j4 = jLongValue2;
                        i9 = 2;
                        z8 = z8 || zContainsKey2;
                    }
                    i14 = i8 + 1;
                    jLongValue2 = j4;
                    i13 = i9;
                    boolArr = boolArr;
                    i12 = i12;
                    zArr = zArr2;
                    l5 = l8;
                    map2 = map2;
                }
                int i18 = i12;
                int i19 = i13;
                boolean[] zArr3 = zArr;
                Long l9 = l5;
                Boolean[] boolArr2 = boolArr;
                boolean z10 = keyEvent.getDeviceId() == -1;
                if (z7) {
                    for (int i20 = 0; i20 < i19; i20++) {
                        if (boolArr2[i20] == null) {
                            if (z8 || z10) {
                                boolArr2[i20] = Boolean.valueOf(zArr3[i20]);
                            } else {
                                boolArr2[i20] = Boolean.TRUE;
                                z8 = true;
                            }
                        }
                    }
                    if (!z8 && !z10) {
                        boolArr2[0] = Boolean.TRUE;
                    }
                } else {
                    for (int i21 = 0; i21 < i19; i21++) {
                        if (boolArr2[i21] == null) {
                            boolArr2[i21] = Boolean.FALSE;
                        }
                    }
                }
                for (int i22 = 0; i22 < i19; i22++) {
                    if (zArr3[i22] != boolArr2[i22].booleanValue()) {
                        T0.b bVar3 = bVarArr2[i22];
                        c(boolArr2[i22].booleanValue(), Long.valueOf(bVar3.f1839b), Long.valueOf(bVar3.f1838a), keyEvent.getEventTime());
                    }
                }
                sVar = this;
                i12 = i18 + 1;
                l5 = l9;
            }
        }
        sVar.c(true, 0L, 0L, 0L);
        c0088m.c(true);
    }

    public final void b(p pVar, final C0088m c0088m) {
        long j4;
        long j5;
        byte[] bytes = null;
        h3.e eVar = c0088m == null ? null : new h3.e() { // from class: W2.q
            @Override // h3.e
            public final void a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                c0088m.c(boolValueOf.booleanValue());
            }
        };
        try {
            String str = pVar.g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(pVar.f2658a);
            int i4 = pVar.f2659b;
            if (i4 == 1) {
                j4 = 0;
            } else if (i4 == 2) {
                j4 = 1;
            } else {
                if (i4 != 3) {
                    throw null;
                }
                j4 = 2;
            }
            byteBufferAllocateDirect.putLong(j4);
            byteBufferAllocateDirect.putLong(pVar.f2660c);
            byteBufferAllocateDirect.putLong(pVar.d);
            byteBufferAllocateDirect.putLong(pVar.f2661e ? 1L : 0L);
            int i5 = pVar.f2662f;
            if (i5 == 1) {
                j5 = 0;
            } else if (i5 == 2) {
                j5 = 1;
            } else if (i5 == 3) {
                j5 = 2;
            } else if (i5 == 4) {
                j5 = 3;
            } else {
                if (i5 != 5) {
                    throw null;
                }
                j5 = 4;
            }
            byteBufferAllocateDirect.putLong(j5);
            if (bytes != null) {
                byteBufferAllocateDirect.put(bytes);
            }
            this.f2668k.f("flutter/keydata", byteBufferAllocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public final void c(boolean z4, Long l3, Long l4, long j4) {
        p pVar = new p();
        pVar.f2658a = j4;
        pVar.f2659b = z4 ? 1 : 2;
        pVar.d = l3.longValue();
        pVar.f2660c = l4.longValue();
        pVar.g = null;
        pVar.f2661e = true;
        pVar.f2662f = 1;
        if (l4.longValue() != 0 && l3.longValue() != 0) {
            if (!z4) {
                l3 = null;
            }
            d(l4, l3);
        }
        b(pVar, null);
    }

    public final void d(Long l3, Long l4) {
        HashMap map = this.f2669l;
        if (l4 != null) {
            if (((Long) map.put(l3, l4)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l3)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
