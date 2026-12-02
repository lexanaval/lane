package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class so9 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32657m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f32658n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ op9 f32659o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so9(boolean z, op9 op9Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32658n = z;
        this.f32659o = op9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32657m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((so9) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            default:
                return ((so9) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32657m;
        op9 op9Var = this.f32659o;
        switch (b) {
            case 0:
                return new so9(this.f32658n, op9Var, nn1Var);
            default:
                return new so9(op9Var, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f32657m;
        op9 op9Var = this.f32659o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (this.f32658n) {
                    op9Var.m8114w();
                }
                return dc9Var;
            default:
                boolean z = this.f32658n;
                nn1 nn1Var = null;
                byte b2 = 1;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = op9Var.f26050c;
                se7 se7Var2 = op9Var.f26051d;
                kg8 kg8Var = op9Var.f26052e;
                lp9 lp9Var = new lp9(op9Var, null);
                ex2[] ex2VarArr = {se7Var, se7Var2, kg8Var};
                jy6 jy6Var = new jy6(op9Var, (byte) 16);
                this.f32658n = true;
                Object objM342k = AbstractC0021ak.m342k(this, jy6Var, new by2(b2, nn1Var, lp9Var), ex2VarArr);
                ap1 ap1Var = ap1.f1423i;
                if (objM342k != ap1Var) {
                    objM342k = dc9Var;
                }
                return objM342k == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so9(op9 op9Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32659o = op9Var;
    }
}
