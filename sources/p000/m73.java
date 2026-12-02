package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m73 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20960m;

    /* JADX INFO: renamed from: n */
    public boolean f20961n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ u73 f20962o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m73(u73 u73Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20960m = b;
        this.f20962o = u73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20960m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m73) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20960m;
        u73 u73Var = this.f20962o;
        switch (b) {
            case 0:
                return new m73(u73Var, nn1Var, (byte) 0);
            default:
                return new m73(u73Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f20960m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        u73 u73Var = this.f20962o;
        switch (b) {
            case 0:
                boolean z = this.f20961n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w = iz1.m5373w(new z90(u73Var.f35230b.f19399y, (byte) 5));
                j73 j73Var = new j73(u73Var, (byte) 1);
                this.f20961n = true;
                return ex2VarM5373w.mo418a(j73Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z2 = this.f20961n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w2 = iz1.m5373w(new z90(u73Var.f35238j, (byte) 6));
                j73 j73Var2 = new j73(u73Var, (byte) 2);
                this.f20961n = true;
                return ex2VarM5373w2.mo418a(j73Var2, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
