package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28472m;

    /* JADX INFO: renamed from: n */
    public boolean f28473n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f28474o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f28475p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ck7 f28476q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q76(String str, ck7 ck7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28472m = b;
        this.f28475p = str;
        this.f28476q = ck7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28472m;
        dc9 dc9Var = dc9.f5870a;
        os7 os7Var = (os7) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((q76) mo6u(nn1Var, os7Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28472m;
        ck7 ck7Var = this.f28476q;
        String str = this.f28475p;
        switch (b) {
            case 0:
                q76 q76Var = new q76(str, ck7Var, nn1Var, (byte) 0);
                q76Var.f28474o = obj;
                return q76Var;
            case 1:
                q76 q76Var2 = new q76(str, ck7Var, nn1Var, (byte) 1);
                q76Var2.f28474o = obj;
                return q76Var2;
            default:
                q76 q76Var3 = new q76(str, ck7Var, nn1Var, (byte) 2);
                q76Var3.f28474o = obj;
                return q76Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f28472m;
        dc9 dc9Var = dc9.f5870a;
        ck7 ck7Var = this.f28476q;
        String str = this.f28475p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                os7 os7Var = (os7) this.f28474o;
                boolean z = this.f28473n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Object obj2 = ck7Var.f4584i;
                obj2.getClass();
                String str2 = ((r26) obj2).f29808d;
                this.f28474o = null;
                this.f28473n = true;
                return os7Var.m8132b(str, str2, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                os7 os7Var2 = (os7) this.f28474o;
                boolean z2 = this.f28473n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str3 = ((r26) ck7Var.f4584i).f29808d;
                this.f28474o = null;
                this.f28473n = true;
                return os7Var2.m8132b(str, str3, this) == ap1Var ? ap1Var : dc9Var;
            default:
                os7 os7Var3 = (os7) this.f28474o;
                boolean z3 = this.f28473n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                r26 r26Var = (r26) ck7Var.f4584i;
                this.f28474o = null;
                this.f28473n = true;
                return os7Var3.m8133c(str, r26Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
