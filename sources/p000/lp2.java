package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lp2 extends qa4 implements w73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f20166j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ g88 f20167k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lp2(g88 g88Var, byte b) {
        super(0);
        this.f20166j = b;
        this.f20167k = g88Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f20166j;
        g88 g88Var = this.f20167k;
        switch (b) {
            case 0:
                return g88Var;
            default:
                ky5 ky5Var = g88Var.f10713b;
                Boolean bool = Boolean.FALSE;
                ky5Var.setValue(bool);
                g88Var.m3972c(false);
                ek3 ek3Var = g88Var.f10714c;
                ((ky5) ek3Var.f7870c).setValue(bool);
                ((ky5) ek3Var.f7871d).setValue(bool);
                ((ky5) ek3Var.f7873f).setValue(bool);
                ((ky5) ek3Var.f7874g).setValue(bool);
                g88Var.f10716e = bc1.f2454h;
                g88Var.f10717f = 1.0f;
                g88Var.f10718g = 1.0f;
                yi9 yi9Var = g88Var.f10721j;
                if (yi9Var != null) {
                    zu1[] zu1VarArr = yi9Var.f41951d;
                    r00.m9052D(0, zu1VarArr.length, null, zu1VarArr);
                    yi9Var.f41952e = 0;
                }
                g88Var.f10719h = j79.f15875b;
                g88Var.f10720i = 0L;
                return dc9.f5870a;
        }
    }
}
