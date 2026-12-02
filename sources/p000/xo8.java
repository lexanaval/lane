package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xo8 implements nn1, bp1 {

    /* JADX INFO: renamed from: i */
    public int f40712i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yo8 f40713j;

    public xo8(yo8 yo8Var) {
        this.f40713j = yo8Var;
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        nn1 nn1Var = wf8.f38640i;
        int i = this.f40712i;
        yo8 yo8Var = this.f40713j;
        if (i == Integer.MIN_VALUE) {
            i = yo8Var.f42168n;
            this.f40712i = i;
        }
        if (i < 0) {
            this.f40712i = Integer.MIN_VALUE;
            nn1Var = null;
        } else {
            try {
                nn1 nn1Var2 = yo8Var.f42167m[i];
                if (nn1Var2 != null) {
                    this.f40712i = i - 1;
                    nn1Var = nn1Var2;
                }
            } catch (Throwable unused) {
            }
        }
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        Throwable thM9410a = rq7.m9410a(obj);
        yo8 yo8Var = this.f40713j;
        if (thM9410a != null) {
            yo8Var.m12693g(new oq7(thM9410a));
        } else {
            yo8Var.m12692e(false);
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        yo8 yo8Var = this.f40713j;
        for (int i = yo8Var.f42168n; -1 < i; i--) {
            nn1 nn1Var = yo8Var.f42167m[i];
            if (nn1Var != this && nn1Var != null) {
                return nn1Var.mo914q();
            }
        }
        fr2.m3619r("Not started");
        return null;
    }
}
