package I;

import A2.j;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p042k.D0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f553k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f554l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Cursor f555m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d f558q;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f555m;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f556o;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                b bVar = this.f557p;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f555m = cursor;
            if (cursor != null) {
                a aVar2 = this.f556o;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                b bVar2 = this.f557p;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.n = cursor.getColumnIndexOrThrow("_id");
                this.f553k = true;
                notifyDataSetChanged();
            } else {
                this.n = -1;
                this.f553k = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f553k || (cursor = this.f555m) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f553k) {
            return null;
        }
        this.f555m.moveToPosition(i4);
        if (view == null) {
            D0 d5 = (D0) this;
            view = d5.f6919t.inflate(d5.f6918s, viewGroup, false);
        }
        a(view, this.f555m);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f558q == null) {
            d dVar = new d();
            dVar.f559a = this;
            this.f558q = dVar;
        }
        return this.f558q;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        Cursor cursor;
        if (!this.f553k || (cursor = this.f555m) == null) {
            return null;
        }
        cursor.moveToPosition(i4);
        return this.f555m;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        Cursor cursor;
        if (this.f553k && (cursor = this.f555m) != null && cursor.moveToPosition(i4)) {
            return this.f555m.getLong(this.n);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f553k) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f555m.moveToPosition(i4)) {
            throw new IllegalStateException(j.i(i4, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f555m);
        return view;
    }
}
