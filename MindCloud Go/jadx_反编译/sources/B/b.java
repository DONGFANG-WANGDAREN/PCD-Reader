package B;

import E.H;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import io.sentry.HttpStatusCodeRange;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import p017d2.w;
import p042k.C0245i;
import p042k.U;
import p054n1.C0292b;
import p054n1.C0296f;
import p054n1.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f72k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f73l;

    public /* synthetic */ b(int i4, Object obj) {
        this.f72k = i4;
        this.f73l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0245i c0245i;
        int i4 = this.f72k;
        Object obj = this.f73l;
        switch (i4) {
            case 0:
                Object obj2 = ((u1.n) obj).f8656a;
                return;
            case 1:
                H.c cVar = (H.c) obj;
                U u = cVar.f512m;
                H.a aVar = cVar.f510k;
                if (cVar.y) {
                    if (cVar.f520w) {
                        cVar.f520w = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f504e = jCurrentAnimationTimeMillis;
                        aVar.g = -1L;
                        aVar.f505f = jCurrentAnimationTimeMillis;
                        aVar.f506h = 0.5f;
                    }
                    if ((aVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.g + ((long) aVar.f507i)) || !cVar.e()) {
                        cVar.y = false;
                        return;
                    }
                    if (cVar.x) {
                        cVar.x = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        u.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f505f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j4 = jCurrentAnimationTimeMillis2 - aVar.f505f;
                    aVar.f505f = jCurrentAnimationTimeMillis2;
                    cVar.f509A.scrollListBy((int) (j4 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.d));
                    Field field = H.f249a;
                    u.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                ((M2.f) ((M2.f) obj).f1230b).a();
                return;
            case 3:
                ((S.i) obj).getClass();
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            case 4:
                ((p017d2.m) obj).h();
                return;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                p013c2.c cVar2 = ((p017d2.m) ((p004a3.b) obj).f3376l).f4969c;
                cVar2.b(cVar2.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((w) obj).f5004i.c(new p008b2.a(4));
                return;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                throw null;
            case 8:
                U u4 = (U) obj;
                u4.f6988v = null;
                u4.drawableStateChanged();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) obj).f3574k;
                if (actionMenuView == null || (c0245i = actionMenuView.f3447C) == null) {
                    return;
                }
                c0245i.h();
                return;
            case 10:
                C0296f c0296f = (C0296f) obj;
                ValueAnimator valueAnimator = c0296f.u;
                int i5 = c0296f.f7559v;
                if (i5 == 1) {
                    valueAnimator.cancel();
                } else if (i5 != 2) {
                    return;
                }
                c0296f.f7559v = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(HttpStatusCodeRange.DEFAULT_MIN);
                valueAnimator.start();
                return;
            case 11:
                r rVar = ((RecyclerView) obj).f3886N;
                if (rVar != null) {
                    C0292b c0292b = (C0292b) rVar;
                    ArrayList arrayList = c0292b.f7530e;
                    ArrayList arrayList2 = c0292b.f7533i;
                    ArrayList arrayList3 = c0292b.f7535k;
                    ArrayList arrayList4 = c0292b.f7534j;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = c0292b.g;
                    boolean zIsEmpty2 = arrayList5.isEmpty();
                    ArrayList arrayList6 = c0292b.f7532h;
                    boolean zIsEmpty3 = arrayList6.isEmpty();
                    ArrayList arrayList7 = c0292b.f7531f;
                    boolean zIsEmpty4 = arrayList7.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList.clear();
                    if (!zIsEmpty2) {
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.addAll(arrayList5);
                        arrayList4.add(arrayList8);
                        arrayList5.clear();
                        if (!zIsEmpty) {
                            A2.j.r(arrayList8.get(0));
                            throw null;
                        }
                        Iterator it2 = arrayList8.iterator();
                        if (it2.hasNext()) {
                            A2.j.r(it2.next());
                            throw null;
                        }
                        arrayList8.clear();
                        arrayList4.remove(arrayList8);
                    }
                    if (!zIsEmpty3) {
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.addAll(arrayList6);
                        arrayList3.add(arrayList9);
                        arrayList6.clear();
                        if (!zIsEmpty) {
                            A2.j.r(arrayList9.get(0));
                            throw null;
                        }
                        Iterator it3 = arrayList9.iterator();
                        if (it3.hasNext()) {
                            A2.j.r(it3.next());
                            throw null;
                        }
                        arrayList9.clear();
                        arrayList3.remove(arrayList9);
                    }
                    if (zIsEmpty4) {
                        return;
                    }
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.addAll(arrayList7);
                    arrayList2.add(arrayList10);
                    arrayList7.clear();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty3) {
                        Math.max(!zIsEmpty2 ? c0292b.f7580c : 0L, zIsEmpty3 ? 0L : c0292b.d);
                        arrayList10.get(0).getClass();
                        throw new ClassCastException();
                    }
                    Iterator it4 = arrayList10.iterator();
                    if (it4.hasNext()) {
                        it4.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList10.clear();
                    arrayList2.remove(arrayList10);
                    return;
                }
                return;
            case 12:
                ((StaggeredGridLayoutManager) obj).J();
                return;
            default:
                ((v0.l) obj).h();
                return;
        }
    }

    public b(p017d2.k kVar, D.b bVar) {
        this.f72k = 7;
        this.f73l = bVar;
    }

    public b(u1.n nVar, int i4) {
        this.f72k = 0;
        this.f73l = nVar;
    }
}
