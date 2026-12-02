package p000;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class la5 {

    /* JADX INFO: renamed from: a */
    public final SparseArray f19459a;

    /* JADX INFO: renamed from: b */
    public y99 f19460b;

    public la5(int i) {
        this.f19459a = new SparseArray(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m6674a(y99 y99Var, int i, int i2) {
        int iM12553a = y99Var.m12553a(i);
        SparseArray sparseArray = this.f19459a;
        la5 la5Var = (la5) sparseArray.get(iM12553a);
        if (la5Var == null) {
            la5Var = new la5(1);
            sparseArray.put(y99Var.m12553a(i), la5Var);
        }
        if (i2 > i) {
            la5Var.m6674a(y99Var, i + 1, i2);
        } else {
            la5Var.f19460b = y99Var;
        }
    }
}
