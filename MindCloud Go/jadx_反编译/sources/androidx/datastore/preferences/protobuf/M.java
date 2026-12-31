package androidx.datastore.preferences.protobuf;

import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class M implements V {
    public static final int[] n = new int[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Unsafe f3660o = i0.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3663c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0137a f3664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3665f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O f3668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f3669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f3670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f3671m;

    public M(int[] iArr, Object[] objArr, int i4, int i5, AbstractC0137a abstractC0137a, int[] iArr2, int i6, int i7, O o4, B b5, d0 d0Var, C0151o c0151o, I i8) {
        this.f3661a = iArr;
        this.f3662b = objArr;
        this.f3663c = i4;
        this.d = i5;
        this.f3665f = abstractC0137a instanceof AbstractC0157v;
        this.g = iArr2;
        this.f3666h = i6;
        this.f3667i = i7;
        this.f3668j = o4;
        this.f3669k = b5;
        this.f3670l = d0Var;
        this.f3664e = abstractC0137a;
        this.f3671m = i8;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int K(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0157v) {
            return ((AbstractC0157v) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0263  */
    /* JADX WARN: Code duplicated, block: B:128:0x0266  */
    /* JADX WARN: Code duplicated, block: B:131:0x027d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0280  */
    /* JADX WARN: Code duplicated, block: B:169:0x033c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0386  */
    /* JADX WARN: Code duplicated, block: B:187:0x0390  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a0  */
    public static M w(U u, O o4, B b5, d0 d0Var, C0151o c0151o, I i4) {
        int i5;
        int iCharAt;
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        int i12;
        char cCharAt;
        int i13;
        char cCharAt2;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        int i16;
        char cCharAt5;
        int i17;
        char cCharAt6;
        int i18;
        char cCharAt7;
        int i19;
        char cCharAt8;
        int i20;
        int i21;
        int i22;
        int i23;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i24;
        int i25;
        int i26;
        int i27;
        Field fieldF;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldF2;
        int i31;
        Object obj2;
        Field fieldF3;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        String str = u.f3683b;
        int length = str.length();
        int i36 = 55296;
        if (str.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i5 = i37 + 1;
                if (str.charAt(i37) < 55296) {
                    break;
                }
                i37 = i5;
            }
        } else {
            i5 = 1;
        }
        int i38 = i5 + 1;
        int iCharAt2 = str.charAt(i5);
        if (iCharAt2 >= 55296) {
            int i39 = iCharAt2 & 8191;
            int i40 = 13;
            while (true) {
                i35 = i38 + 1;
                cCharAt13 = str.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i35;
            }
            iCharAt2 = i39 | (cCharAt13 << i40);
            i38 = i35;
        }
        if (iCharAt2 == 0) {
            i7 = 0;
            i10 = 0;
            iCharAt = 0;
            i6 = 0;
            i9 = 0;
            i11 = 0;
            iArr = n;
            i8 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt3 = str.charAt(i38);
            if (iCharAt3 >= 55296) {
                int i42 = iCharAt3 & 8191;
                int i43 = 13;
                while (true) {
                    i19 = i41 + 1;
                    cCharAt8 = str.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i19;
                }
                iCharAt3 = i42 | (cCharAt8 << i43);
                i41 = i19;
            }
            int i44 = i41 + 1;
            int iCharAt4 = str.charAt(i41);
            if (iCharAt4 >= 55296) {
                int i45 = iCharAt4 & 8191;
                int i46 = 13;
                while (true) {
                    i18 = i44 + 1;
                    cCharAt7 = str.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i18;
                }
                iCharAt4 = i45 | (cCharAt7 << i46);
                i44 = i18;
            }
            int i47 = i44 + 1;
            int iCharAt5 = str.charAt(i44);
            if (iCharAt5 >= 55296) {
                int i48 = iCharAt5 & 8191;
                int i49 = 13;
                while (true) {
                    i17 = i47 + 1;
                    cCharAt6 = str.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i17;
                }
                iCharAt5 = i48 | (cCharAt6 << i49);
                i47 = i17;
            }
            int i50 = i47 + 1;
            int iCharAt6 = str.charAt(i47);
            if (iCharAt6 >= 55296) {
                int i51 = iCharAt6 & 8191;
                int i52 = 13;
                while (true) {
                    i16 = i50 + 1;
                    cCharAt5 = str.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i16;
                }
                iCharAt6 = i51 | (cCharAt5 << i52);
                i50 = i16;
            }
            int i53 = i50 + 1;
            iCharAt = str.charAt(i50);
            if (iCharAt >= 55296) {
                int i54 = iCharAt & 8191;
                int i55 = 13;
                while (true) {
                    i15 = i53 + 1;
                    cCharAt4 = str.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i15;
                }
                iCharAt = i54 | (cCharAt4 << i55);
                i53 = i15;
            }
            int i56 = i53 + 1;
            int iCharAt7 = str.charAt(i53);
            if (iCharAt7 >= 55296) {
                int i57 = iCharAt7 & 8191;
                int i58 = 13;
                while (true) {
                    i14 = i56 + 1;
                    cCharAt3 = str.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i14;
                }
                iCharAt7 = i57 | (cCharAt3 << i58);
                i56 = i14;
            }
            int i59 = i56 + 1;
            int iCharAt8 = str.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i60 = iCharAt8 & 8191;
                int i61 = 13;
                while (true) {
                    i13 = i59 + 1;
                    cCharAt2 = str.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i13;
                }
                iCharAt8 = i60 | (cCharAt2 << i61);
                i59 = i13;
            }
            int i62 = i59 + 1;
            int iCharAt9 = str.charAt(i59);
            if (iCharAt9 >= 55296) {
                int i63 = iCharAt9 & 8191;
                int i64 = 13;
                while (true) {
                    i12 = i62 + 1;
                    cCharAt = str.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i12;
                }
                iCharAt9 = i63 | (cCharAt << i64);
                i62 = i12;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i65 = (iCharAt3 * 2) + iCharAt4;
            int i66 = iCharAt7;
            i6 = iCharAt5;
            i7 = i66;
            i8 = iCharAt3;
            i38 = i62;
            iArr = iArr2;
            i9 = iCharAt6;
            i10 = i65;
            i11 = iCharAt9;
        }
        Unsafe unsafe = f3660o;
        Object[] objArr = u.f3684c;
        Class<?> cls = u.f3682a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i67 = i11 + i7;
        int i68 = i67;
        int i69 = i11;
        int i70 = 0;
        int i71 = 0;
        while (i38 < length) {
            int i72 = i38 + 1;
            int iCharAt10 = str.charAt(i38);
            if (iCharAt10 >= i36) {
                int i73 = iCharAt10 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i34 = i74 + 1;
                    cCharAt12 = str.charAt(i74);
                    i20 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i34;
                    length = i20;
                }
                iCharAt10 = i73 | (cCharAt12 << i75);
                i21 = i34;
            } else {
                i20 = length;
                i21 = i72;
            }
            int i76 = i21 + 1;
            int iCharAt11 = str.charAt(i21);
            Object[] objArr3 = objArr;
            char c5 = 55296;
            if (iCharAt11 >= 55296) {
                int i77 = iCharAt11 & 8191;
                int i78 = 13;
                while (true) {
                    i33 = i76 + 1;
                    cCharAt11 = str.charAt(i76);
                    if (cCharAt11 < c5) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i78;
                    i78 += 13;
                    i76 = i33;
                    c5 = 55296;
                }
                iCharAt11 = i77 | (cCharAt11 << i78);
                i76 = i33;
            }
            int i79 = iCharAt11 & 255;
            int i80 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            int[] iArr4 = iArr3;
            if (i79 >= 51) {
                int i81 = i76 + 1;
                int iCharAt12 = str.charAt(i76);
                char c6 = 55296;
                if (iCharAt12 >= 55296) {
                    int i82 = iCharAt12 & 8191;
                    int i83 = 13;
                    while (true) {
                        i32 = i81 + 1;
                        cCharAt10 = str.charAt(i81);
                        if (cCharAt10 < c6) {
                            break;
                        }
                        i82 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i81 = i32;
                        c6 = 55296;
                    }
                    iCharAt12 = i82 | (cCharAt10 << i83);
                    i81 = i32;
                }
                int i84 = i79 - 51;
                int i85 = i81;
                if (i84 == 9 || i84 == 17) {
                    i29 = i10 + 1;
                    objArr2[((i71 / 3) * 2) + 1] = objArr3[i10];
                } else {
                    if (i84 == 12) {
                        int iA = u.a();
                        if (iA == 0) {
                            throw null;
                        }
                        if ((iA == 1) || (iCharAt11 & 2048) != 0) {
                            i29 = i10 + 1;
                            objArr2[((i71 / 3) * 2) + 1] = objArr3[i10];
                        }
                    }
                    i30 = iCharAt12 * 2;
                    obj = objArr3[i30];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F(cls, (String) obj);
                        objArr3[i30] = fieldF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                    i31 = i30 + 1;
                    obj2 = objArr3[i31];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F(cls, (String) obj2);
                        objArr3[i31] = fieldF3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                    int i86 = i8;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i27 = iObjectFieldOffset3;
                    i22 = i86;
                    i26 = i10;
                    i24 = i85;
                    i25 = 0;
                    cls = cls;
                }
                i10 = i29;
                i30 = iCharAt12 * 2;
                obj = objArr3[i30];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr3[i30] = fieldF2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldF2);
                i31 = i30 + 1;
                obj2 = objArr3[i31];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr3[i31] = fieldF3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldF3);
                int i87 = i8;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i27 = iObjectFieldOffset5;
                i22 = i87;
                i26 = i10;
                i24 = i85;
                i25 = 0;
                cls = cls;
            } else {
                int i88 = i10 + 1;
                Field fieldF4 = F(cls, (String) objArr3[i10]);
                if (i79 == 9 || i79 == 17) {
                    i22 = i8;
                    objArr2[((i71 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i79 == 27 || i79 == 49) {
                        i22 = i8;
                        i28 = i10 + 2;
                        objArr2[((i71 / 3) * 2) + 1] = objArr3[i88];
                    } else if (i79 == 12 || i79 == 30 || i79 == 44) {
                        i22 = i8;
                        if (u.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i28 = i10 + 2;
                            objArr2[((i71 / 3) * 2) + 1] = objArr3[i88];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0 || i79 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i76;
                            i25 = 0;
                        } else {
                            int i89 = i76 + 1;
                            int iCharAt13 = str.charAt(i76);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i24 = i89 + 1;
                                    cCharAt9 = str.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i24;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i24 = i89;
                            }
                            int i92 = (iCharAt13 / 32) + (i22 * 2);
                            Object obj3 = objArr3[i92];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = F(cls, (String) obj3);
                                objArr3[i92] = fieldF;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i25 = iCharAt13 % 32;
                        }
                        if (i79 >= 18 || i79 > 49) {
                            i26 = i23;
                            i27 = iObjectFieldOffset;
                        } else {
                            iArr[i68] = iObjectFieldOffset;
                            i26 = i23;
                            i27 = iObjectFieldOffset;
                            i68++;
                        }
                    } else {
                        if (i79 == 50) {
                            int i93 = i69 + 1;
                            iArr[i69] = i71;
                            int i94 = (i71 / 3) * 2;
                            int i95 = i10 + 2;
                            objArr2[i94] = objArr3[i88];
                            if ((iCharAt11 & 2048) != 0) {
                                i23 = i10 + 3;
                                objArr2[i94 + 1] = objArr3[i95];
                                i22 = i8;
                                i69 = i93;
                            } else {
                                i23 = i95;
                                i69 = i93;
                                i22 = i8;
                            }
                        } else {
                            i22 = i8;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i76;
                            i25 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i76;
                            i25 = 0;
                        }
                        if (i79 >= 18) {
                            i26 = i23;
                            i27 = iObjectFieldOffset;
                        } else {
                            i26 = i23;
                            i27 = iObjectFieldOffset;
                        }
                    }
                    i23 = i28;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i24 = i76;
                        i25 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i24 = i76;
                        i25 = 0;
                    }
                    if (i79 >= 18) {
                        i26 = i23;
                        i27 = iObjectFieldOffset;
                    } else {
                        i26 = i23;
                        i27 = iObjectFieldOffset;
                    }
                }
                i23 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i24 = i76;
                    i25 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i24 = i76;
                    i25 = 0;
                }
                if (i79 >= 18) {
                    i26 = i23;
                    i27 = iObjectFieldOffset;
                } else {
                    i26 = i23;
                    i27 = iObjectFieldOffset;
                }
            }
            int i96 = i71 + 1;
            iArr4[i71] = i80;
            int i97 = i71 + 2;
            String str2 = str;
            iArr4[i96] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i79 << 20) | i27;
            i71 += 3;
            iArr4[i97] = (i25 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i20;
            i8 = i22;
            i38 = i24;
            i36 = 55296;
            i10 = i26;
            iArr3 = iArr4;
        }
        return new M(iArr3, objArr2, i6, i9, u.f3682a, iArr, i11, i67, o4, b5, d0Var, c0151o, i4);
    }

    public static long x(int i4) {
        return i4 & 1048575;
    }

    public static int y(long j4, Object obj) {
        return ((Integer) i0.f3733c.h(j4, obj)).intValue();
    }

    public static long z(long j4, Object obj) {
        return ((Long) i0.f3733c.h(j4, obj)).longValue();
    }

    public final int A(int i4) {
        if (i4 >= this.f3663c && i4 <= this.d) {
            int[] iArr = this.f3661a;
            int length = (iArr.length / 3) - 1;
            int i5 = 0;
            while (i5 <= length) {
                int i6 = (length + i5) >>> 1;
                int i7 = i6 * 3;
                int i8 = iArr[i7];
                if (i4 == i8) {
                    return i7;
                }
                if (i4 < i8) {
                    length = i6 - 1;
                } else {
                    i5 = i6 + 1;
                }
            }
        }
        return -1;
    }

    public final void B(Object obj, long j4, C0147k c0147k, V v4, C0150n c0150n) throws C0160y {
        int iU;
        this.f3669k.getClass();
        InterfaceC0158w interfaceC0158wA = B.a(j4, obj);
        AbstractC0146j abstractC0146j = (AbstractC0146j) c0147k.d;
        int i4 = c0147k.f3739a;
        if ((i4 & 7) != 3) {
            throw C0161z.b();
        }
        do {
            AbstractC0157v abstractC0157vI = v4.i();
            c0147k.c(abstractC0157vI, v4, c0150n);
            v4.d(abstractC0157vI);
            ((T) interfaceC0158wA).add(abstractC0157vI);
            if (abstractC0146j.c() || c0147k.f3741c != 0) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == i4);
        c0147k.f3741c = iU;
    }

    public final void C(Object obj, int i4, C0147k c0147k, V v4, C0150n c0150n) throws C0161z {
        int iU;
        this.f3669k.getClass();
        InterfaceC0158w interfaceC0158wA = B.a(i4 & 1048575, obj);
        AbstractC0146j abstractC0146j = (AbstractC0146j) c0147k.d;
        int i5 = c0147k.f3739a;
        if ((i5 & 7) != 2) {
            throw C0161z.b();
        }
        do {
            AbstractC0157v abstractC0157vI = v4.i();
            c0147k.d(abstractC0157vI, v4, c0150n);
            v4.d(abstractC0157vI);
            ((T) interfaceC0158wA).add(abstractC0157vI);
            if (abstractC0146j.c() || c0147k.f3741c != 0) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == i5);
        c0147k.f3741c = iU;
    }

    public final void D(int i4, C0147k c0147k, Object obj) throws C0160y {
        AbstractC0146j abstractC0146j = (AbstractC0146j) c0147k.d;
        if ((536870912 & i4) != 0) {
            c0147k.x(2);
            i0.o(obj, i4 & 1048575, abstractC0146j.t());
        } else if (!this.f3665f) {
            i0.o(obj, i4 & 1048575, c0147k.f());
        } else {
            c0147k.x(2);
            i0.o(obj, i4 & 1048575, abstractC0146j.s());
        }
    }

    public final void E(int i4, C0147k c0147k, Object obj) throws C0160y {
        int i5 = 536870912 & i4;
        B b5 = this.f3669k;
        if (i5 != 0) {
            b5.getClass();
            c0147k.t(B.a(i4 & 1048575, obj), true);
        } else {
            b5.getClass();
            c0147k.t(B.a(i4 & 1048575, obj), false);
        }
    }

    public final void G(int i4, Object obj) {
        int i5 = this.f3661a[i4 + 2];
        long j4 = 1048575 & i5;
        if (j4 == 1048575) {
            return;
        }
        i0.m(j4, obj, (1 << (i5 >>> 20)) | i0.f3733c.f(j4, obj));
    }

    public final void H(int i4, int i5, Object obj) {
        i0.m(this.f3661a[i5 + 2] & 1048575, obj, i4);
    }

    public final void I(Object obj, int i4, AbstractC0137a abstractC0137a) {
        f3660o.putObject(obj, L(i4) & 1048575, abstractC0137a);
        G(i4, obj);
    }

    public final void J(Object obj, int i4, int i5, AbstractC0137a abstractC0137a) {
        f3660o.putObject(obj, L(i5) & 1048575, abstractC0137a);
        H(i4, i5, obj);
    }

    public final int L(int i4) {
        return this.f3661a[i4 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M(Object obj, E e5) throws IOException {
        int i4;
        int i5;
        boolean z4;
        M m4 = this;
        int[] iArr = m4.f3661a;
        int length = iArr.length;
        Unsafe unsafe = f3660o;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int iL = m4.L(i8);
            int i10 = iArr[i8];
            int iK = K(iL);
            if (iK <= 17) {
                int i11 = iArr[i8 + 2];
                int i12 = i11 & i6;
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                i4 = 1 << (i11 >>> 20);
            } else {
                i4 = 0;
            }
            long j4 = iL & i6;
            switch (iK) {
                case 0:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        double d = i0.f3733c.d(j4, obj);
                        C0148l c0148l = (C0148l) e5.f3649a;
                        c0148l.getClass();
                        c0148l.v0(Double.doubleToRawLongBits(d), i10);
                    }
                    break;
                case 1:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        float fE = i0.f3733c.e(j4, obj);
                        C0148l c0148l2 = (C0148l) e5.f3649a;
                        c0148l2.getClass();
                        c0148l2.t0(i10, Float.floatToRawIntBits(fE));
                    }
                    m4 = this;
                    break;
                case 2:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).F0(unsafe.getLong(obj, j4), i10);
                    }
                    m4 = this;
                    break;
                case 3:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).F0(unsafe.getLong(obj, j4), i10);
                    }
                    m4 = this;
                    break;
                case 4:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).x0(i10, unsafe.getInt(obj, j4));
                    }
                    m4 = this;
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).v0(unsafe.getLong(obj, j4), i10);
                    }
                    m4 = this;
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).t0(i10, unsafe.getInt(obj, j4));
                    }
                    m4 = this;
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).q0(i10, i0.f3733c.c(j4, obj));
                    }
                    m4 = this;
                    break;
                case 8:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        Object object = unsafe.getObject(obj, j4);
                        if (object instanceof String) {
                            ((C0148l) e5.f3649a).A0(i10, (String) object);
                        } else {
                            ((C0148l) e5.f3649a).r0(i10, (C0143g) object);
                        }
                    }
                    m4 = this;
                    break;
                case 9:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).z0(i10, (AbstractC0137a) unsafe.getObject(obj, j4), m4.m(i8));
                    }
                    break;
                case 10:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).r0(i10, (C0143g) unsafe.getObject(obj, j4));
                    }
                    m4 = this;
                    break;
                case 11:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).D0(i10, unsafe.getInt(obj, j4));
                    }
                    m4 = this;
                    break;
                case 12:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).x0(i10, unsafe.getInt(obj, j4));
                    }
                    m4 = this;
                    break;
                case 13:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).t0(i10, unsafe.getInt(obj, j4));
                    }
                    m4 = this;
                    break;
                case 14:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        ((C0148l) e5.f3649a).v0(unsafe.getLong(obj, j4), i10);
                    }
                    m4 = this;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        int i13 = unsafe.getInt(obj, j4);
                        ((C0148l) e5.f3649a).D0(i10, (i13 >> 31) ^ (i13 << 1));
                    }
                    m4 = this;
                    break;
                case 16:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        long j5 = unsafe.getLong(obj, j4);
                        ((C0148l) e5.f3649a).F0((j5 >> 63) ^ (j5 << 1), i10);
                    }
                    m4 = this;
                    break;
                case 17:
                    if (m4.o(obj, i8, i7, i9, i4)) {
                        e5.a(i10, unsafe.getObject(obj, j4), m4.m(i8));
                    }
                    break;
                case 18:
                    i7 = i7;
                    W.n(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    i7 = i7;
                    W.r(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 20:
                    i7 = i7;
                    W.t(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 21:
                    i7 = i7;
                    W.z(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 22:
                    i7 = i7;
                    W.s(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 23:
                    i7 = i7;
                    W.q(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 24:
                    i7 = i7;
                    W.p(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 25:
                    i7 = i7;
                    W.m(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 26:
                    i5 = i7;
                    int i14 = iArr[i8];
                    List list = (List) unsafe.getObject(obj, j4);
                    Class cls = W.f3685a;
                    if (list != null && !list.isEmpty()) {
                        e5.getClass();
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            ((C0148l) e5.f3649a).A0(i14, (String) list.get(i15));
                        }
                    }
                    i7 = i5;
                    break;
                case 27:
                    i5 = i7;
                    int i16 = iArr[i8];
                    List list2 = (List) unsafe.getObject(obj, j4);
                    V vM = m4.m(i8);
                    Class cls2 = W.f3685a;
                    if (list2 != null && !list2.isEmpty()) {
                        e5.getClass();
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((C0148l) e5.f3649a).z0(i16, (AbstractC0137a) list2.get(i17), vM);
                        }
                    }
                    i7 = i5;
                    break;
                case 28:
                    i5 = i7;
                    int i18 = iArr[i8];
                    List list3 = (List) unsafe.getObject(obj, j4);
                    Class cls3 = W.f3685a;
                    if (list3 != null && !list3.isEmpty()) {
                        e5.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((C0148l) e5.f3649a).r0(i18, (C0143g) list3.get(i19));
                        }
                    }
                    i7 = i5;
                    break;
                case 29:
                    z4 = false;
                    W.y(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 30:
                    z4 = false;
                    W.o(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 31:
                    z4 = false;
                    W.u(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 32:
                    z4 = false;
                    W.v(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 33:
                    z4 = false;
                    W.w(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 34:
                    z4 = false;
                    W.x(iArr[i8], (List) unsafe.getObject(obj, j4), e5, false);
                    i7 = i7;
                    break;
                case 35:
                    i5 = i7;
                    W.n(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 36:
                    i5 = i7;
                    W.r(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 37:
                    i5 = i7;
                    W.t(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 38:
                    i5 = i7;
                    W.z(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 39:
                    i5 = i7;
                    W.s(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 40:
                    i5 = i7;
                    W.q(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 41:
                    i5 = i7;
                    W.p(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 42:
                    i5 = i7;
                    W.m(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 43:
                    i5 = i7;
                    W.y(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 44:
                    i5 = i7;
                    W.o(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 45:
                    i5 = i7;
                    W.u(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 46:
                    i5 = i7;
                    W.v(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 47:
                    i5 = i7;
                    W.w(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 48:
                    i5 = i7;
                    W.x(iArr[i8], (List) unsafe.getObject(obj, j4), e5, true);
                    i7 = i5;
                    break;
                case 49:
                    i5 = i7;
                    int i20 = iArr[i8];
                    List list4 = (List) unsafe.getObject(obj, j4);
                    V vM2 = m4.m(i8);
                    Class cls4 = W.f3685a;
                    if (list4 != null && !list4.isEmpty()) {
                        e5.getClass();
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            e5.a(i20, list4.get(i21), vM2);
                        }
                    }
                    i7 = i5;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j4);
                    if (object2 != null) {
                        int i22 = 2;
                        Object obj2 = m4.f3662b[(i8 / 3) * 2];
                        m4.f3671m.getClass();
                        F f3 = ((G) obj2).f3653a;
                        C0148l c0148l3 = (C0148l) e5.f3649a;
                        c0148l3.getClass();
                        for (Map.Entry entry : ((H) object2).entrySet()) {
                            c0148l3.C0(i10, i22);
                            c0148l3.E0(G.a(f3, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0153q.b(c0148l3, f3.f3650a, 1, key);
                            i22 = 2;
                            C0153q.b(c0148l3, f3.f3651b, 2, value);
                            i7 = i7;
                        }
                    }
                    i5 = i7;
                    i7 = i5;
                    break;
                case 51:
                    if (m4.q(i10, i8, obj)) {
                        double dDoubleValue = ((Double) i0.f3733c.h(j4, obj)).doubleValue();
                        C0148l c0148l4 = (C0148l) e5.f3649a;
                        c0148l4.getClass();
                        c0148l4.v0(Double.doubleToRawLongBits(dDoubleValue), i10);
                    }
                    break;
                case 52:
                    if (m4.q(i10, i8, obj)) {
                        float fFloatValue = ((Float) i0.f3733c.h(j4, obj)).floatValue();
                        C0148l c0148l5 = (C0148l) e5.f3649a;
                        c0148l5.getClass();
                        c0148l5.t0(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).F0(z(j4, obj), i10);
                    }
                    break;
                case 54:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).F0(z(j4, obj), i10);
                    }
                    break;
                case 55:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).x0(i10, y(j4, obj));
                    }
                    break;
                case 56:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).v0(z(j4, obj), i10);
                    }
                    break;
                case 57:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).t0(i10, y(j4, obj));
                    }
                    break;
                case 58:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).q0(i10, ((Boolean) i0.f3733c.h(j4, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m4.q(i10, i8, obj)) {
                        Object object3 = unsafe.getObject(obj, j4);
                        if (object3 instanceof String) {
                            ((C0148l) e5.f3649a).A0(i10, (String) object3);
                        } else {
                            ((C0148l) e5.f3649a).r0(i10, (C0143g) object3);
                        }
                    }
                    break;
                case 60:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).z0(i10, (AbstractC0137a) unsafe.getObject(obj, j4), m4.m(i8));
                    }
                    break;
                case 61:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).r0(i10, (C0143g) unsafe.getObject(obj, j4));
                    }
                    break;
                case 62:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).D0(i10, y(j4, obj));
                    }
                    break;
                case 63:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).x0(i10, y(j4, obj));
                    }
                    break;
                case 64:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).t0(i10, y(j4, obj));
                    }
                    break;
                case 65:
                    if (m4.q(i10, i8, obj)) {
                        ((C0148l) e5.f3649a).v0(z(j4, obj), i10);
                    }
                    break;
                case 66:
                    if (m4.q(i10, i8, obj)) {
                        int iY = y(j4, obj);
                        ((C0148l) e5.f3649a).D0(i10, (iY >> 31) ^ (iY << 1));
                    }
                    break;
                case 67:
                    if (m4.q(i10, i8, obj)) {
                        long jZ = z(j4, obj);
                        ((C0148l) e5.f3649a).F0((jZ << 1) ^ (jZ >> 63), i10);
                    }
                    break;
                case 68:
                    if (m4.q(i10, i8, obj)) {
                        e5.a(i10, unsafe.getObject(obj, j4), m4.m(i8));
                    }
                    break;
                default:
                    break;
            }
            i8 += 3;
            i6 = 1048575;
        }
        m4.f3670l.getClass();
        ((AbstractC0157v) obj).unknownFields.d(e5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.V
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f3661a;
            if (i4 >= iArr.length) {
                W.k(this.f3670l, obj, obj2);
                return;
            }
            int iL = L(i4);
            long j4 = 1048575 & iL;
            int i5 = iArr[i4];
            switch (K(iL)) {
                case 0:
                    if (!n(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        h0 h0Var = i0.f3733c;
                        obj3 = obj;
                        h0Var.l(obj3, j4, h0Var.d(j4, obj2));
                        G(i4, obj3);
                    }
                    break;
                case 1:
                    if (n(i4, obj2)) {
                        h0 h0Var2 = i0.f3733c;
                        h0Var2.m(obj, j4, h0Var2.e(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i4, obj2)) {
                        i0.n(obj, j4, i0.f3733c.g(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i4, obj2)) {
                        i0.n(obj, j4, i0.f3733c.g(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    if (n(i4, obj2)) {
                        i0.n(obj, j4, i0.f3733c.g(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (n(i4, obj2)) {
                        h0 h0Var3 = i0.f3733c;
                        h0Var3.j(obj, j4, h0Var3.c(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i4, obj2)) {
                        i0.o(obj, j4, i0.f3733c.h(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i4, obj2)) {
                        i0.o(obj, j4, i0.f3733c.h(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i4, obj2)) {
                        i0.n(obj, j4, i0.f3733c.g(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (n(i4, obj2)) {
                        i0.m(j4, obj, i0.f3733c.f(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i4, obj2)) {
                        i0.n(obj, j4, i0.f3733c.g(j4, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f3669k.getClass();
                    h0 h0Var4 = i0.f3733c;
                    InterfaceC0158w interfaceC0158wC = (InterfaceC0158w) h0Var4.h(j4, obj);
                    InterfaceC0158w interfaceC0158w = (InterfaceC0158w) h0Var4.h(j4, obj2);
                    T t4 = (T) interfaceC0158wC;
                    int i6 = t4.f3681m;
                    int i7 = ((T) interfaceC0158w).f3681m;
                    if (i6 > 0 && i7 > 0) {
                        if (!((AbstractC0138b) interfaceC0158wC).f3701k) {
                            interfaceC0158wC = t4.c(i7 + i6);
                        }
                        ((AbstractC0138b) interfaceC0158wC).addAll(interfaceC0158w);
                    }
                    if (i6 > 0) {
                        interfaceC0158w = interfaceC0158wC;
                    }
                    i0.o(obj, j4, interfaceC0158w);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = W.f3685a;
                    h0 h0Var5 = i0.f3733c;
                    Object objH = h0Var5.h(j4, obj);
                    Object objH2 = h0Var5.h(j4, obj2);
                    this.f3671m.getClass();
                    i0.o(obj, j4, I.a(objH, objH2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i5, i4, obj2)) {
                        i0.o(obj, j4, i0.f3733c.h(j4, obj2));
                        H(i5, i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i5, i4, obj2)) {
                        i0.o(obj, j4, i0.f3733c.h(j4, obj2));
                        H(i5, i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i4, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i4 += 3;
            obj = obj3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void b(Object obj, E e5) throws IOException {
        e5.getClass();
        M(obj, e5);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.V
    public final int c(AbstractC0157v abstractC0157v) {
        int i4;
        int iB;
        int i5;
        int[] iArr = this.f3661a;
        int length = iArr.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int iL = L(i7);
            int i8 = iArr[i7];
            long j4 = 1048575 & iL;
            int i9 = 1237;
            int iHashCode = 37;
            switch (K(iL)) {
                case 0:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(Double.doubleToLongBits(i0.f3733c.d(j4, abstractC0157v)));
                    i6 = iB + i4;
                    break;
                case 1:
                    i4 = i6 * 53;
                    iB = Float.floatToIntBits(i0.f3733c.e(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case 2:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(i0.f3733c.g(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case 3:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(i0.f3733c.g(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case 4:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(i0.f3733c.g(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i5 = i6 * 53;
                    boolean zC = i0.f3733c.c(j4, abstractC0157v);
                    Charset charset = AbstractC0159x.f3778a;
                    if (zC) {
                        i9 = 1231;
                    }
                    i6 = i9 + i5;
                    break;
                case 8:
                    i4 = i6 * 53;
                    iB = ((String) i0.f3733c.h(j4, abstractC0157v)).hashCode();
                    i6 = iB + i4;
                    break;
                case 9:
                    Object objH = i0.f3733c.h(j4, abstractC0157v);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i6 * 53;
                    iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                    i6 = iB + i4;
                    break;
                case 11:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case 12:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case 13:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case 14:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(i0.f3733c.g(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    i4 = i6 * 53;
                    iB = i0.f3733c.f(j4, abstractC0157v);
                    i6 = iB + i4;
                    break;
                case 16:
                    i4 = i6 * 53;
                    iB = AbstractC0159x.b(i0.f3733c.g(j4, abstractC0157v));
                    i6 = iB + i4;
                    break;
                case 17:
                    Object objH2 = i0.f3733c.h(j4, abstractC0157v);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i4 = i6 * 53;
                    iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                    i6 = iB + i4;
                    break;
                case 50:
                    i4 = i6 * 53;
                    iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                    i6 = iB + i4;
                    break;
                case 51:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(Double.doubleToLongBits(((Double) i0.f3733c.h(j4, abstractC0157v)).doubleValue()));
                        i6 = iB + i4;
                    }
                    break;
                case 52:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = Float.floatToIntBits(((Float) i0.f3733c.h(j4, abstractC0157v)).floatValue());
                        i6 = iB + i4;
                    }
                    break;
                case 53:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(z(j4, abstractC0157v));
                        i6 = iB + i4;
                    }
                    break;
                case 54:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(z(j4, abstractC0157v));
                        i6 = iB + i4;
                    }
                    break;
                case 55:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 56:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(z(j4, abstractC0157v));
                        i6 = iB + i4;
                    }
                    break;
                case 57:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 58:
                    if (q(i8, i7, abstractC0157v)) {
                        i5 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) i0.f3733c.h(j4, abstractC0157v)).booleanValue();
                        Charset charset2 = AbstractC0159x.f3778a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i5;
                    }
                    break;
                case 59:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = ((String) i0.f3733c.h(j4, abstractC0157v)).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 60:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 61:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 62:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 63:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 64:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 65:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(z(j4, abstractC0157v));
                        i6 = iB + i4;
                    }
                    break;
                case 66:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = y(j4, abstractC0157v);
                        i6 = iB + i4;
                    }
                    break;
                case 67:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = AbstractC0159x.b(z(j4, abstractC0157v));
                        i6 = iB + i4;
                    }
                    break;
                case 68:
                    if (q(i8, i7, abstractC0157v)) {
                        i4 = i6 * 53;
                        iB = i0.f3733c.h(j4, abstractC0157v).hashCode();
                        i6 = iB + i4;
                    }
                    break;
            }
        }
        this.f3670l.getClass();
        return abstractC0157v.unknownFields.hashCode() + (i6 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.V
    public final void d(Object obj) {
        if (p(obj)) {
            if (obj instanceof AbstractC0157v) {
                AbstractC0157v abstractC0157v = (AbstractC0157v) obj;
                abstractC0157v.k(Integer.MAX_VALUE);
                abstractC0157v.memoizedHashCode = 0;
                abstractC0157v.h();
            }
            int[] iArr = this.f3661a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iL = L(i4);
                long j4 = 1048575 & iL;
                int iK = K(iL);
                if (iK != 9) {
                    if (iK != 60 && iK != 68) {
                        switch (iK) {
                            case 17:
                                if (n(i4, obj)) {
                                    m(i4).d(f3660o.getObject(obj, j4));
                                }
                                break;
                            case 18:
                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f3669k.getClass();
                                AbstractC0138b abstractC0138b = (AbstractC0138b) ((InterfaceC0158w) i0.f3733c.h(j4, obj));
                                if (abstractC0138b.f3701k) {
                                    abstractC0138b.f3701k = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f3660o;
                                Object object = unsafe.getObject(obj, j4);
                                if (object != null) {
                                    this.f3671m.getClass();
                                    ((H) object).f3656k = false;
                                    unsafe.putObject(obj, j4, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i4], i4, obj)) {
                        m(i4).d(f3660o.getObject(obj, j4));
                    }
                } else if (n(i4, obj)) {
                    m(i4).d(f3660o.getObject(obj, j4));
                }
            }
            this.f3670l.getClass();
            c0 c0Var = ((AbstractC0157v) obj).unknownFields;
            if (c0Var.f3708e) {
                c0Var.f3708e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean e(Object obj) {
        int i4;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.f3666h) {
            int i9 = this.g[i8];
            int[] iArr = this.f3661a;
            int i10 = iArr[i9];
            int iL = L(i9);
            int i11 = iArr[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i6) {
                if (i12 != 1048575) {
                    i7 = f3660o.getInt(obj, i12);
                }
                i5 = i7;
                i4 = i12;
            } else {
                int i14 = i7;
                i4 = i6;
                i5 = i14;
            }
            if ((268435456 & iL) == 0 || o(obj, i9, i4, i5, i13)) {
                int iK = K(iL);
                if (iK == 9 || iK == 17) {
                    if (o(obj, i9, i4, i5, i13)) {
                        if (!m(i9).e(i0.f3733c.h(iL & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i8++;
                    i6 = i4;
                    i7 = i5;
                } else {
                    if (iK != 27) {
                        if (iK == 60 || iK == 68) {
                            if (q(i10, i9, obj)) {
                                if (!m(i9).e(i0.f3733c.h(iL & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i8++;
                            i6 = i4;
                            i7 = i5;
                        } else if (iK != 49) {
                            if (iK != 50) {
                                continue;
                            } else {
                                Object objH = i0.f3733c.h(iL & 1048575, obj);
                                this.f3671m.getClass();
                                H h5 = (H) objH;
                                if (h5.isEmpty()) {
                                    continue;
                                } else {
                                    if (((G) this.f3662b[(i9 / 3) * 2]).f3653a.f3651b.f3759k != r0.MESSAGE) {
                                        continue;
                                    } else {
                                        V vA = null;
                                        for (Object obj2 : h5.values()) {
                                            if (vA == null) {
                                                vA = S.f3677c.a(obj2.getClass());
                                            }
                                            if (!vA.e(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i8++;
                            i6 = i4;
                            i7 = i5;
                        }
                    }
                    List list = (List) i0.f3733c.h(iL & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        V vM = m(i9);
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            if (vM.e(list.get(i15))) {
                            }
                        }
                    }
                    i8++;
                    i6 = i4;
                    i7 = i5;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean f(AbstractC0157v abstractC0157v, AbstractC0157v abstractC0157v2) {
        int[] iArr = this.f3661a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zL = true;
            if (i4 < length) {
                int iL = L(i4);
                long j4 = iL & 1048575;
                switch (K(iL)) {
                    case 0:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var = i0.f3733c;
                            if (Double.doubleToLongBits(h0Var.d(j4, abstractC0157v)) != Double.doubleToLongBits(h0Var.d(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var2 = i0.f3733c;
                            if (Float.floatToIntBits(h0Var2.e(j4, abstractC0157v)) != Float.floatToIntBits(h0Var2.e(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var3 = i0.f3733c;
                            if (h0Var3.g(j4, abstractC0157v) != h0Var3.g(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var4 = i0.f3733c;
                            if (h0Var4.g(j4, abstractC0157v) != h0Var4.g(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var5 = i0.f3733c;
                            if (h0Var5.f(j4, abstractC0157v) != h0Var5.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var6 = i0.f3733c;
                            if (h0Var6.g(j4, abstractC0157v) != h0Var6.g(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var7 = i0.f3733c;
                            if (h0Var7.f(j4, abstractC0157v) != h0Var7.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var8 = i0.f3733c;
                            if (h0Var8.c(j4, abstractC0157v) != h0Var8.c(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var9 = i0.f3733c;
                            if (!W.l(h0Var9.h(j4, abstractC0157v), h0Var9.h(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var10 = i0.f3733c;
                            if (!W.l(h0Var10.h(j4, abstractC0157v), h0Var10.h(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var11 = i0.f3733c;
                            if (!W.l(h0Var11.h(j4, abstractC0157v), h0Var11.h(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var12 = i0.f3733c;
                            if (h0Var12.f(j4, abstractC0157v) != h0Var12.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var13 = i0.f3733c;
                            if (h0Var13.f(j4, abstractC0157v) != h0Var13.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var14 = i0.f3733c;
                            if (h0Var14.f(j4, abstractC0157v) != h0Var14.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var15 = i0.f3733c;
                            if (h0Var15.g(j4, abstractC0157v) != h0Var15.g(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var16 = i0.f3733c;
                            if (h0Var16.f(j4, abstractC0157v) != h0Var16.f(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var17 = i0.f3733c;
                            if (h0Var17.g(j4, abstractC0157v) != h0Var17.g(j4, abstractC0157v2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(abstractC0157v, abstractC0157v2, i4)) {
                            zL = false;
                        } else {
                            h0 h0Var18 = i0.f3733c;
                            if (!W.l(h0Var18.h(j4, abstractC0157v), h0Var18.h(j4, abstractC0157v2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 18:
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        h0 h0Var19 = i0.f3733c;
                        zL = W.l(h0Var19.h(j4, abstractC0157v), h0Var19.h(j4, abstractC0157v2));
                        break;
                    case 50:
                        h0 h0Var20 = i0.f3733c;
                        zL = W.l(h0Var20.h(j4, abstractC0157v), h0Var20.h(j4, abstractC0157v2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j5 = iArr[i4 + 2] & 1048575;
                        h0 h0Var21 = i0.f3733c;
                        if (h0Var21.f(j5, abstractC0157v) != h0Var21.f(j5, abstractC0157v2) || !W.l(h0Var21.h(j4, abstractC0157v), h0Var21.h(j4, abstractC0157v2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i4 += 3;
                }
            } else {
                this.f3670l.getClass();
                if (abstractC0157v.unknownFields.equals(abstractC0157v2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.V
    public final void g(java.lang.Object r19, androidx.datastore.preferences.protobuf.C0147k r20, androidx.datastore.preferences.protobuf.C0150n r21) {
        /*
            Method dump skipped, instruction units count: 1940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.g(java.lang.Object, androidx.datastore.preferences.protobuf.k, androidx.datastore.preferences.protobuf.n):void");
    }

    /* JADX WARN: Code duplicated, block: B:144:0x038c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    @Override // androidx.datastore.preferences.protobuf.V
    public final int h(AbstractC0157v abstractC0157v) {
        int i4;
        int iJ0;
        int iJ1;
        int iJ2;
        int iL0;
        int iJ3;
        int iL1;
        int iJ4;
        int iJ5;
        int iH0;
        int iJ6;
        int iA;
        int iC;
        int iJ7;
        int size;
        int i5;
        int iJ8;
        int iJ9;
        int size2;
        int iJ10;
        int iK0;
        int iL2;
        int iA2;
        int iJ11;
        int iK1;
        M m4 = this;
        AbstractC0157v abstractC0157v2 = abstractC0157v;
        Unsafe unsafe = f3660o;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int iH1 = 0;
        while (true) {
            int[] iArr = m4.f3661a;
            if (i7 >= iArr.length) {
                m4.f3670l.getClass();
                return abstractC0157v2.unknownFields.b() + iH1;
            }
            int iL = m4.L(i7);
            int iK = K(iL);
            int i9 = iArr[i7];
            int i10 = iArr[i7 + 2];
            int i11 = i10 & 1048575;
            if (iK <= 17) {
                if (i11 != i6) {
                    i8 = i11 == 1048575 ? 0 : unsafe.getInt(abstractC0157v2, i11);
                    i6 = i11;
                }
                i4 = 1 << (i10 >>> 20);
            } else {
                i4 = 0;
            }
            long j4 = iL & 1048575;
            if (iK >= r.f3761l.f3764k) {
                int i12 = r.f3762m.f3764k;
            }
            switch (iK) {
                case 0:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ0 = C0148l.j0(i9);
                        iC = iJ0 + 8;
                        iH1 += iC;
                    }
                    break;
                case 1:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ1 = C0148l.j0(i9);
                        iJ5 = iJ1 + 4;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case 2:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        long j5 = unsafe.getLong(abstractC0157v2, j4);
                        iJ2 = C0148l.j0(i9);
                        iL0 = C0148l.l0(j5);
                        iH1 += iL0 + iJ2;
                    }
                    m4 = this;
                    break;
                case 3:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        long j6 = unsafe.getLong(abstractC0157v2, j4);
                        iJ2 = C0148l.j0(i9);
                        iL0 = C0148l.l0(j6);
                        iH1 += iL0 + iJ2;
                    }
                    m4 = this;
                    break;
                case 4:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        int i13 = unsafe.getInt(abstractC0157v2, j4);
                        iJ3 = C0148l.j0(i9);
                        iL1 = C0148l.l0(i13);
                        iH0 = iL1 + iJ3;
                        iH1 += iH0;
                    }
                    m4 = this;
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ4 = C0148l.j0(i9);
                        iJ5 = iJ4 + 8;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ1 = C0148l.j0(i9);
                        iJ5 = iJ1 + 4;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ5 = C0148l.j0(i9) + 1;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case 8:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        Object object = unsafe.getObject(abstractC0157v2, j4);
                        iH1 = (object instanceof C0143g ? C0148l.h0(i9, (C0143g) object) : C0148l.i0((String) object) + C0148l.j0(i9)) + iH1;
                    }
                    m4 = this;
                    break;
                case 9:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        Object object2 = unsafe.getObject(abstractC0157v2, j4);
                        V vM = m4.m(i7);
                        Class cls = W.f3685a;
                        int iJ12 = C0148l.j0(i9);
                        int iA3 = ((AbstractC0137a) object2).a(vM);
                        iH1 += C0148l.k0(iA3) + iA3 + iJ12;
                    }
                    break;
                case 10:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iH0 = C0148l.h0(i9, (C0143g) unsafe.getObject(abstractC0157v2, j4));
                        iH1 += iH0;
                    }
                    m4 = this;
                    break;
                case 11:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        int i14 = unsafe.getInt(abstractC0157v2, j4);
                        iJ3 = C0148l.j0(i9);
                        iL1 = C0148l.k0(i14);
                        iH0 = iL1 + iJ3;
                        iH1 += iH0;
                    }
                    m4 = this;
                    break;
                case 12:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        int i15 = unsafe.getInt(abstractC0157v2, j4);
                        iJ3 = C0148l.j0(i9);
                        iL1 = C0148l.l0(i15);
                        iH0 = iL1 + iJ3;
                        iH1 += iH0;
                    }
                    m4 = this;
                    break;
                case 13:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ1 = C0148l.j0(i9);
                        iJ5 = iJ1 + 4;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case 14:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        iJ4 = C0148l.j0(i9);
                        iJ5 = iJ4 + 8;
                        iH1 += iJ5;
                    }
                    m4 = this;
                    abstractC0157v2 = abstractC0157v;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        int i16 = unsafe.getInt(abstractC0157v2, j4);
                        iJ3 = C0148l.j0(i9);
                        iL1 = C0148l.k0((i16 >> 31) ^ (i16 << 1));
                        iH0 = iL1 + iJ3;
                        iH1 += iH0;
                    }
                    m4 = this;
                    break;
                case 16:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        long j7 = unsafe.getLong(abstractC0157v2, j4);
                        iJ2 = C0148l.j0(i9);
                        iL0 = C0148l.l0((j7 << 1) ^ (j7 >> 63));
                        iH1 += iL0 + iJ2;
                    }
                    m4 = this;
                    break;
                case 17:
                    if (m4.o(abstractC0157v2, i7, i6, i8, i4)) {
                        AbstractC0137a abstractC0137a = (AbstractC0137a) unsafe.getObject(abstractC0157v2, j4);
                        V vM2 = m4.m(i7);
                        iJ6 = C0148l.j0(i9) * 2;
                        iA = abstractC0137a.a(vM2);
                        iC = iA + iJ6;
                        iH1 += iC;
                    }
                    break;
                case 18:
                    iC = W.c(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iC = W.b(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls2 = W.f3685a;
                    if (list.size() == 0) {
                        iJ7 = 0;
                    } else {
                        iJ7 = (C0148l.j0(i9) * list.size()) + W.e(list);
                    }
                    iH1 += iJ7;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls3 = W.f3685a;
                    size = list2.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.i(list2);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls4 = W.f3685a;
                    size = list3.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.d(list3);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 23:
                    iC = W.c(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case 24:
                    iC = W.b(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls5 = W.f3685a;
                    int size3 = list4.size();
                    iH1 += size3 == 0 ? 0 : (C0148l.j0(i9) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls6 = W.f3685a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iJ7 = 0;
                    } else {
                        iJ7 = C0148l.j0(i9) * size4;
                        for (int i17 = 0; i17 < size4; i17++) {
                            Object obj = list5.get(i17);
                            if (obj instanceof C0143g) {
                                int size5 = ((C0143g) obj).size();
                                iJ7 = C0148l.k0(size5) + size5 + iJ7;
                            } else {
                                iJ7 = C0148l.i0((String) obj) + iJ7;
                            }
                        }
                    }
                    iH1 += iJ7;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC0157v2, j4);
                    V vM3 = m4.m(i7);
                    Class cls7 = W.f3685a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iJ9 = 0;
                    } else {
                        iJ9 = C0148l.j0(i9) * size6;
                        for (int i18 = 0; i18 < size6; i18++) {
                            int iA4 = ((AbstractC0137a) list6.get(i18)).a(vM3);
                            iJ9 += C0148l.k0(iA4) + iA4;
                        }
                    }
                    iH1 += iJ9;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls8 = W.f3685a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iJ7 = 0;
                    } else {
                        iJ7 = C0148l.j0(i9) * size7;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int size8 = ((C0143g) list7.get(i19)).size();
                            iJ7 += C0148l.k0(size8) + size8;
                        }
                    }
                    iH1 += iJ7;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls9 = W.f3685a;
                    size = list8.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.h(list8);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls10 = W.f3685a;
                    size = list9.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.a(list9);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 31:
                    iC = W.b(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case 32:
                    iC = W.c(i9, (List) unsafe.getObject(abstractC0157v2, j4));
                    iH1 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls11 = W.f3685a;
                    size = list10.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.f(list10);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls12 = W.f3685a;
                    size = list11.size();
                    if (size == 0) {
                        iJ7 = 0;
                    } else {
                        i5 = W.g(list11);
                        iJ8 = C0148l.j0(i9);
                        iJ7 = (iJ8 * size) + i5;
                    }
                    iH1 += iJ7;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls13 = W.f3685a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls14 = W.f3685a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 37:
                    size2 = W.e((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 38:
                    size2 = W.i((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 39:
                    size2 = W.d((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls15 = W.f3685a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls16 = W.f3685a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls17 = W.f3685a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 43:
                    size2 = W.h((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 44:
                    size2 = W.a((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls18 = W.f3685a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC0157v2, j4);
                    Class cls19 = W.f3685a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 47:
                    size2 = W.f((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 48:
                    size2 = W.g((List) unsafe.getObject(abstractC0157v2, j4));
                    if (size2 > 0) {
                        iJ10 = C0148l.j0(i9);
                        iK0 = C0148l.k0(size2);
                        iL2 = iK0 + iJ10;
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC0157v2, j4);
                    V vM4 = m4.m(i7);
                    Class cls20 = W.f3685a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA2 = 0;
                    } else {
                        iA2 = 0;
                        for (int i20 = 0; i20 < size9; i20++) {
                            iA2 += ((AbstractC0137a) list19.get(i20)).a(vM4) + (C0148l.j0(i9) * 2);
                        }
                    }
                    iH1 += iA2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC0157v2, j4);
                    Object obj2 = m4.f3662b[(i7 / 3) * 2];
                    m4.f3671m.getClass();
                    H h5 = (H) object3;
                    G g = (G) obj2;
                    if (h5.isEmpty()) {
                        iJ9 = 0;
                    } else {
                        iJ9 = 0;
                        for (Map.Entry entry : h5.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            g.getClass();
                            int iJ13 = C0148l.j0(i9);
                            int iA5 = G.a(g.f3653a, key, value);
                            iJ9 += C0148l.k0(iA5) + iA5 + iJ13;
                        }
                    }
                    iH1 += iJ9;
                    break;
                case 51:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ0 = C0148l.j0(i9);
                        iC = iJ0 + 8;
                        iH1 += iC;
                    }
                    break;
                case 52:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ11 = C0148l.j0(i9);
                        iC = iJ11 + 4;
                        iH1 += iC;
                    }
                    break;
                case 53:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        long jZ = z(j4, abstractC0157v2);
                        size2 = C0148l.j0(i9);
                        iL2 = C0148l.l0(jZ);
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 54:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        long jZ2 = z(j4, abstractC0157v2);
                        size2 = C0148l.j0(i9);
                        iL2 = C0148l.l0(jZ2);
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 55:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        int iY = y(j4, abstractC0157v2);
                        iJ6 = C0148l.j0(i9);
                        iA = C0148l.l0(iY);
                        iC = iA + iJ6;
                        iH1 += iC;
                    }
                    break;
                case 56:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ0 = C0148l.j0(i9);
                        iC = iJ0 + 8;
                        iH1 += iC;
                    }
                    break;
                case 57:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ11 = C0148l.j0(i9);
                        iC = iJ11 + 4;
                        iH1 += iC;
                    }
                    break;
                case 58:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iC = C0148l.j0(i9) + 1;
                        iH1 += iC;
                    }
                    break;
                case 59:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        Object object4 = unsafe.getObject(abstractC0157v2, j4);
                        iH1 = (object4 instanceof C0143g ? C0148l.h0(i9, (C0143g) object4) : C0148l.i0((String) object4) + C0148l.j0(i9)) + iH1;
                    }
                    break;
                case 60:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        Object object5 = unsafe.getObject(abstractC0157v2, j4);
                        V vM5 = m4.m(i7);
                        Class cls21 = W.f3685a;
                        int iJ14 = C0148l.j0(i9);
                        int iA6 = ((AbstractC0137a) object5).a(vM5);
                        iK1 = C0148l.k0(iA6) + iA6 + iJ14;
                        iH1 += iK1;
                    }
                    break;
                case 61:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iC = C0148l.h0(i9, (C0143g) unsafe.getObject(abstractC0157v2, j4));
                        iH1 += iC;
                    }
                    break;
                case 62:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        int iY2 = y(j4, abstractC0157v2);
                        iJ6 = C0148l.j0(i9);
                        iA = C0148l.k0(iY2);
                        iC = iA + iJ6;
                        iH1 += iC;
                    }
                    break;
                case 63:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        int iY3 = y(j4, abstractC0157v2);
                        iJ6 = C0148l.j0(i9);
                        iA = C0148l.l0(iY3);
                        iC = iA + iJ6;
                        iH1 += iC;
                    }
                    break;
                case 64:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ11 = C0148l.j0(i9);
                        iC = iJ11 + 4;
                        iH1 += iC;
                    }
                    break;
                case 65:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iJ0 = C0148l.j0(i9);
                        iC = iJ0 + 8;
                        iH1 += iC;
                    }
                    break;
                case 66:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        int iY4 = y(j4, abstractC0157v2);
                        iJ6 = C0148l.j0(i9);
                        iA = C0148l.k0((iY4 >> 31) ^ (iY4 << 1));
                        iC = iA + iJ6;
                        iH1 += iC;
                    }
                    break;
                case 67:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        long jZ3 = z(j4, abstractC0157v2);
                        size2 = C0148l.j0(i9);
                        iL2 = C0148l.l0((jZ3 << 1) ^ (jZ3 >> 63));
                        iK1 = iL2 + size2;
                        iH1 += iK1;
                    }
                    break;
                case 68:
                    if (m4.q(i9, i7, abstractC0157v2)) {
                        iC = ((AbstractC0137a) unsafe.getObject(abstractC0157v2, j4)).a(m4.m(i7)) + (C0148l.j0(i9) * 2);
                        iH1 += iC;
                    }
                    break;
            }
            i7 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final AbstractC0157v i() {
        this.f3668j.getClass();
        return ((AbstractC0157v) this.f3664e).i();
    }

    public final boolean j(AbstractC0157v abstractC0157v, AbstractC0157v abstractC0157v2, int i4) {
        return n(i4, abstractC0157v) == n(i4, abstractC0157v2);
    }

    public final void k(int i4, Object obj, Object obj2) {
        int i5 = this.f3661a[i4];
        if (i0.f3733c.h(L(i4) & 1048575, obj) == null) {
            return;
        }
        l(i4);
    }

    public final void l(int i4) {
        if (this.f3662b[((i4 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final V m(int i4) {
        int i5 = (i4 / 3) * 2;
        Object[] objArr = this.f3662b;
        V v4 = (V) objArr[i5];
        if (v4 != null) {
            return v4;
        }
        V vA = S.f3677c.a((Class) objArr[i5 + 1]);
        objArr[i5] = vA;
        return vA;
    }

    public final boolean n(int i4, Object obj) {
        int i5 = this.f3661a[i4 + 2];
        long j4 = i5 & 1048575;
        if (j4 == 1048575) {
            int iL = L(i4);
            long j5 = iL & 1048575;
            switch (K(iL)) {
                case 0:
                    if (Double.doubleToRawLongBits(i0.f3733c.d(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(i0.f3733c.e(j5, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (i0.f3733c.g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (i0.f3733c.g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    if (i0.f3733c.g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return i0.f3733c.c(j5, obj);
                case 8:
                    Object objH = i0.f3733c.h(j5, obj);
                    if (objH instanceof String) {
                        return !((String) objH).isEmpty();
                    }
                    if (objH instanceof C0143g) {
                        return !C0143g.f3716m.equals(objH);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (i0.f3733c.h(j5, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C0143g.f3716m.equals(i0.f3733c.h(j5, obj));
                case 11:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (i0.f3733c.g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (i0.f3733c.f(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (i0.f3733c.g(j5, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (i0.f3733c.h(j5, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i5 >>> 20)) & i0.f3733c.f(j4, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean o(Object obj, int i4, int i5, int i6, int i7) {
        if (i5 == 1048575) {
            return n(i4, obj);
        }
        return (i6 & i7) != 0;
    }

    public final boolean q(int i4, int i5, Object obj) {
        return i0.f3733c.f((long) (this.f3661a[i5 + 2] & 1048575), obj) == i4;
    }

    public final void r(Object obj, int i4, Object obj2, C0150n c0150n, C0147k c0147k) throws C0160y {
        long jL = L(i4) & 1048575;
        Object objH = i0.f3733c.h(jL, obj);
        I i5 = this.f3671m;
        if (objH == null) {
            i5.getClass();
            objH = H.f3655l.b();
            i0.o(obj, jL, objH);
        } else {
            i5.getClass();
            if (!((H) objH).f3656k) {
                H hB = H.f3655l.b();
                I.a(hB, objH);
                i0.o(obj, jL, hB);
                objH = hB;
            }
        }
        i5.getClass();
        H h5 = (H) objH;
        F f3 = ((G) obj2).f3653a;
        c0147k.x(2);
        AbstractC0146j abstractC0146j = (AbstractC0146j) c0147k.d;
        int iE = abstractC0146j.e(abstractC0146j.v());
        Object obj3 = f3.f3652c;
        Object objJ = "";
        Object objJ2 = obj3;
        while (true) {
            try {
                int iB = c0147k.b();
                if (iB == Integer.MAX_VALUE || abstractC0146j.c()) {
                    break;
                }
                if (iB == 1) {
                    objJ = c0147k.j(f3.f3650a, null, null);
                } else if (iB != 2) {
                    try {
                        if (!c0147k.y()) {
                            throw new C0161z("Unable to parse map entry.");
                        }
                    } catch (C0160y unused) {
                        if (!c0147k.y()) {
                            throw new C0161z("Unable to parse map entry.");
                        }
                    }
                } else {
                    objJ2 = c0147k.j(f3.f3651b, obj3.getClass(), c0150n);
                }
            } catch (Throwable th) {
                abstractC0146j.d(iE);
                throw th;
            }
        }
        h5.put(objJ, objJ2);
        abstractC0146j.d(iE);
    }

    public final void s(int i4, Object obj, Object obj2) {
        if (n(i4, obj2)) {
            long jL = L(i4) & 1048575;
            Unsafe unsafe = f3660o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f3661a[i4] + " is present but null: " + obj2);
            }
            V vM = m(i4);
            if (!n(i4, obj)) {
                if (p(object)) {
                    AbstractC0157v abstractC0157vI = vM.i();
                    vM.a(abstractC0157vI, object);
                    unsafe.putObject(obj, jL, abstractC0157vI);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                G(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                AbstractC0157v abstractC0157vI2 = vM.i();
                vM.a(abstractC0157vI2, object2);
                unsafe.putObject(obj, jL, abstractC0157vI2);
                object2 = abstractC0157vI2;
            }
            vM.a(object2, object);
        }
    }

    public final void t(int i4, Object obj, Object obj2) {
        int[] iArr = this.f3661a;
        int i5 = iArr[i4];
        if (q(i5, i4, obj2)) {
            long jL = L(i4) & 1048575;
            Unsafe unsafe = f3660o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2);
            }
            V vM = m(i4);
            if (!q(i5, i4, obj)) {
                if (p(object)) {
                    AbstractC0157v abstractC0157vI = vM.i();
                    vM.a(abstractC0157vI, object);
                    unsafe.putObject(obj, jL, abstractC0157vI);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                H(i5, i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                AbstractC0157v abstractC0157vI2 = vM.i();
                vM.a(abstractC0157vI2, object2);
                unsafe.putObject(obj, jL, abstractC0157vI2);
                object2 = abstractC0157vI2;
            }
            vM.a(object2, object);
        }
    }

    public final Object u(int i4, Object obj) {
        V vM = m(i4);
        long jL = L(i4) & 1048575;
        if (!n(i4, obj)) {
            return vM.i();
        }
        Object object = f3660o.getObject(obj, jL);
        if (p(object)) {
            return object;
        }
        AbstractC0157v abstractC0157vI = vM.i();
        if (object != null) {
            vM.a(abstractC0157vI, object);
        }
        return abstractC0157vI;
    }

    public final Object v(int i4, int i5, Object obj) {
        V vM = m(i5);
        if (!q(i4, i5, obj)) {
            return vM.i();
        }
        Object object = f3660o.getObject(obj, L(i5) & 1048575);
        if (p(object)) {
            return object;
        }
        AbstractC0157v abstractC0157vI = vM.i();
        if (object != null) {
            vM.a(abstractC0157vI, object);
        }
        return abstractC0157vI;
    }
}
