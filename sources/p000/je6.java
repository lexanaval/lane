package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class je6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16113m;

    /* JADX INFO: renamed from: n */
    public byte f16114n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ke6 f16115o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je6(ke6 ke6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16113m = b;
        this.f16115o = ke6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f16113m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((je6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f16113m;
        ke6 ke6Var = this.f16115o;
        switch (b) {
            case 0:
                return new je6(ke6Var, nn1Var, (byte) 0);
            default:
                return new je6(ke6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f16113m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        ke6 ke6Var = this.f16115o;
        switch (b) {
            case 0:
                C0585pr c0585pr = ke6Var.f17727b;
                byte b2 = this.f16114n;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    Float f = new Float(1.0f);
                    k99 k99VarM11780Q = x11.m11780Q(100, 0, cf2.f4164a, 2);
                    this.f16114n = (byte) 1;
                    if (C0585pr.m8474b(c0585pr, f, k99VarM11780Q, null, null, this, 12) != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Float f2 = new Float(0.0f);
                tf8 tf8VarM11775L = x11.m11775L(0.6f, 400.0f, null, 4);
                this.f16114n = (byte) 2;
                if (C0585pr.m8474b(c0585pr, f2, tf8VarM11775L, null, null, this, 12) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            default:
                C0585pr c0585pr2 = ke6Var.f17728c;
                byte b3 = this.f16114n;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    Float f3 = new Float(0.0f);
                    this.f16114n = (byte) 1;
                    if (c0585pr2.m8480g(this, f3) != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Float f4 = new Float(1.0f);
                k99 k99VarM11780Q2 = x11.m11780Q(400, 0, cf2.f4166c, 2);
                this.f16114n = (byte) 2;
                if (C0585pr.m8474b(c0585pr2, f4, k99VarM11780Q2, null, null, this, 12) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
        }
    }
}
