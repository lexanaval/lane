package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p73 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26902m;

    /* JADX INFO: renamed from: n */
    public boolean f26903n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f26904o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ u73 f26905p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p73(u73 u73Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f26902m = b;
        this.f26905p = u73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26902m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((p73) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f26902m;
        u73 u73Var = this.f26905p;
        switch (b) {
            case 0:
                p73 p73Var = new p73(u73Var, nn1Var, (byte) 0);
                p73Var.f26904o = obj;
                return p73Var;
            default:
                p73 p73Var2 = new p73(u73Var, nn1Var, (byte) 1);
                p73Var2.f26904o = obj;
                return p73Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f26902m;
        u73 u73Var = this.f26905p;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = null;
        switch (b) {
            case 0:
                String str = (String) this.f26904o;
                boolean z = this.f26903n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                r69 r69Var = u73Var.f35231c;
                this.f26904o = null;
                this.f26903n = true;
                Object objM8662b = r69Var.f30067a.m8662b(str, false, this);
                return objM8662b == ap1Var ? ap1Var : objM8662b;
            default:
                String str2 = (String) this.f26904o;
                boolean z2 = this.f26903n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                wo6 wo6Var = u73Var.f35232d;
                this.f26904o = null;
                this.f26903n = true;
                obj = wo6Var.m11651g(str2, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                if (!(qq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                for (Object obj3 : (Iterable) ((pq7) qq7Var).f27693a) {
                    if (((gr6) obj3).f11690b.f16365o == lk4.f19990k) {
                        obj2 = obj3;
                        gr6 gr6Var = (gr6) obj2;
                        return gr6Var != null ? new pq7(Boolean.valueOf(gr6Var.f11691c)) : new nq7(new rk5("Missing liked tracks collection"));
                    }
                }
                gr6 gr6Var2 = (gr6) obj2;
                if (gr6Var2 != null) {
                }
        }
    }
}
