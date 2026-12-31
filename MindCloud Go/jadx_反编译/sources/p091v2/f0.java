package p091v2;

import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import p000a.a;
import p011c0.k;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Map, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f0 f8960q = new f0(null, new Object[0], 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient c0 f8961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient d0 f8962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient e0 f8963m;
    public final transient Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient Object[] f8964o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient int f8965p;

    public f0(Object obj, Object[] objArr, int i4) {
        this.n = obj;
        this.f8964o = objArr;
        this.f8965p = i4;
    }

    public static f0 a(Map map) {
        if ((map instanceof f0) && !(map instanceof SortedMap)) {
            f0 f0Var = (f0) map;
            f0Var.getClass();
            return f0Var;
        }
        Set setEntrySet = map.entrySet();
        k kVar = new k(setEntrySet != null ? setEntrySet.size() : 4);
        kVar.h(setEntrySet);
        return kVar.b(true);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public static f0 b(int i4, Object[] objArr, k kVar) {
        boolean z4;
        int i5;
        char c5;
        ?? r4;
        char c6;
        short[] sArr;
        boolean z5;
        int i6;
        ?? r16;
        boolean z6;
        ?? r5;
        Object[] objArr2;
        K k4;
        boolean z7;
        int i7 = i4;
        Object[] objArrCopyOf = objArr;
        if (i7 == 0) {
            return f8960q;
        }
        K k5 = null;
        ?? r6 = 0;
        K k6 = null;
        K k7 = null;
        boolean z8 = false;
        int i8 = 1;
        if (i7 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new f0(null, objArrCopyOf, 1);
        }
        a.r(i7, objArrCopyOf.length >> 1);
        int iH = M.h(i7);
        char c7 = 2;
        if (i7 != 1) {
            int i9 = iH - 1;
            if (iH <= 128) {
                byte[] bArr = new byte[iH];
                Arrays.fill(bArr, (byte) -1);
                int i10 = 0;
                int i11 = 0;
                while (i10 < i7) {
                    int i12 = i10 * 2;
                    int i13 = i11 * 2;
                    Object obj = objArrCopyOf[i12];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i12 ^ i8];
                    Objects.requireNonNull(obj2);
                    int iQ = r.q(obj.hashCode());
                    while (true) {
                        int i14 = iQ & i9;
                        z5 = z8;
                        i6 = i8;
                        int i15 = bArr[i14] & 255;
                        if (i15 == 255) {
                            bArr[i14] = (byte) i13;
                            if (i11 < i10) {
                                objArrCopyOf[i13] = obj;
                                objArrCopyOf[i13 ^ 1] = obj2;
                            }
                            i11++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i15 == true ? 1 : 0])) {
                            int i16 = ~i15;
                            Object obj3 = objArrCopyOf[i16 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            k6 = new K(obj, obj2, obj3);
                            objArrCopyOf[i16 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iQ = i14 + 1;
                        z8 = z5;
                        i8 = i6;
                    }
                    i10++;
                    z8 = z5;
                    i8 = i6;
                }
                z4 = z8;
                i5 = i8;
                if (i11 == i7) {
                    r6 = bArr;
                    z7 = z4;
                } else {
                    sArr = new Object[3];
                    sArr[z4 ? 1 : 0] = bArr;
                    sArr[i5] = Integer.valueOf(i11);
                    sArr[2] = k6;
                    r6 = sArr;
                    z7 = z4;
                }
            } else {
                z4 = false;
                i5 = 1;
                if (iH <= 32768) {
                    sArr = new short[iH];
                    Arrays.fill(sArr, (short) -1);
                    int i17 = 0;
                    for (int i18 = 0; i18 < i7; i18++) {
                        int i19 = i18 * 2;
                        int i20 = i17 * 2;
                        Object obj4 = objArrCopyOf[i19];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i19 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iQ2 = r.q(obj4.hashCode());
                        while (true) {
                            int i21 = iQ2 & i9;
                            int i22 = sArr[i21] & 65535;
                            if (i22 == 65535) {
                                sArr[i21] = (short) i20;
                                if (i17 < i18) {
                                    objArrCopyOf[i20] = obj4;
                                    objArrCopyOf[i20 ^ 1] = obj5;
                                }
                                i17++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i22 == true ? 1 : 0])) {
                                int i23 = ~i22;
                                Object obj6 = objArrCopyOf[i23 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                k7 = new K(obj4, obj5, obj6);
                                objArrCopyOf[i23 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iQ2 = i21 + 1;
                        }
                    }
                    if (i17 == i7) {
                        r6 = sArr;
                        z7 = z4;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i17), k7};
                        z7 = z4;
                    }
                } else {
                    int[] iArr = new int[iH];
                    Arrays.fill(iArr, -1);
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 < i7) {
                        int i26 = i24 * 2;
                        int i27 = i25 * 2;
                        Object obj7 = objArrCopyOf[i26];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i26 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iQ3 = r.q(obj7.hashCode());
                        while (true) {
                            int i28 = iQ3 & i9;
                            int i29 = iArr[i28];
                            if (i29 == -1) {
                                iArr[i28] = i27;
                                if (i25 < i24) {
                                    objArrCopyOf[i27] = obj7;
                                    objArrCopyOf[i27 ^ 1] = obj8;
                                }
                                i25++;
                                c6 = c7;
                                break;
                            }
                            c6 = c7;
                            if (obj7.equals(objArrCopyOf[i29])) {
                                int i30 = i29 ^ 1;
                                Object obj9 = objArrCopyOf[i30];
                                Objects.requireNonNull(obj9);
                                k5 = new K(obj7, obj8, obj9);
                                objArrCopyOf[i30] = obj8;
                                break;
                            }
                            iQ3 = i28 + 1;
                            c7 = c6;
                        }
                        i24++;
                        c7 = c6;
                    }
                    c5 = c7;
                    if (i25 == i7) {
                        r4 = iArr;
                        r16 = z4;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i25);
                        objArr3[c5] = k5;
                        r4 = objArr3;
                        r16 = z4;
                    }
                }
            }
            z6 = r4 instanceof Object[];
            r5 = r4;
            if (z6) {
                objArr2 = (Object[]) r4;
                k4 = (K) objArr2[c5];
                if (kVar != null) {
                    throw k4.a();
                }
                kVar.f4443m = k4;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i5]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                r5 = obj10;
                i7 = iIntValue;
            }
            return new f0(r5, objArrCopyOf, i7);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z7 = false;
        i5 = 1;
        c5 = 2;
        r4 = r6;
        r16 = z7;
        z6 = r4 instanceof Object[];
        r5 = r4;
        if (z6) {
            objArr2 = (Object[]) r4;
            k4 = (K) objArr2[c5];
            if (kVar != null) {
                throw k4.a();
            }
            kVar.f4443m = k4;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i5]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 * 2);
            r5 = obj11;
            i7 = iIntValue2;
        }
        return new f0(r5, objArrCopyOf, i7);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final M entrySet() {
        c0 c0Var = this.f8961k;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this, this.f8964o, this.f8965p);
        this.f8961k = c0Var2;
        return c0Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final M keySet() {
        d0 d0Var = this.f8962l;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this, new e0(this.f8964o, 0, this.f8965p));
        this.f8962l = d0Var2;
        return d0Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final D values() {
        e0 e0Var = this.f8963m;
        if (e0Var != null) {
            return e0Var;
        }
        e0 e0Var2 = new e0(this.f8964o, 1, this.f8965p);
        this.f8963m = e0Var2;
        return e0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return r.f(this, obj);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f8964o;
            if (this.f8965p == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.n;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iQ = r.q(obj.hashCode());
                    while (true) {
                        int i4 = iQ & length;
                        int i5 = bArr[i4] & 255;
                        if (i5 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i5])) {
                            obj2 = objArr[i5 ^ 1];
                        } else {
                            iQ = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iQ2 = r.q(obj.hashCode());
                    while (true) {
                        int i6 = iQ2 & length2;
                        int i7 = sArr[i6] & 65535;
                        if (i7 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i7])) {
                            obj2 = objArr[i7 ^ 1];
                        } else {
                            iQ2 = i6 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iQ3 = r.q(obj.hashCode());
                    while (true) {
                        int i8 = iQ3 & length3;
                        int i9 = iArr[i8];
                        if (i9 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i9])) {
                            obj2 = objArr[i9 ^ 1];
                        } else {
                            iQ3 = i8 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return r.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8965p;
    }

    public final String toString() {
        int i4 = this.f8965p;
        r.d(i4, RRWebVideoEvent.JsonKeys.SIZE);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i4) * 8, 1073741824L));
        sb.append('{');
        p0 it = ((c0) entrySet()).iterator();
        boolean z4 = true;
        while (true) {
            G g = (G) it;
            if (!g.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) g.next();
            if (!z4) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z4 = false;
        }
    }
}
