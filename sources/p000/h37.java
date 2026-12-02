package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h37 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12117m;

    /* JADX INFO: renamed from: n */
    public boolean f12118n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ i37 f12119o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ EnumC0218ft f12120p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h37(i37 i37Var, EnumC0218ft enumC0218ft, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12117m = b;
        this.f12119o = i37Var;
        this.f12120p = enumC0218ft;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12117m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((h37) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12117m;
        EnumC0218ft enumC0218ft = this.f12120p;
        i37 i37Var = this.f12119o;
        switch (b) {
            case 0:
                return new h37(i37Var, enumC0218ft, nn1Var, (byte) 0);
            default:
                return new h37(i37Var, enumC0218ft, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f12117m;
        dc9 dc9Var = dc9.f5870a;
        EnumC0218ft enumC0218ft = this.f12120p;
        i37 i37Var = this.f12119o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f12118n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr = i37Var.f13695y;
                Float f = new Float(i37Var.f13694x);
                k99 k99VarM11780Q = x11.m11780Q(qc4.m8695a(enumC0218ft, 90), 0, null, 6);
                this.f12118n = true;
                return C0585pr.m8474b(c0585pr, f, k99VarM11780Q, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z2 = this.f12118n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr2 = i37Var.f13695y;
                Float f2 = new Float(1.0f);
                k99 k99VarM11780Q2 = x11.m11780Q(qc4.m8695a(enumC0218ft, 100), 0, null, 6);
                this.f12118n = true;
                return C0585pr.m8474b(c0585pr2, f2, k99VarM11780Q2, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
