package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f23389m;

    /* JADX INFO: renamed from: n */
    public boolean f23390n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f23391o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ f76 f23392p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ r26 f23393q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n76(f76 f76Var, r26 r26Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f23389m = b;
        this.f23392p = f76Var;
        this.f23393q = r26Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23389m;
        dc9 dc9Var = dc9.f5870a;
        os7 os7Var = (os7) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((n76) mo6u(nn1Var, os7Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f23389m;
        r26 r26Var = this.f23393q;
        f76 f76Var = this.f23392p;
        switch (b) {
            case 0:
                n76 n76Var = new n76(f76Var, r26Var, nn1Var, (byte) 0);
                n76Var.f23391o = obj;
                return n76Var;
            case 1:
                n76 n76Var2 = new n76(f76Var, r26Var, nn1Var, (byte) 1);
                n76Var2.f23391o = obj;
                return n76Var2;
            default:
                n76 n76Var3 = new n76(f76Var, r26Var, nn1Var, (byte) 2);
                n76Var3.f23391o = obj;
                return n76Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f23389m;
        r26 r26Var = this.f23393q;
        f76 f76Var = this.f23392p;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                os7 os7Var = (os7) this.f23391o;
                boolean z = this.f23390n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str = f76Var.f8937c;
                String str2 = r26Var.f29808d;
                int i = r26Var.f29816l;
                long j = r26Var.f29817m;
                long j2 = r26Var.f29818n;
                boolean z2 = r26Var.f29821q;
                this.f23391o = null;
                this.f23390n = true;
                Object objM2782O = e65.m2782O(os7Var.f26180a, new ns7(os7Var, str, str2, i, j, j2, z2, null, (byte) 0), this);
                if (objM2782O != ap1Var) {
                    objM2782O = dc9Var;
                }
                return objM2782O == ap1Var ? ap1Var : dc9Var;
            case 1:
                os7 os7Var2 = (os7) this.f23391o;
                boolean z3 = this.f23390n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str3 = f76Var.f8937c;
                this.f23391o = null;
                this.f23390n = true;
                return os7Var2.m8133c(str3, r26Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                os7 os7Var3 = (os7) this.f23391o;
                boolean z4 = this.f23390n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str4 = f76Var.f8937c;
                this.f23391o = null;
                this.f23390n = true;
                return os7Var3.m8133c(str4, r26Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
