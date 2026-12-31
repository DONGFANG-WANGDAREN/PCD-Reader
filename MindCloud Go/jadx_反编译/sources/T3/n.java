package T3;

import U3.C0118s;
import U3.InterfaceC0110j;
import U3.O;
import U3.X;
import Z3.q;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2024l;

    public /* synthetic */ n(int i4, Object obj) {
        this.f2023k = i4;
        this.f2024l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b5 A[LOOP:5: B:91:0x0188->B:102:0x01b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0182 A[LOOP:3: B:77:0x0151->B:88:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        p097w3.c cVar;
        String str2;
        Object next2;
        String str3;
        String str4;
        int iIndexOf;
        switch (this.f2023k) {
            case 0:
                List list = (List) this.f2024l;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                K3.i.e(charSequence, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iY = o.Y(charSequence, str5, iIntValue, false, 4);
                    if (iY < 0) {
                        cVar = null;
                    } else {
                        cVar = new p097w3.c(Integer.valueOf(iY), str5);
                    }
                } else {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    boolean z4 = charSequence instanceof String;
                    int i4 = new Q3.c(iIntValue, charSequence.length(), 1).f1411l;
                    if (z4) {
                        if (iIntValue > i4) {
                            cVar = null;
                        } else {
                            int i5 = iIntValue;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        cVar = new p097w3.c(Integer.valueOf(i5), str3);
                                    } else if (i5 != i4) {
                                        i5++;
                                    } else {
                                        cVar = null;
                                    }
                                } while (!o.b0(0, i5, str4.length(), str4, (String) charSequence, false));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    cVar = new p097w3.c(Integer.valueOf(i5), str3);
                                } else if (i5 != i4) {
                                    i5++;
                                } else {
                                    cVar = null;
                                }
                            }
                        }
                    } else if (iIntValue > i4) {
                        cVar = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    cVar = new p097w3.c(Integer.valueOf(iIntValue), str);
                                } else if (iIntValue != i4) {
                                    iIntValue++;
                                } else {
                                    cVar = null;
                                }
                            } while (!o.c0(str2, charSequence, iIntValue, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                cVar = new p097w3.c(Integer.valueOf(iIntValue), str);
                            } else if (iIntValue != i4) {
                                iIntValue++;
                            } else {
                                cVar = null;
                            }
                        }
                    }
                }
                if (cVar != null) {
                    return new p097w3.c(cVar.f9080k, Integer.valueOf(((String) cVar.f9081l).length()));
                }
                return null;
            case 1:
                char[] cArr = (char[]) this.f2024l;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                K3.i.e(charSequence2, "$this$DelimitedRangesSequence");
                K3.i.e(charSequence2, "<this>");
                if (cArr.length == 1 && (charSequence2 instanceof String)) {
                    int length = cArr.length;
                    if (length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    if (length != 1) {
                        throw new IllegalArgumentException("Array has more than one element.");
                    }
                    iIndexOf = ((String) charSequence2).indexOf(cArr[0], iIntValue2);
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    int iV = o.V(charSequence2);
                    if (iIntValue2 <= iV) {
                        while (true) {
                            char cCharAt = charSequence2.charAt(iIntValue2);
                            for (char c5 : cArr) {
                                if (k2.a.o(c5, cCharAt, false)) {
                                    iIndexOf = iIntValue2;
                                }
                            }
                            if (iIntValue2 != iV) {
                                iIntValue2++;
                            }
                        }
                        iIndexOf = -1;
                    } else {
                        iIndexOf = -1;
                    }
                }
                if (iIndexOf < 0) {
                    return null;
                }
                return new p097w3.c(Integer.valueOf(iIndexOf), 1);
            default:
                Y3.l lVar = (Y3.l) this.f2024l;
                int iIntValue3 = ((Integer) obj).intValue();
                p106z3.f fVar = (p106z3.f) obj2;
                p106z3.g key = fVar.getKey();
                p106z3.f fVarC = lVar.f3185o.c(key);
                if (key == C0118s.f2397l) {
                    O o4 = (O) fVarC;
                    O o5 = (O) fVar;
                    while (true) {
                        O parent = null;
                        if (o5 == null) {
                            o5 = null;
                        } else if (o5 != o4 && (o5 instanceof q)) {
                            InterfaceC0110j interfaceC0110j = (InterfaceC0110j) X.f2366l.get((q) o5);
                            if (interfaceC0110j != null) {
                                parent = interfaceC0110j.getParent();
                            }
                            o5 = parent;
                        }
                    }
                    if (o5 != o4) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + o5 + ", expected child of " + o4 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (o4 != null) {
                        iIntValue3++;
                    }
                } else if (fVar != fVarC) {
                    iIntValue3 = Integer.MIN_VALUE;
                } else {
                    iIntValue3++;
                }
                return Integer.valueOf(iIntValue3);
        }
    }
}
