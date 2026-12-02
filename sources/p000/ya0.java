package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ya0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41586m;

    /* JADX INFO: renamed from: n */
    public boolean f41587n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ cb0 f41588o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya0(cb0 cb0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41586m = b;
        this.f41588o = cb0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41586m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((ya0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            case 1:
                return ((ya0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                return ((ya0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f41586m;
        cb0 cb0Var = this.f41588o;
        switch (b) {
            case 0:
                return new ya0(cb0Var, nn1Var, (byte) 0);
            case 1:
                return new ya0(cb0Var, nn1Var, (byte) 1);
            default:
                return new ya0(cb0Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f41586m;
        cb0 cb0Var = this.f41588o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f41587n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = cb0Var.f4000d;
                C0005a4 c0005a4 = new C0005a4(cb0Var, (byte) 4);
                this.f41587n = true;
                se7Var.mo418a(c0005a4, this);
                return ap1Var;
            case 1:
                boolean z2 = this.f41587n;
                if (!z2) {
                    yy4.m12769w(obj);
                    fa0 fa0Var = cb0Var.f3998b;
                    this.f41587n = true;
                    if (fa0Var.m3361b(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            default:
                boolean z3 = this.f41587n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                w52 w52Var = cb0Var.f3999c;
                this.f41587n = true;
                Object objMo37c = w52Var.mo37c(this);
                return objMo37c == ap1Var ? ap1Var : objMo37c;
        }
    }
}
