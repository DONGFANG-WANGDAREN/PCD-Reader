package p095w1;

import A2.j;
import K3.i;
import R2.a;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p100x3.d;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9055c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f9057f;

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    public f(Object obj, String str, a aVar, int i4) {
        List listH;
        i.e(obj, "value");
        j.n(i4, "verificationMode");
        this.f9055c = obj;
        this.d = str;
        this.f9056e = i4;
        String strF = g.f(obj, str);
        i.e(strF, "message");
        a aVar2 = new a(strF);
        StackTraceElement[] stackTrace = aVar2.getStackTrace();
        i.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(j.j("Requested element count ", length, " is less than zero.").toString());
        }
        if (length != 0) {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                if (length3 != 0) {
                    listH = length3 != 1 ? new ArrayList(new d(stackTrace, false)) : p092v3.d.h(stackTrace[0]);
                } else {
                    listH = o.f9257k;
                }
            } else if (length == 1) {
                listH = p092v3.d.h(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i5 = length2 - length; i5 < length2; i5++) {
                    arrayList.add(stackTrace[i5]);
                }
                listH = arrayList;
            }
        } else {
            listH = o.f9257k;
        }
        aVar2.setStackTrace((StackTraceElement[]) listH.toArray(new StackTraceElement[0]));
        this.f9057f = aVar2;
    }

    @Override // p095w1.g
    public final Object d() throws a {
        int iA = M.i.a(this.f9056e);
        if (iA == 0) {
            throw this.f9057f;
        }
        if (iA != 1) {
            if (iA == 2) {
                return null;
            }
            throw new Q1.a();
        }
        String strF = g.f(this.f9055c, this.d);
        i.e(strF, "message");
        Log.d("g", strF);
        return null;
    }

    @Override // p095w1.g
    public final g l(String str, Function1 function1) {
        return this;
    }
}
