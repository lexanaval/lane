package p000;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f33 {

    /* JADX INFO: renamed from: a */
    public static final e33 f8776a = e33.f7076a;

    /* JADX INFO: renamed from: a */
    public static e33 m3297a(j23 j23Var) {
        while (j23Var != null) {
            if (j23Var.f15565C != null && j23Var.f15599s) {
                j23Var.m5491j();
            }
            j23Var = j23Var.f15567E;
        }
        return f8776a;
    }

    /* JADX INFO: renamed from: b */
    public static void m3298b(b33 b33Var) {
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(b33Var.f2003i.getClass().getName()), b33Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3299c(j23 j23Var, String str) {
        str.getClass();
        m3298b(new b33(j23Var, "Attempting to reuse fragment " + j23Var + " with previous ID " + str));
        m3297a(j23Var).getClass();
    }
}
