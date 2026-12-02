package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ez6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8627m;

    /* JADX INFO: renamed from: n */
    public boolean f8628n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ fz6 f8629o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ez6(fz6 fz6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8627m = b;
        this.f8629o = fz6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8627m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((ez6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((ez6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return ap1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f8627m;
        fz6 fz6Var = this.f8629o;
        switch (b) {
            case 0:
                return new ez6(fz6Var, nn1Var, (byte) 0);
            default:
                return new ez6(fz6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f8627m;
        fz6 fz6Var = this.f8629o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f8628n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = fz6Var.f10273i.f44145h;
                dz6 dz6Var = new dz6(fz6Var, (byte) 0);
                this.f8628n = true;
                se7Var.f32186i.mo418a(dz6Var, this);
                return ap1Var;
            default:
                boolean z2 = this.f8628n;
                if (z2) {
                    if (z2) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = fz6Var.f10266b;
                dz6 dz6Var2 = new dz6(fz6Var, (byte) 1);
                this.f8628n = true;
                se7Var2.mo418a(dz6Var2, this);
                return ap1Var;
        }
    }
}
