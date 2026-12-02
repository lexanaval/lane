package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17043m;

    /* JADX INFO: renamed from: n */
    public boolean f17044n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ uz4 f17045o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz4(uz4 uz4Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f17043m = b;
        this.f17045o = uz4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17043m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((jz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            case 1:
                return ((jz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((jz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                return ((jz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f17043m;
        uz4 uz4Var = this.f17045o;
        switch (b) {
            case 0:
                return new jz4(uz4Var, nn1Var, (byte) 0);
            case 1:
                return new jz4(uz4Var, nn1Var, (byte) 1);
            case 2:
                return new jz4(uz4Var, nn1Var, (byte) 2);
            default:
                return new jz4(uz4Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f17043m;
        byte b2 = 10;
        dc9 dc9Var = dc9.f5870a;
        uz4 uz4Var = this.f17045o;
        ap1 ap1Var = ap1.f1423i;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f17044n;
                if (z) {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = uz4Var.f36311c.f14322p;
                C0092cf c0092cf = new C0092cf(uz4Var, nn1Var, b2);
                this.f17044n = true;
                if (jo7.m5810q(se7Var, c0092cf, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
            case 1:
                boolean z2 = this.f17044n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = uz4Var.f36310b.f14555e;
                fz4 fz4Var = new fz4(uz4Var, (byte) 1);
                this.f17044n = true;
                se7Var2.mo418a(new s10(new ak7(), fz4Var, (byte) 3), this);
                return ap1Var;
            case 2:
                boolean z3 = this.f17044n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w = iz1.m5373w(new z90(uz4Var.f36317i, (byte) 10));
                fz4 fz4Var2 = new fz4(uz4Var, (byte) 2);
                this.f17044n = true;
                return ex2VarM5373w.mo418a(fz4Var2, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z4 = this.f17044n;
                if (!z4) {
                    yy4.m12769w(obj);
                    id0 id0Var = uz4Var.f36311c;
                    this.f17044n = true;
                    return id0Var.m5010u(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
