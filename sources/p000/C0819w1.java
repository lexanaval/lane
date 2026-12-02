package p000;

/* JADX INFO: renamed from: w1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0819w1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37915m;

    /* JADX INFO: renamed from: n */
    public boolean f37916n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ty7 f37917o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ long f37918p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0819w1(ty7 ty7Var, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f37915m = b;
        this.f37917o = ty7Var;
        this.f37918p = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37915m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                long j = ((nq5) obj).f24231a;
                C0819w1 c0819w1 = new C0819w1(this.f37917o, (nn1) obj2);
                c0819w1.f37918p = j;
                return c0819w1.mo7w(dc9Var);
            case 1:
                return ((C0819w1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0819w1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0819w1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f37915m) {
            case 0:
                C0819w1 c0819w1 = new C0819w1(this.f37917o, nn1Var);
                c0819w1.f37918p = ((nq5) obj).f24231a;
                return c0819w1;
            case 1:
                return new C0819w1(this.f37917o, this.f37918p, nn1Var, (byte) 1);
            case 2:
                return new C0819w1(this.f37917o, this.f37918p, nn1Var, (byte) 2);
            default:
                return new C0819w1(this.f37917o, this.f37918p, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f37915m;
        dc9 dc9Var = dc9.f5870a;
        ty7 ty7Var = this.f37917o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f37916n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                long j = this.f37918p;
                this.f37916n = true;
                Object objM8581b = py7.m8581b(ty7Var.f34867Z, j, this);
                return objM8581b == ap1Var ? ap1Var : objM8581b;
            case 1:
                boolean z2 = this.f37916n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zy7 zy7Var = ty7Var.f34867Z;
                t84 t84Var = new t84(this.f37918p, null);
                this.f37916n = true;
                return zy7Var.m13172g(nf5.f23754j, t84Var, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f37916n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zy7 zy7Var2 = ty7Var.f34867Z;
                long j2 = this.f37918p;
                this.f37916n = true;
                return zy7Var2.m13168c(j2, true, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z4 = this.f37916n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zy7 zy7Var3 = ty7Var.f34867Z;
                long j3 = this.f37918p;
                this.f37916n = true;
                return zy7Var3.m13168c(j3, false, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0819w1(ty7 ty7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f37915m = (byte) 0;
        this.f37917o = ty7Var;
    }
}
