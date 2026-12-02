package p000;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wb6 {

    /* JADX INFO: renamed from: b */
    public static final mw2 f38470b;

    /* JADX INFO: renamed from: c */
    public static final mw2 f38471c;

    /* JADX INFO: renamed from: a */
    public final xa1 f38472a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            du4.m2560t(!false);
            sparseBooleanArray.append(i, true);
        }
        du4.m2560t(!false);
        f38470b = new mw2(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            du4.m2560t(!false);
            sparseBooleanArray2.append(i2, true);
        }
        du4.m2560t(!false);
        f38471c = new mw2(sparseBooleanArray2);
    }

    public wb6(xb6 xb6Var) {
        xa1 xa1Var = new xa1((byte) 2);
        this.f38472a = xa1Var;
        xa1Var.m11994b(xb6Var.f40069a);
    }

    /* JADX INFO: renamed from: a */
    public final void m11451a(int i) {
        this.f38472a.m11993a(i);
    }

    /* JADX INFO: renamed from: b */
    public final xb6 m11452b() {
        return new xb6(this.f38472a.m11996d());
    }

    /* JADX INFO: renamed from: c */
    public final void m11453c(int i, boolean z) {
        if (z) {
            xa1 xa1Var = this.f38472a;
            du4.m2560t(!xa1Var.f40003j);
            ((SparseBooleanArray) xa1Var.f40004k).delete(i);
        }
    }

    public wb6() {
        this.f38472a = new xa1((byte) 2);
    }
}
