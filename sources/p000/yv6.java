package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yv6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42432m;

    /* JADX INFO: renamed from: n */
    public boolean f42433n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ dw6 f42434o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv6(dw6 dw6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42432m = b;
        this.f42434o = dw6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42432m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((yv6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            case 1:
                return ((yv6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                return ((yv6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42432m;
        dw6 dw6Var = this.f42434o;
        switch (b) {
            case 0:
                return new yv6(dw6Var, nn1Var, (byte) 0);
            case 1:
                return new yv6(dw6Var, nn1Var, (byte) 1);
            default:
                return new yv6(dw6Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f42432m;
        dw6 dw6Var = this.f42434o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f42433n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = dw6Var.f6787b;
                C0005a4 c0005a4 = new C0005a4(dw6Var, (byte) 28);
                this.f42433n = true;
                se7Var.mo418a(c0005a4, this);
                return ap1Var;
            case 1:
                boolean z2 = this.f42433n;
                if (!z2) {
                    yy4.m12769w(obj);
                    f11 f11Var = dw6Var.f6801p;
                    this.f42433n = true;
                    if (f11Var.mo3268s(this) == ap1Var) {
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
                boolean z3 = this.f42433n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                w52 w52Var = dw6Var.f6789d;
                this.f42433n = true;
                Object objMo37c = w52Var.mo37c(this);
                return objMo37c == ap1Var ? ap1Var : objMo37c;
        }
    }
}
