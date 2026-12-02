package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a57 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f182i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f183j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f184k;

    public /* synthetic */ a57(w73 w73Var, w73 w73Var2) {
        this.f183j = w73Var;
        this.f184k = w73Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f182i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                bv4.m1337e(this.f183j, this.f184k, (k93) obj, i15.m4828F(1));
                break;
            default:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    z68.m12893b(0, 0, this.f183j, k93Var, kf2.m6237q(), ec4.m2880a((dl8) cj8.f4468f.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) gj8.f11292u.getValue(), new Object[0], k93Var));
                    z68.m12893b(0, 0, this.f184k, k93Var, jt4.m5861i(), ec4.m2880a((dl8) kk8.f18213t0.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) kk8.f18203o0.getValue(), new Object[0], k93Var));
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ a57(w73 w73Var, w73 w73Var2, int i) {
        this.f183j = w73Var;
        this.f184k = w73Var2;
    }
}
