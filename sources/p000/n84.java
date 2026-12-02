package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n84 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f23426m;

    /* JADX INFO: renamed from: n */
    public boolean f23427n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ String f23428o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ long f23429p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f23430q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f23431r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n84(Object obj, nn1 nn1Var, byte b) {
        super(4, nn1Var);
        this.f23426m = b;
        this.f23431r = obj;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        byte b = this.f23426m;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f23431r;
        switch (b) {
            case 0:
                long jLongValue = ((Number) obj3).longValue();
                n84 n84Var = new n84((zg5) obj5, (nn1) obj4, (byte) 0);
                n84Var.f23428o = (String) obj;
                n84Var.f23430q = (t07) obj2;
                n84Var.f23429p = jLongValue;
                return n84Var.mo7w(dc9Var);
            default:
                long jLongValue2 = ((Number) obj3).longValue();
                n84 n84Var2 = new n84((qx7) obj5, (nn1) obj4, (byte) 1);
                n84Var2.f23430q = (jk4) obj;
                n84Var2.f23428o = (String) obj2;
                n84Var2.f23429p = jLongValue2;
                return n84Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f23426m;
        Object obj2 = this.f23431r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = this.f23428o;
                t07 t07Var = (t07) this.f23430q;
                long j = this.f23429p;
                boolean z = this.f23427n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Long l = new Long(j);
                this.f23428o = null;
                this.f23430q = null;
                this.f23429p = j;
                this.f23427n = true;
                Object objM12942y = zg5.m12942y((zg5) obj2, str, null, null, t07Var, l, false, this, 36);
                return objM12942y == ap1Var ? ap1Var : objM12942y;
            default:
                jk4 jk4Var = (jk4) this.f23430q;
                String str2 = this.f23428o;
                long j2 = this.f23429p;
                boolean z2 = this.f23427n;
                dc9 dc9Var = dc9.f5870a;
                if (!z2) {
                    yy4.m12769w(obj);
                    bj6 bj6Var = (bj6) ((qx7) obj2).m9028e(fk7.m3566a(bj6.class), null, null);
                    this.f23430q = null;
                    this.f23428o = null;
                    this.f23429p = j2;
                    this.f23427n = true;
                    Object objM2782O = e65.m2782O(bj6Var.f2749m, new sv3(bj6Var, str2, j2, jk4Var, null), this);
                    if (objM2782O != ap1Var) {
                        objM2782O = dc9Var;
                    }
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
