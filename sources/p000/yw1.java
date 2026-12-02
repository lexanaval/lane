package p000;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yw1 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42448m;

    /* JADX INFO: renamed from: n */
    public boolean f42449n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f42450o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f42451p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw1(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f42448m = b;
        this.f42451p = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f42448m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yw1 yw1Var = new yw1(3, (nn1) obj3, (byte) 0);
                yw1Var.f42450o = (fx2) obj;
                yw1Var.f42451p = (Throwable) obj2;
                return yw1Var.mo7w(dc9Var);
            case 1:
                yw1 yw1Var2 = new yw1(3, (nn1) obj3, (byte) 1);
                yw1Var2.f42450o = (b36) obj;
                yw1Var2.f42451p = obj2;
                return yw1Var2.mo7w(dc9Var);
            case 2:
                yw1 yw1Var3 = new yw1(3, (nn1) obj3, (byte) 2);
                yw1Var3.f42450o = (b36) obj;
                yw1Var3.f42451p = (oo3) obj2;
                return yw1Var3.mo7w(dc9Var);
            case 3:
                long j = ((nq5) obj2).f24231a;
                yw1 yw1Var4 = new yw1((ef5) this.f42451p, (nn1) obj3, (byte) 3);
                yw1Var4.f42450o = (b37) obj;
                return yw1Var4.mo7w(dc9Var);
            case 4:
                yw1 yw1Var5 = new yw1((km3) this.f42451p, (nn1) obj3, (byte) 4);
                yw1Var5.f42450o = (b36) obj;
                return yw1Var5.mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yw1 yw1Var6 = new yw1((r42) this.f42451p, (nn1) obj3, (byte) 5);
                yw1Var6.f42450o = (b36) obj;
                return yw1Var6.mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yw1 yw1Var7 = new yw1((m83) this.f42451p, (nn1) obj3, (byte) 6);
                yw1Var7.f42450o = (b36) obj;
                return yw1Var7.mo7w(dc9Var);
            default:
                yw1 yw1Var8 = new yw1((n83) this.f42451p, (nn1) obj3, (byte) 7);
                yw1Var8.f42450o = (b36) obj;
                return yw1Var8.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        gv5 u22Var;
        Object objM857e;
        Object objMo846c;
        byte b = this.f42448m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                fx2 fx2Var = (fx2) this.f42450o;
                Throwable th = (Throwable) this.f42451p;
                boolean z = this.f42449n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!(th instanceof IOException)) {
                    throw th;
                }
                te5 te5Var = new te5(true);
                this.f42450o = null;
                this.f42451p = null;
                this.f42449n = true;
                return fx2Var.mo104j(te5Var, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                b36 b36Var = (b36) this.f42450o;
                Object obj2 = this.f42451p;
                boolean z2 = this.f42449n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Object obj3 = b36Var.f2007i;
                if (((ho3) obj3).f13110c.m5291c1("Accept") == null) {
                    ((ho3) obj3).f13110c.m5282S0("Accept", "*/*");
                }
                ho3 ho3Var = (ho3) obj3;
                an1 an1VarM6463k = l14.m6463k(ho3Var);
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (an1VarM6463k == null) {
                        an1VarM6463k = zm1.f43583a;
                    }
                    u22Var = new rr8(str, an1VarM6463k);
                } else if (obj2 instanceof byte[]) {
                    u22Var = new t22(an1VarM6463k, obj2);
                } else if (obj2 instanceof n31) {
                    u22Var = new u22(b36Var, an1VarM6463k, obj2);
                } else if (obj2 instanceof gv5) {
                    u22Var = (gv5) obj2;
                } else {
                    obj2.getClass();
                    u22Var = obj2 instanceof InputStream ? new u22(ho3Var, an1VarM6463k, obj2) : null;
                }
                if ((u22Var != null ? u22Var.mo4303b() : null) == null) {
                    return dc9Var;
                }
                ((Map) ho3Var.f13110c.f15247i).remove("Content-Type");
                w22.f37986a.mo7288h("Transformed with default transformers request body for " + ho3Var.f13108a + " from " + fk7.m3566a(obj2.getClass()));
                this.f42450o = null;
                this.f42451p = null;
                this.f42449n = true;
                return b36Var.mo847d(this, u22Var) == ap1Var ? ap1Var : dc9Var;
            case 2:
                b36 b36Var2 = (b36) this.f42450o;
                oo3 oo3Var = (oo3) this.f42451p;
                boolean z3 = this.f42449n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                n99 n99Var = oo3Var.f25991a;
                Object obj4 = oo3Var.f25992b;
                if (!(obj4 instanceof n31) || !n99Var.f23463a.equals(fk7.m3566a(InputStream.class))) {
                    return dc9Var;
                }
                oo3 oo3Var2 = new oo3(n99Var, new fy0(new fy0((n31) obj4, (byte) 0), (byte) 2));
                this.f42450o = null;
                this.f42451p = null;
                this.f42449n = true;
                return b36Var2.mo847d(this, oo3Var2) == ap1Var ? ap1Var : dc9Var;
            case 3:
                ef5 ef5Var = (ef5) this.f42451p;
                b37 b37Var = (b37) this.f42450o;
                boolean z4 = this.f42449n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        this.f42450o = null;
                        this.f42449n = true;
                        objM857e = b37Var.m857e(this);
                        if (objM857e == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM857e = obj;
                    }
                    ((Boolean) objM857e).getClass();
                    ef5Var.setValue(Boolean.FALSE);
                    return dc9Var;
                } catch (Throwable th2) {
                    ef5Var.setValue(Boolean.FALSE);
                    throw th2;
                }
            case 4:
                b36 b36Var3 = (b36) this.f42450o;
                boolean z5 = this.f42449n;
                try {
                    if (!z5) {
                        yy4.m12769w(obj);
                        this.f42450o = b36Var3;
                        this.f42449n = true;
                        objMo846c = b36Var3.mo846c(this);
                        if (objMo846c == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo846c = obj;
                    }
                    return dc9Var;
                } catch (Throwable th3) {
                    rg2 rg2Var = ((km3) this.f42451p).f18272q;
                    C0431ll c0431ll = o99.f25042d;
                    ((nm3) b36Var3.f2007i).m7669e();
                    rg2Var.getClass();
                    ml1.m7233u(((sn1) rg2Var.f30433j).m9906a(c0431ll));
                    throw th3;
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                b36 b36Var4 = (b36) this.f42450o;
                boolean z6 = this.f42449n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Object obj5 = b36Var4.f2007i;
                String strM7640M0 = nl8.m7640M0(gp4.m4245n(((ho3) obj5).f13108a), '/');
                if (ul8.m10754R(strM7640M0, "/events", false) && !ul8.m10754R(strM7640M0, "/activity/events", false)) {
                    hp3 hp3Var = new hp3();
                    hp3Var.m4654c(60000L);
                    hp3Var.m4655d(60000L);
                    ((ho3) obj5).m4636b(hp3Var);
                } else if (ul8.m10754R(strM7640M0, "/platforms/recommendations", false)) {
                    hp3 hp3Var2 = new hp3();
                    hp3Var2.m4654c(60000L);
                    hp3Var2.m4655d(60000L);
                    ((ho3) obj5).m4636b(hp3Var2);
                }
                this.f42450o = null;
                this.f42449n = true;
                return b36Var4.mo846c(this) == ap1Var ? ap1Var : dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                b36 b36Var5 = (b36) this.f42450o;
                boolean z7 = this.f42449n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = (m83) this.f42451p;
                Object obj6 = b36Var5.f2007i;
                this.f42450o = null;
                this.f42449n = true;
                return m83Var.mo5o(obj6, this) == ap1Var ? ap1Var : dc9Var;
            default:
                b36 b36Var6 = (b36) this.f42450o;
                boolean z8 = this.f42449n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                n83 n83Var = (n83) this.f42451p;
                Object obj7 = b36Var6.f2007i;
                vx7 vx7Var = new vx7(1, b36Var6, b36.class, "proceed", "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8, (byte) 1);
                this.f42450o = null;
                this.f42449n = true;
                return n83Var.mo25g(obj7, vx7Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw1(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f42448m = b;
    }
}
