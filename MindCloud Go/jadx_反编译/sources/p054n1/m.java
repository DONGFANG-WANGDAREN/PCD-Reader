package p054n1;

import F0.e;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7577c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(t tVar, int i4) {
        super(tVar);
        this.f7577c = i4;
    }

    @Override // F0.e
    public final int b(View view) {
        int right;
        int i4;
        switch (this.f7577c) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f381b).getClass();
                right = view.getRight() + ((u) view.getLayoutParams()).f7588a.right;
                i4 = ((ViewGroup.MarginLayoutParams) uVar).rightMargin;
                break;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f381b).getClass();
                right = view.getBottom() + ((u) view.getLayoutParams()).f7588a.bottom;
                i4 = ((ViewGroup.MarginLayoutParams) uVar2).bottomMargin;
                break;
        }
        return right + i4;
    }

    @Override // F0.e
    public final int c(View view) {
        int left;
        int i4;
        switch (this.f7577c) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f381b).getClass();
                left = view.getLeft() - ((u) view.getLayoutParams()).f7588a.left;
                i4 = ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
                break;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f381b).getClass();
                left = view.getTop() - ((u) view.getLayoutParams()).f7588a.top;
                i4 = ((ViewGroup.MarginLayoutParams) uVar2).topMargin;
                break;
        }
        return left - i4;
    }

    @Override // F0.e
    public final int d() {
        int i4;
        int iT;
        switch (this.f7577c) {
            case 0:
                t tVar = (t) this.f381b;
                i4 = tVar.f7587f;
                iT = tVar.t();
                break;
            default:
                t tVar2 = (t) this.f381b;
                i4 = tVar2.g;
                iT = tVar2.r();
                break;
        }
        return i4 - iT;
    }

    @Override // F0.e
    public final int g() {
        switch (this.f7577c) {
            case 0:
                return ((t) this.f381b).s();
            default:
                return ((t) this.f381b).u();
        }
    }

    @Override // F0.e
    public final int h() {
        int iS;
        int iT;
        switch (this.f7577c) {
            case 0:
                t tVar = (t) this.f381b;
                iS = tVar.f7587f - tVar.s();
                iT = tVar.t();
                break;
            default:
                t tVar2 = (t) this.f381b;
                iS = tVar2.g - tVar2.u();
                iT = tVar2.r();
                break;
        }
        return iS - iT;
    }
}
