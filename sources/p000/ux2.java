package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ux2 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36248i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ex2 f36249j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f36250k;

    public /* synthetic */ ux2(ex2 ex2Var, m83 m83Var, byte b) {
        this.f36248i = b;
        this.f36249j = ex2Var;
        this.f36250k = m83Var;
    }

    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        byte b = this.f36248i;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        m83 m83Var = this.f36250k;
        ex2 ex2Var = this.f36249j;
        switch (b) {
            case 0:
                Object objMo418a = ex2Var.mo418a(new C0166ee((Serializable) new xj7(), fx2Var, (Object) m83Var, (byte) 7), nn1Var);
                return objMo418a == ap1Var ? objMo418a : dc9Var;
            default:
                Object objMo418a2 = ex2Var.mo418a(new s10(fx2Var, m83Var, (byte) 5), nn1Var);
                return objMo418a2 == ap1Var ? objMo418a2 : dc9Var;
        }
    }
}
