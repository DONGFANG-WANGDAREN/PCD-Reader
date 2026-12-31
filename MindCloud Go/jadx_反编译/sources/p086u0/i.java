package p086u0;

import U.X;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i extends X {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f8582A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f8583B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f8584C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final SparseArray f8585D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final SparseBooleanArray f8586E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f8587w;
    public final boolean x;
    public final boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f8588z;

    public i(j jVar) {
        a(jVar);
        this.f8587w = jVar.f8595w;
        this.x = jVar.x;
        this.y = jVar.y;
        this.f8588z = jVar.f8596z;
        this.f8582A = jVar.f8590A;
        this.f8583B = jVar.f8591B;
        this.f8584C = jVar.f8592C;
        SparseArray sparseArray = jVar.f8593D;
        SparseArray sparseArray2 = new SparseArray();
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            sparseArray2.put(sparseArray.keyAt(i4), new HashMap((Map) sparseArray.valueAt(i4)));
        }
        this.f8585D = sparseArray2;
        this.f8586E = jVar.f8594E.clone();
    }

    public i() {
        this.f8585D = new SparseArray();
        this.f8586E = new SparseBooleanArray();
        this.f8587w = true;
        this.x = true;
        this.y = true;
        this.f8588z = true;
        this.f8582A = true;
        this.f8583B = true;
        this.f8584C = true;
    }
}
