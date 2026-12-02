package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class be8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2561m;

    /* JADX INFO: renamed from: n */
    public boolean f2562n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f2563o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ m83 f2564p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f2565q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be8(m83 m83Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2561m = b;
        this.f2564p = m83Var;
        this.f2565q = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2561m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((be8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f2561m) {
            case 0:
                be8 be8Var = new be8(this.f2564p, this.f2565q, nn1Var, (byte) 0);
                be8Var.f2563o = obj;
                return be8Var;
            case 1:
                be8 be8Var2 = new be8(this.f2564p, this.f2565q, nn1Var, (byte) 1);
                be8Var2.f2563o = obj;
                return be8Var2;
            default:
                be8 be8Var3 = new be8(this.f2564p, this.f2565q, nn1Var, (byte) 2);
                be8Var3.f2563o = obj;
                return be8Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2561m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f2565q;
        m83 m83Var = this.f2564p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f2562n;
                if (!z) {
                    yy4.m12769w(obj);
                    x47 x47Var = new x47(ef5Var, ((zo1) this.f2563o).mo672f());
                    this.f2562n = true;
                    return m83Var.mo5o(x47Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f2562n;
                if (!z2) {
                    yy4.m12769w(obj);
                    x47 x47Var2 = new x47(ef5Var, ((zo1) this.f2563o).mo672f());
                    this.f2562n = true;
                    return m83Var.mo5o(x47Var2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.f2562n;
                if (!z3) {
                    yy4.m12769w(obj);
                    x47 x47Var3 = new x47(ef5Var, ((zo1) this.f2563o).mo672f());
                    this.f2562n = true;
                    return m83Var.mo5o(x47Var3, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
