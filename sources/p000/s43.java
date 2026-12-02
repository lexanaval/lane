package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s43 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31554i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f31555j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f31556k;

    public /* synthetic */ s43(w73 w73Var, bh1 bh1Var) {
        this.f31554i = (byte) 0;
        this.f31555j = w73Var;
        this.f31556k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31554i;
        w73 w73Var = this.f31555j;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f31556k;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ve1.m11007a(this.f31555j, null, 0.0f, k93Var, 0, 6);
                    if (bh1Var == null) {
                        k93Var.m6065c0(-1601243459);
                    } else {
                        k93Var.m6065c0(-1298579004);
                        bh1Var.mo5o(k93Var, 0);
                    }
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                x57.m11883e(w73Var, bh1Var, (k93) obj, i15.m4828F(49));
                break;
            default:
                ((Integer) obj2).getClass();
                bv4.m1341i(w73Var, bh1Var, (k93) obj, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ s43(w73 w73Var, bh1 bh1Var, int i, byte b) {
        this.f31554i = b;
        this.f31555j = w73Var;
        this.f31556k = bh1Var;
    }
}
