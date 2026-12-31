package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import p006b0.C0183s;
import p006b0.C0185u;
import p042k.C0255n;
import p042k.I0;
import p042k.N;

/* JADX INFO: renamed from: X.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0128c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2754c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2756f;

    public C0128c(View view) {
        C0255n c0255n;
        this.f2752a = -1;
        this.f2753b = view;
        PorterDuff.Mode mode = C0255n.f7085b;
        synchronized (C0255n.class) {
            try {
                if (C0255n.f7086c == null) {
                    C0255n.b();
                }
                c0255n = C0255n.f7086c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2754c = c0255n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 < r3.f3082l) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(long j4, s sVar) {
        int i4;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.f2755e;
        if (j4 != -9223372036854775807L && (i4 = this.f2752a) != 0) {
            if (i4 != -1 && priorityQueue.size() >= this.f2752a) {
                Y.u uVar = (Y.u) priorityQueue.peek();
                String str = G.f2730a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.f2754c;
            s sVar2 = arrayDeque2.isEmpty() ? new s() : (s) arrayDeque2.pop();
            sVar2.J(sVar.a());
            System.arraycopy(sVar.f2798a, sVar.f2799b, sVar2.f2798a, 0, sVar2.a());
            Y.u uVar2 = (Y.u) this.f2756f;
            if (uVar2 != null && j4 == uVar2.f3082l) {
                uVar2.f3081k.add(sVar2);
                return;
            }
            Y.u uVar3 = arrayDeque.isEmpty() ? new Y.u() : (Y.u) arrayDeque.pop();
            ArrayList arrayList = uVar3.f3081k;
            p000a.a.i(j4 != -9223372036854775807L);
            p000a.a.u(arrayList.isEmpty());
            uVar3.f3082l = j4;
            arrayList.add(sVar2);
            priorityQueue.add(uVar3);
            this.f2756f = uVar3;
            int i5 = this.f2752a;
            if (i5 != -1) {
                c(i5);
                return;
            }
            return;
        }
        ((Y.v) this.f2753b).a(j4, sVar);
    }

    public void b() {
        View view = (View) this.f2753b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((I0) this.d) != null) {
                if (((I0) this.f2756f) == null) {
                    this.f2756f = new I0();
                }
                I0 i1 = (I0) this.f2756f;
                i1.f6942c = null;
                i1.f6941b = false;
                i1.d = null;
                i1.f6940a = false;
                Field field = E.H.f249a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    i1.f6941b = true;
                    i1.f6942c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    i1.f6940a = true;
                    i1.d = backgroundTintMode;
                }
                if (i1.f6941b || i1.f6940a) {
                    C0255n.c(background, i1, view.getDrawableState());
                    return;
                }
            }
            I0 i4 = (I0) this.f2755e;
            if (i4 != null) {
                C0255n.c(background, i4, view.getDrawableState());
                return;
            }
            I0 i5 = (I0) this.d;
            if (i5 != null) {
                C0255n.c(background, i5, view.getDrawableState());
            }
        }
    }

    public void c(int i4) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.f2755e;
        while (priorityQueue.size() > i4) {
            Y.u uVar = (Y.u) priorityQueue.poll();
            String str = G.f2730a;
            int i5 = 0;
            while (true) {
                arrayList = uVar.f3081k;
                if (i5 >= arrayList.size()) {
                    break;
                }
                ((Y.v) this.f2753b).a(uVar.f3082l, (s) arrayList.get(i5));
                ((ArrayDeque) this.f2754c).push((s) arrayList.get(i5));
                i5++;
            }
            arrayList.clear();
            Y.u uVar2 = (Y.u) this.f2756f;
            if (uVar2 != null && uVar2.f3082l == uVar.f3082l) {
                this.f2756f = null;
            }
            ((ArrayDeque) this.d).push(uVar);
        }
    }

    public void d(AttributeSet attributeSet, int i4) {
        ColorStateList colorStateListF;
        View view = (View) this.f2753b;
        Context context = view.getContext();
        int[] iArr = p023f.a.u;
        C1.i iVarR = C1.i.R(context, attributeSet, iArr, i4);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        View view2 = (View) this.f2753b;
        E.H.c(view2, view2.getContext(), iArr, attributeSet, (TypedArray) iVarR.f206m, i4);
        try {
            if (typedArray.hasValue(0)) {
                this.f2752a = typedArray.getResourceId(0, -1);
                C0255n c0255n = (C0255n) this.f2754c;
                Context context2 = view.getContext();
                int i5 = this.f2752a;
                synchronized (c0255n) {
                    colorStateListF = c0255n.f7087a.f(context2, i5);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(iVarR.F(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(N.c(typedArray.getInt(2, -1), null));
            }
            iVarR.V();
        } catch (Throwable th) {
            iVarR.V();
            throw th;
        }
    }

    public void e(int i4) {
        ColorStateList colorStateListF;
        this.f2752a = i4;
        C0255n c0255n = (C0255n) this.f2754c;
        if (c0255n != null) {
            Context context = ((View) this.f2753b).getContext();
            synchronized (c0255n) {
                colorStateListF = c0255n.f7087a.f(context, i4);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        b();
    }

    public void f(Runnable runnable) {
        D d = (D) this.f2753b;
        if (d.f2726a.getLooper().getThread().isAlive()) {
            d.c(runnable);
        }
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((I0) this.d) == null) {
                this.d = new I0();
            }
            I0 i1 = (I0) this.d;
            i1.f6942c = colorStateList;
            i1.f6941b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void h(int i4) {
        p000a.a.u(i4 >= 0);
        this.f2752a = i4;
        c(i4);
    }

    public void i(ColorStateList colorStateList) {
        if (((I0) this.f2755e) == null) {
            this.f2755e = new I0();
        }
        I0 i1 = (I0) this.f2755e;
        i1.f6942c = colorStateList;
        i1.f6941b = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (((I0) this.f2755e) == null) {
            this.f2755e = new I0();
        }
        I0 i1 = (I0) this.f2755e;
        i1.d = mode;
        i1.f6940a = true;
        b();
    }

    public void k(Object obj) {
        Object obj2 = this.f2755e;
        this.f2755e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        p006b0.E e5 = ((C0183s) this.d).f4307k;
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        e5.N();
        e5.F(1, 10, num);
        e5.F(2, 10, num);
        e5.n.e(21, new C0185u(iIntValue, 1));
    }

    public C0128c(Y.v vVar) {
        this.f2753b = vVar;
        this.f2754c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.f2755e = new PriorityQueue();
        this.f2752a = -1;
    }

    public C0128c(Object obj, Looper looper, Looper looper2, B b5, C0183s c0183s) {
        this.f2753b = b5.a(looper, null);
        this.f2754c = b5.a(looper2, null);
        this.f2755e = obj;
        this.f2756f = obj;
        this.d = c0183s;
    }
}
