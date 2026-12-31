package p042k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p038j.g;
import p038j.i;
import p038j.j;

/* JADX INFO: renamed from: k.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0250k0 extends U {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f7078w;
    public final int x;
    public InterfaceC0242g0 y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f7079z;

    public C0250k0(Context context, boolean z4) {
        super(context, z4);
        if (1 == AbstractC0248j0.a(context.getResources().getConfiguration())) {
            this.f7078w = 21;
            this.x = 22;
        } else {
            this.f7078w = 22;
            this.x = 21;
        }
    }

    @Override // p042k.U, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        g gVar;
        int headersCount;
        int iPointToPosition;
        int i4;
        if (this.y != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                gVar = (g) headerViewListAdapter.getWrappedAdapter();
            } else {
                gVar = (g) adapter;
                headersCount = 0;
            }
            j item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i4 = iPointToPosition - headersCount) < 0 || i4 >= gVar.getCount()) ? null : gVar.getItem(i4);
            j jVar = this.f7079z;
            if (jVar != item) {
                i iVar = gVar.f6789k;
                if (jVar != null) {
                    this.y.g(iVar, jVar);
                }
                this.f7079z = item;
                if (item != null) {
                    this.y.j(iVar, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i4 == this.f7078w) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i4 != this.x) {
            return super.onKeyDown(i4, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (g) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (g) adapter).f6789k.c(false);
        return true;
    }

    public void setHoverListener(InterfaceC0242g0 interfaceC0242g0) {
        this.y = interfaceC0242g0;
    }

    @Override // p042k.U, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
