package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u23 implements t23 {

    /* JADX INFO: renamed from: a */
    public final int f34997a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w23 f34998b;

    public u23(w23 w23Var, int i) {
        this.f34998b = w23Var;
        this.f34997a = i;
    }

    @Override // p000.t23
    /* JADX INFO: renamed from: a */
    public final boolean mo2907a(ArrayList arrayList, ArrayList arrayList2) {
        w23 w23Var = this.f34998b;
        j23 j23Var = w23Var.f38028z;
        int i = this.f34997a;
        if (j23Var == null || i >= 0 || !j23Var.m5489h().m11276Q()) {
            return w23Var.m11277R(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
