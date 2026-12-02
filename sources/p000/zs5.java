package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zs5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43858m;

    /* JADX INFO: renamed from: n */
    public byte f43859n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0585pr f43860o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f43861p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs5(C0585pr c0585pr, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43858m = b;
        this.f43860o = c0585pr;
        this.f43861p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43858m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((zs5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43858m;
        ef5 ef5Var = this.f43861p;
        C0585pr c0585pr = this.f43860o;
        switch (b) {
            case 0:
                return new zs5(c0585pr, ef5Var, nn1Var, (byte) 0);
            case 1:
                return new zs5(c0585pr, ef5Var, nn1Var, (byte) 1);
            default:
                return new zs5(c0585pr, ef5Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f43858m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f43861p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                byte b2 = this.f43859n;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
                C0585pr c0585pr = this.f43860o;
                if (zBooleanValue) {
                    Float f = new Float(1.0f);
                    k99 k99VarM11780Q = x11.m11780Q(400, 0, qc4.f28607a, 2);
                    this.f43859n = (byte) 1;
                    if (C0585pr.m8474b(c0585pr, f, k99VarM11780Q, null, null, this, 12) != ap1Var) {
                        return dc9Var;
                    }
                } else {
                    Float f2 = new Float(0.0f);
                    this.f43859n = (byte) 2;
                    if (c0585pr.m8480g(this, f2) != ap1Var) {
                        return dc9Var;
                    }
                }
                return ap1Var;
            case 1:
                byte b3 = this.f43859n;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m07 m07Var = (m07) ef5Var.getValue();
                boolean z = (m07Var.f20645b == null && m07Var.f20644a.isEmpty()) ? false : true;
                C0585pr c0585pr2 = this.f43860o;
                if (z) {
                    Float f3 = new Float(1.0f);
                    k99 k99VarM11780Q2 = x11.m11780Q(400, 0, null, 6);
                    this.f43859n = (byte) 1;
                    if (C0585pr.m8474b(c0585pr2, f3, k99VarM11780Q2, null, null, this, 12) != ap1Var) {
                        return dc9Var;
                    }
                } else {
                    Float f4 = new Float(0.0f);
                    this.f43859n = (byte) 2;
                    if (c0585pr2.m8480g(this, f4) != ap1Var) {
                        return dc9Var;
                    }
                }
                return ap1Var;
            default:
                byte b4 = this.f43859n;
                if (b4 != 0) {
                    if (b4 == 1 || b4 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                float f5 = k97.f17504c;
                boolean zBooleanValue2 = ((Boolean) ef5Var.getValue()).booleanValue();
                C0585pr c0585pr3 = this.f43860o;
                if (zBooleanValue2) {
                    Float f6 = new Float(1.0f);
                    k99 k99VarM11780Q3 = x11.m11780Q(350, 0, qc4.f28607a, 2);
                    this.f43859n = (byte) 1;
                    if (C0585pr.m8474b(c0585pr3, f6, k99VarM11780Q3, null, null, this, 12) != ap1Var) {
                        return dc9Var;
                    }
                } else {
                    Float f7 = new Float(0.0f);
                    this.f43859n = (byte) 2;
                    if (c0585pr3.m8480g(this, f7) != ap1Var) {
                        return dc9Var;
                    }
                }
                return ap1Var;
        }
    }
}
