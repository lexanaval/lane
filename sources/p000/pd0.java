package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27127m;

    /* JADX INFO: renamed from: n */
    public boolean f27128n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f27129o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ id0 f27130p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pd0(id0 id0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27127m = b;
        this.f27130p = id0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27127m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((pd0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((pd0) mo6u((nn1) obj2, (u62) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27127m;
        id0 id0Var = this.f27130p;
        switch (b) {
            case 0:
                pd0 pd0Var = new pd0(id0Var, nn1Var, (byte) 0);
                pd0Var.f27129o = obj;
                return pd0Var;
            default:
                pd0 pd0Var2 = new pd0(id0Var, nn1Var, (byte) 1);
                pd0Var2.f27129o = obj;
                return pd0Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        qq7 qq7Var;
        byte b = this.f27127m;
        ap1 ap1Var = ap1.f1423i;
        id0 id0Var = this.f27130p;
        switch (b) {
            case 0:
                String str = (String) this.f27129o;
                boolean z = this.f27128n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f27129o = null;
                    this.f27128n = true;
                    if (id0Var.m5006o(str, "SESSION_REVOKED", this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            default:
                u62 u62Var = (u62) this.f27129o;
                boolean z2 = this.f27128n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (z14.m12812k(e72.m2817k(id0Var), u62Var)) {
                        this.f27129o = u62Var;
                        this.f27128n = true;
                        obj = id0.m4979j(id0Var, null, this, 3);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                        qq7Var = (qq7) obj;
                        if (!(qq7Var instanceof nq7)) {
                            if (qq7Var instanceof pq7) {
                                Object obj2 = ((pq7) qq7Var).f27693a;
                                return (String) (z14.m12812k(e72.m2817k(id0Var), u62Var) ? obj2 : null);
                            }
                            fr2.m3615n();
                        }
                    }
                } else if (z2) {
                    yy4.m12769w(obj);
                    qq7Var = (qq7) obj;
                    if (!(qq7Var instanceof nq7)) {
                        if (qq7Var instanceof pq7) {
                            Object obj3 = ((pq7) qq7Var).f27693a;
                            return (String) (z14.m12812k(e72.m2817k(id0Var), u62Var) ? obj3 : null);
                        }
                        fr2.m3615n();
                    }
                } else {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}
