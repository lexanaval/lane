package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o63 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24874m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ jf5 f24875n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f24876o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o63(jf5 jf5Var, boolean z, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f24874m = b;
        this.f24875n = jf5Var;
        this.f24876o = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24874m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((o63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((o63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((o63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((o63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f24874m) {
            case 0:
                return new o63(this.f24875n, this.f24876o, nn1Var, (byte) 0);
            case 1:
                return new o63(this.f24875n, this.f24876o, nn1Var, (byte) 1);
            case 2:
                return new o63(this.f24875n, this.f24876o, nn1Var, (byte) 2);
            default:
                return new o63(this.f24875n, this.f24876o, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24874m;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f24876o;
        jf5 jf5Var = this.f24875n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                jf5Var.m5687H1(Boolean.valueOf(z));
                break;
            case 1:
                yy4.m12769w(obj);
                jf5Var.m5687H1(Boolean.valueOf(z));
                break;
            case 2:
                yy4.m12769w(obj);
                jf5Var.m5687H1(Boolean.valueOf(z));
                break;
            default:
                yy4.m12769w(obj);
                jf5Var.m5687H1(Boolean.valueOf(z));
                break;
        }
        return dc9Var;
    }
}
