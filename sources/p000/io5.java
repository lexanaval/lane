package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class io5 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f14938m;

    /* JADX INFO: renamed from: n */
    public boolean f14939n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f14940o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f14941p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f14942q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io5(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f14938m = b;
        this.f14942q = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f14938m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f14942q;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                io5 io5Var = new io5((rn5) obj4, (nn1) obj3, (byte) 0);
                io5Var.f14941p = (kn5) obj;
                io5Var.f14940o = iIntValue;
                return io5Var.mo7w(dc9Var);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                io5 io5Var2 = new io5((sh6) obj4, (nn1) obj3, (byte) 1);
                io5Var2.f14940o = iIntValue2;
                io5Var2.f14941p = (String) obj2;
                return io5Var2.mo7w(dc9Var);
            case 2:
                int iIntValue3 = ((Number) obj2).intValue();
                io5 io5Var3 = new io5((zt0) obj4, (nn1) obj3, (byte) 2);
                io5Var3.f14941p = (String) obj;
                io5Var3.f14940o = iIntValue3;
                return io5Var3.mo7w(dc9Var);
            default:
                int iIntValue4 = ((Number) obj2).intValue();
                io5 io5Var4 = new io5((wo6) obj4, (nn1) obj3, (byte) 3);
                io5Var4.f14941p = (String) obj;
                io5Var4.f14940o = iIntValue4;
                return io5Var4.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f14938m;
        Object obj2 = this.f14942q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                kn5 kn5Var = (kn5) this.f14941p;
                int i = this.f14940o;
                boolean z = this.f14939n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                rn5 rn5Var = (rn5) obj2;
                String strName = kn5Var.name();
                this.f14941p = null;
                this.f14940o = i;
                this.f14939n = true;
                Object nq7Var = (!r00.m9108q0(new String[]{"All", "Comments", "Subscriptions"}).contains(strName) || i < 1) ? new nq7(new pk5(400, "Invalid notification page", null, null, 12)) : rn5Var.m9356a(new bd1(rn5Var, i, strName, (nn1) null, (byte) 1), false, new bd1(rn5Var, i, (nn1) null, (byte) 2), this);
                return nq7Var == ap1Var ? ap1Var : nq7Var;
            case 1:
                int i2 = this.f14940o;
                String str = (String) this.f14941p;
                boolean z2 = this.f14939n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                sh6 sh6Var = (sh6) obj2;
                this.f14941p = null;
                this.f14940o = i2;
                this.f14939n = true;
                Object objM9789d = i2 >= 1 ? sh6.m9789d(sh6Var, new bd1(sh6Var, i2, str, (nn1) null, (byte) 3), null, new bd1(sh6Var, i2, (nn1) null, (byte) 4), this, 6) : sh6.m9791f("Invalid friends page");
                return objM9789d == ap1Var ? ap1Var : objM9789d;
            case 2:
                String str2 = (String) this.f14941p;
                int i3 = this.f14940o;
                boolean z3 = this.f14939n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f14941p = null;
                this.f14940o = i3;
                this.f14939n = true;
                Object objM13121d = zt0.m13121d((zt0) obj2, null, null, null, str2, i3, this, 7);
                return objM13121d == ap1Var ? ap1Var : objM13121d;
            default:
                String str3 = (String) this.f14941p;
                int i4 = this.f14940o;
                boolean z4 = this.f14939n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean z5 = false;
                wo6 wo6Var = (wo6) obj2;
                if (i4 == 1) {
                    z5 = true;
                }
                this.f14941p = null;
                this.f14940o = i4;
                this.f14939n = true;
                Object objM11625u = wo6.m11625u(wo6Var, str3, i4, 20, z5, null, null, this, 112);
                return objM11625u == ap1Var ? ap1Var : objM11625u;
        }
    }
}
