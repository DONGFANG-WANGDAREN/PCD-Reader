package B;

import U.C0091p;
import io.sentry.SentryLockReason;
import io.sentry.android.core.anr.AggregatedStackTrace;
import io.sentry.android.core.anr.AnrCulpritIdentifier;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p053n0.C0289j;
import p086u0.p;
import p091v2.AbstractC0385z;
import p091v2.C0383x;
import p091v2.Z;
import v0.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f74k;

    public /* synthetic */ c(int i4) {
        this.f74k = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f74k) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b5 = bArr[i4];
                    byte b6 = bArr2[i4];
                    if (b5 != b6) {
                        return b5 - b6;
                    }
                }
                return 0;
            case 1:
                return Integer.compare(((X0.d) obj2).f2868b, ((X0.d) obj).f2868b);
            case 2:
                p024f0.b bVar = (p024f0.b) obj;
                p024f0.b bVar2 = (p024f0.b) obj2;
                int iCompare = Integer.compare(bVar.f5252c, bVar2.f5252c);
                return iCompare != 0 ? iCompare : bVar.f5251b.compareTo(bVar2.f5251b);
            case 3:
                return Integer.compare(((p025f1.e) obj).f5333a.f5336b, ((p025f1.e) obj2).f5333a.f5336b);
            case 4:
                return Long.compare(((p025f1.d) obj).f5330b, ((p025f1.d) obj2).f5330b);
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return ((p035i0.d) obj).f6046a.compareTo(((p035i0.d) obj2).f6046a);
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return AnrCulpritIdentifier.lambda$identify$0((AggregatedStackTrace) obj, (AggregatedStackTrace) obj2);
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return p030g3.c.b(((C0289j) obj).f7430a.f7427c, ((C0289j) obj2).f7430a.f7427c);
            case 8:
                return ((C0091p) obj2).f2262j - ((C0091p) obj).f2262j;
            case 9:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 10:
                return Integer.compare(((p086u0.g) ((List) obj).get(0)).f8579p, ((p086u0.g) ((List) obj2).get(0)).f8579p);
            case 11:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i5 = 15;
                return C0383x.f(p086u0.o.c((p086u0.o) Collections.max(list, new c(14)), (p086u0.o) Collections.max(list2, new c(14)))).a(list.size(), list2.size()).b((p086u0.o) Collections.max(list, new c(i5)), (p086u0.o) Collections.max(list2, new c(i5)), new c(i5)).e();
            case 12:
                return ((p086u0.f) Collections.max((List) obj)).compareTo((p086u0.f) Collections.max((List) obj2));
            case 13:
                return ((p086u0.l) ((List) obj).get(0)).compareTo((p086u0.l) ((List) obj2).get(0));
            case 14:
                return p086u0.o.c((p086u0.o) obj, (p086u0.o) obj2);
            case SentryLockReason.ANY /* 15 */:
                p086u0.o oVar = (p086u0.o) obj;
                p086u0.o oVar2 = (p086u0.o) obj2;
                boolean z4 = oVar.f8616o;
                int i6 = oVar.f8621t;
                Z zA = (z4 && oVar.f8619r) ? p.f8625k : p.f8625k.a();
                oVar.f8617p.getClass();
                return AbstractC0385z.f9014a.b(Integer.valueOf(oVar.u), Integer.valueOf(oVar2.u), zA).b(Integer.valueOf(i6), Integer.valueOf(oVar2.f8621t), zA).e();
            case 16:
                return ((r) obj).f8887a - ((r) obj2).f8887a;
            default:
                return Float.compare(((r) obj).f8889c, ((r) obj2).f8889c);
        }
    }
}
