package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public ps0 f6655m;

    /* JADX INFO: renamed from: n */
    public pq7 f6656n;

    /* JADX INFO: renamed from: o */
    public byte f6657o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f6658p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f6659q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Boolean f6660r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ fu0 f6661s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ zt0 f6662t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f6663u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ int f6664v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt0(String str, Boolean bool, fu0 fu0Var, zt0 zt0Var, String str2, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6659q = str;
        this.f6660r = bool;
        this.f6661s = fu0Var;
        this.f6662t = zt0Var;
        this.f6663u = str2;
        this.f6664v = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((dt0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        dt0 dt0Var = new dt0(this.f6659q, this.f6660r, this.f6661s, this.f6662t, this.f6663u, this.f6664v, nn1Var);
        dt0Var.f6658p = obj;
        return dt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        ps0 ps0Var;
        zt0 zt0Var;
        ps0 ps0Var2;
        qq7 qq7Var;
        String str;
        t07 t07Var = (t07) this.f6658p;
        byte b = this.f6657o;
        zt0 zt0Var2 = this.f6662t;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            Boolean bool = this.f6660r;
            String str2 = this.f6659q;
            if (str2 != null && (nl8.m7654p0(str2) || z14.m12812k(bool, Boolean.TRUE))) {
                return new nq7(new vo0(400, "INVALID_BADGE_CATALOG_FILTER"));
            }
            ps0 ps0Var3 = new ps0("drops", str2, bool, this.f6661s);
            this.f6658p = t07Var;
            this.f6655m = ps0Var3;
            this.f6657o = (byte) 1;
            xk7 xk7Var = zt0.f43874x;
            obj = zt0Var2.m13130e(ps0Var3, this.f6663u, this.f6664v, this);
            if (obj != ap1Var) {
                ps0Var = ps0Var3;
            }
            return ap1Var;
        }
        if (b == 1) {
            ps0Var = this.f6655m;
            yy4.m12769w(obj);
        } else {
            if (b != 2) {
                if (b != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pq7 pq7Var = this.f6656n;
                yy4.m12769w(obj);
                return pq7Var;
            }
            ps0Var = this.f6655m;
            yy4.m12769w(obj);
            zt0Var = zt0Var2;
        }
        ps0Var2 = ps0Var;
        qq7Var = (qq7) obj;
        if (qq7Var instanceof pq7) {
            pq7 pq7Var2 = (pq7) qq7Var;
            str = ((uo0) pq7Var2.f27693a).f35940b;
            this.f6658p = null;
            this.f6655m = null;
            this.f6656n = pq7Var2;
            this.f6657o = (byte) 3;
            xk7 xk7Var2 = zt0.f43874x;
            if (zt0Var.m13135m(t07Var, ps0Var2, this.f6663u, str, this) == ap1Var) {
                return ap1Var;
            }
        }
        return qq7Var;
        vo0 vo0Var = (vo0) obj;
        if (vo0Var != null) {
            return new nq7(vo0Var);
        }
        ct0 ct0Var = new ct0(this.f6659q, zt0Var2, this.f6664v, this.f6663u, this.f6660r, this.f6661s, t07Var, null);
        t07Var = t07Var;
        zt0Var = zt0Var2;
        C0879xo c0879xo = new C0879xo(zt0Var, this.f6659q, this.f6660r, this.f6661s, (nn1) null, (byte) 6);
        this.f6658p = t07Var;
        this.f6655m = ps0Var;
        this.f6657o = (byte) 2;
        obj = zt0.m13125o(zt0Var, t07Var, ct0Var, c0879xo, this);
        if (obj != ap1Var) {
            ps0Var2 = ps0Var;
            qq7Var = (qq7) obj;
            if (qq7Var instanceof pq7) {
                pq7 pq7Var3 = (pq7) qq7Var;
                str = ((uo0) pq7Var3.f27693a).f35940b;
                this.f6658p = null;
                this.f6655m = null;
                this.f6656n = pq7Var3;
                this.f6657o = (byte) 3;
                xk7 xk7Var3 = zt0.f43874x;
                if (zt0Var.m13135m(t07Var, ps0Var2, this.f6663u, str, this) == ap1Var) {
                }
            }
            return qq7Var;
        }
        return ap1Var;
    }
}
