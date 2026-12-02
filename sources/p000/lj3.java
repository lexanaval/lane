package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lj3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19934m;

    /* JADX INFO: renamed from: n */
    public boolean f19935n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ nj3 f19936o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj3(nj3 nj3Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f19934m = b;
        this.f19936o = nj3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19934m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((lj3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f19934m;
        nj3 nj3Var = this.f19936o;
        switch (b) {
            case 0:
                return new lj3(nj3Var, nn1Var, (byte) 0);
            default:
                return new lj3(nj3Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f19934m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        nj3 nj3Var = this.f19936o;
        switch (b) {
            case 0:
                boolean z = this.f19935n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w = iz1.m5373w(new z90(nj3Var.f23902b.f9436m, (byte) 7));
                ij3 ij3Var = new ij3(nj3Var, (byte) 0);
                this.f19935n = true;
                return ex2VarM5373w.mo418a(ij3Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z2 = this.f19935n;
                if (!z2) {
                    yy4.m12769w(obj);
                    fh3 fh3Var = nj3Var.f23902b;
                    this.f19935n = true;
                    if (fh3Var.m3516k(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (!nj3Var.f23910j) {
                    return dc9Var;
                }
                nj3Var.f23907g.m2956p(true);
                return dc9Var;
        }
    }
}
