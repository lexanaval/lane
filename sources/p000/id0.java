package p000;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id0 {

    /* JADX INFO: renamed from: G */
    public static final fv6 f14298G = new fv6("jwt_token");

    /* JADX INFO: renamed from: H */
    public static final fv6 f14299H = new fv6("device_id");

    /* JADX INFO: renamed from: I */
    public static final fv6 f14300I = new fv6("activity_cleanup_pending");

    /* JADX INFO: renamed from: A */
    public boolean f14301A;

    /* JADX INFO: renamed from: B */
    public final mg8 f14302B;

    /* JADX INFO: renamed from: C */
    public final mg8 f14303C;

    /* JADX INFO: renamed from: D */
    public gc0 f14304D;

    /* JADX INFO: renamed from: E */
    public long f14305E;

    /* JADX INFO: renamed from: F */
    public final mg8 f14306F;

    /* JADX INFO: renamed from: a */
    public final tx9 f14307a;

    /* JADX INFO: renamed from: b */
    public final gv1 f14308b;

    /* JADX INFO: renamed from: c */
    public final aw1 f14309c;

    /* JADX INFO: renamed from: d */
    public final rx1 f14310d;

    /* JADX INFO: renamed from: e */
    public final vr7 f14311e;

    /* JADX INFO: renamed from: f */
    public final C0316ih f14312f;

    /* JADX INFO: renamed from: g */
    public final w73 f14313g;

    /* JADX INFO: renamed from: h */
    public final w73 f14314h;

    /* JADX INFO: renamed from: i */
    public final w73 f14315i;

    /* JADX INFO: renamed from: j */
    public final zo1 f14316j;

    /* JADX INFO: renamed from: k */
    public final f84 f14317k;

    /* JADX INFO: renamed from: l */
    public final y73 f14318l;

    /* JADX INFO: renamed from: m */
    public final mg8 f14319m;

    /* JADX INFO: renamed from: n */
    public final se7 f14320n;

    /* JADX INFO: renamed from: o */
    public final mg8 f14321o;

    /* JADX INFO: renamed from: p */
    public final se7 f14322p;

    /* JADX INFO: renamed from: q */
    public C0434lo f14323q;

    /* JADX INFO: renamed from: r */
    public w73 f14324r;

    /* JADX INFO: renamed from: s */
    public final xf5 f14325s;

    /* JADX INFO: renamed from: t */
    public final xf5 f14326t;

    /* JADX INFO: renamed from: u */
    public final mg8 f14327u;

    /* JADX INFO: renamed from: v */
    public final se7 f14328v;

    /* JADX INFO: renamed from: w */
    public boolean f14329w;

    /* JADX INFO: renamed from: x */
    public final l54 f14330x;

    /* JADX INFO: renamed from: y */
    public rb0 f14331y;

    /* JADX INFO: renamed from: z */
    public String f14332z;

    public id0(tx9 tx9Var, gv1 gv1Var, aw1 aw1Var, rx1 rx1Var, vr7 vr7Var, C0316ih c0316ih, h84 h84Var, zo1 zo1Var, f84 f84Var, p84 p84Var) {
        u50 u50Var = new u50((byte) 6);
        u50 u50Var2 = new u50((byte) 7);
        this.f14307a = tx9Var;
        this.f14308b = gv1Var;
        this.f14309c = aw1Var;
        this.f14310d = rx1Var;
        this.f14311e = vr7Var;
        this.f14312f = c0316ih;
        this.f14313g = h84Var;
        this.f14314h = u50Var;
        this.f14315i = u50Var2;
        this.f14316j = zo1Var;
        this.f14317k = f84Var;
        this.f14318l = p84Var;
        mg8 mg8VarM51e = a25.m51e(null);
        this.f14319m = mg8VarM51e;
        this.f14320n = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(null);
        this.f14321o = mg8VarM51e2;
        this.f14322p = ni0.m7572t(mg8VarM51e2);
        this.f14324r = new u50((byte) 8);
        this.f14325s = new xf5();
        this.f14326t = new xf5();
        mg8 mg8VarM51e3 = a25.m51e(null);
        this.f14327u = mg8VarM51e3;
        this.f14328v = ni0.m7572t(mg8VarM51e3);
        this.f14330x = yb4.m12578h(new x50((byte) 7));
        this.f14302B = a25.m51e(co2.f4694i);
        this.f14303C = a25.m51e(0L);
        this.f14306F = a25.m51e(0L);
    }

    /* JADX INFO: renamed from: J */
    public static qq7 m4975J(qq7 qq7Var) {
        return ((qq7Var instanceof nq7) && (((nq7) qq7Var).f24238a instanceof rk5)) ? new nq7(new rk5(jd4.m5641b(mc4.f21375L6, new Object[0]))) : qq7Var;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m4976L(rb0 rb0Var, ec0 ec0Var) {
        jk7 jk7Var = rb0Var.f30257k;
        if (jk7Var != null && jk7Var.f16376a == 2) {
            return true;
        }
        Integer num = ec0Var.f7454g;
        return num != null && num.intValue() == 2;
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m4977N(id0 id0Var, long j, String str, wk7 wk7Var, int i, int i2, Integer num, String str2, Integer num2, int i3) {
        if ((i3 & 32) != 0) {
            num = null;
        }
        if ((i3 & 64) != 0) {
            str2 = null;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        }
        id0Var.m4992M(j, str, wk7Var, i, i2, num, str2, num2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4978a(rb0 rb0Var, ec0 ec0Var) {
        if (!z14.m12812k(ec0Var.f7448a, rb0Var.f30249c)) {
            return false;
        }
        String str = ec0Var.f7452e;
        return str == null || str.equals(rb0Var.f30252f);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m4979j(id0 id0Var, String str, nn1 nn1Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        return id0Var.m5001i(str, false, nn1Var);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m4980p(qq7 qq7Var) {
        if (!(qq7Var instanceof nq7)) {
            return false;
        }
        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
        pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
        return z14.m12812k(pk5Var != null ? pk5Var.f27409l : null, "REFRESH_RECOVERY_EXPIRED");
    }

    /* JADX INFO: renamed from: q */
    public static boolean m4981q(qq7 qq7Var) {
        if (!(qq7Var instanceof nq7)) {
            return false;
        }
        uk5 uk5Var = (uk5) ((nq7) qq7Var).f24238a;
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return true;
        }
        if (!(uk5Var instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) uk5Var;
        int i = pk5Var.f27406i;
        return (i == 429 || (500 <= i && i < 600)) && !xb1.m12051b0(jd0.f16061b, pk5Var.f27409l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public final Object m4982A(nn1 nn1Var) {
        yc0 yc0Var;
        rb0 rb0Var;
        if (nn1Var instanceof yc0) {
            yc0Var = (yc0) nn1Var;
            int i = yc0Var.f41667o;
            if ((i & Integer.MIN_VALUE) != 0) {
                yc0Var.f41667o = i - Integer.MIN_VALUE;
            } else {
                yc0Var = new yc0(this, nn1Var);
            }
        } else {
            yc0Var = new yc0(this, nn1Var);
        }
        Object objM5100a = yc0Var.f41665m;
        int i2 = yc0Var.f41667o;
        Object obj = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM5100a);
            rb0Var = this.f14331y;
            if (rb0Var != null) {
                yc0Var.f41664l = rb0Var;
                yc0Var.f41667o = 1;
                objM5100a = this.f14312f.m5100a(yc0Var);
                if (objM5100a != obj) {
                }
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(objM5100a);
                return objM5100a;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        rb0Var = yc0Var.f41664l;
        yy4.m12769w(objM5100a);
        rb0 rb0Var2 = (rb0) objM5100a;
        if (z14.m12812k(rb0Var2 != null ? rb0Var2.f30252f : null, rb0Var.f30252f) && !z14.m12812k(rb0Var2, rb0Var)) {
            yc0Var.f41664l = null;
            yc0Var.f41667o = 2;
            Object objM5015z = m5015z(rb0Var2, yc0Var);
            return objM5015z == obj ? obj : objM5015z;
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0303  */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0323  */
    /* JADX WARN: Code duplicated, block: B:121:0x032d  */
    /* JADX WARN: Code duplicated, block: B:125:0x034c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0356  */
    /* JADX WARN: Code duplicated, block: B:131:0x0364  */
    /* JADX WARN: Code duplicated, block: B:133:0x036b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0372  */
    /* JADX WARN: Code duplicated, block: B:137:0x0375  */
    /* JADX WARN: Code duplicated, block: B:140:0x037a  */
    /* JADX WARN: Code duplicated, block: B:142:0x037e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0391  */
    /* JADX WARN: Code duplicated, block: B:148:0x0399  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x0183  */
    /* JADX WARN: Code duplicated, block: B:55:0x0189  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0261  */
    /* JADX WARN: Code duplicated, block: B:89:0x0267  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0274  */
    /* JADX WARN: Code duplicated, block: B:93:0x027b  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c2  */
    /* JADX WARN: Type inference failed for: r11v10, types: [ec0, java.lang.Object, nn1] */
    /* JADX WARN: Type inference failed for: r11v14, types: [ec0, java.lang.Object, rb0] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v20, types: [ec0, java.lang.Object, rb0] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX INFO: renamed from: B */
    public final Object m4983B(rb0 rb0Var, long j, pn1 pn1Var) throws Throwable {
        zc0 zc0Var;
        long j2;
        long j3;
        String str;
        ec0 ec0Var;
        ec0 ec0Var2;
        long j4;
        long j5;
        rb0 rb0Var2;
        ec0 ec0Var3;
        ec0 ec0Var4;
        String str2;
        Long l;
        long jLongValue;
        ec0 ec0Var5;
        Object obj;
        long j6;
        ec0 ec0Var6;
        rb0 rb0Var3;
        rb0 rb0VarM9229a;
        Object objM4993O;
        long j7;
        rb0 rb0Var4;
        long j8;
        sk5 sk5Var;
        ec0 ec0Var7;
        rb0 rb0Var5;
        long j9;
        long j10;
        ?? r11;
        qq7 qq7Var;
        rb0 rb0Var6;
        uk5 uk5Var;
        boolean z;
        int i;
        String strM5641b;
        qq7 qq7Var2;
        pk5 pk5Var;
        rb0 rb0VarM9229a2;
        rb0 rb0Var7;
        Object objM4993O2;
        long j11;
        rb0 rb0Var8;
        int i2;
        pk5 pk5Var2;
        int i3;
        Long l2;
        long jLongValue2;
        long j12;
        ?? r12;
        long j13;
        rb0 rb0Var9 = rb0Var;
        if (pn1Var instanceof zc0) {
            zc0Var = (zc0) pn1Var;
            int i4 = zc0Var.f43139t;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zc0Var.f43139t = i4 - Integer.MIN_VALUE;
            } else {
                zc0Var = new zc0(this, pn1Var);
            }
        } else {
            zc0Var = new zc0(this, pn1Var);
        }
        zc0 zc0Var2 = zc0Var;
        Object objM4987F = zc0Var2.f43137r;
        int i5 = zc0Var2.f43139t;
        w73 w73Var = this.f14314h;
        sk5 sk5Var2 = sk5.f32500i;
        int i6 = 2;
        ?? r5 = 0;
        Object obj2 = ap1.f1423i;
        switch (i5) {
            case 0:
                j2 = 1000;
                j3 = 0;
                yy4.m12769w(objM4987F);
                ec0 ec0Var8 = rb0Var9.f30253g;
                if (ec0Var8 == null) {
                    fr2.m3618q("Required value was null.");
                    return null;
                }
                if (!m4978a(rb0Var9, ec0Var8) || !m5013x(rb0Var, j)) {
                    return new nq7(sk5Var2);
                }
                String str3 = ec0Var8.f7451d;
                if (str3 == null) {
                    n52 n52Var = rb0Var9.f30258l;
                    str3 = n52Var != null ? n52Var.f23253b : null;
                    if (str3 == null) {
                        zc0Var2.f43131l = rb0Var9;
                        zc0Var2.f43132m = ec0Var8;
                        zc0Var2.f43133n = ec0Var8;
                        j5 = j;
                        zc0Var2.f43136q = j5;
                        zc0Var2.f43139t = 1;
                        Object objM5002k = m5002k(zc0Var2);
                        if (objM5002k == obj2) {
                            return obj2;
                        }
                        rb0Var2 = rb0Var9;
                        ec0Var3 = ec0Var8;
                        objM4987F = objM5002k;
                        ec0Var4 = ec0Var3;
                        str = (String) objM4987F;
                        long j14 = j5;
                        ec0Var2 = ec0Var3;
                        ec0Var = ec0Var4;
                        j4 = j14;
                        rb0Var9 = rb0Var2;
                    }
                    str2 = ec0Var.f7452e;
                    if (str2 == null) {
                        str2 = rb0Var9.f30252f;
                    }
                    String str4 = str2;
                    l = ec0Var.f7453f;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = j4;
                    }
                    Long l3 = new Long(jLongValue);
                    Integer num = new Integer(2);
                    String str5 = ec0Var2.f7448a;
                    String str6 = ec0Var2.f7449b;
                    Long l4 = ec0Var2.f7450c;
                    str5.getClass();
                    str6.getClass();
                    ec0Var5 = new ec0(str5, str6, l4, str, str4, l3, num);
                    if (ec0Var5.equals(ec0Var)) {
                        rb0 rb0Var10 = rb0Var9;
                        i6 = 2;
                        r5 = 0;
                        obj = obj2;
                        j6 = j4;
                        ec0Var6 = ec0Var5;
                        rb0Var3 = rb0Var10;
                    } else {
                        rb0 rb0Var11 = rb0Var9;
                        rb0VarM9229a = rb0.m9229a(rb0Var11, null, null, null, null, null, ec0Var5, 0L, null, null, false, 8127);
                        zc0Var2.f43131l = null;
                        zc0Var2.f43132m = null;
                        zc0Var2.f43133n = ec0Var5;
                        zc0Var2.f43134o = rb0VarM9229a;
                        zc0Var2.f43136q = j4;
                        zc0Var2.f43139t = 2;
                        obj = obj2;
                        objM4993O = m4993O(rb0Var11, j4, rb0VarM9229a, ec0Var5, wk7.f38877k, zc0Var2);
                        if (objM4993O == obj) {
                            return obj;
                        }
                        j7 = j4;
                        objM4987F = objM4993O;
                        rb0Var4 = rb0VarM9229a;
                        ec0Var6 = ec0Var5;
                        j10 = j7;
                        if (!((Boolean) objM4987F).booleanValue()) {
                            return new nq7(sk5Var2);
                        }
                        this.f14331y = rb0Var4;
                        rb0Var3 = rb0Var4;
                        j6 = j10;
                    }
                    long j15 = rb0Var3.f30256j;
                    zc0Var2.f43131l = rb0Var3;
                    zc0Var2.f43132m = r5;
                    zc0Var2.f43133n = ec0Var6;
                    zc0Var2.f43134o = r5;
                    zc0Var2.f43136q = j6;
                    zc0Var2.f43139t = 3;
                    j8 = j6;
                    sk5Var = sk5Var2;
                    objM4987F = m4987F(j15, ec0Var6, wk7.f38880n, 30000L, new dd0(this, ec0Var6, r5, (byte) 0), new fc0(this, (byte) 1), zc0Var2);
                    zc0Var2 = zc0Var2;
                    if (objM4987F != obj) {
                        return obj;
                    }
                    ec0Var7 = ec0Var6;
                    rb0Var5 = rb0Var3;
                    j9 = j8;
                    r11 = r5;
                    qq7Var = (qq7) objM4987F;
                    if (!m5013x(rb0Var5, j9)) {
                        return new nq7(sk5Var);
                    }
                    if (!(qq7Var instanceof pq7)) {
                        rb0Var6 = rb0Var5;
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return r11;
                        }
                        uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                        z = uk5Var instanceof pk5;
                        if (z) {
                            pk5Var = (pk5) uk5Var;
                            if (pk5Var.f27406i == 409 && z14.m12812k(pk5Var.f27409l, "REFRESH_REQUEST_ID_REUSED")) {
                                rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, null, null, null, null, 0L, new jk7(), null, true, 3007);
                            }
                        }
                        if (!z) {
                            if (z14.m12812k(uk5Var, qk5.f28926i)) {
                                this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                            }
                            return qq7Var;
                        }
                        pk5 pk5Var3 = (pk5) uk5Var;
                        String str7 = pk5Var3.f27409l;
                        i = pk5Var3.f27406i;
                        if ((i != 401 && xb1.m12051b0(jd0.f16060a, str7)) || ((i == 403 && z14.m12812k(str7, "USER_BLOCKED_OR_NOT_FOUND")) || (i == 409 && z14.m12812k(str7, "REFRESH_RECOVERY_UNAVAILABLE")))) {
                            if (i == 403) {
                                strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                            } else {
                                strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                            }
                            zc0Var2.f43131l = r11;
                            zc0Var2.f43132m = r11;
                            zc0Var2.f43133n = r11;
                            zc0Var2.f43134o = qq7Var;
                            zc0Var2.f43135p = uk5Var;
                            zc0Var2.f43136q = j9;
                            zc0Var2.f43139t = 4;
                            if (m4996d(strM5641b, zc0Var2) == obj) {
                                return obj;
                            }
                            qq7Var2 = qq7Var;
                            qq7Var = qq7Var2;
                        }
                        pk5Var2 = (pk5) uk5Var;
                        i3 = pk5Var2.f27406i;
                        if (i3 == 429) {
                            if (500 <= i3 && i3 < 600) {
                                this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                            }
                            return qq7Var;
                        }
                        long jLongValue3 = ((Number) w73Var.mo240b()).longValue();
                        l2 = pk5Var2.f27408k;
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        } else {
                            jLongValue2 = j2;
                        }
                        if (jLongValue2 < 0) {
                            j12 = 0;
                        } else {
                            j12 = jLongValue2;
                        }
                        this.f14305E = jLongValue3 + j12;
                        return qq7Var;
                    }
                    pk7 pk7Var = (pk7) ((pq7) qq7Var).f27693a;
                    i2 = pk7Var.f27411a;
                    n52 n52Var2 = pk7Var.f27415e;
                    long j16 = pk7Var.f27414d;
                    String str8 = pk7Var.f27413c;
                    if (i2 == i6 || !z14.m12812k(pk7Var.f27412b, ec0Var7.f7449b) || nl8.m7654p0(str8) || str8.equals(ec0Var7.f7448a) || j16 <= j3 || nl8.m7654p0(n52Var2.f23252a) || !z14.m12812k(n52Var2.f23252a, rb0Var5.f30251e) || !z14.m12812k(n52Var2.f23253b, ec0Var7.f7451d) || n52Var2.f23261j != j16) {
                        return new nq7(new rk5("Invalid refresh recovery response"));
                    }
                    rb0Var6 = rb0Var5;
                    rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, pk7Var.f27413c, new Long(j16), n52Var2.f23252a, null, rb0Var5.f30256j + 1, new jk7(), n52Var2, true, 419);
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = r11;
                    zc0Var2.f43135p = rb0VarM9229a2;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 5;
                    long j17 = j9;
                    rb0Var7 = rb0VarM9229a2;
                    objM4993O2 = m4993O(rb0Var6, j17, rb0Var7, ec0Var7, wk7.f38881o, zc0Var2);
                    j11 = j17;
                    if (objM4993O2 == obj) {
                        return obj;
                    }
                    objM4987F = objM4993O2;
                    rb0Var8 = rb0Var7;
                    r12 = r11;
                    if (!((Boolean) objM4987F).booleanValue()) {
                        return new nq7(sk5Var);
                    }
                    zc0Var2.f43131l = r12;
                    zc0Var2.f43132m = r12;
                    zc0Var2.f43133n = r12;
                    zc0Var2.f43134o = r12;
                    zc0Var2.f43135p = rb0Var8;
                    zc0Var2.f43136q = j11;
                    zc0Var2.f43139t = 6;
                    if (m5015z(rb0Var8, zc0Var2) != obj) {
                        return obj;
                    }
                    j13 = j3;
                    this.f14305E = j13;
                    return new pq7(rb0Var8);
                }
                str = str3;
                ec0Var = ec0Var8;
                ec0Var2 = ec0Var;
                j4 = j;
                str2 = ec0Var.f7452e;
                if (str2 == null) {
                    str2 = rb0Var9.f30252f;
                }
                String str9 = str2;
                l = ec0Var.f7453f;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = j4;
                }
                Long l5 = new Long(jLongValue);
                Integer num2 = new Integer(2);
                String str10 = ec0Var2.f7448a;
                String str11 = ec0Var2.f7449b;
                Long l6 = ec0Var2.f7450c;
                str10.getClass();
                str11.getClass();
                ec0Var5 = new ec0(str10, str11, l6, str, str9, l5, num2);
                if (ec0Var5.equals(ec0Var)) {
                    rb0 rb0Var12 = rb0Var9;
                    rb0VarM9229a = rb0.m9229a(rb0Var12, null, null, null, null, null, ec0Var5, 0L, null, null, false, 8127);
                    zc0Var2.f43131l = null;
                    zc0Var2.f43132m = null;
                    zc0Var2.f43133n = ec0Var5;
                    zc0Var2.f43134o = rb0VarM9229a;
                    zc0Var2.f43136q = j4;
                    zc0Var2.f43139t = 2;
                    obj = obj2;
                    objM4993O = m4993O(rb0Var12, j4, rb0VarM9229a, ec0Var5, wk7.f38877k, zc0Var2);
                    if (objM4993O == obj) {
                        return obj;
                    }
                    j7 = j4;
                    objM4987F = objM4993O;
                    rb0Var4 = rb0VarM9229a;
                    ec0Var6 = ec0Var5;
                    j10 = j7;
                    if (!((Boolean) objM4987F).booleanValue()) {
                        return new nq7(sk5Var2);
                    }
                    this.f14331y = rb0Var4;
                    rb0Var3 = rb0Var4;
                    j6 = j10;
                } else {
                    rb0 rb0Var13 = rb0Var9;
                    i6 = 2;
                    r5 = 0;
                    obj = obj2;
                    j6 = j4;
                    ec0Var6 = ec0Var5;
                    rb0Var3 = rb0Var13;
                }
                long j18 = rb0Var3.f30256j;
                zc0Var2.f43131l = rb0Var3;
                zc0Var2.f43132m = r5;
                zc0Var2.f43133n = ec0Var6;
                zc0Var2.f43134o = r5;
                zc0Var2.f43136q = j6;
                zc0Var2.f43139t = 3;
                j8 = j6;
                sk5Var = sk5Var2;
                objM4987F = m4987F(j18, ec0Var6, wk7.f38880n, 30000L, new dd0(this, ec0Var6, r5, (byte) 0), new fc0(this, (byte) 1), zc0Var2);
                zc0Var2 = zc0Var2;
                if (objM4987F != obj) {
                    return obj;
                }
                ec0Var7 = ec0Var6;
                rb0Var5 = rb0Var3;
                j9 = j8;
                r11 = r5;
                qq7Var = (qq7) objM4987F;
                if (!m5013x(rb0Var5, j9)) {
                    return new nq7(sk5Var);
                }
                if (!(qq7Var instanceof pq7)) {
                    pk7 pk7Var2 = (pk7) ((pq7) qq7Var).f27693a;
                    i2 = pk7Var2.f27411a;
                    n52 n52Var3 = pk7Var2.f27415e;
                    long j19 = pk7Var2.f27414d;
                    String str12 = pk7Var2.f27413c;
                    if (i2 == i6) {
                    }
                    return new nq7(new rk5("Invalid refresh recovery response"));
                }
                rb0Var6 = rb0Var5;
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return r11;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                z = uk5Var instanceof pk5;
                if (z) {
                    pk5Var = (pk5) uk5Var;
                    if (pk5Var.f27406i == 409) {
                        rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, null, null, null, null, 0L, new jk7(), null, true, 3007);
                    }
                }
                if (!z) {
                    if (z14.m12812k(uk5Var, qk5.f28926i)) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                pk5 pk5Var4 = (pk5) uk5Var;
                String str13 = pk5Var4.f27409l;
                i = pk5Var4.f27406i;
                if (i != 401) {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                } else {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                }
                pk5Var2 = (pk5) uk5Var;
                i3 = pk5Var2.f27406i;
                if (i3 == 429) {
                    if (500 <= i3) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                long jLongValue4 = ((Number) w73Var.mo240b()).longValue();
                l2 = pk5Var2.f27408k;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = j2;
                }
                if (jLongValue2 < 0) {
                    j12 = 0;
                } else {
                    j12 = jLongValue2;
                }
                this.f14305E = jLongValue4 + j12;
                return qq7Var;
                zc0Var2.f43131l = r11;
                zc0Var2.f43132m = r11;
                zc0Var2.f43133n = r11;
                zc0Var2.f43134o = r11;
                zc0Var2.f43135p = rb0VarM9229a2;
                zc0Var2.f43136q = j9;
                zc0Var2.f43139t = 5;
                long j110 = j9;
                rb0Var7 = rb0VarM9229a2;
                objM4993O2 = m4993O(rb0Var6, j110, rb0Var7, ec0Var7, wk7.f38881o, zc0Var2);
                j11 = j110;
                if (objM4993O2 == obj) {
                    return obj;
                }
                objM4987F = objM4993O2;
                rb0Var8 = rb0Var7;
                r12 = r11;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var);
                }
                zc0Var2.f43131l = r12;
                zc0Var2.f43132m = r12;
                zc0Var2.f43133n = r12;
                zc0Var2.f43134o = r12;
                zc0Var2.f43135p = rb0Var8;
                zc0Var2.f43136q = j11;
                zc0Var2.f43139t = 6;
                if (m5015z(rb0Var8, zc0Var2) != obj) {
                    return obj;
                }
                j13 = j3;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            case 1:
                j2 = 1000;
                j5 = zc0Var2.f43136q;
                ec0Var3 = zc0Var2.f43133n;
                ec0Var4 = zc0Var2.f43132m;
                j3 = 0;
                rb0Var2 = zc0Var2.f43131l;
                yy4.m12769w(objM4987F);
                str = (String) objM4987F;
                long j111 = j5;
                ec0Var2 = ec0Var3;
                ec0Var = ec0Var4;
                j4 = j111;
                rb0Var9 = rb0Var2;
                str2 = ec0Var.f7452e;
                if (str2 == null) {
                    str2 = rb0Var9.f30252f;
                }
                String str14 = str2;
                l = ec0Var.f7453f;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = j4;
                }
                Long l7 = new Long(jLongValue);
                Integer num3 = new Integer(2);
                String str15 = ec0Var2.f7448a;
                String str16 = ec0Var2.f7449b;
                Long l8 = ec0Var2.f7450c;
                str15.getClass();
                str16.getClass();
                ec0Var5 = new ec0(str15, str16, l8, str, str14, l7, num3);
                if (ec0Var5.equals(ec0Var)) {
                    rb0 rb0Var14 = rb0Var9;
                    rb0VarM9229a = rb0.m9229a(rb0Var14, null, null, null, null, null, ec0Var5, 0L, null, null, false, 8127);
                    zc0Var2.f43131l = null;
                    zc0Var2.f43132m = null;
                    zc0Var2.f43133n = ec0Var5;
                    zc0Var2.f43134o = rb0VarM9229a;
                    zc0Var2.f43136q = j4;
                    zc0Var2.f43139t = 2;
                    obj = obj2;
                    objM4993O = m4993O(rb0Var14, j4, rb0VarM9229a, ec0Var5, wk7.f38877k, zc0Var2);
                    if (objM4993O == obj) {
                        return obj;
                    }
                    j7 = j4;
                    objM4987F = objM4993O;
                    rb0Var4 = rb0VarM9229a;
                    ec0Var6 = ec0Var5;
                    j10 = j7;
                    if (!((Boolean) objM4987F).booleanValue()) {
                        return new nq7(sk5Var2);
                    }
                    this.f14331y = rb0Var4;
                    rb0Var3 = rb0Var4;
                    j6 = j10;
                } else {
                    rb0 rb0Var15 = rb0Var9;
                    i6 = 2;
                    r5 = 0;
                    obj = obj2;
                    j6 = j4;
                    ec0Var6 = ec0Var5;
                    rb0Var3 = rb0Var15;
                }
                long j112 = rb0Var3.f30256j;
                zc0Var2.f43131l = rb0Var3;
                zc0Var2.f43132m = r5;
                zc0Var2.f43133n = ec0Var6;
                zc0Var2.f43134o = r5;
                zc0Var2.f43136q = j6;
                zc0Var2.f43139t = 3;
                j8 = j6;
                sk5Var = sk5Var2;
                objM4987F = m4987F(j112, ec0Var6, wk7.f38880n, 30000L, new dd0(this, ec0Var6, r5, (byte) 0), new fc0(this, (byte) 1), zc0Var2);
                zc0Var2 = zc0Var2;
                if (objM4987F != obj) {
                    return obj;
                }
                ec0Var7 = ec0Var6;
                rb0Var5 = rb0Var3;
                j9 = j8;
                r11 = r5;
                qq7Var = (qq7) objM4987F;
                if (!m5013x(rb0Var5, j9)) {
                    return new nq7(sk5Var);
                }
                if (!(qq7Var instanceof pq7)) {
                    pk7 pk7Var3 = (pk7) ((pq7) qq7Var).f27693a;
                    i2 = pk7Var3.f27411a;
                    n52 n52Var4 = pk7Var3.f27415e;
                    long j113 = pk7Var3.f27414d;
                    String str17 = pk7Var3.f27413c;
                    if (i2 == i6) {
                        break;
                    }
                    return new nq7(new rk5("Invalid refresh recovery response"));
                }
                rb0Var6 = rb0Var5;
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return r11;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                z = uk5Var instanceof pk5;
                if (z) {
                    pk5Var = (pk5) uk5Var;
                    if (pk5Var.f27406i == 409) {
                        rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, null, null, null, null, 0L, new jk7(), null, true, 3007);
                    }
                }
                if (!z) {
                    if (z14.m12812k(uk5Var, qk5.f28926i)) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                pk5 pk5Var5 = (pk5) uk5Var;
                String str18 = pk5Var5.f27409l;
                i = pk5Var5.f27406i;
                if (i != 401) {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                } else {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                }
                pk5Var2 = (pk5) uk5Var;
                i3 = pk5Var2.f27406i;
                if (i3 == 429) {
                    if (500 <= i3) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                long jLongValue5 = ((Number) w73Var.mo240b()).longValue();
                l2 = pk5Var2.f27408k;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = j2;
                }
                if (jLongValue2 < 0) {
                    j12 = 0;
                } else {
                    j12 = jLongValue2;
                }
                this.f14305E = jLongValue5 + j12;
                return qq7Var;
                zc0Var2.f43131l = r11;
                zc0Var2.f43132m = r11;
                zc0Var2.f43133n = r11;
                zc0Var2.f43134o = r11;
                zc0Var2.f43135p = rb0VarM9229a2;
                zc0Var2.f43136q = j9;
                zc0Var2.f43139t = 5;
                long j114 = j9;
                rb0Var7 = rb0VarM9229a2;
                objM4993O2 = m4993O(rb0Var6, j114, rb0Var7, ec0Var7, wk7.f38881o, zc0Var2);
                j11 = j114;
                if (objM4993O2 == obj) {
                    return obj;
                }
                objM4987F = objM4993O2;
                rb0Var8 = rb0Var7;
                r12 = r11;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var);
                }
                zc0Var2.f43131l = r12;
                zc0Var2.f43132m = r12;
                zc0Var2.f43133n = r12;
                zc0Var2.f43134o = r12;
                zc0Var2.f43135p = rb0Var8;
                zc0Var2.f43136q = j11;
                zc0Var2.f43139t = 6;
                if (m5015z(rb0Var8, zc0Var2) != obj) {
                    return obj;
                }
                j13 = j3;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            case 2:
                j2 = 1000;
                long j20 = zc0Var2.f43136q;
                rb0Var4 = (rb0) zc0Var2.f43134o;
                ec0Var6 = zc0Var2.f43133n;
                yy4.m12769w(objM4987F);
                j3 = 0;
                j7 = j20;
                obj = obj2;
                j10 = j7;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var2);
                }
                this.f14331y = rb0Var4;
                rb0Var3 = rb0Var4;
                j6 = j10;
                long j115 = rb0Var3.f30256j;
                zc0Var2.f43131l = rb0Var3;
                zc0Var2.f43132m = r5;
                zc0Var2.f43133n = ec0Var6;
                zc0Var2.f43134o = r5;
                zc0Var2.f43136q = j6;
                zc0Var2.f43139t = 3;
                j8 = j6;
                sk5Var = sk5Var2;
                objM4987F = m4987F(j115, ec0Var6, wk7.f38880n, 30000L, new dd0(this, ec0Var6, r5, (byte) 0), new fc0(this, (byte) 1), zc0Var2);
                zc0Var2 = zc0Var2;
                if (objM4987F != obj) {
                    return obj;
                }
                ec0Var7 = ec0Var6;
                rb0Var5 = rb0Var3;
                j9 = j8;
                r11 = r5;
                qq7Var = (qq7) objM4987F;
                if (!m5013x(rb0Var5, j9)) {
                    return new nq7(sk5Var);
                }
                if (!(qq7Var instanceof pq7)) {
                    pk7 pk7Var4 = (pk7) ((pq7) qq7Var).f27693a;
                    i2 = pk7Var4.f27411a;
                    n52 n52Var5 = pk7Var4.f27415e;
                    long j116 = pk7Var4.f27414d;
                    String str19 = pk7Var4.f27413c;
                    if (i2 == i6) {
                        break;
                    }
                    return new nq7(new rk5("Invalid refresh recovery response"));
                }
                rb0Var6 = rb0Var5;
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return r11;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                z = uk5Var instanceof pk5;
                if (z) {
                    pk5Var = (pk5) uk5Var;
                    if (pk5Var.f27406i == 409) {
                        rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, null, null, null, null, 0L, new jk7(), null, true, 3007);
                    }
                }
                if (!z) {
                    if (z14.m12812k(uk5Var, qk5.f28926i)) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                pk5 pk5Var6 = (pk5) uk5Var;
                String str110 = pk5Var6.f27409l;
                i = pk5Var6.f27406i;
                if (i != 401) {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                } else {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                }
                pk5Var2 = (pk5) uk5Var;
                i3 = pk5Var2.f27406i;
                if (i3 == 429) {
                    if (500 <= i3) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                long jLongValue6 = ((Number) w73Var.mo240b()).longValue();
                l2 = pk5Var2.f27408k;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = j2;
                }
                if (jLongValue2 < 0) {
                    j12 = 0;
                } else {
                    j12 = jLongValue2;
                }
                this.f14305E = jLongValue6 + j12;
                return qq7Var;
                zc0Var2.f43131l = r11;
                zc0Var2.f43132m = r11;
                zc0Var2.f43133n = r11;
                zc0Var2.f43134o = r11;
                zc0Var2.f43135p = rb0VarM9229a2;
                zc0Var2.f43136q = j9;
                zc0Var2.f43139t = 5;
                long j117 = j9;
                rb0Var7 = rb0VarM9229a2;
                objM4993O2 = m4993O(rb0Var6, j117, rb0Var7, ec0Var7, wk7.f38881o, zc0Var2);
                j11 = j117;
                if (objM4993O2 == obj) {
                    return obj;
                }
                objM4987F = objM4993O2;
                rb0Var8 = rb0Var7;
                r12 = r11;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var);
                }
                zc0Var2.f43131l = r12;
                zc0Var2.f43132m = r12;
                zc0Var2.f43133n = r12;
                zc0Var2.f43134o = r12;
                zc0Var2.f43135p = rb0Var8;
                zc0Var2.f43136q = j11;
                zc0Var2.f43139t = 6;
                if (m5015z(rb0Var8, zc0Var2) != obj) {
                    return obj;
                }
                j13 = j3;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            case 3:
                j2 = 1000;
                long j21 = zc0Var2.f43136q;
                ec0 ec0Var9 = zc0Var2.f43133n;
                rb0 rb0Var16 = zc0Var2.f43131l;
                yy4.m12769w(objM4987F);
                i6 = 2;
                sk5Var = sk5Var2;
                j3 = 0;
                ec0Var7 = ec0Var9;
                rb0Var5 = rb0Var16;
                j9 = j21;
                r11 = 0;
                obj = obj2;
                qq7Var = (qq7) objM4987F;
                if (!m5013x(rb0Var5, j9)) {
                    return new nq7(sk5Var);
                }
                if (!(qq7Var instanceof pq7)) {
                    pk7 pk7Var5 = (pk7) ((pq7) qq7Var).f27693a;
                    i2 = pk7Var5.f27411a;
                    n52 n52Var6 = pk7Var5.f27415e;
                    long j118 = pk7Var5.f27414d;
                    String str111 = pk7Var5.f27413c;
                    if (i2 == i6) {
                        break;
                    }
                    return new nq7(new rk5("Invalid refresh recovery response"));
                }
                rb0Var6 = rb0Var5;
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return r11;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                z = uk5Var instanceof pk5;
                if (z) {
                    pk5Var = (pk5) uk5Var;
                    if (pk5Var.f27406i == 409) {
                        rb0VarM9229a2 = rb0.m9229a(rb0Var6, null, null, null, null, null, null, 0L, new jk7(), null, true, 3007);
                    }
                }
                if (!z) {
                    if (z14.m12812k(uk5Var, qk5.f28926i)) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                pk5 pk5Var7 = (pk5) uk5Var;
                String str112 = pk5Var7.f27409l;
                i = pk5Var7.f27406i;
                if (i != 401) {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                } else {
                    if (i == 403) {
                        strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                    }
                    zc0Var2.f43131l = r11;
                    zc0Var2.f43132m = r11;
                    zc0Var2.f43133n = r11;
                    zc0Var2.f43134o = qq7Var;
                    zc0Var2.f43135p = uk5Var;
                    zc0Var2.f43136q = j9;
                    zc0Var2.f43139t = 4;
                    if (m4996d(strM5641b, zc0Var2) == obj) {
                        return obj;
                    }
                    qq7Var2 = qq7Var;
                    qq7Var = qq7Var2;
                }
                pk5Var2 = (pk5) uk5Var;
                i3 = pk5Var2.f27406i;
                if (i3 == 429) {
                    if (500 <= i3) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                long jLongValue7 = ((Number) w73Var.mo240b()).longValue();
                l2 = pk5Var2.f27408k;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = j2;
                }
                if (jLongValue2 < 0) {
                    j12 = 0;
                } else {
                    j12 = jLongValue2;
                }
                this.f14305E = jLongValue7 + j12;
                return qq7Var;
                zc0Var2.f43131l = r11;
                zc0Var2.f43132m = r11;
                zc0Var2.f43133n = r11;
                zc0Var2.f43134o = r11;
                zc0Var2.f43135p = rb0VarM9229a2;
                zc0Var2.f43136q = j9;
                zc0Var2.f43139t = 5;
                long j119 = j9;
                rb0Var7 = rb0VarM9229a2;
                objM4993O2 = m4993O(rb0Var6, j119, rb0Var7, ec0Var7, wk7.f38881o, zc0Var2);
                j11 = j119;
                if (objM4993O2 == obj) {
                    return obj;
                }
                objM4987F = objM4993O2;
                rb0Var8 = rb0Var7;
                r12 = r11;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var);
                }
                zc0Var2.f43131l = r12;
                zc0Var2.f43132m = r12;
                zc0Var2.f43133n = r12;
                zc0Var2.f43134o = r12;
                zc0Var2.f43135p = rb0Var8;
                zc0Var2.f43136q = j11;
                zc0Var2.f43139t = 6;
                if (m5015z(rb0Var8, zc0Var2) != obj) {
                    return obj;
                }
                j13 = j3;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            case 4:
                uk5Var = (uk5) zc0Var2.f43135p;
                qq7Var2 = (qq7) zc0Var2.f43134o;
                yy4.m12769w(objM4987F);
                j2 = 1000;
                qq7Var = qq7Var2;
                pk5Var2 = (pk5) uk5Var;
                i3 = pk5Var2.f27406i;
                if (i3 == 429) {
                    if (500 <= i3) {
                        this.f14305E = ((Number) w73Var.mo240b()).longValue() + j2;
                    }
                    return qq7Var;
                }
                long jLongValue8 = ((Number) w73Var.mo240b()).longValue();
                l2 = pk5Var2.f27408k;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = j2;
                }
                if (jLongValue2 < 0) {
                    j12 = 0;
                } else {
                    j12 = jLongValue2;
                }
                this.f14305E = jLongValue8 + j12;
                return qq7Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                j11 = zc0Var2.f43136q;
                rb0Var8 = (rb0) zc0Var2.f43135p;
                yy4.m12769w(objM4987F);
                r12 = 0;
                obj = obj2;
                sk5Var = sk5Var2;
                j3 = 0;
                if (!((Boolean) objM4987F).booleanValue()) {
                    return new nq7(sk5Var);
                }
                zc0Var2.f43131l = r12;
                zc0Var2.f43132m = r12;
                zc0Var2.f43133n = r12;
                zc0Var2.f43134o = r12;
                zc0Var2.f43135p = rb0Var8;
                zc0Var2.f43136q = j11;
                zc0Var2.f43139t = 6;
                if (m5015z(rb0Var8, zc0Var2) != obj) {
                    return obj;
                }
                j13 = j3;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                rb0Var8 = (rb0) zc0Var2.f43135p;
                yy4.m12769w(objM4987F);
                j13 = 0;
                this.f14305E = j13;
                return new pq7(rb0Var8);
            default:
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x046e  */
    /* JADX WARN: Code duplicated, block: B:120:0x047e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0485  */
    /* JADX WARN: Code duplicated, block: B:125:0x048d  */
    /* JADX WARN: Code duplicated, block: B:129:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:132:0x050f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0517  */
    /* JADX WARN: Code duplicated, block: B:148:0x057c  */
    /* JADX WARN: Code duplicated, block: B:150:0x058f  */
    /* JADX WARN: Code duplicated, block: B:152:0x059a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0635  */
    /* JADX WARN: Code duplicated, block: B:165:0x0647  */
    /* JADX WARN: Code duplicated, block: B:167:0x064d  */
    /* JADX WARN: Code duplicated, block: B:169:0x066c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0674  */
    /* JADX WARN: Code duplicated, block: B:173:0x067e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:188:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:196:0x070e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x073a  */
    /* JADX WARN: Code duplicated, block: B:201:0x0740  */
    /* JADX WARN: Code duplicated, block: B:203:0x076a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0775  */
    /* JADX WARN: Code duplicated, block: B:209:0x0783  */
    /* JADX WARN: Code duplicated, block: B:211:0x078a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0791  */
    /* JADX WARN: Code duplicated, block: B:215:0x0794  */
    /* JADX WARN: Code duplicated, block: B:218:0x0799  */
    /* JADX WARN: Code duplicated, block: B:220:0x079c  */
    /* JADX WARN: Code duplicated, block: B:222:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:224:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:227:0x07ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:228:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:230:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0209  */
    /* JADX WARN: Code duplicated, block: B:42:0x020d  */
    /* JADX WARN: Code duplicated, block: B:43:0x021b  */
    /* JADX WARN: Code duplicated, block: B:48:0x022d  */
    /* JADX WARN: Code duplicated, block: B:49:0x022f  */
    /* JADX WARN: Code duplicated, block: B:52:0x023b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0245  */
    /* JADX WARN: Code duplicated, block: B:56:0x024b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0253  */
    /* JADX WARN: Code duplicated, block: B:60:0x027c  */
    /* JADX WARN: Code duplicated, block: B:63:0x028d  */
    /* JADX WARN: Code duplicated, block: B:66:0x029b  */
    /* JADX WARN: Code duplicated, block: B:68:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0313  */
    /* JADX WARN: Code duplicated, block: B:73:0x0319  */
    /* JADX WARN: Code duplicated, block: B:75:0x0329  */
    /* JADX WARN: Code duplicated, block: B:78:0x0343  */
    /* JADX WARN: Code duplicated, block: B:79:0x035d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x036c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0372 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0374  */
    /* JADX WARN: Code duplicated, block: B:87:0x037c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0400  */
    /* JADX WARN: Code duplicated, block: B:96:0x0406  */
    /* JADX WARN: Code duplicated, block: B:98:0x040a  */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x053d, code lost:
    
        if (r0.m5015z(r7, r6) == r15) goto L226;
     */
    /* JADX WARN: Type inference failed for: r5v71, types: [ec0, nq7, rb0, uk5] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x055e -> B:168:0x065b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x0635 -> B:15:0x00a0). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4984C(p000.rb0 r45, long r46, int r48, p000.pn1 r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m4984C(rb0, long, int, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: D */
    public final nq7 m4985D(rb0 rb0Var, ec0 ec0Var) {
        m4977N(this, rb0Var.f30256j, ec0Var.f7449b, wk7.f38879m, 13, 3, null, null, 31, 96);
        return new nq7(new pk5(409, jd4.m5641b(mc4.f21951x3, new Object[0]), null, "REFRESH_RECOVERY_EXPIRED", 4));
    }

    /* JADX INFO: renamed from: E */
    public final void m4986E(String str) {
        mg8 mg8Var = this.f14302B;
        mg8Var.m7181m(null, xb1.m12046Y0(xb1.m12034N0(4, xb1.m12040T0(i15.m4849s((Set) mg8Var.getValue(), str)))));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[Catch: CancellationException -> 0x0111, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0111, blocks: (B:28:0x0092, B:31:0x0098), top: B:72:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: F */
    public final Object m4987F(long j, ec0 ec0Var, wk7 wk7Var, long j2, y73 y73Var, y73 y73Var2, pn1 pn1Var) {
        bd0 bd0Var;
        id0 id0Var;
        ck7 ck7Var;
        long j3;
        wk7 wk7Var2;
        ck7 ck7Var2;
        long j4;
        qq7 nq7Var;
        qk5 qk5Var;
        nq7 nq7Var2;
        uk5 uk5Var;
        int i;
        int i2;
        ec0 ec0Var2 = ec0Var;
        if (pn1Var instanceof bd0) {
            bd0Var = (bd0) pn1Var;
            int i3 = bd0Var.f2487s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bd0Var.f2487s = i3 - Integer.MIN_VALUE;
                id0Var = this;
            } else {
                id0Var = this;
                bd0Var = new bd0(id0Var, pn1Var);
            }
        } else {
            id0Var = this;
            bd0Var = new bd0(id0Var, pn1Var);
        }
        Object objM9501P = bd0Var.f2485q;
        int i4 = bd0Var.f2487s;
        Integer num = null;
        if (i4 == 0) {
            yy4.m12769w(objM9501P);
            m4977N(id0Var, j, ec0Var2.f7449b, wk7Var, 18, 1, null, null, null, 224);
            ck7 ck7Var3 = new ck7();
            ck7Var = new ck7();
            try {
                cd0 cd0Var = new cd0(y73Var, ck7Var3, ck7Var, y73Var2, (nn1) null);
                bd0Var.f2481m = ec0Var2;
                wk7Var2 = wk7Var;
                try {
                    bd0Var.f2482n = wk7Var2;
                    bd0Var.f2483o = ck7Var3;
                    bd0Var.f2484p = ck7Var;
                    j3 = j;
                    try {
                        bd0Var.f2480l = j3;
                        bd0Var.f2487s = 1;
                        objM9501P = s05.m9501P(j2, cd0Var, bd0Var);
                        ap1 ap1Var = ap1.f1423i;
                        if (objM9501P == ap1Var) {
                            return ap1Var;
                        }
                        ck7Var2 = ck7Var3;
                        j4 = j3;
                        nq7Var = (qq7) objM9501P;
                        qk5Var = qk5.f28926i;
                        if (nq7Var == null) {
                            nq7Var = new nq7(qk5Var);
                        }
                        if (nq7Var instanceof nq7) {
                            nq7Var2 = (nq7) nq7Var;
                        } else {
                            nq7Var2 = null;
                        }
                        if (nq7Var2 != null) {
                            uk5Var = (uk5) nq7Var2.f24238a;
                        } else {
                            uk5Var = null;
                        }
                        if (uk5Var != null) {
                            if (uk5Var.equals(qk5Var)) {
                                num = new Integer(23);
                            } else if (uk5Var instanceof pk5) {
                                if (xb1.m12051b0(jd0.f16060a, ((pk5) uk5Var).f27409l)) {
                                    i = 32;
                                } else {
                                    i = 6;
                                }
                                num = new Integer(i);
                            } else if (uk5Var instanceof rk5) {
                                num = new Integer(20);
                            } else {
                                num = new Integer(17);
                            }
                        }
                        Integer num2 = num;
                        String str = ec0Var2.f7449b;
                        if (uk5Var == null) {
                            i2 = 2;
                        } else {
                            i2 = 3;
                        }
                        m4992M(j4, str, wk7Var2, 19, i2, (Integer) ck7Var2.f4584i, (String) ck7Var.f4584i, num2);
                        return m4975J(nq7Var);
                    } catch (CancellationException e) {
                        e = e;
                        ck7Var2 = ck7Var3;
                        j4 = j3;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    j3 = j;
                }
            } catch (CancellationException e3) {
                e = e3;
                j3 = j;
                wk7Var2 = wk7Var;
            }
        } else {
            if (i4 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4 = bd0Var.f2480l;
            ck7 ck7Var4 = bd0Var.f2484p;
            ck7 ck7Var5 = bd0Var.f2483o;
            wk7Var2 = bd0Var.f2482n;
            ec0 ec0Var3 = bd0Var.f2481m;
            try {
                yy4.m12769w(objM9501P);
                ck7Var = ck7Var4;
                ec0Var2 = ec0Var3;
                ck7Var2 = ck7Var5;
                try {
                    nq7Var = (qq7) objM9501P;
                    qk5Var = qk5.f28926i;
                    if (nq7Var == null) {
                        nq7Var = new nq7(qk5Var);
                    }
                    if (nq7Var instanceof nq7) {
                        nq7Var2 = (nq7) nq7Var;
                    } else {
                        nq7Var2 = null;
                    }
                    if (nq7Var2 != null) {
                        uk5Var = (uk5) nq7Var2.f24238a;
                    } else {
                        uk5Var = null;
                    }
                    if (uk5Var != null) {
                        if (uk5Var.equals(qk5Var)) {
                            num = new Integer(23);
                        } else if (uk5Var instanceof pk5) {
                            if (xb1.m12051b0(jd0.f16060a, ((pk5) uk5Var).f27409l)) {
                                i = 32;
                            } else {
                                i = 6;
                            }
                            num = new Integer(i);
                        } else if (uk5Var instanceof rk5) {
                            num = new Integer(20);
                        } else {
                            num = new Integer(17);
                        }
                    }
                    Integer num3 = num;
                    String str2 = ec0Var2.f7449b;
                    if (uk5Var == null) {
                        i2 = 2;
                    } else {
                        i2 = 3;
                    }
                    m4992M(j4, str2, wk7Var2, 19, i2, (Integer) ck7Var2.f4584i, (String) ck7Var.f4584i, num3);
                    return m4975J(nq7Var);
                } catch (CancellationException e4) {
                    e = e4;
                }
            } catch (CancellationException e5) {
                e = e5;
                ck7Var = ck7Var4;
                ec0Var2 = ec0Var3;
                ck7Var2 = ck7Var5;
            }
        }
        m4977N(this, j4, ec0Var2.f7449b, wk7Var2, 19, 4, (Integer) ck7Var2.f4584i, (String) ck7Var.f4584i, null, 128);
        throw e;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m4988G(rb0 rb0Var) {
        if (rb0Var.f30259m || rb0Var.f30253g != null) {
            return true;
        }
        Long l = rb0Var.f30248b;
        return l != null && l.longValue() <= ((Number) this.f14314h.mo240b()).longValue() + 30000;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m4989H(qq7 qq7Var, rb0 rb0Var, boolean z, nn1 nn1Var) {
        ed0 ed0Var;
        Long l;
        if (nn1Var instanceof ed0) {
            ed0Var = (ed0) nn1Var;
            int i = ed0Var.f7531o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ed0Var.f7531o = i - Integer.MIN_VALUE;
            } else {
                ed0Var = new ed0(this, nn1Var);
            }
        } else {
            ed0Var = new ed0(this, nn1Var);
        }
        Object obj = ed0Var.f7529m;
        int i2 = ed0Var.f7531o;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qq7 qq7Var2 = ed0Var.f7528l;
            yy4.m12769w(obj);
            return qq7Var2;
        }
        yy4.m12769w(obj);
        boolean zM4980p = m4980p(qq7Var);
        rb0 rb0Var2 = this.f14331y;
        if (rb0Var2 != null) {
            if (!z14.m12812k(rb0Var2.f30252f, rb0Var != null ? rb0Var.f30252f : null)) {
                rb0Var2 = null;
            }
        } else {
            rb0Var2 = null;
        }
        if (z && ((zM4980p || m4981q(qq7Var)) && rb0Var2 != null && !rb0Var2.f30259m && (l = rb0Var2.f30248b) != null && l.longValue() > ((Number) this.f14314h.mo240b()).longValue())) {
            return new pq7(rb0Var2.f30247a);
        }
        if (zM4980p && rb0Var != null) {
            rb0 rb0Var3 = this.f14331y;
            if (z14.m12812k(rb0Var3 != null ? rb0Var3.f30252f : null, rb0Var.f30252f)) {
                String strM5641b = jd4.m5641b(mc4.f21951x3, new Object[0]);
                ed0Var.f7528l = qq7Var;
                ed0Var.f7531o = 1;
                Object objM4996d = m4996d(strM5641b, ed0Var);
                Object obj2 = ap1.f1423i;
                if (objM4996d == obj2) {
                    return obj2;
                }
            }
        }
        return qq7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public final Object m4990I(rb0 rb0Var, nn1 nn1Var) {
        fd0 fd0Var;
        fv6 fv6Var;
        if (nn1Var instanceof fd0) {
            fd0Var = (fd0) nn1Var;
            int i = fd0Var.f9218o;
            if ((i & Integer.MIN_VALUE) != 0) {
                fd0Var.f9218o = i - Integer.MIN_VALUE;
            } else {
                fd0Var = new fd0(this, nn1Var);
            }
        } else {
            fd0Var = new fd0(this, nn1Var);
        }
        Object objM3733T = fd0Var.f9216m;
        int i2 = fd0Var.f9218o;
        if (i2 == 0) {
            yy4.m12769w(objM3733T);
            String str = rb0Var.f30247a;
            String str2 = rb0Var.f30252f;
            String strM12561a = ya6.m12561a(str, str2);
            if (strM12561a != null) {
                if (strM12561a.equals(str2)) {
                    strM12561a = null;
                }
                if (strM12561a != null) {
                    fv6 fv6Var2 = new fv6("audio_download_owner_".concat(strM12561a));
                    C0872xh c0872xh = new C0872xh(fv6Var2, rb0Var, (nn1) null, (byte) 4);
                    fd0Var.f9215l = fv6Var2;
                    fd0Var.f9218o = 1;
                    objM3733T = fy4.m3733T(this.f14308b, c0872xh, fd0Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM3733T == ap1Var) {
                        return ap1Var;
                    }
                    fv6Var = fv6Var2;
                }
            }
            return str2;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fv6Var = fd0Var.f9215l;
        yy4.m12769w(objM3733T);
        Object objM10259c = ((te5) objM3733T).m10259c(fv6Var);
        if (objM10259c != null) {
            return objM10259c;
        }
        fr2.m3618q("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0204 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:103:0x021f  */
    /* JADX WARN: Code duplicated, block: B:106:0x022d A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r3 r4 r5 r15 r16
  0x022d: PHI (r3v9 boolean) = (r3v62 boolean), (r3v63 boolean) binds: [B:100:0x0202, B:104:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x022d: PHI (r4v13 ??) = (r4v71 ??), (r4v15 ??) binds: [B:100:0x0202, B:104:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x022d: PHI (r5v15 ck7) = (r5v11 ck7), (r5v17 ck7) binds: [B:100:0x0202, B:104:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x022d: PHI (r15v12 md4) = (r15v10 md4), (r15v13 md4) binds: [B:100:0x0202, B:104:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x022d: PHI (r16v5 long) = (r16v3 long), (r16v6 long) binds: [B:100:0x0202, B:104:0x0224] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0231 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:110:0x024b A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r3 r4 r5 r15 r16
  0x024b: PHI (r3v12 boolean) = (r3v58 boolean), (r3v59 boolean) binds: [B:109:0x0249, B:38:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r4v19 ??) = (r4v70 ??), (r4v23 ??) binds: [B:109:0x0249, B:38:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r5v19 ck7) = (r5v15 ck7), (r5v21 ck7) binds: [B:109:0x0249, B:38:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r15v15 md4) = (r15v12 md4), (r15v16 md4) binds: [B:109:0x0249, B:38:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x024b: PHI (r16v8 long) = (r16v5 long), (r16v9 long) binds: [B:109:0x0249, B:38:0x00e3] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0260 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r3 r4 r5 r15 r16
  0x0260: PHI (r3v14 boolean) = (r3v56 boolean), (r3v57 boolean) binds: [B:111:0x025e, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0260: PHI (r4v24 ??) = (r4v69 ??), (r4v28 ??) binds: [B:111:0x025e, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0260: PHI (r5v22 ck7) = (r5v19 ck7), (r5v24 ck7) binds: [B:111:0x025e, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0260: PHI (r15v17 md4) = (r15v15 md4), (r15v18 md4) binds: [B:111:0x025e, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0260: PHI (r16v10 long) = (r16v8 long), (r16v11 long) binds: [B:111:0x025e, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0279 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r3 r4 r5 r15 r16
  0x0279: PHI (r3v16 boolean) = (r3v54 boolean), (r3v55 boolean) binds: [B:113:0x0277, B:32:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0279: PHI (r4v29 ??) = (r4v68 ??), (r4v33 ??) binds: [B:113:0x0277, B:32:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0279: PHI (r5v25 ck7) = (r5v22 ck7), (r5v27 ck7) binds: [B:113:0x0277, B:32:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0279: PHI (r15v19 md4) = (r15v17 md4), (r15v20 md4) binds: [B:113:0x0277, B:32:0x00b3] A[DONT_GENERATE, DONT_INLINE]
  0x0279: PHI (r16v12 long) = (r16v10 long), (r16v13 long) binds: [B:113:0x0277, B:32:0x00b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0290 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r3 r4 r5 r15 r16
  0x0290: PHI (r3v18 boolean) = (r3v52 boolean), (r3v53 boolean) binds: [B:115:0x028e, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0290: PHI (r4v34 ??) = (r4v67 ??), (r4v39 ??) binds: [B:115:0x028e, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0290: PHI (r5v28 ck7) = (r5v25 ck7), (r5v31 ck7) binds: [B:115:0x028e, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0290: PHI (r15v21 md4) = (r15v19 md4), (r15v22 md4) binds: [B:115:0x028e, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0290: PHI (r16v14 long) = (r16v12 long), (r16v15 long) binds: [B:115:0x028e, B:29:0x009b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b2 A[PHI: r3 r4 r5 r15 r16
  0x02b2: PHI (r3v22 boolean) = (r3v50 boolean), (r3v51 boolean) binds: [B:107:0x022f, B:119:0x02ad] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r4v42 ??) = (r4v66 ??), (r4v44 ??) binds: [B:107:0x022f, B:119:0x02ad] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r5v34 ck7) = (r5v15 ck7), (r5v36 ck7) binds: [B:107:0x022f, B:119:0x02ad] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r15v23 md4) = (r15v12 md4), (r15v26 md4) binds: [B:107:0x022f, B:119:0x02ad] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r16v16 long) = (r16v5 long), (r16v17 long) binds: [B:107:0x022f, B:119:0x02ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:130:0x02db  */
    /* JADX WARN: Code duplicated, block: B:131:0x02de  */
    /* JADX WARN: Code duplicated, block: B:136:0x0317  */
    /* JADX WARN: Code duplicated, block: B:139:0x0337  */
    /* JADX WARN: Code duplicated, block: B:172:0x03df A[Catch: all -> 0x042e, TryCatch #8 {all -> 0x042e, blocks: (B:170:0x03db, B:172:0x03df, B:174:0x03e3, B:176:0x03e7, B:178:0x03ed, B:22:0x0072, B:137:0x0319, B:121:0x02b4, B:123:0x02c0, B:128:0x02cd, B:132:0x02e0, B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:55:0x014e, B:58:0x015e, B:61:0x016f, B:63:0x0173, B:85:0x01b5, B:86:0x01ba, B:69:0x0185, B:73:0x018f, B:75:0x0197, B:78:0x01a5, B:80:0x01a9, B:186:0x0416), top: B:203:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03e3 A[Catch: all -> 0x042e, TryCatch #8 {all -> 0x042e, blocks: (B:170:0x03db, B:172:0x03df, B:174:0x03e3, B:176:0x03e7, B:178:0x03ed, B:22:0x0072, B:137:0x0319, B:121:0x02b4, B:123:0x02c0, B:128:0x02cd, B:132:0x02e0, B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:55:0x014e, B:58:0x015e, B:61:0x016f, B:63:0x0173, B:85:0x01b5, B:86:0x01ba, B:69:0x0185, B:73:0x018f, B:75:0x0197, B:78:0x01a5, B:80:0x01a9, B:186:0x0416), top: B:203:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:178:0x03ed A[Catch: all -> 0x042e, TRY_LEAVE, TryCatch #8 {all -> 0x042e, blocks: (B:170:0x03db, B:172:0x03df, B:174:0x03e3, B:176:0x03e7, B:178:0x03ed, B:22:0x0072, B:137:0x0319, B:121:0x02b4, B:123:0x02c0, B:128:0x02cd, B:132:0x02e0, B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:55:0x014e, B:58:0x015e, B:61:0x016f, B:63:0x0173, B:85:0x01b5, B:86:0x01ba, B:69:0x0185, B:73:0x018f, B:75:0x0197, B:78:0x01a5, B:80:0x01a9, B:186:0x0416), top: B:203:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:181:0x040e  */
    /* JADX WARN: Code duplicated, block: B:204:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x015e A[Catch: all -> 0x042e, TryCatch #8 {all -> 0x042e, blocks: (B:170:0x03db, B:172:0x03df, B:174:0x03e3, B:176:0x03e7, B:178:0x03ed, B:22:0x0072, B:137:0x0319, B:121:0x02b4, B:123:0x02c0, B:128:0x02cd, B:132:0x02e0, B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:55:0x014e, B:58:0x015e, B:61:0x016f, B:63:0x0173, B:85:0x01b5, B:86:0x01ba, B:69:0x0185, B:73:0x018f, B:75:0x0197, B:78:0x01a5, B:80:0x01a9, B:186:0x0416), top: B:203:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b5 A[Catch: all -> 0x042e, TRY_LEAVE, TryCatch #8 {all -> 0x042e, blocks: (B:170:0x03db, B:172:0x03df, B:174:0x03e3, B:176:0x03e7, B:178:0x03ed, B:22:0x0072, B:137:0x0319, B:121:0x02b4, B:123:0x02c0, B:128:0x02cd, B:132:0x02e0, B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:55:0x014e, B:58:0x015e, B:61:0x016f, B:63:0x0173, B:85:0x01b5, B:86:0x01ba, B:69:0x0185, B:73:0x018f, B:75:0x0197, B:78:0x01a5, B:80:0x01a9, B:186:0x0416), top: B:203:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, PHI: r0 r3 r4 r5 r15 r16
  0x01d1: PHI (r0v34 java.lang.Object) = (r0v30 java.lang.Object), (r0v1 java.lang.Object) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r3v7 boolean) = (r3v64 boolean), (r3v65 boolean) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r4v9 ??) = (r4v72 ??), (r4v12 ??) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r5v11 ck7) = (r5v9 ck7), (r5v14 ck7) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r15v10 md4) = (r15v8 md4), (r15v11 md4) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE]
  0x01d1: PHI (r16v3 long) = (r16v1 long), (r16v4 long) binds: [B:87:0x01cf, B:44:0x010a] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d7 A[Catch: IOException -> 0x03c3, CancellationException -> 0x03d8, all -> 0x042e, TryCatch #4 {CancellationException -> 0x03d8, blocks: (B:134:0x02fd, B:116:0x0290, B:114:0x0279, B:112:0x0260, B:110:0x024b, B:106:0x022d, B:108:0x0231, B:88:0x01d1, B:90:0x01d7, B:92:0x01e5, B:94:0x01ed, B:95:0x01f1, B:99:0x01fc, B:101:0x0204, B:86:0x01ba), top: B:201:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fb  */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x034f, code lost:
    
        if (r0 != r14) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [aw1] */
    /* JADX WARN: Type inference failed for: r0v58, types: [rx1] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v34, types: [vf5] */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [gd0, nn1, pn1] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r32v0, types: [id0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v19, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v50, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v6, types: [vf5, xf5] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v7, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r7v0, types: [ih] */
    /* JADX WARN: Type inference failed for: r9v0, types: [gv1] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [ck7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4991K(p000.md4 r33, boolean r34, java.lang.Long r35, p000.pn1 r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m4991K(md4, boolean, java.lang.Long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: M */
    public final void m4992M(long j, String str, wk7 wk7Var, int i, int i2, Integer num, String str2, Integer num2) {
        y73 y73Var = (y73) this.f14317k.mo240b();
        if (y73Var == null) {
            return;
        }
        y73Var.mo37c(new s62(((Number) this.f14314h.mo240b()).longValue(), 2, i, i2, str, str2, (String) null, (String) null, (Integer) null, num, num2, Integer.valueOf((((int) nv4.m7754m(j, 0L, 999999L)) * 10) + 10000000 + wk7Var.f38883i), (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2089857));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: O */
    public final Object m4993O(rb0 rb0Var, long j, rb0 rb0Var2, ec0 ec0Var, wk7 wk7Var, pn1 pn1Var) throws IOException {
        hd0 hd0Var;
        wk7 wk7Var2;
        rb0 rb0Var3 = rb0Var2;
        ec0 ec0Var2 = ec0Var;
        if (pn1Var instanceof hd0) {
            hd0Var = (hd0) pn1Var;
            int i = hd0Var.f12562q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hd0Var.f12562q = i - Integer.MIN_VALUE;
            } else {
                hd0Var = new hd0(this, pn1Var);
            }
        } else {
            hd0Var = new hd0(this, pn1Var);
        }
        hd0 hd0Var2 = hd0Var;
        Object obj = hd0Var2.f12560o;
        int i2 = hd0Var2.f12562q;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wk7 wk7Var3 = hd0Var2.f12559n;
            ec0 ec0Var3 = hd0Var2.f12558m;
            rb0 rb0Var4 = hd0Var2.f12557l;
            try {
                yy4.m12769w(obj);
                ec0Var2 = ec0Var3;
                rb0Var3 = rb0Var4;
                wk7Var2 = wk7Var3;
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 2, null, null, null, 224);
                return Boolean.TRUE;
            } catch (IOException e) {
                e = e;
                ec0Var2 = ec0Var3;
                rb0Var3 = rb0Var4;
                wk7Var2 = wk7Var3;
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 3, null, null, new Integer(18), 96);
                throw e;
            } catch (CancellationException e2) {
                e = e2;
                ec0Var2 = ec0Var3;
                rb0Var3 = rb0Var4;
                wk7Var2 = wk7Var3;
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 4, null, null, null, 224);
                throw e;
            }
        }
        yy4.m12769w(obj);
        if (!m5013x(rb0Var, j)) {
            return Boolean.FALSE;
        }
        m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var, 1, 1, null, null, null, 224);
        try {
            C0316ih c0316ih = this.f14312f;
            hd0Var2.f12557l = rb0Var3;
            hd0Var2.f12558m = ec0Var2;
            wk7Var2 = wk7Var;
            try {
                hd0Var2.f12559n = wk7Var2;
                hd0Var2.f12562q = 1;
                Object objM5101b = c0316ih.m5101b(rb0Var3, hd0Var2);
                ap1 ap1Var = ap1.f1423i;
                if (objM5101b == ap1Var) {
                    return ap1Var;
                }
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 2, null, null, null, 224);
                return Boolean.TRUE;
            } catch (IOException e3) {
                e = e3;
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 3, null, null, new Integer(18), 96);
                throw e;
            } catch (CancellationException e4) {
                e = e4;
                m4977N(this, rb0Var3.f30256j, ec0Var2.f7449b, wk7Var2, 6, 4, null, null, null, 224);
                throw e;
            }
        } catch (IOException e5) {
            e = e5;
            wk7Var2 = wk7Var;
        } catch (CancellationException e6) {
            e = e6;
            wk7Var2 = wk7Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4994b(ec0 ec0Var, String str) {
        Long lValueOf;
        Long l = ec0Var.f7450c;
        if (l != null) {
            lValueOf = Long.valueOf(((Number) this.f14314h.mo240b()).longValue() - l.longValue());
        } else {
            lValueOf = null;
        }
        if (!z14.m12812k(ec0Var.f7448a, str) || lValueOf == null) {
            return false;
        }
        long jLongValue = lValueOf.longValue();
        return 0 <= jLongValue && jLongValue < 120000;
    }

    /* JADX INFO: renamed from: c */
    public final void m4995c() {
        mg8 mg8Var = this.f14306F;
        mg8Var.m7181m(null, Long.valueOf(((Number) mg8Var.getValue()).longValue() + 1));
        this.f14331y = null;
        this.f14319m.m7180l(null);
        this.f14321o.m7180l(null);
        this.f14332z = null;
        this.f14302B.m7181m(null, co2.f4694i);
        this.f14304D = null;
        this.f14305E = 0L;
        this.f14324r.mo240b();
    }

    /* JADX INFO: renamed from: d */
    public final Object m4996d(String str, nn1 nn1Var) {
        this.f14329w = true;
        Object objM2782O = e65.m2782O(om5.f25906j, new hc0(this, str, null, (byte) 0), nn1Var);
        return objM2782O == ap1.f1423i ? objM2782O : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m4997e(y73 y73Var, pn1 pn1Var) throws Throwable {
        ic0 ic0Var;
        Throwable th;
        boolean z;
        if (pn1Var instanceof ic0) {
            ic0Var = (ic0) pn1Var;
            int i = ic0Var.f14208o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ic0Var.f14208o = i - Integer.MIN_VALUE;
            } else {
                ic0Var = new ic0(this, pn1Var);
            }
        } else {
            ic0Var = new ic0(this, pn1Var);
        }
        Object obj = ic0Var.f14206m;
        int i2 = ic0Var.f14208o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            boolean z2 = this.f14301A;
            this.f14301A = true;
            try {
                C0520o c0520o = new C0520o(this, y73Var, null, (byte) 15);
                ic0Var.f14205l = z2;
                ic0Var.f14208o = 1;
                Object objM9501P = s05.m9501P(2000L, c0520o, ic0Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM9501P == ap1Var) {
                    return ap1Var;
                }
                obj = objM9501P;
                z = z2;
            } catch (IOException unused) {
                z = z2;
            } catch (Throwable th2) {
                th = th2;
                z = z2;
                this.f14301A = z;
                throw th;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ic0Var.f14205l;
            try {
                yy4.m12769w(obj);
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
                this.f14301A = z;
                throw th;
            }
        }
        this.f14301A = z;
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (p000.fy4.m3733T(r8.f14308b, r10, r0) == r7) goto L28;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4998f(boolean r9, p000.nn1 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p000.kc0
            if (r0 == 0) goto L13
            r0 = r10
            kc0 r0 = (p000.kc0) r0
            int r1 = r0.f17587o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17587o = r1
            goto L18
        L13:
            kc0 r0 = new kc0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f17585m
            int r1 = r0.f17587o
            dc9 r2 = p000.dc9.f5870a
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            ap1 r7 = p000.ap1.f1423i
            if (r1 == 0) goto L42
            if (r1 == r6) goto L3c
            if (r1 == r5) goto L36
            if (r1 != r4) goto L30
            p000.yy4.m12769w(r10)
            goto L80
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            return r3
        L36:
            boolean r9 = r0.f17584l
            p000.yy4.m12769w(r10)
            goto L6b
        L3c:
            boolean r9 = r0.f17584l
            p000.yy4.m12769w(r10)
            goto L53
        L42:
            p000.yy4.m12769w(r10)
            if (r9 == 0) goto L53
            r0.f17584l = r9
            r0.f17587o = r6
            ih r10 = r8.f14312f
            java.lang.Object r10 = r10.m5101b(r3, r0)
            if (r10 == r7) goto L7f
        L53:
            r0.f17584l = r9
            r0.f17587o = r5
            vr7 r10 = r8.f14311e
            so1 r1 = r10.f37486a
            ep r5 = new ep
            r6 = 20
            r5.<init>(r10, r3, r6)
            java.lang.Object r10 = p000.e65.m2782O(r1, r5, r0)
            if (r10 == r7) goto L69
            r10 = r2
        L69:
            if (r10 == r7) goto L7f
        L6b:
            dc9 r10 = (p000.dc9) r10
            uo r10 = new uo
            r1 = 4
            r10.<init>(r9, r3, r1)
            r0.f17584l = r9
            r0.f17587o = r4
            gv1 r9 = r8.f14308b
            java.lang.Object r9 = p000.fy4.m3733T(r9, r10, r0)
            if (r9 != r7) goto L80
        L7f:
            return r7
        L80:
            r9 = 0
            r8.f14329w = r9
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m4998f(boolean, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[Catch: all -> 0x00e5, IOException -> 0x00e8, TRY_LEAVE, TryCatch #7 {IOException -> 0x00e8, all -> 0x00e5, blocks: (B:33:0x007b, B:36:0x0082, B:31:0x0071), top: B:64:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: g */
    public final Object m4999g(pn1 pn1Var) {
        lc0 lc0Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        rb0 rb0Var;
        rb0 rb0VarM9229a;
        Object objM4990I;
        xf5 xf5Var3;
        String str;
        C0316ih c0316ih;
        rb0 rb0Var2;
        String str2;
        if (pn1Var instanceof lc0) {
            lc0Var = (lc0) pn1Var;
            int i = lc0Var.f19525q;
            if ((i & Integer.MIN_VALUE) != 0) {
                lc0Var.f19525q = i - Integer.MIN_VALUE;
            } else {
                lc0Var = new lc0(this, pn1Var);
            }
        } else {
            lc0Var = new lc0(this, pn1Var);
        }
        Object obj = lc0Var.f19523o;
        int i2 = lc0Var.f19525q;
        mg8 mg8Var = this.f14327u;
        boolean z = false;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f14325s;
                lc0Var.f19520l = xf5Var;
                lc0Var.f19525q = 1;
                if (xf5Var.mo11012f(lc0Var) != obj2) {
                }
                return obj2;
            }
            if (i2 == 1) {
                xf5 xf5Var4 = lc0Var.f19520l;
                yy4.m12769w(obj);
                xf5Var = xf5Var4;
            } else {
                if (i2 == 2) {
                    xf5 xf5Var5 = lc0Var.f19520l;
                    try {
                        yy4.m12769w(obj);
                        xf5Var = xf5Var5;
                        rb0Var = this.f14331y;
                        if (rb0Var != null) {
                            rb0VarM9229a = rb0.m9229a(rb0Var, null, null, null, null, null, null, 0L, null, null, false, 7807);
                            lc0Var.f19520l = xf5Var;
                            lc0Var.f19521m = rb0VarM9229a;
                            lc0Var.f19525q = 3;
                            objM4990I = m4990I(rb0VarM9229a, lc0Var);
                            if (objM4990I != obj2) {
                                xf5Var3 = xf5Var;
                                obj = objM4990I;
                                str = (String) obj;
                                c0316ih = this.f14312f;
                                lc0Var.f19520l = xf5Var3;
                                lc0Var.f19521m = rb0VarM9229a;
                                lc0Var.f19522n = str;
                                lc0Var.f19525q = 4;
                                if (c0316ih.m5101b(rb0VarM9229a, lc0Var) != obj2) {
                                    rb0Var2 = rb0VarM9229a;
                                    xf5Var2 = xf5Var3;
                                    str2 = str;
                                    this.f14331y = rb0Var2;
                                    this.f14332z = null;
                                    this.f14319m.m7180l(rb0Var2.f30247a);
                                    this.f14321o.m7181m(null, new t07(m5005n(), rb0Var2.f30252f, str2));
                                    mg8Var.m7180l(null);
                                    z = true;
                                }
                            }
                            return obj2;
                        }
                        xf5Var2 = xf5Var;
                    } catch (IOException unused) {
                        xf5Var2 = xf5Var5;
                        mg8Var.m7180l(jd4.m5641b(mc4.f21964y1, new Object[0]));
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2 = xf5Var5;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    xf5Var2.mo11013g(null);
                    return boolValueOf;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = lc0Var.f19522n;
                    rb0Var2 = lc0Var.f19521m;
                    xf5Var2 = lc0Var.f19520l;
                    try {
                        try {
                            yy4.m12769w(obj);
                            this.f14331y = rb0Var2;
                            this.f14332z = null;
                            this.f14319m.m7180l(rb0Var2.f30247a);
                            this.f14321o.m7181m(null, new t07(m5005n(), rb0Var2.f30252f, str2));
                            mg8Var.m7180l(null);
                            z = true;
                        } catch (Throwable th2) {
                            th = th2;
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                    } catch (IOException unused2) {
                        mg8Var.m7180l(jd4.m5641b(mc4.f21964y1, new Object[0]));
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    xf5Var2.mo11013g(null);
                    return boolValueOf2;
                }
                rb0VarM9229a = lc0Var.f19521m;
                xf5Var3 = lc0Var.f19520l;
                try {
                    yy4.m12769w(obj);
                    str = (String) obj;
                    c0316ih = this.f14312f;
                    lc0Var.f19520l = xf5Var3;
                    lc0Var.f19521m = rb0VarM9229a;
                    lc0Var.f19522n = str;
                    lc0Var.f19525q = 4;
                    if (c0316ih.m5101b(rb0VarM9229a, lc0Var) != obj2) {
                        rb0Var2 = rb0VarM9229a;
                        xf5Var2 = xf5Var3;
                        str2 = str;
                        this.f14331y = rb0Var2;
                        this.f14332z = null;
                        this.f14319m.m7180l(rb0Var2.f30247a);
                        this.f14321o.m7181m(null, new t07(m5005n(), rb0Var2.f30252f, str2));
                        mg8Var.m7180l(null);
                        z = true;
                        Boolean boolValueOf3 = Boolean.valueOf(z);
                        xf5Var2.mo11013g(null);
                        return boolValueOf3;
                    }
                    return obj2;
                } catch (IOException unused3) {
                    xf5Var2 = xf5Var3;
                    mg8Var.m7180l(jd4.m5641b(mc4.f21964y1, new Object[0]));
                } catch (Throwable th3) {
                    th = th3;
                    xf5Var2 = xf5Var3;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            lc0Var.f19520l = xf5Var;
            lc0Var.f19525q = 2;
            if (m4982A(lc0Var) != obj2) {
                rb0Var = this.f14331y;
                if (rb0Var != null) {
                    xf5Var2 = xf5Var;
                } else {
                    rb0VarM9229a = rb0.m9229a(rb0Var, null, null, null, null, null, null, 0L, null, null, false, 7807);
                    lc0Var.f19520l = xf5Var;
                    lc0Var.f19521m = rb0VarM9229a;
                    lc0Var.f19525q = 3;
                    objM4990I = m4990I(rb0VarM9229a, lc0Var);
                    if (objM4990I != obj2) {
                        xf5Var3 = xf5Var;
                        obj = objM4990I;
                        str = (String) obj;
                        c0316ih = this.f14312f;
                        lc0Var.f19520l = xf5Var3;
                        lc0Var.f19521m = rb0VarM9229a;
                        lc0Var.f19522n = str;
                        lc0Var.f19525q = 4;
                        if (c0316ih.m5101b(rb0VarM9229a, lc0Var) != obj2) {
                            rb0Var2 = rb0VarM9229a;
                            xf5Var2 = xf5Var3;
                            str2 = str;
                            this.f14331y = rb0Var2;
                            this.f14332z = null;
                            this.f14319m.m7180l(rb0Var2.f30247a);
                            this.f14321o.m7181m(null, new t07(m5005n(), rb0Var2.f30252f, str2));
                            mg8Var.m7180l(null);
                            z = true;
                        }
                    }
                }
                Boolean boolValueOf4 = Boolean.valueOf(z);
                xf5Var2.mo11013g(null);
                return boolValueOf4;
            }
            return obj2;
        } catch (IOException unused4) {
            xf5Var2 = xf5Var;
            mg8Var.m7180l(jd4.m5641b(mc4.f21964y1, new Object[0]));
        } catch (Throwable th4) {
            th = th4;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r2 == null) goto L28;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5000h(p000.t07 r11, p000.nn1 r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.mc0
            if (r0 == 0) goto L13
            r0 = r12
            mc0 r0 = (p000.mc0) r0
            int r1 = r0.f21194o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21194o = r1
            goto L18
        L13:
            mc0 r0 = new mc0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f21192m
            int r1 = r0.f21194o
            r2 = 0
            se7 r3 = r10.f14322p
            sk5 r4 = p000.sk5.f32500i
            r5 = 1
            if (r1 == 0) goto L32
            if (r1 != r5) goto L2c
            t07 r11 = r0.f21191l
            p000.yy4.m12769w(r12)
            goto L6d
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r10)
            return r2
        L32:
            p000.yy4.m12769w(r12)
            mg8 r12 = r3.f32186i
            java.lang.Object r12 = r12.getValue()
            boolean r12 = p000.z14.m12812k(r12, r11)
            if (r12 == 0) goto L8d
            long r6 = r10.m5005n()
            long r8 = r11.f33185b
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 != 0) goto L8d
            rb0 r12 = r10.f14331y
            if (r12 == 0) goto L60
            n52 r12 = r12.f30258l
            if (r12 == 0) goto L60
            java.lang.String r12 = r12.f23253b
            if (r12 == 0) goto L60
            boolean r1 = p000.nl8.m7654p0(r12)
            if (r1 != 0) goto L5e
            r2 = r12
        L5e:
            if (r2 != 0) goto L70
        L60:
            r0.f21191l = r11
            r0.f21194o = r5
            java.lang.Object r12 = r10.m5002k(r0)
            ap1 r0 = p000.ap1.f1423i
            if (r12 != r0) goto L6d
            return r0
        L6d:
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
        L70:
            mg8 r12 = r3.f32186i
            java.lang.Object r12 = r12.getValue()
            boolean r12 = p000.z14.m12812k(r12, r11)
            if (r12 == 0) goto L87
            long r0 = r10.m5005n()
            long r10 = r11.f33185b
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 != 0) goto L87
            return r2
        L87:
            kd0 r10 = new kd0
            r10.<init>(r4)
            throw r10
        L8d:
            kd0 r10 = new kd0
            r10.<init>(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m5000h(t07, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197 A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x019d A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_LEAVE, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ab A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b1 A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b9 A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_LEAVE, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01bf A[Catch: all -> 0x0425, IOException -> 0x0428, TRY_ENTER, TRY_LEAVE, TryCatch #28 {IOException -> 0x0428, all -> 0x0425, blocks: (B:95:0x0182, B:179:0x026e, B:118:0x01bf, B:102:0x018f), top: B:314:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c7 A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x01d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ec A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01fd A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0200  */
    /* JADX WARN: Code duplicated, block: B:146:0x0203 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0215  */
    /* JADX WARN: Code duplicated, block: B:155:0x0219 A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0243 A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x026b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0274  */
    /* JADX WARN: Code duplicated, block: B:185:0x0284  */
    /* JADX WARN: Code duplicated, block: B:186:0x0287  */
    /* JADX WARN: Code duplicated, block: B:188:0x028a A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x029a A[Catch: all -> 0x0321, IOException -> 0x0325, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:193:0x02af  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x02ee A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TRY_LEAVE, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:215:0x02fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x02fc A[Catch: all -> 0x0321, IOException -> 0x0325, TRY_ENTER, TryCatch #29 {IOException -> 0x0325, all -> 0x0321, blocks: (B:98:0x0188, B:106:0x019d, B:111:0x01ab, B:113:0x01b1, B:116:0x01b9, B:121:0x01c7, B:130:0x01e0, B:135:0x01ec, B:143:0x01fd, B:147:0x0205, B:149:0x020b, B:155:0x0219, B:157:0x021f, B:159:0x0227, B:161:0x022b, B:165:0x0236, B:167:0x023a, B:172:0x0247, B:171:0x0243, B:183:0x0276, B:188:0x028a, B:190:0x029a, B:194:0x02b3, B:197:0x02b9, B:200:0x02c3, B:209:0x02ee, B:216:0x02fc, B:220:0x0304, B:222:0x0309, B:224:0x030d, B:123:0x01d0, B:104:0x0197), top: B:313:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:219:0x0302 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x032a A[Catch: all -> 0x03c5, IOException -> 0x03ca, TRY_ENTER, TRY_LEAVE, TryCatch #23 {IOException -> 0x03ca, all -> 0x03c5, blocks: (B:213:0x02f4, B:232:0x032a), top: B:324:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0372  */
    /* JADX WARN: Code duplicated, block: B:240:0x037e A[Catch: all -> 0x0397, IOException -> 0x039c, TryCatch #20 {IOException -> 0x039c, all -> 0x0397, blocks: (B:238:0x0374, B:240:0x037e, B:242:0x0382), top: B:330:0x0374 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0382 A[Catch: all -> 0x0397, IOException -> 0x039c, TRY_LEAVE, TryCatch #20 {IOException -> 0x039c, all -> 0x0397, blocks: (B:238:0x0374, B:240:0x037e, B:242:0x0382), top: B:330:0x0374 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x038b  */
    /* JADX WARN: Code duplicated, block: B:246:0x0392  */
    /* JADX WARN: Code duplicated, block: B:248:0x0396 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:260:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:268:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:274:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:277:0x0412 A[PHI: r0 r4
  0x0412: PHI (r0v66 java.lang.Object) = (r0v64 java.lang.Object), (r0v69 java.lang.Object) binds: [B:276:0x0410, B:247:0x0394] A[DONT_GENERATE, DONT_INLINE]
  0x0412: PHI (r4v37 xf5) = (r4v35 xf5), (r4v40 xf5) binds: [B:276:0x0410, B:247:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:298:0x0450  */
    /* JADX WARN: Code duplicated, block: B:301:0x0457  */
    /* JADX WARN: Code duplicated, block: B:324:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0 A[Catch: all -> 0x015a, IOException -> 0x015f, TRY_ENTER, TRY_LEAVE, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7 A[Catch: all -> 0x042f, IOException -> 0x0433, TRY_ENTER, TRY_LEAVE, TryCatch #27 {IOException -> 0x0433, all -> 0x042f, blocks: (B:48:0x00e0, B:53:0x00f7, B:89:0x0163, B:92:0x0170, B:57:0x00ff), top: B:316:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010e A[Catch: all -> 0x015a, IOException -> 0x015f, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x0117 A[Catch: all -> 0x015a, IOException -> 0x015f, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:66:0x011d A[Catch: all -> 0x015a, IOException -> 0x015f, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0124 A[Catch: all -> 0x015a, IOException -> 0x015f, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150 A[Catch: all -> 0x015a, IOException -> 0x015f, TRY_LEAVE, TryCatch #17 {IOException -> 0x015f, all -> 0x015a, blocks: (B:51:0x00f0, B:55:0x00fb, B:62:0x010e, B:64:0x0117, B:66:0x011d, B:67:0x0124, B:70:0x012c, B:77:0x0144, B:82:0x0150, B:72:0x0135, B:59:0x0107), top: B:335:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0163 A[Catch: all -> 0x042f, IOException -> 0x0433, TRY_ENTER, TRY_LEAVE, TryCatch #27 {IOException -> 0x0433, all -> 0x042f, blocks: (B:48:0x00e0, B:53:0x00f7, B:89:0x0163, B:92:0x0170, B:57:0x00ff), top: B:316:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x017b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0186  */
    /* JADX INFO: renamed from: i */
    public final Object m5001i(String str, boolean z, nn1 nn1Var) throws Throwable {
        nc0 nc0Var;
        xf5 xf5Var;
        boolean z2;
        boolean z3;
        Object obj;
        long jLongValue;
        String str2;
        boolean z4;
        long j;
        boolean z5;
        rb0 rb0Var;
        String str3;
        boolean z6;
        String str4;
        boolean z7;
        boolean z8;
        Object pq7Var;
        Object obj2;
        String str5;
        long j2;
        boolean z9;
        long j3;
        rb0 rb0Var2;
        Object objM5003l;
        boolean z10;
        boolean z11;
        ec0 ec0Var;
        gc0 gc0Var;
        w73 w73Var;
        w73 w73Var2;
        sk5 sk5Var;
        boolean z12;
        String str6;
        boolean z13;
        ec0 ec0Var2;
        xf5 xf5Var2;
        long j4;
        Long l;
        boolean z14;
        String strM5641b;
        gc0 gc0Var2;
        qq7 qq7Var;
        boolean z15;
        boolean z16;
        qq7 qq7VarM4985D;
        boolean z17;
        Object nq7Var;
        if (nn1Var instanceof nc0) {
            nc0Var = (nc0) nn1Var;
            int i = nc0Var.f23558u;
            if ((i & Integer.MIN_VALUE) != 0) {
                nc0Var.f23558u = i - Integer.MIN_VALUE;
            } else {
                nc0Var = new nc0(this, nn1Var);
            }
        } else {
            nc0Var = new nc0(this, nn1Var);
        }
        nc0 nc0Var2 = nc0Var;
        Object objM866C = nc0Var2.f23556s;
        int i2 = nc0Var2.f23558u;
        mg8 mg8Var = this.f14303C;
        mg8 mg8Var2 = this.f14319m;
        sk5 sk5Var2 = sk5.f32500i;
        xf5 xf5Var3 = this.f14325s;
        Object obj3 = ap1.f1423i;
        try {
            switch (i2) {
                case 0:
                    obj = obj3;
                    yy4.m12769w(objM866C);
                    if (this.f14301A) {
                        String strM5003l = (String) mg8Var2.getValue();
                        if (strM5003l == null) {
                            strM5003l = m5003l();
                        }
                        return new pq7(strM5003l);
                    }
                    long jM5005n = m5005n();
                    jLongValue = ((Number) mg8Var.getValue()).longValue();
                    str2 = str;
                    nc0Var2.f23549l = str2;
                    z4 = z;
                    nc0Var2.f23551n = z4;
                    nc0Var2.f23552o = jM5005n;
                    nc0Var2.f23553p = jLongValue;
                    nc0Var2.f23558u = 1;
                    if (xf5Var3.mo11012f(nc0Var2) != obj) {
                        j = jM5005n;
                        try {
                            qo1 qo1Var = nc0Var2.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            try {
                                if (j != m5005n()) {
                                    pq7Var = new nq7(sk5Var2);
                                    obj2 = null;
                                } else {
                                    rb0Var = this.f14331y;
                                    if ((rb0Var != null || (strM5003l = rb0Var.f30247a) == null) && (strM5003l = (String) mg8Var2.getValue()) == null) {
                                    }
                                    str3 = strM5003l;
                                    if (str3 == null) {
                                        obj2 = null;
                                        pq7Var = new pq7(null);
                                    } else {
                                        if (str2 == null) {
                                            if (z4 && str2 == null && (rb0Var == null || !m4988G(rb0Var))) {
                                                z6 = false;
                                            } else {
                                                z6 = true;
                                            }
                                            if (z6) {
                                                nc0Var2.f23549l = str2;
                                                nc0Var2.f23550m = str3;
                                                nc0Var2.f23551n = z4;
                                                nc0Var2.f23552o = j;
                                                nc0Var2.f23553p = jLongValue;
                                                try {
                                                    nc0Var2.f23554q = true;
                                                    nc0Var2.f23555r = z6;
                                                    nc0Var2.f23558u = 2;
                                                    if (m4982A(nc0Var2) != obj) {
                                                        str4 = str2;
                                                        z7 = z4;
                                                        z8 = z6;
                                                        z5 = true;
                                                        str5 = str3;
                                                        j2 = j;
                                                        z9 = z7;
                                                        j3 = jLongValue;
                                                        try {
                                                            rb0Var2 = this.f14331y;
                                                            if (rb0Var2 != null) {
                                                                try {
                                                                    objM5003l = rb0Var2.f30247a;
                                                                    if (objM5003l == null) {
                                                                    }
                                                                    if (objM5003l == null) {
                                                                        pq7 pq7Var2 = new pq7(null);
                                                                        if (z5) {
                                                                            xf5Var3.mo11013g(null);
                                                                        }
                                                                        return pq7Var2;
                                                                    }
                                                                    if (str4 == null) {
                                                                        if (!z14.m12812k(str5, objM5003l)) {
                                                                            if (rb0Var2 != null || !m4988G(rb0Var2)) {
                                                                                objM866C = new pq7(objM5003l);
                                                                                if (!z5) {
                                                                                    return objM866C;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z9 && str4 == null && (rb0Var2 == null || !m4988G(rb0Var2))) {
                                                                            z10 = false;
                                                                        } else {
                                                                            z10 = true;
                                                                        }
                                                                        if (!z10) {
                                                                            if (z9 && str4 == null) {
                                                                                z11 = true;
                                                                            } else {
                                                                                z11 = false;
                                                                            }
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var = null;
                                                                            }
                                                                            if (rb0Var2 != null || ec0Var == null || m4978a(rb0Var2, ec0Var)) {
                                                                                if (rb0Var2 != null) {
                                                                                    String str7 = rb0Var2.f30252f;
                                                                                    if (ec0Var == null && !m4976L(rb0Var2, ec0Var) && !m4994b(ec0Var, rb0Var2.f30249c)) {
                                                                                        gc0 gc0Var3 = this.f14304D;
                                                                                        if (gc0Var3 == null) {
                                                                                            qq7VarM4985D = m4985D(rb0Var2, ec0Var);
                                                                                        } else {
                                                                                            if (!z14.m12812k(gc0Var3.f10838a, str7)) {
                                                                                                gc0Var3 = null;
                                                                                            }
                                                                                            if (gc0Var3 == null || (qq7VarM4985D = gc0Var3.f10839b) == null) {
                                                                                                qq7VarM4985D = m4985D(rb0Var2, ec0Var);
                                                                                            } else {
                                                                                                if (!m4980p(qq7VarM4985D)) {
                                                                                                    qq7VarM4985D = null;
                                                                                                }
                                                                                                if (qq7VarM4985D == null) {
                                                                                                    qq7VarM4985D = m4985D(rb0Var2, ec0Var);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        this.f14304D = new gc0(str7, qq7VarM4985D);
                                                                                        nc0Var2.f23549l = null;
                                                                                        nc0Var2.f23550m = null;
                                                                                        nc0Var2.f23551n = z9;
                                                                                        nc0Var2.f23552o = j2;
                                                                                        nc0Var2.f23553p = j3;
                                                                                        nc0Var2.f23554q = z5;
                                                                                        nc0Var2.f23555r = z8;
                                                                                        nc0Var2.f23558u = 3;
                                                                                        objM866C = m4989H(qq7VarM4985D, rb0Var2, z11, nc0Var2);
                                                                                        obj = obj;
                                                                                        if (objM866C != obj) {
                                                                                            z17 = z5;
                                                                                            if (!z17) {
                                                                                                return objM866C;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                obj = obj;
                                                                                gc0Var = this.f14304D;
                                                                                w73Var = this.f14314h;
                                                                                if (gc0Var != null) {
                                                                                    w73Var2 = w73Var;
                                                                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                                        gc0Var2 = gc0Var;
                                                                                    } else {
                                                                                        gc0Var2 = null;
                                                                                    }
                                                                                    if (gc0Var2 != null) {
                                                                                        qq7Var = gc0Var2.f10839b;
                                                                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                                            sk5Var = sk5Var2;
                                                                                            z15 = z8;
                                                                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                                            }
                                                                                            z12 = z15;
                                                                                        } else {
                                                                                            sk5Var = sk5Var2;
                                                                                            z15 = z8;
                                                                                        }
                                                                                        if ((qq7Var instanceof pq7) || rb0Var2 == null || !m4988G(rb0Var2)) {
                                                                                            nc0Var2.f23549l = null;
                                                                                            nc0Var2.f23550m = null;
                                                                                            nc0Var2.f23551n = z9;
                                                                                            nc0Var2.f23552o = j2;
                                                                                            nc0Var2.f23553p = j3;
                                                                                            nc0Var2.f23554q = z5;
                                                                                            nc0Var2.f23555r = z15;
                                                                                            nc0Var2.f23558u = 4;
                                                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                                            if (objM866C != obj) {
                                                                                                z16 = z5;
                                                                                                if (z16) {
                                                                                                }
                                                                                                return objM866C;
                                                                                            }
                                                                                        } else {
                                                                                            z12 = z15;
                                                                                        }
                                                                                    }
                                                                                    if (rb0Var2 != null) {
                                                                                        str6 = rb0Var2.f30249c;
                                                                                    } else {
                                                                                        str6 = null;
                                                                                    }
                                                                                    if (str6 == null) {
                                                                                        try {
                                                                                            if (nl8.m7654p0(str6)) {
                                                                                                z14 = z5;
                                                                                                xf5Var = xf5Var3;
                                                                                                try {
                                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                                    nc0Var2.f23549l = null;
                                                                                                    nc0Var2.f23550m = null;
                                                                                                    nc0Var2.f23551n = z9;
                                                                                                    nc0Var2.f23552o = j2;
                                                                                                    nc0Var2.f23553p = j3;
                                                                                                    z5 = z14;
                                                                                                    try {
                                                                                                        nc0Var2.f23554q = z5;
                                                                                                        nc0Var2.f23555r = z12;
                                                                                                        nc0Var2.f23558u = 5;
                                                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                                            z2 = z5;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                                                    if (z2) {
                                                                                                                        xf5Var.mo11013g(null);
                                                                                                                    }
                                                                                                                } catch (Throwable th) {
                                                                                                                    th = th;
                                                                                                                    z3 = z2;
                                                                                                                    if (z3) {
                                                                                                                        xf5Var.mo11013g(null);
                                                                                                                    }
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } catch (IOException unused) {
                                                                                                                nq7 nq7Var2 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                                                                                if (z2) {
                                                                                                                    xf5Var.mo11013g(null);
                                                                                                                }
                                                                                                                return nq7Var2;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (IOException unused2) {
                                                                                                        z2 = z5;
                                                                                                    } catch (Throwable th2) {
                                                                                                        th = th2;
                                                                                                        z3 = z5;
                                                                                                        if (z3) {
                                                                                                            xf5Var.mo11013g(null);
                                                                                                        }
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (IOException unused3) {
                                                                                                    z5 = z14;
                                                                                                } catch (Throwable th3) {
                                                                                                    th = th3;
                                                                                                    z5 = z14;
                                                                                                }
                                                                                            } else {
                                                                                                if (rb0Var2 != null) {
                                                                                                    ec0Var2 = rb0Var2.f30253g;
                                                                                                } else {
                                                                                                    ec0Var2 = null;
                                                                                                }
                                                                                                if (ec0Var2 != null && rb0Var2 != null && !rb0Var2.f30259m && (l = rb0Var2.f30250d) != null && l.longValue() <= ((Number) w73Var2.mo240b()).longValue()) {
                                                                                                    z14 = z5;
                                                                                                    xf5Var = xf5Var3;
                                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                                    nc0Var2.f23549l = null;
                                                                                                    nc0Var2.f23550m = null;
                                                                                                    nc0Var2.f23551n = z9;
                                                                                                    nc0Var2.f23552o = j2;
                                                                                                    nc0Var2.f23553p = j3;
                                                                                                    z5 = z14;
                                                                                                    nc0Var2.f23554q = z5;
                                                                                                    nc0Var2.f23555r = z12;
                                                                                                    nc0Var2.f23558u = 5;
                                                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                                        z2 = z5;
                                                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                                        if (z2) {
                                                                                                            xf5Var.mo11013g(null);
                                                                                                        }
                                                                                                    }
                                                                                                } else if (rb0Var2 == null) {
                                                                                                    xf5Var2 = xf5Var3;
                                                                                                    z13 = z5;
                                                                                                    try {
                                                                                                        z22 z22VarM2788l = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                                                        try {
                                                                                                            z22VarM2788l.mo878S(new fc0(this, (byte) 0));
                                                                                                            z22VarM2788l.start();
                                                                                                            nc0Var2.f23549l = null;
                                                                                                            nc0Var2.f23550m = null;
                                                                                                            nc0Var2.f23551n = z9;
                                                                                                            nc0Var2.f23552o = j2;
                                                                                                            nc0Var2.f23553p = j3;
                                                                                                            nc0Var2.f23554q = false;
                                                                                                            nc0Var2.f23555r = z12;
                                                                                                            nc0Var2.f23558u = 6;
                                                                                                            objM866C = z22VarM2788l.m866C(nc0Var2);
                                                                                                            if (objM866C != obj) {
                                                                                                                j4 = j2;
                                                                                                                z2 = false;
                                                                                                                try {
                                                                                                                    nq7Var = (qq7) objM866C;
                                                                                                                    if (j4 == m5005n()) {
                                                                                                                        if (!(nq7Var instanceof nq7)) {
                                                                                                                            nq7Var = new nq7(sk5Var);
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (z2) {
                                                                                                                            xf5Var2.mo11013g(null);
                                                                                                                        }
                                                                                                                        return nq7Var;
                                                                                                                    }
                                                                                                                    xf5Var = xf5Var2;
                                                                                                                    if (!z2) {
                                                                                                                        return nq7Var;
                                                                                                                    }
                                                                                                                    xf5Var.mo11013g(null);
                                                                                                                } catch (IOException unused4) {
                                                                                                                    xf5Var = xf5Var2;
                                                                                                                } catch (Throwable th4) {
                                                                                                                    th = th4;
                                                                                                                    xf5Var = xf5Var2;
                                                                                                                    z3 = z2;
                                                                                                                    if (z3) {
                                                                                                                        xf5Var.mo11013g(null);
                                                                                                                    }
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (IOException unused5) {
                                                                                                            xf5Var = xf5Var2;
                                                                                                            z2 = false;
                                                                                                        } catch (Throwable th5) {
                                                                                                            th = th5;
                                                                                                            xf5Var = xf5Var2;
                                                                                                            z3 = false;
                                                                                                            if (z3) {
                                                                                                                xf5Var.mo11013g(null);
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (IOException unused6) {
                                                                                                        xf5Var = xf5Var2;
                                                                                                        z2 = z13;
                                                                                                    } catch (Throwable th6) {
                                                                                                        th = th6;
                                                                                                        xf5Var = xf5Var2;
                                                                                                        z3 = z13;
                                                                                                        if (z3) {
                                                                                                            xf5Var.mo11013g(null);
                                                                                                        }
                                                                                                        throw th;
                                                                                                    }
                                                                                                } else {
                                                                                                    z13 = z5;
                                                                                                    xf5Var = xf5Var3;
                                                                                                    try {
                                                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                                                    } catch (IOException unused7) {
                                                                                                    } catch (Throwable th7) {
                                                                                                        th = th7;
                                                                                                        z3 = z13;
                                                                                                        if (z3) {
                                                                                                            xf5Var.mo11013g(null);
                                                                                                        }
                                                                                                        throw th;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } catch (IOException unused8) {
                                                                                            z13 = z5;
                                                                                            xf5Var = xf5Var3;
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            z13 = z5;
                                                                                            xf5Var = xf5Var3;
                                                                                        }
                                                                                    } else {
                                                                                        z14 = z5;
                                                                                        xf5Var = xf5Var3;
                                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                        nc0Var2.f23549l = null;
                                                                                        nc0Var2.f23550m = null;
                                                                                        nc0Var2.f23551n = z9;
                                                                                        nc0Var2.f23552o = j2;
                                                                                        nc0Var2.f23553p = j3;
                                                                                        z5 = z14;
                                                                                        nc0Var2.f23554q = z5;
                                                                                        nc0Var2.f23555r = z12;
                                                                                        nc0Var2.f23558u = 5;
                                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                            z2 = z5;
                                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                            if (z2) {
                                                                                                xf5Var.mo11013g(null);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    return nq7Var;
                                                                                }
                                                                                w73Var2 = w73Var;
                                                                                sk5Var = sk5Var2;
                                                                                z12 = z8;
                                                                                if (rb0Var2 != null) {
                                                                                    str6 = rb0Var2.f30249c;
                                                                                } else {
                                                                                    str6 = null;
                                                                                }
                                                                                if (str6 == null) {
                                                                                    z14 = z5;
                                                                                    xf5Var = xf5Var3;
                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    z5 = z14;
                                                                                    nc0Var2.f23554q = z5;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 5;
                                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                        z2 = z5;
                                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                        if (z2) {
                                                                                            xf5Var.mo11013g(null);
                                                                                        }
                                                                                    }
                                                                                } else if (nl8.m7654p0(str6)) {
                                                                                    z14 = z5;
                                                                                    xf5Var = xf5Var3;
                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    z5 = z14;
                                                                                    nc0Var2.f23554q = z5;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 5;
                                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                        z2 = z5;
                                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                        if (z2) {
                                                                                            xf5Var.mo11013g(null);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (rb0Var2 != null) {
                                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                                    } else {
                                                                                        ec0Var2 = null;
                                                                                    }
                                                                                    if (ec0Var2 != null) {
                                                                                    }
                                                                                    if (rb0Var2 == null) {
                                                                                        z13 = z5;
                                                                                        xf5Var = xf5Var3;
                                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                                    }
                                                                                    xf5Var2 = xf5Var3;
                                                                                    z13 = z5;
                                                                                    z22 z22VarM2788l2 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                                    z22VarM2788l2.mo878S(new fc0(this, (byte) 0));
                                                                                    z22VarM2788l2.start();
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    nc0Var2.f23554q = false;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 6;
                                                                                    objM866C = z22VarM2788l2.m866C(nc0Var2);
                                                                                    if (objM866C != obj) {
                                                                                        j4 = j2;
                                                                                        z2 = false;
                                                                                        nq7Var = (qq7) objM866C;
                                                                                        if (j4 == m5005n()) {
                                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                                nq7Var = new nq7(sk5Var);
                                                                                                break;
                                                                                            }
                                                                                            if (z2) {
                                                                                                xf5Var2.mo11013g(null);
                                                                                            }
                                                                                            return nq7Var;
                                                                                        }
                                                                                        xf5Var = xf5Var2;
                                                                                        if (!z2) {
                                                                                            return nq7Var;
                                                                                        }
                                                                                        xf5Var.mo11013g(null);
                                                                                    }
                                                                                }
                                                                                return nq7Var;
                                                                            }
                                                                            objM866C = new nq7(sk5Var2);
                                                                            if (!z5) {
                                                                                return objM866C;
                                                                            }
                                                                        } else {
                                                                            objM866C = new pq7(objM5003l);
                                                                            if (!z5) {
                                                                                return objM866C;
                                                                            }
                                                                        }
                                                                    } else if (!m5012w(str4)) {
                                                                        objM866C = new nq7(sk5Var2);
                                                                        if (!z5) {
                                                                            return objM866C;
                                                                        }
                                                                    } else if (str4.equals(objM5003l)) {
                                                                        if (!z14.m12812k(str5, objM5003l)) {
                                                                            if (rb0Var2 != null) {
                                                                            }
                                                                            objM866C = new pq7(objM5003l);
                                                                            if (!z5) {
                                                                                return objM866C;
                                                                            }
                                                                        }
                                                                        if (z9) {
                                                                            z10 = true;
                                                                        } else {
                                                                            z10 = true;
                                                                        }
                                                                        if (!z10) {
                                                                            if (z9) {
                                                                                z11 = false;
                                                                            } else {
                                                                                z11 = false;
                                                                            }
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var = null;
                                                                            }
                                                                            if (rb0Var2 != null) {
                                                                            }
                                                                            if (rb0Var2 != null) {
                                                                                String str8 = rb0Var2.f30252f;
                                                                                if (ec0Var == null) {
                                                                                }
                                                                            }
                                                                            obj = obj;
                                                                            gc0Var = this.f14304D;
                                                                            w73Var = this.f14314h;
                                                                            if (gc0Var != null) {
                                                                                w73Var2 = w73Var;
                                                                                if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                                    gc0Var2 = gc0Var;
                                                                                } else {
                                                                                    gc0Var2 = null;
                                                                                }
                                                                                if (gc0Var2 != null) {
                                                                                    qq7Var = gc0Var2.f10839b;
                                                                                    if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                                        sk5Var = sk5Var2;
                                                                                        z15 = z8;
                                                                                        if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                                        }
                                                                                        z12 = z15;
                                                                                    } else {
                                                                                        sk5Var = sk5Var2;
                                                                                        z15 = z8;
                                                                                    }
                                                                                    if (qq7Var instanceof pq7) {
                                                                                    }
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    nc0Var2.f23554q = z5;
                                                                                    nc0Var2.f23555r = z15;
                                                                                    nc0Var2.f23558u = 4;
                                                                                    objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                                    if (objM866C != obj) {
                                                                                        z16 = z5;
                                                                                        if (z16) {
                                                                                        }
                                                                                        return objM866C;
                                                                                    }
                                                                                }
                                                                                if (rb0Var2 != null) {
                                                                                    str6 = rb0Var2.f30249c;
                                                                                } else {
                                                                                    str6 = null;
                                                                                }
                                                                                if (str6 == null) {
                                                                                    z14 = z5;
                                                                                    xf5Var = xf5Var3;
                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    z5 = z14;
                                                                                    nc0Var2.f23554q = z5;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 5;
                                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                        z2 = z5;
                                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                        if (z2) {
                                                                                            xf5Var.mo11013g(null);
                                                                                        }
                                                                                    }
                                                                                } else if (nl8.m7654p0(str6)) {
                                                                                    z14 = z5;
                                                                                    xf5Var = xf5Var3;
                                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    z5 = z14;
                                                                                    nc0Var2.f23554q = z5;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 5;
                                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                        z2 = z5;
                                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                        if (z2) {
                                                                                            xf5Var.mo11013g(null);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (rb0Var2 != null) {
                                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                                    } else {
                                                                                        ec0Var2 = null;
                                                                                    }
                                                                                    if (ec0Var2 != null) {
                                                                                    }
                                                                                    if (rb0Var2 == null) {
                                                                                        z13 = z5;
                                                                                        xf5Var = xf5Var3;
                                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                                    }
                                                                                    xf5Var2 = xf5Var3;
                                                                                    z13 = z5;
                                                                                    z22 z22VarM2788l3 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                                    z22VarM2788l3.mo878S(new fc0(this, (byte) 0));
                                                                                    z22VarM2788l3.start();
                                                                                    nc0Var2.f23549l = null;
                                                                                    nc0Var2.f23550m = null;
                                                                                    nc0Var2.f23551n = z9;
                                                                                    nc0Var2.f23552o = j2;
                                                                                    nc0Var2.f23553p = j3;
                                                                                    nc0Var2.f23554q = false;
                                                                                    nc0Var2.f23555r = z12;
                                                                                    nc0Var2.f23558u = 6;
                                                                                    objM866C = z22VarM2788l3.m866C(nc0Var2);
                                                                                    if (objM866C != obj) {
                                                                                        j4 = j2;
                                                                                        z2 = false;
                                                                                        nq7Var = (qq7) objM866C;
                                                                                        if (j4 == m5005n()) {
                                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                                nq7Var = new nq7(sk5Var);
                                                                                                break;
                                                                                            }
                                                                                            if (z2) {
                                                                                                xf5Var2.mo11013g(null);
                                                                                            }
                                                                                            return nq7Var;
                                                                                        }
                                                                                        xf5Var = xf5Var2;
                                                                                        if (!z2) {
                                                                                            return nq7Var;
                                                                                        }
                                                                                        xf5Var.mo11013g(null);
                                                                                    }
                                                                                }
                                                                                return nq7Var;
                                                                            }
                                                                            w73Var2 = w73Var;
                                                                            sk5Var = sk5Var2;
                                                                            z12 = z8;
                                                                            if (rb0Var2 != null) {
                                                                                str6 = rb0Var2.f30249c;
                                                                            } else {
                                                                                str6 = null;
                                                                            }
                                                                            if (str6 == null) {
                                                                                z14 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                nc0Var2.f23549l = null;
                                                                                nc0Var2.f23550m = null;
                                                                                nc0Var2.f23551n = z9;
                                                                                nc0Var2.f23552o = j2;
                                                                                nc0Var2.f23553p = j3;
                                                                                z5 = z14;
                                                                                nc0Var2.f23554q = z5;
                                                                                nc0Var2.f23555r = z12;
                                                                                nc0Var2.f23558u = 5;
                                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                    z2 = z5;
                                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                    if (z2) {
                                                                                        xf5Var.mo11013g(null);
                                                                                    }
                                                                                }
                                                                            } else if (nl8.m7654p0(str6)) {
                                                                                z14 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                                nc0Var2.f23549l = null;
                                                                                nc0Var2.f23550m = null;
                                                                                nc0Var2.f23551n = z9;
                                                                                nc0Var2.f23552o = j2;
                                                                                nc0Var2.f23553p = j3;
                                                                                z5 = z14;
                                                                                nc0Var2.f23554q = z5;
                                                                                nc0Var2.f23555r = z12;
                                                                                nc0Var2.f23558u = 5;
                                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                    z2 = z5;
                                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                    if (z2) {
                                                                                        xf5Var.mo11013g(null);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (rb0Var2 != null) {
                                                                                    ec0Var2 = rb0Var2.f30253g;
                                                                                } else {
                                                                                    ec0Var2 = null;
                                                                                }
                                                                                if (ec0Var2 != null) {
                                                                                }
                                                                                if (rb0Var2 == null) {
                                                                                    z13 = z5;
                                                                                    xf5Var = xf5Var3;
                                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                                }
                                                                                xf5Var2 = xf5Var3;
                                                                                z13 = z5;
                                                                                z22 z22VarM2788l4 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                                z22VarM2788l4.mo878S(new fc0(this, (byte) 0));
                                                                                z22VarM2788l4.start();
                                                                                nc0Var2.f23549l = null;
                                                                                nc0Var2.f23550m = null;
                                                                                nc0Var2.f23551n = z9;
                                                                                nc0Var2.f23552o = j2;
                                                                                nc0Var2.f23553p = j3;
                                                                                nc0Var2.f23554q = false;
                                                                                nc0Var2.f23555r = z12;
                                                                                nc0Var2.f23558u = 6;
                                                                                objM866C = z22VarM2788l4.m866C(nc0Var2);
                                                                                if (objM866C != obj) {
                                                                                    j4 = j2;
                                                                                    z2 = false;
                                                                                    nq7Var = (qq7) objM866C;
                                                                                    if (j4 == m5005n()) {
                                                                                        if (!(nq7Var instanceof nq7)) {
                                                                                            nq7Var = new nq7(sk5Var);
                                                                                            break;
                                                                                        }
                                                                                        if (z2) {
                                                                                            xf5Var2.mo11013g(null);
                                                                                        }
                                                                                        return nq7Var;
                                                                                    }
                                                                                    xf5Var = xf5Var2;
                                                                                    if (!z2) {
                                                                                        return nq7Var;
                                                                                    }
                                                                                    xf5Var.mo11013g(null);
                                                                                }
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        objM866C = new pq7(objM5003l);
                                                                        if (!z5) {
                                                                            return objM866C;
                                                                        }
                                                                    } else {
                                                                        if (rb0Var2 != null) {
                                                                        }
                                                                        objM866C = new pq7(objM5003l);
                                                                        if (!z5) {
                                                                            return objM866C;
                                                                        }
                                                                    }
                                                                    xf5Var3.mo11013g(null);
                                                                    return objM866C;
                                                                } catch (IOException unused9) {
                                                                    z2 = z5;
                                                                    xf5Var = xf5Var3;
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    z3 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    if (z3) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            objM5003l = (String) mg8Var2.getValue();
                                                            if (objM5003l == null) {
                                                                objM5003l = m5003l();
                                                            }
                                                            if (objM5003l == null) {
                                                                pq7 pq7Var3 = new pq7(null);
                                                                if (z5) {
                                                                    xf5Var3.mo11013g(null);
                                                                }
                                                                return pq7Var3;
                                                            }
                                                            if (str4 == null) {
                                                                if (!z14.m12812k(str5, objM5003l)) {
                                                                    if (rb0Var2 != null) {
                                                                    }
                                                                    objM866C = new pq7(objM5003l);
                                                                    if (!z5) {
                                                                        return objM866C;
                                                                    }
                                                                }
                                                                if (z9) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = true;
                                                                }
                                                                if (!z10) {
                                                                    if (z9) {
                                                                        z11 = false;
                                                                    } else {
                                                                        z11 = false;
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var = null;
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        String str9 = rb0Var2.f30252f;
                                                                        if (ec0Var == null) {
                                                                        }
                                                                    }
                                                                    obj = obj;
                                                                    gc0Var = this.f14304D;
                                                                    w73Var = this.f14314h;
                                                                    if (gc0Var != null) {
                                                                        w73Var2 = w73Var;
                                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                            gc0Var2 = gc0Var;
                                                                        } else {
                                                                            gc0Var2 = null;
                                                                        }
                                                                        if (gc0Var2 != null) {
                                                                            qq7Var = gc0Var2.f10839b;
                                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                                sk5Var = sk5Var2;
                                                                                z15 = z8;
                                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                                }
                                                                                z12 = z15;
                                                                            } else {
                                                                                sk5Var = sk5Var2;
                                                                                z15 = z8;
                                                                            }
                                                                            if (qq7Var instanceof pq7) {
                                                                            }
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z15;
                                                                            nc0Var2.f23558u = 4;
                                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                z16 = z5;
                                                                                if (z16) {
                                                                                }
                                                                                return objM866C;
                                                                            }
                                                                        }
                                                                        if (rb0Var2 != null) {
                                                                            str6 = rb0Var2.f30249c;
                                                                        } else {
                                                                            str6 = null;
                                                                        }
                                                                        if (str6 == null) {
                                                                            z14 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            z5 = z14;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 5;
                                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                z2 = z5;
                                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                if (z2) {
                                                                                    xf5Var.mo11013g(null);
                                                                                }
                                                                            }
                                                                        } else if (nl8.m7654p0(str6)) {
                                                                            z14 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            z5 = z14;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 5;
                                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                z2 = z5;
                                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                if (z2) {
                                                                                    xf5Var.mo11013g(null);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var2 = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var2 = null;
                                                                            }
                                                                            if (ec0Var2 != null) {
                                                                            }
                                                                            if (rb0Var2 == null) {
                                                                                z13 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                throw new IllegalArgumentException("Required value was null.");
                                                                            }
                                                                            xf5Var2 = xf5Var3;
                                                                            z13 = z5;
                                                                            z22 z22VarM2788l5 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                            z22VarM2788l5.mo878S(new fc0(this, (byte) 0));
                                                                            z22VarM2788l5.start();
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = false;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 6;
                                                                            objM866C = z22VarM2788l5.m866C(nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                j4 = j2;
                                                                                z2 = false;
                                                                                nq7Var = (qq7) objM866C;
                                                                                if (j4 == m5005n()) {
                                                                                    if (!(nq7Var instanceof nq7)) {
                                                                                        nq7Var = new nq7(sk5Var);
                                                                                        break;
                                                                                    }
                                                                                    if (z2) {
                                                                                        xf5Var2.mo11013g(null);
                                                                                    }
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var = xf5Var2;
                                                                                if (!z2) {
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                        return nq7Var;
                                                                    }
                                                                    w73Var2 = w73Var;
                                                                    sk5Var = sk5Var2;
                                                                    z12 = z8;
                                                                    if (rb0Var2 != null) {
                                                                        str6 = rb0Var2.f30249c;
                                                                    } else {
                                                                        str6 = null;
                                                                    }
                                                                    if (str6 == null) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (nl8.m7654p0(str6)) {
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var2 = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var2 = null;
                                                                            }
                                                                            if (ec0Var2 != null) {
                                                                            }
                                                                            if (rb0Var2 == null) {
                                                                                z13 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                throw new IllegalArgumentException("Required value was null.");
                                                                            }
                                                                            xf5Var2 = xf5Var3;
                                                                            z13 = z5;
                                                                            z22 z22VarM2788l6 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                            z22VarM2788l6.mo878S(new fc0(this, (byte) 0));
                                                                            z22VarM2788l6.start();
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = false;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 6;
                                                                            objM866C = z22VarM2788l6.m866C(nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                j4 = j2;
                                                                                z2 = false;
                                                                                nq7Var = (qq7) objM866C;
                                                                                if (j4 == m5005n()) {
                                                                                    if (!(nq7Var instanceof nq7)) {
                                                                                        nq7Var = new nq7(sk5Var);
                                                                                        break;
                                                                                    }
                                                                                    if (z2) {
                                                                                        xf5Var2.mo11013g(null);
                                                                                    }
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var = xf5Var2;
                                                                                if (!z2) {
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                            z2 = z13;
                                                                            nq7 nq7Var3 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                            return nq7Var3;
                                                                        }
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                objM866C = new pq7(objM5003l);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            } else if (!m5012w(str4)) {
                                                                objM866C = new nq7(sk5Var2);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            } else if (str4.equals(objM5003l)) {
                                                                if (!z14.m12812k(str5, objM5003l)) {
                                                                    if (rb0Var2 != null) {
                                                                    }
                                                                    objM866C = new pq7(objM5003l);
                                                                    if (!z5) {
                                                                        return objM866C;
                                                                    }
                                                                }
                                                                if (z9) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = true;
                                                                }
                                                                if (!z10) {
                                                                    if (z9) {
                                                                        z11 = false;
                                                                    } else {
                                                                        z11 = false;
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var = null;
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        String str10 = rb0Var2.f30252f;
                                                                        if (ec0Var == null) {
                                                                        }
                                                                    }
                                                                    obj = obj;
                                                                    gc0Var = this.f14304D;
                                                                    w73Var = this.f14314h;
                                                                    if (gc0Var != null) {
                                                                        w73Var2 = w73Var;
                                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                            gc0Var2 = gc0Var;
                                                                        } else {
                                                                            gc0Var2 = null;
                                                                        }
                                                                        if (gc0Var2 != null) {
                                                                            qq7Var = gc0Var2.f10839b;
                                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                                sk5Var = sk5Var2;
                                                                                z15 = z8;
                                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                                }
                                                                                z12 = z15;
                                                                            } else {
                                                                                sk5Var = sk5Var2;
                                                                                z15 = z8;
                                                                            }
                                                                            if (qq7Var instanceof pq7) {
                                                                            }
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z15;
                                                                            nc0Var2.f23558u = 4;
                                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                z16 = z5;
                                                                                if (z16) {
                                                                                }
                                                                                return objM866C;
                                                                            }
                                                                        }
                                                                        if (rb0Var2 != null) {
                                                                            str6 = rb0Var2.f30249c;
                                                                        } else {
                                                                            str6 = null;
                                                                        }
                                                                        if (str6 == null) {
                                                                            z14 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            z5 = z14;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 5;
                                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                z2 = z5;
                                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                if (z2) {
                                                                                    xf5Var.mo11013g(null);
                                                                                }
                                                                            }
                                                                        } else if (nl8.m7654p0(str6)) {
                                                                            z14 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            z5 = z14;
                                                                            nc0Var2.f23554q = z5;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 5;
                                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                                z2 = z5;
                                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                                if (z2) {
                                                                                    xf5Var.mo11013g(null);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var2 = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var2 = null;
                                                                            }
                                                                            if (ec0Var2 != null) {
                                                                            }
                                                                            if (rb0Var2 == null) {
                                                                                z13 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                throw new IllegalArgumentException("Required value was null.");
                                                                            }
                                                                            xf5Var2 = xf5Var3;
                                                                            z13 = z5;
                                                                            z22 z22VarM2788l7 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                            z22VarM2788l7.mo878S(new fc0(this, (byte) 0));
                                                                            z22VarM2788l7.start();
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = false;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 6;
                                                                            objM866C = z22VarM2788l7.m866C(nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                j4 = j2;
                                                                                z2 = false;
                                                                                nq7Var = (qq7) objM866C;
                                                                                if (j4 == m5005n()) {
                                                                                    if (!(nq7Var instanceof nq7)) {
                                                                                        nq7Var = new nq7(sk5Var);
                                                                                        break;
                                                                                    }
                                                                                    if (z2) {
                                                                                        xf5Var2.mo11013g(null);
                                                                                    }
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var = xf5Var2;
                                                                                if (!z2) {
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                        return nq7Var;
                                                                    }
                                                                    w73Var2 = w73Var;
                                                                    sk5Var = sk5Var2;
                                                                    z12 = z8;
                                                                    if (rb0Var2 != null) {
                                                                        str6 = rb0Var2.f30249c;
                                                                    } else {
                                                                        str6 = null;
                                                                    }
                                                                    if (str6 == null) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (nl8.m7654p0(str6)) {
                                                                            if (rb0Var2 != null) {
                                                                                ec0Var2 = rb0Var2.f30253g;
                                                                            } else {
                                                                                ec0Var2 = null;
                                                                            }
                                                                            if (ec0Var2 != null) {
                                                                            }
                                                                            if (rb0Var2 == null) {
                                                                                z13 = z5;
                                                                                xf5Var = xf5Var3;
                                                                                throw new IllegalArgumentException("Required value was null.");
                                                                            }
                                                                            xf5Var2 = xf5Var3;
                                                                            z13 = z5;
                                                                            z22 z22VarM2788l8 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                            z22VarM2788l8.mo878S(new fc0(this, (byte) 0));
                                                                            z22VarM2788l8.start();
                                                                            nc0Var2.f23549l = null;
                                                                            nc0Var2.f23550m = null;
                                                                            nc0Var2.f23551n = z9;
                                                                            nc0Var2.f23552o = j2;
                                                                            nc0Var2.f23553p = j3;
                                                                            nc0Var2.f23554q = false;
                                                                            nc0Var2.f23555r = z12;
                                                                            nc0Var2.f23558u = 6;
                                                                            objM866C = z22VarM2788l8.m866C(nc0Var2);
                                                                            if (objM866C != obj) {
                                                                                j4 = j2;
                                                                                z2 = false;
                                                                                nq7Var = (qq7) objM866C;
                                                                                if (j4 == m5005n()) {
                                                                                    if (!(nq7Var instanceof nq7)) {
                                                                                        nq7Var = new nq7(sk5Var);
                                                                                        break;
                                                                                    }
                                                                                    if (z2) {
                                                                                        xf5Var2.mo11013g(null);
                                                                                    }
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var = xf5Var2;
                                                                                if (!z2) {
                                                                                    return nq7Var;
                                                                                }
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                            z2 = z13;
                                                                            nq7 nq7Var4 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                            return nq7Var4;
                                                                        }
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                objM866C = new pq7(objM5003l);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            } else {
                                                                if (rb0Var2 != null) {
                                                                }
                                                                objM866C = new pq7(objM5003l);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            }
                                                            xf5Var3.mo11013g(null);
                                                            return objM866C;
                                                        } catch (IOException unused10) {
                                                            xf5Var = xf5Var3;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            xf5Var = xf5Var3;
                                                            z3 = z5;
                                                            if (z3) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                } catch (IOException unused11) {
                                                    z5 = true;
                                                    xf5Var = xf5Var3;
                                                    z2 = z5;
                                                    nq7 nq7Var5 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                    if (z2) {
                                                        xf5Var.mo11013g(null);
                                                    }
                                                    return nq7Var5;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    z5 = true;
                                                    xf5Var = xf5Var3;
                                                    z3 = z5;
                                                    if (z3) {
                                                        xf5Var.mo11013g(null);
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                pq7Var = new pq7(str3);
                                                obj2 = null;
                                            }
                                            z2 = z5;
                                            nq7 nq7Var6 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                            return nq7Var6;
                                        }
                                        if (!m5012w(str2)) {
                                            if (!str2.equals(str3)) {
                                                if (rb0Var != null || !m4988G(rb0Var)) {
                                                    pq7Var = new pq7(str3);
                                                    obj2 = null;
                                                }
                                            }
                                            if (z4) {
                                                z6 = true;
                                            } else {
                                                z6 = true;
                                            }
                                            if (z6) {
                                                pq7Var = new pq7(str3);
                                                obj2 = null;
                                            } else {
                                                nc0Var2.f23549l = str2;
                                                nc0Var2.f23550m = str3;
                                                nc0Var2.f23551n = z4;
                                                nc0Var2.f23552o = j;
                                                nc0Var2.f23553p = jLongValue;
                                                nc0Var2.f23554q = true;
                                                nc0Var2.f23555r = z6;
                                                nc0Var2.f23558u = 2;
                                                if (m4982A(nc0Var2) != obj) {
                                                    str4 = str2;
                                                    z7 = z4;
                                                    z8 = z6;
                                                    z5 = true;
                                                    str5 = str3;
                                                    j2 = j;
                                                    z9 = z7;
                                                    j3 = jLongValue;
                                                    rb0Var2 = this.f14331y;
                                                    if (rb0Var2 != null) {
                                                        objM5003l = rb0Var2.f30247a;
                                                        if (objM5003l == null) {
                                                        }
                                                        if (objM5003l == null) {
                                                            pq7 pq7Var4 = new pq7(null);
                                                            if (z5) {
                                                                xf5Var3.mo11013g(null);
                                                            }
                                                            return pq7Var4;
                                                        }
                                                        if (str4 == null) {
                                                            if (!z14.m12812k(str5, objM5003l)) {
                                                                if (rb0Var2 != null) {
                                                                }
                                                                objM866C = new pq7(objM5003l);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            }
                                                            if (z9) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = true;
                                                            }
                                                            if (!z10) {
                                                                if (z9) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = false;
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    ec0Var = rb0Var2.f30253g;
                                                                } else {
                                                                    ec0Var = null;
                                                                }
                                                                if (rb0Var2 != null) {
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    String str11 = rb0Var2.f30252f;
                                                                    if (ec0Var == null) {
                                                                    }
                                                                }
                                                                obj = obj;
                                                                gc0Var = this.f14304D;
                                                                w73Var = this.f14314h;
                                                                if (gc0Var != null) {
                                                                    w73Var2 = w73Var;
                                                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                        gc0Var2 = gc0Var;
                                                                    } else {
                                                                        gc0Var2 = null;
                                                                    }
                                                                    if (gc0Var2 != null) {
                                                                        qq7Var = gc0Var2.f10839b;
                                                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                            sk5Var = sk5Var2;
                                                                            z15 = z8;
                                                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                            }
                                                                            z12 = z15;
                                                                        } else {
                                                                            sk5Var = sk5Var2;
                                                                            z15 = z8;
                                                                        }
                                                                        if (qq7Var instanceof pq7) {
                                                                        }
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z15;
                                                                        nc0Var2.f23558u = 4;
                                                                        objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                        if (objM866C != obj) {
                                                                            z16 = z5;
                                                                            if (z16) {
                                                                            }
                                                                            return objM866C;
                                                                        }
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        str6 = rb0Var2.f30249c;
                                                                    } else {
                                                                        str6 = null;
                                                                    }
                                                                    if (str6 == null) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else if (nl8.m7654p0(str6)) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (rb0Var2 != null) {
                                                                            ec0Var2 = rb0Var2.f30253g;
                                                                        } else {
                                                                            ec0Var2 = null;
                                                                        }
                                                                        if (ec0Var2 != null) {
                                                                        }
                                                                        if (rb0Var2 == null) {
                                                                            z13 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            throw new IllegalArgumentException("Required value was null.");
                                                                        }
                                                                        xf5Var2 = xf5Var3;
                                                                        z13 = z5;
                                                                        z22 z22VarM2788l9 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                        z22VarM2788l9.mo878S(new fc0(this, (byte) 0));
                                                                        z22VarM2788l9.start();
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        nc0Var2.f23554q = false;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 6;
                                                                        objM866C = z22VarM2788l9.m866C(nc0Var2);
                                                                        if (objM866C != obj) {
                                                                            j4 = j2;
                                                                            z2 = false;
                                                                            nq7Var = (qq7) objM866C;
                                                                            if (j4 == m5005n()) {
                                                                                if (!(nq7Var instanceof nq7)) {
                                                                                    nq7Var = new nq7(sk5Var);
                                                                                    break;
                                                                                }
                                                                                if (z2) {
                                                                                    xf5Var2.mo11013g(null);
                                                                                }
                                                                                return nq7Var;
                                                                            }
                                                                            xf5Var = xf5Var2;
                                                                            if (!z2) {
                                                                                return nq7Var;
                                                                            }
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                w73Var2 = w73Var;
                                                                sk5Var = sk5Var2;
                                                                z12 = z8;
                                                                if (rb0Var2 != null) {
                                                                    str6 = rb0Var2.f30249c;
                                                                } else {
                                                                    str6 = null;
                                                                }
                                                                if (str6 == null) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else if (nl8.m7654p0(str6)) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l10 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l10.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l10.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l10.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                                return nq7Var;
                                                            }
                                                            objM866C = new pq7(objM5003l);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        } else if (!m5012w(str4)) {
                                                            objM866C = new nq7(sk5Var2);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        } else if (str4.equals(objM5003l)) {
                                                            if (!z14.m12812k(str5, objM5003l)) {
                                                                if (rb0Var2 != null) {
                                                                }
                                                                objM866C = new pq7(objM5003l);
                                                                if (!z5) {
                                                                    return objM866C;
                                                                }
                                                            }
                                                            if (z9) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = true;
                                                            }
                                                            if (!z10) {
                                                                if (z9) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = false;
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    ec0Var = rb0Var2.f30253g;
                                                                } else {
                                                                    ec0Var = null;
                                                                }
                                                                if (rb0Var2 != null) {
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    String str12 = rb0Var2.f30252f;
                                                                    if (ec0Var == null) {
                                                                    }
                                                                }
                                                                obj = obj;
                                                                gc0Var = this.f14304D;
                                                                w73Var = this.f14314h;
                                                                if (gc0Var != null) {
                                                                    w73Var2 = w73Var;
                                                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                        gc0Var2 = gc0Var;
                                                                    } else {
                                                                        gc0Var2 = null;
                                                                    }
                                                                    if (gc0Var2 != null) {
                                                                        qq7Var = gc0Var2.f10839b;
                                                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                            sk5Var = sk5Var2;
                                                                            z15 = z8;
                                                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                            }
                                                                            z12 = z15;
                                                                        } else {
                                                                            sk5Var = sk5Var2;
                                                                            z15 = z8;
                                                                        }
                                                                        if (qq7Var instanceof pq7) {
                                                                        }
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z15;
                                                                        nc0Var2.f23558u = 4;
                                                                        objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                        if (objM866C != obj) {
                                                                            z16 = z5;
                                                                            if (z16) {
                                                                            }
                                                                            return objM866C;
                                                                        }
                                                                    }
                                                                    if (rb0Var2 != null) {
                                                                        str6 = rb0Var2.f30249c;
                                                                    } else {
                                                                        str6 = null;
                                                                    }
                                                                    if (str6 == null) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else if (nl8.m7654p0(str6)) {
                                                                        z14 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        z5 = z14;
                                                                        nc0Var2.f23554q = z5;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 5;
                                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                            z2 = z5;
                                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                            if (z2) {
                                                                                xf5Var.mo11013g(null);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (rb0Var2 != null) {
                                                                            ec0Var2 = rb0Var2.f30253g;
                                                                        } else {
                                                                            ec0Var2 = null;
                                                                        }
                                                                        if (ec0Var2 != null) {
                                                                        }
                                                                        if (rb0Var2 == null) {
                                                                            z13 = z5;
                                                                            xf5Var = xf5Var3;
                                                                            throw new IllegalArgumentException("Required value was null.");
                                                                        }
                                                                        xf5Var2 = xf5Var3;
                                                                        z13 = z5;
                                                                        z22 z22VarM2788l11 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                        z22VarM2788l11.mo878S(new fc0(this, (byte) 0));
                                                                        z22VarM2788l11.start();
                                                                        nc0Var2.f23549l = null;
                                                                        nc0Var2.f23550m = null;
                                                                        nc0Var2.f23551n = z9;
                                                                        nc0Var2.f23552o = j2;
                                                                        nc0Var2.f23553p = j3;
                                                                        nc0Var2.f23554q = false;
                                                                        nc0Var2.f23555r = z12;
                                                                        nc0Var2.f23558u = 6;
                                                                        objM866C = z22VarM2788l11.m866C(nc0Var2);
                                                                        if (objM866C != obj) {
                                                                            j4 = j2;
                                                                            z2 = false;
                                                                            nq7Var = (qq7) objM866C;
                                                                            if (j4 == m5005n()) {
                                                                                if (!(nq7Var instanceof nq7)) {
                                                                                    nq7Var = new nq7(sk5Var);
                                                                                    break;
                                                                                }
                                                                                if (z2) {
                                                                                    xf5Var2.mo11013g(null);
                                                                                }
                                                                                return nq7Var;
                                                                            }
                                                                            xf5Var = xf5Var2;
                                                                            if (!z2) {
                                                                                return nq7Var;
                                                                            }
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                w73Var2 = w73Var;
                                                                sk5Var = sk5Var2;
                                                                z12 = z8;
                                                                if (rb0Var2 != null) {
                                                                    str6 = rb0Var2.f30249c;
                                                                } else {
                                                                    str6 = null;
                                                                }
                                                                if (str6 == null) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else if (nl8.m7654p0(str6)) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l12 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l12.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l12.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l12.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                                return nq7Var;
                                                            }
                                                            objM866C = new pq7(objM5003l);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                            }
                                                            objM866C = new pq7(objM5003l);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        }
                                                        xf5Var3.mo11013g(null);
                                                        return objM866C;
                                                    }
                                                    objM5003l = (String) mg8Var2.getValue();
                                                    if (objM5003l == null) {
                                                        objM5003l = m5003l();
                                                    }
                                                    if (objM5003l == null) {
                                                        pq7 pq7Var5 = new pq7(null);
                                                        if (z5) {
                                                            xf5Var3.mo11013g(null);
                                                        }
                                                        return pq7Var5;
                                                    }
                                                    if (str4 == null) {
                                                        if (!z14.m12812k(str5, objM5003l)) {
                                                            if (rb0Var2 != null) {
                                                            }
                                                            objM866C = new pq7(objM5003l);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (z9) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        if (!z10) {
                                                            if (z9) {
                                                                z11 = false;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (rb0Var2 != null) {
                                                                ec0Var = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var = null;
                                                            }
                                                            if (rb0Var2 != null) {
                                                            }
                                                            if (rb0Var2 != null) {
                                                                String str13 = rb0Var2.f30252f;
                                                                if (ec0Var == null) {
                                                                }
                                                            }
                                                            obj = obj;
                                                            gc0Var = this.f14304D;
                                                            w73Var = this.f14314h;
                                                            if (gc0Var != null) {
                                                                w73Var2 = w73Var;
                                                                if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                    gc0Var2 = gc0Var;
                                                                } else {
                                                                    gc0Var2 = null;
                                                                }
                                                                if (gc0Var2 != null) {
                                                                    qq7Var = gc0Var2.f10839b;
                                                                    if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                        sk5Var = sk5Var2;
                                                                        z15 = z8;
                                                                        if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                        }
                                                                        z12 = z15;
                                                                    } else {
                                                                        sk5Var = sk5Var2;
                                                                        z15 = z8;
                                                                    }
                                                                    if (qq7Var instanceof pq7) {
                                                                    }
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z15;
                                                                    nc0Var2.f23558u = 4;
                                                                    objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        z16 = z5;
                                                                        if (z16) {
                                                                        }
                                                                        return objM866C;
                                                                    }
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    str6 = rb0Var2.f30249c;
                                                                } else {
                                                                    str6 = null;
                                                                }
                                                                if (str6 == null) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else if (nl8.m7654p0(str6)) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l13 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l13.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l13.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l13.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                                return nq7Var;
                                                            }
                                                            w73Var2 = w73Var;
                                                            sk5Var = sk5Var2;
                                                            z12 = z8;
                                                            if (rb0Var2 != null) {
                                                                str6 = rb0Var2.f30249c;
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            if (str6 == null) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else {
                                                                if (nl8.m7654p0(str6)) {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l14 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l14.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l14.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l14.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                    z2 = z13;
                                                                    nq7 nq7Var7 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                    return nq7Var7;
                                                                }
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            }
                                                            return nq7Var;
                                                        }
                                                        objM866C = new pq7(objM5003l);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                    } else if (!m5012w(str4)) {
                                                        objM866C = new nq7(sk5Var2);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                    } else if (str4.equals(objM5003l)) {
                                                        if (!z14.m12812k(str5, objM5003l)) {
                                                            if (rb0Var2 != null) {
                                                            }
                                                            objM866C = new pq7(objM5003l);
                                                            if (!z5) {
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (z9) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        if (!z10) {
                                                            if (z9) {
                                                                z11 = false;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (rb0Var2 != null) {
                                                                ec0Var = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var = null;
                                                            }
                                                            if (rb0Var2 != null) {
                                                            }
                                                            if (rb0Var2 != null) {
                                                                String str14 = rb0Var2.f30252f;
                                                                if (ec0Var == null) {
                                                                }
                                                            }
                                                            obj = obj;
                                                            gc0Var = this.f14304D;
                                                            w73Var = this.f14314h;
                                                            if (gc0Var != null) {
                                                                w73Var2 = w73Var;
                                                                if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                    gc0Var2 = gc0Var;
                                                                } else {
                                                                    gc0Var2 = null;
                                                                }
                                                                if (gc0Var2 != null) {
                                                                    qq7Var = gc0Var2.f10839b;
                                                                    if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                        sk5Var = sk5Var2;
                                                                        z15 = z8;
                                                                        if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                        }
                                                                        z12 = z15;
                                                                    } else {
                                                                        sk5Var = sk5Var2;
                                                                        z15 = z8;
                                                                    }
                                                                    if (qq7Var instanceof pq7) {
                                                                    }
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z15;
                                                                    nc0Var2.f23558u = 4;
                                                                    objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        z16 = z5;
                                                                        if (z16) {
                                                                        }
                                                                        return objM866C;
                                                                    }
                                                                }
                                                                if (rb0Var2 != null) {
                                                                    str6 = rb0Var2.f30249c;
                                                                } else {
                                                                    str6 = null;
                                                                }
                                                                if (str6 == null) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else if (nl8.m7654p0(str6)) {
                                                                    z14 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    z5 = z14;
                                                                    nc0Var2.f23554q = z5;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 5;
                                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                        z2 = z5;
                                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                        if (z2) {
                                                                            xf5Var.mo11013g(null);
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l15 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l15.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l15.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l15.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                                return nq7Var;
                                                            }
                                                            w73Var2 = w73Var;
                                                            sk5Var = sk5Var2;
                                                            z12 = z8;
                                                            if (rb0Var2 != null) {
                                                                str6 = rb0Var2.f30249c;
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            if (str6 == null) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else {
                                                                if (nl8.m7654p0(str6)) {
                                                                    if (rb0Var2 != null) {
                                                                        ec0Var2 = rb0Var2.f30253g;
                                                                    } else {
                                                                        ec0Var2 = null;
                                                                    }
                                                                    if (ec0Var2 != null) {
                                                                    }
                                                                    if (rb0Var2 == null) {
                                                                        z13 = z5;
                                                                        xf5Var = xf5Var3;
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    xf5Var2 = xf5Var3;
                                                                    z13 = z5;
                                                                    z22 z22VarM2788l16 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                    z22VarM2788l16.mo878S(new fc0(this, (byte) 0));
                                                                    z22VarM2788l16.start();
                                                                    nc0Var2.f23549l = null;
                                                                    nc0Var2.f23550m = null;
                                                                    nc0Var2.f23551n = z9;
                                                                    nc0Var2.f23552o = j2;
                                                                    nc0Var2.f23553p = j3;
                                                                    nc0Var2.f23554q = false;
                                                                    nc0Var2.f23555r = z12;
                                                                    nc0Var2.f23558u = 6;
                                                                    objM866C = z22VarM2788l16.m866C(nc0Var2);
                                                                    if (objM866C != obj) {
                                                                        j4 = j2;
                                                                        z2 = false;
                                                                        nq7Var = (qq7) objM866C;
                                                                        if (j4 == m5005n()) {
                                                                            if (!(nq7Var instanceof nq7)) {
                                                                                nq7Var = new nq7(sk5Var);
                                                                                break;
                                                                            }
                                                                            if (z2) {
                                                                                xf5Var2.mo11013g(null);
                                                                            }
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var = xf5Var2;
                                                                        if (!z2) {
                                                                            return nq7Var;
                                                                        }
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                    z2 = z13;
                                                                    nq7 nq7Var8 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                    return nq7Var8;
                                                                }
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            }
                                                            return nq7Var;
                                                        }
                                                        objM866C = new pq7(objM5003l);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                    } else {
                                                        if (rb0Var2 != null) {
                                                        }
                                                        objM866C = new pq7(objM5003l);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                    }
                                                    xf5Var3.mo11013g(null);
                                                    return objM866C;
                                                }
                                            }
                                            z2 = z5;
                                            nq7 nq7Var9 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                            return nq7Var9;
                                        }
                                        pq7Var = new nq7(sk5Var2);
                                        obj2 = null;
                                    }
                                }
                                xf5Var3.mo11013g(obj2);
                                return pq7Var;
                            } catch (IOException unused12) {
                                xf5Var = xf5Var3;
                                z2 = true;
                            } catch (Throwable th12) {
                                th = th12;
                                xf5Var = xf5Var3;
                                z3 = true;
                                if (z3) {
                                    xf5Var.mo11013g(null);
                                }
                                throw th;
                            }
                        } catch (IOException unused13) {
                            xf5Var = xf5Var3;
                            z5 = true;
                        } catch (Throwable th13) {
                            th = th13;
                            xf5Var = xf5Var3;
                            z5 = true;
                            z3 = z5;
                            if (z3) {
                                xf5Var.mo11013g(null);
                            }
                            throw th;
                        }
                    }
                    return obj;
                case 1:
                    obj = obj3;
                    long j5 = nc0Var2.f23553p;
                    long j6 = nc0Var2.f23552o;
                    boolean z18 = nc0Var2.f23551n;
                    String str15 = nc0Var2.f23549l;
                    yy4.m12769w(objM866C);
                    z4 = z18;
                    str2 = str15;
                    j = j6;
                    jLongValue = j5;
                    qo1 qo1Var2 = nc0Var2.f27540j;
                    qo1Var2.getClass();
                    b04.m782t(qo1Var2);
                    if (j != m5005n()) {
                        pq7Var = new nq7(sk5Var2);
                        obj2 = null;
                    } else {
                        rb0Var = this.f14331y;
                        String strM5003l2 = rb0Var != null ? m5003l() : m5003l();
                        str3 = strM5003l2;
                        if (str3 == null) {
                            obj2 = null;
                            pq7Var = new pq7(null);
                        } else {
                            if (str2 == null) {
                                if (z4) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (z6) {
                                    nc0Var2.f23549l = str2;
                                    nc0Var2.f23550m = str3;
                                    nc0Var2.f23551n = z4;
                                    nc0Var2.f23552o = j;
                                    nc0Var2.f23553p = jLongValue;
                                    nc0Var2.f23554q = true;
                                    nc0Var2.f23555r = z6;
                                    nc0Var2.f23558u = 2;
                                    if (m4982A(nc0Var2) != obj) {
                                        str4 = str2;
                                        z7 = z4;
                                        z8 = z6;
                                        z5 = true;
                                        str5 = str3;
                                        j2 = j;
                                        z9 = z7;
                                        j3 = jLongValue;
                                        rb0Var2 = this.f14331y;
                                        if (rb0Var2 != null) {
                                            objM5003l = rb0Var2.f30247a;
                                            if (objM5003l == null) {
                                            }
                                            if (objM5003l == null) {
                                                pq7 pq7Var6 = new pq7(null);
                                                if (z5) {
                                                    xf5Var3.mo11013g(null);
                                                }
                                                return pq7Var6;
                                            }
                                            if (str4 == null) {
                                                if (!m5012w(str4)) {
                                                    objM866C = new nq7(sk5Var2);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                } else if (str4.equals(objM5003l)) {
                                                    if (!z14.m12812k(str5, objM5003l)) {
                                                        if (rb0Var2 != null) {
                                                        }
                                                        objM866C = new pq7(objM5003l);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                        break;
                                                    }
                                                    if (z9) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = true;
                                                    }
                                                    if (!z10) {
                                                        if (z9) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        if (rb0Var2 != null) {
                                                            ec0Var = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var = null;
                                                        }
                                                        if (rb0Var2 != null) {
                                                        }
                                                        if (rb0Var2 != null) {
                                                            String str16 = rb0Var2.f30252f;
                                                            if (ec0Var == null) {
                                                            }
                                                            break;
                                                        }
                                                        obj = obj;
                                                        gc0Var = this.f14304D;
                                                        w73Var = this.f14314h;
                                                        if (gc0Var != null) {
                                                            w73Var2 = w73Var;
                                                            if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                gc0Var2 = gc0Var;
                                                            } else {
                                                                gc0Var2 = null;
                                                            }
                                                            if (gc0Var2 != null) {
                                                                qq7Var = gc0Var2.f10839b;
                                                                if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                    sk5Var = sk5Var2;
                                                                    z15 = z8;
                                                                    if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                    }
                                                                    z12 = z15;
                                                                } else {
                                                                    sk5Var = sk5Var2;
                                                                    z15 = z8;
                                                                }
                                                                if (qq7Var instanceof pq7) {
                                                                }
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z15;
                                                                nc0Var2.f23558u = 4;
                                                                objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                if (objM866C != obj) {
                                                                    z16 = z5;
                                                                    if (z16) {
                                                                    }
                                                                    return objM866C;
                                                                }
                                                            }
                                                            if (rb0Var2 != null) {
                                                                str6 = rb0Var2.f30249c;
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            if (str6 == null) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else if (nl8.m7654p0(str6)) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else {
                                                                if (rb0Var2 != null) {
                                                                    ec0Var2 = rb0Var2.f30253g;
                                                                } else {
                                                                    ec0Var2 = null;
                                                                }
                                                                if (ec0Var2 != null) {
                                                                }
                                                                if (rb0Var2 == null) {
                                                                    z13 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                xf5Var2 = xf5Var3;
                                                                z13 = z5;
                                                                z22 z22VarM2788l17 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                z22VarM2788l17.mo878S(new fc0(this, (byte) 0));
                                                                z22VarM2788l17.start();
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                nc0Var2.f23554q = false;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 6;
                                                                objM866C = z22VarM2788l17.m866C(nc0Var2);
                                                                if (objM866C != obj) {
                                                                    j4 = j2;
                                                                    z2 = false;
                                                                    nq7Var = (qq7) objM866C;
                                                                    if (j4 == m5005n()) {
                                                                        if (!(nq7Var instanceof nq7)) {
                                                                            nq7Var = new nq7(sk5Var);
                                                                            break;
                                                                        }
                                                                        if (z2) {
                                                                            xf5Var2.mo11013g(null);
                                                                        }
                                                                        return nq7Var;
                                                                    }
                                                                    xf5Var = xf5Var2;
                                                                    if (!z2) {
                                                                        return nq7Var;
                                                                    }
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                            return nq7Var;
                                                        }
                                                        w73Var2 = w73Var;
                                                        sk5Var = sk5Var2;
                                                        z12 = z8;
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l18 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l18.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l18.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l18.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                } else {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                }
                                                break;
                                            } else {
                                                if (!z14.m12812k(str5, objM5003l)) {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                    break;
                                                }
                                                if (z9) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                if (!z10) {
                                                    if (z9) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (rb0Var2 != null) {
                                                        ec0Var = rb0Var2.f30253g;
                                                    } else {
                                                        ec0Var = null;
                                                    }
                                                    if (rb0Var2 != null) {
                                                    }
                                                    if (rb0Var2 != null) {
                                                        String str17 = rb0Var2.f30252f;
                                                        if (ec0Var == null) {
                                                        }
                                                        break;
                                                    }
                                                    obj = obj;
                                                    gc0Var = this.f14304D;
                                                    w73Var = this.f14314h;
                                                    if (gc0Var != null) {
                                                        w73Var2 = w73Var;
                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                            gc0Var2 = gc0Var;
                                                        } else {
                                                            gc0Var2 = null;
                                                        }
                                                        if (gc0Var2 != null) {
                                                            qq7Var = gc0Var2.f10839b;
                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                }
                                                                z12 = z15;
                                                            } else {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                            }
                                                            if (qq7Var instanceof pq7) {
                                                            }
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z15;
                                                            nc0Var2.f23558u = 4;
                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                            if (objM866C != obj) {
                                                                z16 = z5;
                                                                if (z16) {
                                                                }
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l19 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l19.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l19.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l19.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    w73Var2 = w73Var;
                                                    sk5Var = sk5Var2;
                                                    z12 = z8;
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else if (nl8.m7654p0(str6)) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l110 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l110.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l110.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l110.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            }
                                            xf5Var3.mo11013g(null);
                                            return objM866C;
                                        }
                                        objM5003l = (String) mg8Var2.getValue();
                                        if (objM5003l == null) {
                                            objM5003l = m5003l();
                                        }
                                        if (objM5003l == null) {
                                            pq7 pq7Var7 = new pq7(null);
                                            if (z5) {
                                                xf5Var3.mo11013g(null);
                                            }
                                            return pq7Var7;
                                        }
                                        if (str4 == null) {
                                            if (!m5012w(str4)) {
                                                objM866C = new nq7(sk5Var2);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            } else if (str4.equals(objM5003l)) {
                                                if (!z14.m12812k(str5, objM5003l)) {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                    break;
                                                }
                                                if (z9) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                if (!z10) {
                                                    if (z9) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (rb0Var2 != null) {
                                                        ec0Var = rb0Var2.f30253g;
                                                    } else {
                                                        ec0Var = null;
                                                    }
                                                    if (rb0Var2 != null) {
                                                    }
                                                    if (rb0Var2 != null) {
                                                        String str18 = rb0Var2.f30252f;
                                                        if (ec0Var == null) {
                                                        }
                                                        break;
                                                    }
                                                    obj = obj;
                                                    gc0Var = this.f14304D;
                                                    w73Var = this.f14314h;
                                                    if (gc0Var != null) {
                                                        w73Var2 = w73Var;
                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                            gc0Var2 = gc0Var;
                                                        } else {
                                                            gc0Var2 = null;
                                                        }
                                                        if (gc0Var2 != null) {
                                                            qq7Var = gc0Var2.f10839b;
                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                }
                                                                z12 = z15;
                                                            } else {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                            }
                                                            if (qq7Var instanceof pq7) {
                                                            }
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z15;
                                                            nc0Var2.f23558u = 4;
                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                            if (objM866C != obj) {
                                                                z16 = z5;
                                                                if (z16) {
                                                                }
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l111 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l111.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l111.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l111.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    w73Var2 = w73Var;
                                                    sk5Var = sk5Var2;
                                                    z12 = z8;
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (nl8.m7654p0(str6)) {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l112 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l112.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l112.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l112.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                            z2 = z13;
                                                            nq7 nq7Var10 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                            return nq7Var10;
                                                        }
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            } else {
                                                if (rb0Var2 != null) {
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            }
                                            break;
                                        } else {
                                            if (!z14.m12812k(str5, objM5003l)) {
                                                if (rb0Var2 != null) {
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                                break;
                                            }
                                            if (z9) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            if (!z10) {
                                                if (z9) {
                                                    z11 = false;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (rb0Var2 != null) {
                                                    ec0Var = rb0Var2.f30253g;
                                                } else {
                                                    ec0Var = null;
                                                }
                                                if (rb0Var2 != null) {
                                                }
                                                if (rb0Var2 != null) {
                                                    String str19 = rb0Var2.f30252f;
                                                    if (ec0Var == null) {
                                                    }
                                                    break;
                                                }
                                                obj = obj;
                                                gc0Var = this.f14304D;
                                                w73Var = this.f14314h;
                                                if (gc0Var != null) {
                                                    w73Var2 = w73Var;
                                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                        gc0Var2 = gc0Var;
                                                    } else {
                                                        gc0Var2 = null;
                                                    }
                                                    if (gc0Var2 != null) {
                                                        qq7Var = gc0Var2.f10839b;
                                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                            sk5Var = sk5Var2;
                                                            z15 = z8;
                                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                            }
                                                            z12 = z15;
                                                        } else {
                                                            sk5Var = sk5Var2;
                                                            z15 = z8;
                                                        }
                                                        if (qq7Var instanceof pq7) {
                                                        }
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z15;
                                                        nc0Var2.f23558u = 4;
                                                        objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                        if (objM866C != obj) {
                                                            z16 = z5;
                                                            if (z16) {
                                                            }
                                                            return objM866C;
                                                        }
                                                    }
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else if (nl8.m7654p0(str6)) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l113 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l113.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l113.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l113.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                w73Var2 = w73Var;
                                                sk5Var = sk5Var2;
                                                z12 = z8;
                                                if (rb0Var2 != null) {
                                                    str6 = rb0Var2.f30249c;
                                                } else {
                                                    str6 = null;
                                                }
                                                if (str6 == null) {
                                                    z14 = z5;
                                                    xf5Var = xf5Var3;
                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                    nc0Var2.f23549l = null;
                                                    nc0Var2.f23550m = null;
                                                    nc0Var2.f23551n = z9;
                                                    nc0Var2.f23552o = j2;
                                                    nc0Var2.f23553p = j3;
                                                    z5 = z14;
                                                    nc0Var2.f23554q = z5;
                                                    nc0Var2.f23555r = z12;
                                                    nc0Var2.f23558u = 5;
                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                        z2 = z5;
                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                } else {
                                                    if (nl8.m7654p0(str6)) {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l114 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l114.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l114.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l114.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                        z2 = z13;
                                                        nq7 nq7Var11 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                        return nq7Var11;
                                                    }
                                                    z14 = z5;
                                                    xf5Var = xf5Var3;
                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                    nc0Var2.f23549l = null;
                                                    nc0Var2.f23550m = null;
                                                    nc0Var2.f23551n = z9;
                                                    nc0Var2.f23552o = j2;
                                                    nc0Var2.f23553p = j3;
                                                    z5 = z14;
                                                    nc0Var2.f23554q = z5;
                                                    nc0Var2.f23555r = z12;
                                                    nc0Var2.f23558u = 5;
                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                        z2 = z5;
                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                }
                                                return nq7Var;
                                            }
                                            objM866C = new pq7(objM5003l);
                                            if (!z5) {
                                                return objM866C;
                                            }
                                        }
                                        xf5Var3.mo11013g(null);
                                        return objM866C;
                                    }
                                    return obj;
                                }
                                pq7Var = new pq7(str3);
                                obj2 = null;
                                z2 = z5;
                                nq7 nq7Var12 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                if (z2) {
                                    xf5Var.mo11013g(null);
                                }
                                return nq7Var12;
                            }
                            if (!m5012w(str2)) {
                                if (!str2.equals(str3)) {
                                    if (rb0Var != null) {
                                    }
                                    pq7Var = new pq7(str3);
                                    obj2 = null;
                                    break;
                                }
                                if (z4) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (z6) {
                                    nc0Var2.f23549l = str2;
                                    nc0Var2.f23550m = str3;
                                    nc0Var2.f23551n = z4;
                                    nc0Var2.f23552o = j;
                                    nc0Var2.f23553p = jLongValue;
                                    nc0Var2.f23554q = true;
                                    nc0Var2.f23555r = z6;
                                    nc0Var2.f23558u = 2;
                                    if (m4982A(nc0Var2) != obj) {
                                        str4 = str2;
                                        z7 = z4;
                                        z8 = z6;
                                        z5 = true;
                                        str5 = str3;
                                        j2 = j;
                                        z9 = z7;
                                        j3 = jLongValue;
                                        rb0Var2 = this.f14331y;
                                        if (rb0Var2 != null) {
                                            objM5003l = rb0Var2.f30247a;
                                            if (objM5003l == null) {
                                            }
                                            if (objM5003l == null) {
                                                pq7 pq7Var8 = new pq7(null);
                                                if (z5) {
                                                    xf5Var3.mo11013g(null);
                                                }
                                                return pq7Var8;
                                            }
                                            if (str4 == null) {
                                                if (!m5012w(str4)) {
                                                    objM866C = new nq7(sk5Var2);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                } else if (str4.equals(objM5003l)) {
                                                    if (!z14.m12812k(str5, objM5003l)) {
                                                        if (rb0Var2 != null) {
                                                        }
                                                        objM866C = new pq7(objM5003l);
                                                        if (!z5) {
                                                            return objM866C;
                                                        }
                                                        break;
                                                    }
                                                    if (z9) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = true;
                                                    }
                                                    if (!z10) {
                                                        if (z9) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        if (rb0Var2 != null) {
                                                            ec0Var = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var = null;
                                                        }
                                                        if (rb0Var2 != null) {
                                                        }
                                                        if (rb0Var2 != null) {
                                                            String str110 = rb0Var2.f30252f;
                                                            if (ec0Var == null) {
                                                            }
                                                            break;
                                                        }
                                                        obj = obj;
                                                        gc0Var = this.f14304D;
                                                        w73Var = this.f14314h;
                                                        if (gc0Var != null) {
                                                            w73Var2 = w73Var;
                                                            if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                                gc0Var2 = gc0Var;
                                                            } else {
                                                                gc0Var2 = null;
                                                            }
                                                            if (gc0Var2 != null) {
                                                                qq7Var = gc0Var2.f10839b;
                                                                if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                    sk5Var = sk5Var2;
                                                                    z15 = z8;
                                                                    if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                    }
                                                                    z12 = z15;
                                                                } else {
                                                                    sk5Var = sk5Var2;
                                                                    z15 = z8;
                                                                }
                                                                if (qq7Var instanceof pq7) {
                                                                }
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z15;
                                                                nc0Var2.f23558u = 4;
                                                                objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                                if (objM866C != obj) {
                                                                    z16 = z5;
                                                                    if (z16) {
                                                                    }
                                                                    return objM866C;
                                                                }
                                                            }
                                                            if (rb0Var2 != null) {
                                                                str6 = rb0Var2.f30249c;
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            if (str6 == null) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else if (nl8.m7654p0(str6)) {
                                                                z14 = z5;
                                                                xf5Var = xf5Var3;
                                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                z5 = z14;
                                                                nc0Var2.f23554q = z5;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 5;
                                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                    z2 = z5;
                                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                    if (z2) {
                                                                        xf5Var.mo11013g(null);
                                                                    }
                                                                }
                                                            } else {
                                                                if (rb0Var2 != null) {
                                                                    ec0Var2 = rb0Var2.f30253g;
                                                                } else {
                                                                    ec0Var2 = null;
                                                                }
                                                                if (ec0Var2 != null) {
                                                                }
                                                                if (rb0Var2 == null) {
                                                                    z13 = z5;
                                                                    xf5Var = xf5Var3;
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                xf5Var2 = xf5Var3;
                                                                z13 = z5;
                                                                z22 z22VarM2788l115 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                                z22VarM2788l115.mo878S(new fc0(this, (byte) 0));
                                                                z22VarM2788l115.start();
                                                                nc0Var2.f23549l = null;
                                                                nc0Var2.f23550m = null;
                                                                nc0Var2.f23551n = z9;
                                                                nc0Var2.f23552o = j2;
                                                                nc0Var2.f23553p = j3;
                                                                nc0Var2.f23554q = false;
                                                                nc0Var2.f23555r = z12;
                                                                nc0Var2.f23558u = 6;
                                                                objM866C = z22VarM2788l115.m866C(nc0Var2);
                                                                if (objM866C != obj) {
                                                                    j4 = j2;
                                                                    z2 = false;
                                                                    nq7Var = (qq7) objM866C;
                                                                    if (j4 == m5005n()) {
                                                                        if (!(nq7Var instanceof nq7)) {
                                                                            nq7Var = new nq7(sk5Var);
                                                                            break;
                                                                        }
                                                                        if (z2) {
                                                                            xf5Var2.mo11013g(null);
                                                                        }
                                                                        return nq7Var;
                                                                    }
                                                                    xf5Var = xf5Var2;
                                                                    if (!z2) {
                                                                        return nq7Var;
                                                                    }
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                            return nq7Var;
                                                        }
                                                        w73Var2 = w73Var;
                                                        sk5Var = sk5Var2;
                                                        z12 = z8;
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l116 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l116.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l116.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l116.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                } else {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                }
                                                break;
                                            } else {
                                                if (!z14.m12812k(str5, objM5003l)) {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                    break;
                                                }
                                                if (z9) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                if (!z10) {
                                                    if (z9) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (rb0Var2 != null) {
                                                        ec0Var = rb0Var2.f30253g;
                                                    } else {
                                                        ec0Var = null;
                                                    }
                                                    if (rb0Var2 != null) {
                                                    }
                                                    if (rb0Var2 != null) {
                                                        String str111 = rb0Var2.f30252f;
                                                        if (ec0Var == null) {
                                                        }
                                                        break;
                                                    }
                                                    obj = obj;
                                                    gc0Var = this.f14304D;
                                                    w73Var = this.f14314h;
                                                    if (gc0Var != null) {
                                                        w73Var2 = w73Var;
                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                            gc0Var2 = gc0Var;
                                                        } else {
                                                            gc0Var2 = null;
                                                        }
                                                        if (gc0Var2 != null) {
                                                            qq7Var = gc0Var2.f10839b;
                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                }
                                                                z12 = z15;
                                                            } else {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                            }
                                                            if (qq7Var instanceof pq7) {
                                                            }
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z15;
                                                            nc0Var2.f23558u = 4;
                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                            if (objM866C != obj) {
                                                                z16 = z5;
                                                                if (z16) {
                                                                }
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l117 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l117.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l117.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l117.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    w73Var2 = w73Var;
                                                    sk5Var = sk5Var2;
                                                    z12 = z8;
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else if (nl8.m7654p0(str6)) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l118 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l118.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l118.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l118.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            }
                                            xf5Var3.mo11013g(null);
                                            return objM866C;
                                        }
                                        objM5003l = (String) mg8Var2.getValue();
                                        if (objM5003l == null) {
                                            objM5003l = m5003l();
                                        }
                                        if (objM5003l == null) {
                                            pq7 pq7Var9 = new pq7(null);
                                            if (z5) {
                                                xf5Var3.mo11013g(null);
                                            }
                                            return pq7Var9;
                                        }
                                        if (str4 == null) {
                                            if (!m5012w(str4)) {
                                                objM866C = new nq7(sk5Var2);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            } else if (str4.equals(objM5003l)) {
                                                if (!z14.m12812k(str5, objM5003l)) {
                                                    if (rb0Var2 != null) {
                                                    }
                                                    objM866C = new pq7(objM5003l);
                                                    if (!z5) {
                                                        return objM866C;
                                                    }
                                                    break;
                                                }
                                                if (z9) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                if (!z10) {
                                                    if (z9) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (rb0Var2 != null) {
                                                        ec0Var = rb0Var2.f30253g;
                                                    } else {
                                                        ec0Var = null;
                                                    }
                                                    if (rb0Var2 != null) {
                                                    }
                                                    if (rb0Var2 != null) {
                                                        String str112 = rb0Var2.f30252f;
                                                        if (ec0Var == null) {
                                                        }
                                                        break;
                                                    }
                                                    obj = obj;
                                                    gc0Var = this.f14304D;
                                                    w73Var = this.f14314h;
                                                    if (gc0Var != null) {
                                                        w73Var2 = w73Var;
                                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                            gc0Var2 = gc0Var;
                                                        } else {
                                                            gc0Var2 = null;
                                                        }
                                                        if (gc0Var2 != null) {
                                                            qq7Var = gc0Var2.f10839b;
                                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                                }
                                                                z12 = z15;
                                                            } else {
                                                                sk5Var = sk5Var2;
                                                                z15 = z8;
                                                            }
                                                            if (qq7Var instanceof pq7) {
                                                            }
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z15;
                                                            nc0Var2.f23558u = 4;
                                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                            if (objM866C != obj) {
                                                                z16 = z5;
                                                                if (z16) {
                                                                }
                                                                return objM866C;
                                                            }
                                                        }
                                                        if (rb0Var2 != null) {
                                                            str6 = rb0Var2.f30249c;
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 == null) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else if (nl8.m7654p0(str6)) {
                                                            z14 = z5;
                                                            xf5Var = xf5Var3;
                                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            z5 = z14;
                                                            nc0Var2.f23554q = z5;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 5;
                                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                                z2 = z5;
                                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                                if (z2) {
                                                                    xf5Var.mo11013g(null);
                                                                }
                                                            }
                                                        } else {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l119 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l119.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l119.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l119.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                        return nq7Var;
                                                    }
                                                    w73Var2 = w73Var;
                                                    sk5Var = sk5Var2;
                                                    z12 = z8;
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (nl8.m7654p0(str6)) {
                                                            if (rb0Var2 != null) {
                                                                ec0Var2 = rb0Var2.f30253g;
                                                            } else {
                                                                ec0Var2 = null;
                                                            }
                                                            if (ec0Var2 != null) {
                                                            }
                                                            if (rb0Var2 == null) {
                                                                z13 = z5;
                                                                xf5Var = xf5Var3;
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            xf5Var2 = xf5Var3;
                                                            z13 = z5;
                                                            z22 z22VarM2788l1110 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                            z22VarM2788l1110.mo878S(new fc0(this, (byte) 0));
                                                            z22VarM2788l1110.start();
                                                            nc0Var2.f23549l = null;
                                                            nc0Var2.f23550m = null;
                                                            nc0Var2.f23551n = z9;
                                                            nc0Var2.f23552o = j2;
                                                            nc0Var2.f23553p = j3;
                                                            nc0Var2.f23554q = false;
                                                            nc0Var2.f23555r = z12;
                                                            nc0Var2.f23558u = 6;
                                                            objM866C = z22VarM2788l1110.m866C(nc0Var2);
                                                            if (objM866C != obj) {
                                                                j4 = j2;
                                                                z2 = false;
                                                                nq7Var = (qq7) objM866C;
                                                                if (j4 == m5005n()) {
                                                                    if (!(nq7Var instanceof nq7)) {
                                                                        nq7Var = new nq7(sk5Var);
                                                                        break;
                                                                    }
                                                                    if (z2) {
                                                                        xf5Var2.mo11013g(null);
                                                                    }
                                                                    return nq7Var;
                                                                }
                                                                xf5Var = xf5Var2;
                                                                if (!z2) {
                                                                    return nq7Var;
                                                                }
                                                                xf5Var.mo11013g(null);
                                                            }
                                                            z2 = z13;
                                                            nq7 nq7Var13 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                            return nq7Var13;
                                                        }
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            } else {
                                                if (rb0Var2 != null) {
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                            }
                                            break;
                                        } else {
                                            if (!z14.m12812k(str5, objM5003l)) {
                                                if (rb0Var2 != null) {
                                                }
                                                objM866C = new pq7(objM5003l);
                                                if (!z5) {
                                                    return objM866C;
                                                }
                                                break;
                                            }
                                            if (z9) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            if (!z10) {
                                                if (z9) {
                                                    z11 = false;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (rb0Var2 != null) {
                                                    ec0Var = rb0Var2.f30253g;
                                                } else {
                                                    ec0Var = null;
                                                }
                                                if (rb0Var2 != null) {
                                                }
                                                if (rb0Var2 != null) {
                                                    String str113 = rb0Var2.f30252f;
                                                    if (ec0Var == null) {
                                                    }
                                                    break;
                                                }
                                                obj = obj;
                                                gc0Var = this.f14304D;
                                                w73Var = this.f14314h;
                                                if (gc0Var != null) {
                                                    w73Var2 = w73Var;
                                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                        gc0Var2 = gc0Var;
                                                    } else {
                                                        gc0Var2 = null;
                                                    }
                                                    if (gc0Var2 != null) {
                                                        qq7Var = gc0Var2.f10839b;
                                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                            sk5Var = sk5Var2;
                                                            z15 = z8;
                                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                            }
                                                            z12 = z15;
                                                        } else {
                                                            sk5Var = sk5Var2;
                                                            z15 = z8;
                                                        }
                                                        if (qq7Var instanceof pq7) {
                                                        }
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z15;
                                                        nc0Var2.f23558u = 4;
                                                        objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                        if (objM866C != obj) {
                                                            z16 = z5;
                                                            if (z16) {
                                                            }
                                                            return objM866C;
                                                        }
                                                    }
                                                    if (rb0Var2 != null) {
                                                        str6 = rb0Var2.f30249c;
                                                    } else {
                                                        str6 = null;
                                                    }
                                                    if (str6 == null) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else if (nl8.m7654p0(str6)) {
                                                        z14 = z5;
                                                        xf5Var = xf5Var3;
                                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        z5 = z14;
                                                        nc0Var2.f23554q = z5;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 5;
                                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                                            z2 = z5;
                                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                            if (z2) {
                                                                xf5Var.mo11013g(null);
                                                            }
                                                        }
                                                    } else {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l1111 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l1111.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l1111.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l1111.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                    return nq7Var;
                                                }
                                                w73Var2 = w73Var;
                                                sk5Var = sk5Var2;
                                                z12 = z8;
                                                if (rb0Var2 != null) {
                                                    str6 = rb0Var2.f30249c;
                                                } else {
                                                    str6 = null;
                                                }
                                                if (str6 == null) {
                                                    z14 = z5;
                                                    xf5Var = xf5Var3;
                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                    nc0Var2.f23549l = null;
                                                    nc0Var2.f23550m = null;
                                                    nc0Var2.f23551n = z9;
                                                    nc0Var2.f23552o = j2;
                                                    nc0Var2.f23553p = j3;
                                                    z5 = z14;
                                                    nc0Var2.f23554q = z5;
                                                    nc0Var2.f23555r = z12;
                                                    nc0Var2.f23558u = 5;
                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                        z2 = z5;
                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                } else {
                                                    if (nl8.m7654p0(str6)) {
                                                        if (rb0Var2 != null) {
                                                            ec0Var2 = rb0Var2.f30253g;
                                                        } else {
                                                            ec0Var2 = null;
                                                        }
                                                        if (ec0Var2 != null) {
                                                        }
                                                        if (rb0Var2 == null) {
                                                            z13 = z5;
                                                            xf5Var = xf5Var3;
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xf5Var2 = xf5Var3;
                                                        z13 = z5;
                                                        z22 z22VarM2788l1112 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                                        z22VarM2788l1112.mo878S(new fc0(this, (byte) 0));
                                                        z22VarM2788l1112.start();
                                                        nc0Var2.f23549l = null;
                                                        nc0Var2.f23550m = null;
                                                        nc0Var2.f23551n = z9;
                                                        nc0Var2.f23552o = j2;
                                                        nc0Var2.f23553p = j3;
                                                        nc0Var2.f23554q = false;
                                                        nc0Var2.f23555r = z12;
                                                        nc0Var2.f23558u = 6;
                                                        objM866C = z22VarM2788l1112.m866C(nc0Var2);
                                                        if (objM866C != obj) {
                                                            j4 = j2;
                                                            z2 = false;
                                                            nq7Var = (qq7) objM866C;
                                                            if (j4 == m5005n()) {
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                    break;
                                                                }
                                                                if (z2) {
                                                                    xf5Var2.mo11013g(null);
                                                                }
                                                                return nq7Var;
                                                            }
                                                            xf5Var = xf5Var2;
                                                            if (!z2) {
                                                                return nq7Var;
                                                            }
                                                            xf5Var.mo11013g(null);
                                                        }
                                                        z2 = z13;
                                                        nq7 nq7Var14 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                        return nq7Var14;
                                                    }
                                                    z14 = z5;
                                                    xf5Var = xf5Var3;
                                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                    nc0Var2.f23549l = null;
                                                    nc0Var2.f23550m = null;
                                                    nc0Var2.f23551n = z9;
                                                    nc0Var2.f23552o = j2;
                                                    nc0Var2.f23553p = j3;
                                                    z5 = z14;
                                                    nc0Var2.f23554q = z5;
                                                    nc0Var2.f23555r = z12;
                                                    nc0Var2.f23558u = 5;
                                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                                        z2 = z5;
                                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                        if (z2) {
                                                            xf5Var.mo11013g(null);
                                                        }
                                                    }
                                                }
                                                return nq7Var;
                                            }
                                            objM866C = new pq7(objM5003l);
                                            if (!z5) {
                                                return objM866C;
                                            }
                                        }
                                        xf5Var3.mo11013g(null);
                                        return objM866C;
                                    }
                                    return obj;
                                }
                                pq7Var = new pq7(str3);
                                obj2 = null;
                                z2 = z5;
                                nq7 nq7Var15 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                if (z2) {
                                    xf5Var.mo11013g(null);
                                }
                                return nq7Var15;
                            }
                            pq7Var = new nq7(sk5Var2);
                            obj2 = null;
                        }
                    }
                    xf5Var3.mo11013g(obj2);
                    return pq7Var;
                case 2:
                    boolean z19 = nc0Var2.f23555r;
                    boolean z20 = nc0Var2.f23554q;
                    jLongValue = nc0Var2.f23553p;
                    obj = obj3;
                    j = nc0Var2.f23552o;
                    boolean z21 = nc0Var2.f23551n;
                    str3 = nc0Var2.f23550m;
                    str4 = nc0Var2.f23549l;
                    try {
                        yy4.m12769w(objM866C);
                        mg8Var = mg8Var;
                        z7 = z21;
                        z8 = z19;
                        z5 = z20;
                        str5 = str3;
                        j2 = j;
                        z9 = z7;
                        j3 = jLongValue;
                        rb0Var2 = this.f14331y;
                        if (rb0Var2 != null) {
                            objM5003l = rb0Var2.f30247a;
                            if (objM5003l == null) {
                            }
                            if (objM5003l == null) {
                                pq7 pq7Var10 = new pq7(null);
                                if (z5) {
                                    xf5Var3.mo11013g(null);
                                }
                                return pq7Var10;
                            }
                            if (str4 == null) {
                                if (!m5012w(str4)) {
                                    objM866C = new nq7(sk5Var2);
                                    if (!z5) {
                                        return objM866C;
                                    }
                                } else if (str4.equals(objM5003l)) {
                                    if (!z14.m12812k(str5, objM5003l)) {
                                        if (rb0Var2 != null) {
                                        }
                                        objM866C = new pq7(objM5003l);
                                        if (!z5) {
                                            return objM866C;
                                        }
                                        break;
                                    }
                                    if (z9) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        if (z9) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        if (rb0Var2 != null) {
                                            ec0Var = rb0Var2.f30253g;
                                        } else {
                                            ec0Var = null;
                                        }
                                        if (rb0Var2 != null) {
                                        }
                                        if (rb0Var2 != null) {
                                            String str114 = rb0Var2.f30252f;
                                            if (ec0Var == null) {
                                            }
                                            break;
                                        }
                                        obj = obj;
                                        gc0Var = this.f14304D;
                                        w73Var = this.f14314h;
                                        if (gc0Var != null) {
                                            w73Var2 = w73Var;
                                            if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                                gc0Var2 = gc0Var;
                                            } else {
                                                gc0Var2 = null;
                                            }
                                            if (gc0Var2 != null) {
                                                qq7Var = gc0Var2.f10839b;
                                                if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                    sk5Var = sk5Var2;
                                                    z15 = z8;
                                                    if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                    }
                                                    z12 = z15;
                                                } else {
                                                    sk5Var = sk5Var2;
                                                    z15 = z8;
                                                }
                                                if (qq7Var instanceof pq7) {
                                                }
                                                nc0Var2.f23549l = null;
                                                nc0Var2.f23550m = null;
                                                nc0Var2.f23551n = z9;
                                                nc0Var2.f23552o = j2;
                                                nc0Var2.f23553p = j3;
                                                nc0Var2.f23554q = z5;
                                                nc0Var2.f23555r = z15;
                                                nc0Var2.f23558u = 4;
                                                objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                                if (objM866C != obj) {
                                                    z16 = z5;
                                                    if (z16) {
                                                    }
                                                    return objM866C;
                                                }
                                                return obj;
                                            }
                                            if (rb0Var2 != null) {
                                                str6 = rb0Var2.f30249c;
                                            } else {
                                                str6 = null;
                                            }
                                            if (str6 == null) {
                                                z14 = z5;
                                                xf5Var = xf5Var3;
                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                nc0Var2.f23549l = null;
                                                nc0Var2.f23550m = null;
                                                nc0Var2.f23551n = z9;
                                                nc0Var2.f23552o = j2;
                                                nc0Var2.f23553p = j3;
                                                z5 = z14;
                                                nc0Var2.f23554q = z5;
                                                nc0Var2.f23555r = z12;
                                                nc0Var2.f23558u = 5;
                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                    z2 = z5;
                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                    if (z2) {
                                                        xf5Var.mo11013g(null);
                                                    }
                                                }
                                                return obj;
                                            }
                                            if (nl8.m7654p0(str6)) {
                                                z14 = z5;
                                                xf5Var = xf5Var3;
                                                strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                                nc0Var2.f23549l = null;
                                                nc0Var2.f23550m = null;
                                                nc0Var2.f23551n = z9;
                                                nc0Var2.f23552o = j2;
                                                nc0Var2.f23553p = j3;
                                                z5 = z14;
                                                nc0Var2.f23554q = z5;
                                                nc0Var2.f23555r = z12;
                                                nc0Var2.f23558u = 5;
                                                if (m4996d(strM5641b, nc0Var2) != obj) {
                                                    z2 = z5;
                                                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                    if (z2) {
                                                        xf5Var.mo11013g(null);
                                                    }
                                                }
                                                return obj;
                                            }
                                            if (rb0Var2 != null) {
                                                ec0Var2 = rb0Var2.f30253g;
                                            } else {
                                                ec0Var2 = null;
                                            }
                                            if (ec0Var2 != null) {
                                            }
                                            if (rb0Var2 == null) {
                                                z13 = z5;
                                                xf5Var = xf5Var3;
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            xf5Var2 = xf5Var3;
                                            z13 = z5;
                                            z22 z22VarM2788l1113 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                            z22VarM2788l1113.mo878S(new fc0(this, (byte) 0));
                                            z22VarM2788l1113.start();
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            nc0Var2.f23554q = false;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 6;
                                            objM866C = z22VarM2788l1113.m866C(nc0Var2);
                                            if (objM866C != obj) {
                                                j4 = j2;
                                                z2 = false;
                                                nq7Var = (qq7) objM866C;
                                                if (j4 == m5005n()) {
                                                    if (!(nq7Var instanceof nq7)) {
                                                        nq7Var = new nq7(sk5Var);
                                                        break;
                                                    }
                                                    if (z2) {
                                                        xf5Var2.mo11013g(null);
                                                    }
                                                    return nq7Var;
                                                }
                                                xf5Var = xf5Var2;
                                                if (!z2) {
                                                    return nq7Var;
                                                }
                                                xf5Var.mo11013g(null);
                                            }
                                            return obj;
                                            return nq7Var;
                                        }
                                        w73Var2 = w73Var;
                                        sk5Var = sk5Var2;
                                        z12 = z8;
                                        if (rb0Var2 != null) {
                                            str6 = rb0Var2.f30249c;
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (nl8.m7654p0(str6)) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (rb0Var2 != null) {
                                            ec0Var2 = rb0Var2.f30253g;
                                        } else {
                                            ec0Var2 = null;
                                        }
                                        if (ec0Var2 != null) {
                                        }
                                        if (rb0Var2 == null) {
                                            z13 = z5;
                                            xf5Var = xf5Var3;
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        xf5Var2 = xf5Var3;
                                        z13 = z5;
                                        z22 z22VarM2788l1114 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                        z22VarM2788l1114.mo878S(new fc0(this, (byte) 0));
                                        z22VarM2788l1114.start();
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        nc0Var2.f23554q = false;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 6;
                                        objM866C = z22VarM2788l1114.m866C(nc0Var2);
                                        if (objM866C != obj) {
                                            j4 = j2;
                                            z2 = false;
                                            nq7Var = (qq7) objM866C;
                                            if (j4 == m5005n()) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    nq7Var = new nq7(sk5Var);
                                                    break;
                                                }
                                                if (z2) {
                                                    xf5Var2.mo11013g(null);
                                                }
                                                return nq7Var;
                                            }
                                            xf5Var = xf5Var2;
                                            if (!z2) {
                                                return nq7Var;
                                            }
                                            xf5Var.mo11013g(null);
                                        }
                                        return obj;
                                        return nq7Var;
                                    }
                                    objM866C = new pq7(objM5003l);
                                    if (!z5) {
                                        return objM866C;
                                    }
                                } else {
                                    if (rb0Var2 != null) {
                                    }
                                    objM866C = new pq7(objM5003l);
                                    if (!z5) {
                                        return objM866C;
                                    }
                                }
                                break;
                            } else {
                                if (!z14.m12812k(str5, objM5003l)) {
                                    if (rb0Var2 != null) {
                                    }
                                    objM866C = new pq7(objM5003l);
                                    if (!z5) {
                                        return objM866C;
                                    }
                                    break;
                                }
                                if (z9) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    if (z9) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (rb0Var2 != null) {
                                        ec0Var = rb0Var2.f30253g;
                                    } else {
                                        ec0Var = null;
                                    }
                                    if (rb0Var2 != null) {
                                    }
                                    if (rb0Var2 != null) {
                                        String str115 = rb0Var2.f30252f;
                                        if (ec0Var == null) {
                                        }
                                        break;
                                    }
                                    obj = obj;
                                    gc0Var = this.f14304D;
                                    w73Var = this.f14314h;
                                    if (gc0Var != null) {
                                        w73Var2 = w73Var;
                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                            gc0Var2 = gc0Var;
                                        } else {
                                            gc0Var2 = null;
                                        }
                                        if (gc0Var2 != null) {
                                            qq7Var = gc0Var2.f10839b;
                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                sk5Var = sk5Var2;
                                                z15 = z8;
                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                }
                                                z12 = z15;
                                            } else {
                                                sk5Var = sk5Var2;
                                                z15 = z8;
                                            }
                                            if (qq7Var instanceof pq7) {
                                            }
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z15;
                                            nc0Var2.f23558u = 4;
                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                            if (objM866C != obj) {
                                                z16 = z5;
                                                if (z16) {
                                                }
                                                return objM866C;
                                            }
                                            return obj;
                                        }
                                        if (rb0Var2 != null) {
                                            str6 = rb0Var2.f30249c;
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (nl8.m7654p0(str6)) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (rb0Var2 != null) {
                                            ec0Var2 = rb0Var2.f30253g;
                                        } else {
                                            ec0Var2 = null;
                                        }
                                        if (ec0Var2 != null) {
                                        }
                                        if (rb0Var2 == null) {
                                            z13 = z5;
                                            xf5Var = xf5Var3;
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        xf5Var2 = xf5Var3;
                                        z13 = z5;
                                        z22 z22VarM2788l1115 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                        z22VarM2788l1115.mo878S(new fc0(this, (byte) 0));
                                        z22VarM2788l1115.start();
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        nc0Var2.f23554q = false;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 6;
                                        objM866C = z22VarM2788l1115.m866C(nc0Var2);
                                        if (objM866C != obj) {
                                            j4 = j2;
                                            z2 = false;
                                            nq7Var = (qq7) objM866C;
                                            if (j4 == m5005n()) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    nq7Var = new nq7(sk5Var);
                                                    break;
                                                }
                                                if (z2) {
                                                    xf5Var2.mo11013g(null);
                                                }
                                                return nq7Var;
                                            }
                                            xf5Var = xf5Var2;
                                            if (!z2) {
                                                return nq7Var;
                                            }
                                            xf5Var.mo11013g(null);
                                        }
                                        return obj;
                                        return nq7Var;
                                    }
                                    w73Var2 = w73Var;
                                    sk5Var = sk5Var2;
                                    z12 = z8;
                                    if (rb0Var2 != null) {
                                        str6 = rb0Var2.f30249c;
                                    } else {
                                        str6 = null;
                                    }
                                    if (str6 == null) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (nl8.m7654p0(str6)) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (rb0Var2 != null) {
                                        ec0Var2 = rb0Var2.f30253g;
                                    } else {
                                        ec0Var2 = null;
                                    }
                                    if (ec0Var2 != null) {
                                    }
                                    if (rb0Var2 == null) {
                                        z13 = z5;
                                        xf5Var = xf5Var3;
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    xf5Var2 = xf5Var3;
                                    z13 = z5;
                                    z22 z22VarM2788l1116 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                    z22VarM2788l1116.mo878S(new fc0(this, (byte) 0));
                                    z22VarM2788l1116.start();
                                    nc0Var2.f23549l = null;
                                    nc0Var2.f23550m = null;
                                    nc0Var2.f23551n = z9;
                                    nc0Var2.f23552o = j2;
                                    nc0Var2.f23553p = j3;
                                    nc0Var2.f23554q = false;
                                    nc0Var2.f23555r = z12;
                                    nc0Var2.f23558u = 6;
                                    objM866C = z22VarM2788l1116.m866C(nc0Var2);
                                    if (objM866C != obj) {
                                        j4 = j2;
                                        z2 = false;
                                        nq7Var = (qq7) objM866C;
                                        if (j4 == m5005n()) {
                                            if (!(nq7Var instanceof nq7)) {
                                                nq7Var = new nq7(sk5Var);
                                                break;
                                            }
                                            if (z2) {
                                                xf5Var2.mo11013g(null);
                                            }
                                            return nq7Var;
                                        }
                                        xf5Var = xf5Var2;
                                        if (!z2) {
                                            return nq7Var;
                                        }
                                        xf5Var.mo11013g(null);
                                    }
                                    return obj;
                                    return nq7Var;
                                }
                                objM866C = new pq7(objM5003l);
                                if (!z5) {
                                    return objM866C;
                                }
                            }
                            xf5Var3.mo11013g(null);
                            return objM866C;
                            z2 = z5;
                            nq7 nq7Var16 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                            if (z2) {
                                xf5Var.mo11013g(null);
                            }
                            return nq7Var16;
                        }
                        objM5003l = (String) mg8Var2.getValue();
                        if (objM5003l == null) {
                            objM5003l = m5003l();
                        }
                        if (objM5003l == null) {
                            pq7 pq7Var11 = new pq7(null);
                            if (z5) {
                                xf5Var3.mo11013g(null);
                            }
                            return pq7Var11;
                        }
                        if (str4 == null) {
                            if (!m5012w(str4)) {
                                objM866C = new nq7(sk5Var2);
                                if (!z5) {
                                    return objM866C;
                                }
                            } else if (str4.equals(objM5003l)) {
                                if (!z14.m12812k(str5, objM5003l)) {
                                    if (rb0Var2 != null) {
                                    }
                                    objM866C = new pq7(objM5003l);
                                    if (!z5) {
                                        return objM866C;
                                    }
                                    break;
                                }
                                if (z9) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    if (z9) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (rb0Var2 != null) {
                                        ec0Var = rb0Var2.f30253g;
                                    } else {
                                        ec0Var = null;
                                    }
                                    if (rb0Var2 != null) {
                                    }
                                    if (rb0Var2 != null) {
                                        String str116 = rb0Var2.f30252f;
                                        if (ec0Var == null) {
                                        }
                                        break;
                                    }
                                    obj = obj;
                                    gc0Var = this.f14304D;
                                    w73Var = this.f14314h;
                                    if (gc0Var != null) {
                                        w73Var2 = w73Var;
                                        if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                            gc0Var2 = gc0Var;
                                        } else {
                                            gc0Var2 = null;
                                        }
                                        if (gc0Var2 != null) {
                                            qq7Var = gc0Var2.f10839b;
                                            if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                                sk5Var = sk5Var2;
                                                z15 = z8;
                                                if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                                }
                                                z12 = z15;
                                            } else {
                                                sk5Var = sk5Var2;
                                                z15 = z8;
                                            }
                                            if (qq7Var instanceof pq7) {
                                            }
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z15;
                                            nc0Var2.f23558u = 4;
                                            objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                            if (objM866C != obj) {
                                                z16 = z5;
                                                if (z16) {
                                                }
                                                return objM866C;
                                            }
                                            return obj;
                                        }
                                        if (rb0Var2 != null) {
                                            str6 = rb0Var2.f30249c;
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (nl8.m7654p0(str6)) {
                                            z14 = z5;
                                            xf5Var = xf5Var3;
                                            strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                            nc0Var2.f23549l = null;
                                            nc0Var2.f23550m = null;
                                            nc0Var2.f23551n = z9;
                                            nc0Var2.f23552o = j2;
                                            nc0Var2.f23553p = j3;
                                            z5 = z14;
                                            nc0Var2.f23554q = z5;
                                            nc0Var2.f23555r = z12;
                                            nc0Var2.f23558u = 5;
                                            if (m4996d(strM5641b, nc0Var2) != obj) {
                                                z2 = z5;
                                                nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                                if (z2) {
                                                    xf5Var.mo11013g(null);
                                                }
                                            }
                                            return obj;
                                        }
                                        if (rb0Var2 != null) {
                                            ec0Var2 = rb0Var2.f30253g;
                                        } else {
                                            ec0Var2 = null;
                                        }
                                        if (ec0Var2 != null) {
                                        }
                                        if (rb0Var2 == null) {
                                            z13 = z5;
                                            xf5Var = xf5Var3;
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        xf5Var2 = xf5Var3;
                                        z13 = z5;
                                        z22 z22VarM2788l1117 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                        z22VarM2788l1117.mo878S(new fc0(this, (byte) 0));
                                        z22VarM2788l1117.start();
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        nc0Var2.f23554q = false;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 6;
                                        objM866C = z22VarM2788l1117.m866C(nc0Var2);
                                        if (objM866C != obj) {
                                            j4 = j2;
                                            z2 = false;
                                            nq7Var = (qq7) objM866C;
                                            if (j4 == m5005n()) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    nq7Var = new nq7(sk5Var);
                                                    break;
                                                }
                                                if (z2) {
                                                    xf5Var2.mo11013g(null);
                                                }
                                                return nq7Var;
                                            }
                                            xf5Var = xf5Var2;
                                            if (!z2) {
                                                return nq7Var;
                                            }
                                            xf5Var.mo11013g(null);
                                        }
                                        return obj;
                                        return nq7Var;
                                    }
                                    w73Var2 = w73Var;
                                    sk5Var = sk5Var2;
                                    z12 = z8;
                                    if (rb0Var2 != null) {
                                        str6 = rb0Var2.f30249c;
                                    } else {
                                        str6 = null;
                                    }
                                    if (str6 == null) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (nl8.m7654p0(str6)) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (rb0Var2 != null) {
                                        ec0Var2 = rb0Var2.f30253g;
                                    } else {
                                        ec0Var2 = null;
                                    }
                                    if (ec0Var2 != null) {
                                    }
                                    if (rb0Var2 == null) {
                                        z13 = z5;
                                        xf5Var = xf5Var3;
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    xf5Var2 = xf5Var3;
                                    z13 = z5;
                                    z22 z22VarM2788l1118 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                    z22VarM2788l1118.mo878S(new fc0(this, (byte) 0));
                                    z22VarM2788l1118.start();
                                    nc0Var2.f23549l = null;
                                    nc0Var2.f23550m = null;
                                    nc0Var2.f23551n = z9;
                                    nc0Var2.f23552o = j2;
                                    nc0Var2.f23553p = j3;
                                    nc0Var2.f23554q = false;
                                    nc0Var2.f23555r = z12;
                                    nc0Var2.f23558u = 6;
                                    objM866C = z22VarM2788l1118.m866C(nc0Var2);
                                    if (objM866C != obj) {
                                        j4 = j2;
                                        z2 = false;
                                        nq7Var = (qq7) objM866C;
                                        if (j4 == m5005n()) {
                                            if (!(nq7Var instanceof nq7)) {
                                                nq7Var = new nq7(sk5Var);
                                                break;
                                            }
                                            if (z2) {
                                                xf5Var2.mo11013g(null);
                                            }
                                            return nq7Var;
                                        }
                                        xf5Var = xf5Var2;
                                        if (!z2) {
                                            return nq7Var;
                                        }
                                        xf5Var.mo11013g(null);
                                    }
                                    return obj;
                                    z2 = z13;
                                    nq7 nq7Var17 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                    if (z2) {
                                        xf5Var.mo11013g(null);
                                    }
                                    return nq7Var17;
                                    return nq7Var;
                                }
                                objM866C = new pq7(objM5003l);
                                if (!z5) {
                                    return objM866C;
                                }
                            } else {
                                if (rb0Var2 != null) {
                                }
                                objM866C = new pq7(objM5003l);
                                if (!z5) {
                                    return objM866C;
                                }
                            }
                            break;
                        } else {
                            if (!z14.m12812k(str5, objM5003l)) {
                                if (rb0Var2 != null) {
                                }
                                objM866C = new pq7(objM5003l);
                                if (!z5) {
                                    return objM866C;
                                }
                                break;
                            }
                            if (z9) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (!z10) {
                                if (z9) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (rb0Var2 != null) {
                                    ec0Var = rb0Var2.f30253g;
                                } else {
                                    ec0Var = null;
                                }
                                if (rb0Var2 != null) {
                                }
                                if (rb0Var2 != null) {
                                    String str117 = rb0Var2.f30252f;
                                    if (ec0Var == null) {
                                    }
                                    break;
                                }
                                obj = obj;
                                gc0Var = this.f14304D;
                                w73Var = this.f14314h;
                                if (gc0Var != null) {
                                    w73Var2 = w73Var;
                                    if (z14.m12812k(gc0Var.f10838a, m5004m())) {
                                        gc0Var2 = gc0Var;
                                    } else {
                                        gc0Var2 = null;
                                    }
                                    if (gc0Var2 != null) {
                                        qq7Var = gc0Var2.f10839b;
                                        if (j3 == ((Number) mg8Var.getValue()).longValue()) {
                                            sk5Var = sk5Var2;
                                            z15 = z8;
                                            if (((Number) w73Var2.mo240b()).longValue() < this.f14305E) {
                                            }
                                            z12 = z15;
                                        } else {
                                            sk5Var = sk5Var2;
                                            z15 = z8;
                                        }
                                        if (qq7Var instanceof pq7) {
                                        }
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z15;
                                        nc0Var2.f23558u = 4;
                                        objM866C = m4989H(qq7Var, rb0Var2, z11, nc0Var2);
                                        if (objM866C != obj) {
                                            z16 = z5;
                                            if (z16) {
                                            }
                                            return objM866C;
                                        }
                                        return obj;
                                    }
                                    if (rb0Var2 != null) {
                                        str6 = rb0Var2.f30249c;
                                    } else {
                                        str6 = null;
                                    }
                                    if (str6 == null) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (nl8.m7654p0(str6)) {
                                        z14 = z5;
                                        xf5Var = xf5Var3;
                                        strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                        nc0Var2.f23549l = null;
                                        nc0Var2.f23550m = null;
                                        nc0Var2.f23551n = z9;
                                        nc0Var2.f23552o = j2;
                                        nc0Var2.f23553p = j3;
                                        z5 = z14;
                                        nc0Var2.f23554q = z5;
                                        nc0Var2.f23555r = z12;
                                        nc0Var2.f23558u = 5;
                                        if (m4996d(strM5641b, nc0Var2) != obj) {
                                            z2 = z5;
                                            nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                            if (z2) {
                                                xf5Var.mo11013g(null);
                                            }
                                        }
                                        return obj;
                                    }
                                    if (rb0Var2 != null) {
                                        ec0Var2 = rb0Var2.f30253g;
                                    } else {
                                        ec0Var2 = null;
                                    }
                                    if (ec0Var2 != null) {
                                    }
                                    if (rb0Var2 == null) {
                                        z13 = z5;
                                        xf5Var = xf5Var3;
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    xf5Var2 = xf5Var3;
                                    z13 = z5;
                                    z22 z22VarM2788l1119 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                    z22VarM2788l1119.mo878S(new fc0(this, (byte) 0));
                                    z22VarM2788l1119.start();
                                    nc0Var2.f23549l = null;
                                    nc0Var2.f23550m = null;
                                    nc0Var2.f23551n = z9;
                                    nc0Var2.f23552o = j2;
                                    nc0Var2.f23553p = j3;
                                    nc0Var2.f23554q = false;
                                    nc0Var2.f23555r = z12;
                                    nc0Var2.f23558u = 6;
                                    objM866C = z22VarM2788l1119.m866C(nc0Var2);
                                    if (objM866C != obj) {
                                        j4 = j2;
                                        z2 = false;
                                        nq7Var = (qq7) objM866C;
                                        if (j4 == m5005n()) {
                                            if (!(nq7Var instanceof nq7)) {
                                                nq7Var = new nq7(sk5Var);
                                                break;
                                            }
                                            if (z2) {
                                                xf5Var2.mo11013g(null);
                                            }
                                            return nq7Var;
                                        }
                                        xf5Var = xf5Var2;
                                        if (!z2) {
                                            return nq7Var;
                                        }
                                        xf5Var.mo11013g(null);
                                    }
                                    return obj;
                                    return nq7Var;
                                }
                                w73Var2 = w73Var;
                                sk5Var = sk5Var2;
                                z12 = z8;
                                if (rb0Var2 != null) {
                                    str6 = rb0Var2.f30249c;
                                } else {
                                    str6 = null;
                                }
                                if (str6 == null) {
                                    z14 = z5;
                                    xf5Var = xf5Var3;
                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                    nc0Var2.f23549l = null;
                                    nc0Var2.f23550m = null;
                                    nc0Var2.f23551n = z9;
                                    nc0Var2.f23552o = j2;
                                    nc0Var2.f23553p = j3;
                                    z5 = z14;
                                    nc0Var2.f23554q = z5;
                                    nc0Var2.f23555r = z12;
                                    nc0Var2.f23558u = 5;
                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                        z2 = z5;
                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                        if (z2) {
                                            xf5Var.mo11013g(null);
                                        }
                                    }
                                    return obj;
                                }
                                if (nl8.m7654p0(str6)) {
                                    z14 = z5;
                                    xf5Var = xf5Var3;
                                    strM5641b = jd4.m5641b(mc4.f21853qe, new Object[0]);
                                    nc0Var2.f23549l = null;
                                    nc0Var2.f23550m = null;
                                    nc0Var2.f23551n = z9;
                                    nc0Var2.f23552o = j2;
                                    nc0Var2.f23553p = j3;
                                    z5 = z14;
                                    nc0Var2.f23554q = z5;
                                    nc0Var2.f23555r = z12;
                                    nc0Var2.f23558u = 5;
                                    if (m4996d(strM5641b, nc0Var2) != obj) {
                                        z2 = z5;
                                        nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                                        if (z2) {
                                            xf5Var.mo11013g(null);
                                        }
                                    }
                                    return obj;
                                }
                                if (rb0Var2 != null) {
                                    ec0Var2 = rb0Var2.f30253g;
                                } else {
                                    ec0Var2 = null;
                                }
                                if (ec0Var2 != null) {
                                }
                                if (rb0Var2 == null) {
                                    z13 = z5;
                                    xf5Var = xf5Var3;
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                xf5Var2 = xf5Var3;
                                z13 = z5;
                                z22 z22VarM2788l11110 = e65.m2788l(this.f14316j, null, cp1.f4895j, new t60((byte) 1, j2, null, this, rb0Var2, z11), 1);
                                z22VarM2788l11110.mo878S(new fc0(this, (byte) 0));
                                z22VarM2788l11110.start();
                                nc0Var2.f23549l = null;
                                nc0Var2.f23550m = null;
                                nc0Var2.f23551n = z9;
                                nc0Var2.f23552o = j2;
                                nc0Var2.f23553p = j3;
                                nc0Var2.f23554q = false;
                                nc0Var2.f23555r = z12;
                                nc0Var2.f23558u = 6;
                                objM866C = z22VarM2788l11110.m866C(nc0Var2);
                                if (objM866C != obj) {
                                    j4 = j2;
                                    z2 = false;
                                    nq7Var = (qq7) objM866C;
                                    if (j4 == m5005n()) {
                                        if (!(nq7Var instanceof nq7)) {
                                            nq7Var = new nq7(sk5Var);
                                            break;
                                        }
                                        if (z2) {
                                            xf5Var2.mo11013g(null);
                                        }
                                        return nq7Var;
                                    }
                                    xf5Var = xf5Var2;
                                    if (!z2) {
                                        return nq7Var;
                                    }
                                    xf5Var.mo11013g(null);
                                }
                                return obj;
                                z2 = z13;
                                nq7 nq7Var18 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                                if (z2) {
                                    xf5Var.mo11013g(null);
                                }
                                return nq7Var18;
                                return nq7Var;
                            }
                            objM866C = new pq7(objM5003l);
                            if (!z5) {
                                return objM866C;
                            }
                        }
                        xf5Var3.mo11013g(null);
                        return objM866C;
                    } catch (IOException unused14) {
                        z2 = z20;
                        xf5Var = xf5Var3;
                        nq7 nq7Var19 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                        if (z2) {
                            xf5Var.mo11013g(null);
                        }
                        return nq7Var19;
                    } catch (Throwable th14) {
                        th = th14;
                        z3 = z20;
                        xf5Var = xf5Var3;
                        if (z3) {
                            xf5Var.mo11013g(null);
                        }
                        throw th;
                    }
                    z2 = z5;
                    nq7 nq7Var110 = new nq7(new tk5(new IOException(jd4.m5641b(mc4.f21222B3, new Object[0]))));
                    if (z2) {
                        xf5Var.mo11013g(null);
                    }
                    return nq7Var110;
                case 3:
                    z17 = nc0Var2.f23554q;
                    yy4.m12769w(objM866C);
                    if (!z17) {
                        return objM866C;
                    }
                    xf5Var3.mo11013g(null);
                    return objM866C;
                case 4:
                    z16 = nc0Var2.f23554q;
                    yy4.m12769w(objM866C);
                    if (z16) {
                        xf5Var3.mo11013g(null);
                    }
                    return objM866C;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    z2 = nc0Var2.f23554q;
                    yy4.m12769w(objM866C);
                    xf5Var = xf5Var3;
                    nq7Var = new nq7(new pk5(401, jd4.m5641b(mc4.f21786mb, new Object[0]), null, "INVALID_REFRESH_TOKEN", 4));
                    if (z2) {
                        xf5Var.mo11013g(null);
                    }
                    return nq7Var;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    z2 = nc0Var2.f23554q;
                    j4 = nc0Var2.f23552o;
                    yy4.m12769w(objM866C);
                    sk5Var = sk5Var2;
                    xf5Var2 = xf5Var3;
                    nq7Var = (qq7) objM866C;
                    if (j4 == m5005n()) {
                        xf5Var = xf5Var2;
                        if (!z2) {
                            return nq7Var;
                        }
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    }
                    if (!(nq7Var instanceof nq7)) {
                        nq7Var = new nq7(sk5Var);
                        break;
                    }
                    if (z2) {
                        xf5Var2.mo11013g(null);
                    }
                    return nq7Var;
                default:
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (IOException unused15) {
        } catch (Throwable th15) {
            th = th15;
            xf5Var = xf5Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m5002k(nn1 nn1Var) throws Throwable {
        oc0 oc0Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        xf5 xf5Var3;
        String str;
        Object objMo240b;
        C0124d8 c0124d8;
        if (nn1Var instanceof oc0) {
            oc0Var = (oc0) nn1Var;
            int i = oc0Var.f25177p;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc0Var.f25177p = i - Integer.MIN_VALUE;
            } else {
                oc0Var = new oc0(this, nn1Var);
            }
        } else {
            oc0Var = new oc0(this, nn1Var);
        }
        Object obj = oc0Var.f25175n;
        int i2 = oc0Var.f25177p;
        gv1 gv1Var = this.f14308b;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f14326t;
                oc0Var.f25173l = xf5Var;
                oc0Var.f25177p = 1;
                if (xf5Var.mo11012f(oc0Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    objMo240b = oc0Var.f25174m;
                    xf5Var2 = oc0Var.f25173l;
                    try {
                        yy4.m12769w(obj);
                        str = (String) objMo240b;
                        xf5Var3 = xf5Var2;
                        xf5Var3.mo11013g(null);
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                xf5Var3 = oc0Var.f25173l;
                try {
                    yy4.m12769w(obj);
                    str = (String) ((te5) obj).m10259c(f14299H);
                    if (str != null || nl8.m7654p0(str)) {
                        objMo240b = this.f14315i.mo240b();
                        c0124d8 = new C0124d8((String) objMo240b, null, (byte) 1);
                        oc0Var.f25173l = xf5Var3;
                        oc0Var.f25174m = objMo240b;
                        oc0Var.f25177p = 3;
                        if (fy4.m3733T(gv1Var, c0124d8, oc0Var) != ap1Var) {
                            xf5Var2 = xf5Var3;
                            str = (String) objMo240b;
                            xf5Var3 = xf5Var2;
                        }
                        return ap1Var;
                    }
                    xf5Var3.mo11013g(null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2 = xf5Var3;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var4 = oc0Var.f25173l;
            yy4.m12769w(obj);
            xf5Var = xf5Var4;
            ex2 data = gv1Var.getData();
            oc0Var.f25173l = xf5Var;
            oc0Var.f25177p = 2;
            Object objM6767t = ld0.m6767t(data, oc0Var);
            if (objM6767t != ap1Var) {
                xf5Var3 = xf5Var;
                obj = objM6767t;
                str = (String) ((te5) obj).m10259c(f14299H);
                if (str != null) {
                }
                objMo240b = this.f14315i.mo240b();
                c0124d8 = new C0124d8((String) objMo240b, null, (byte) 1);
                oc0Var.f25173l = xf5Var3;
                oc0Var.f25174m = objMo240b;
                oc0Var.f25177p = 3;
                if (fy4.m3733T(gv1Var, c0124d8, oc0Var) != ap1Var) {
                    xf5Var2 = xf5Var3;
                    str = (String) objMo240b;
                    xf5Var3 = xf5Var2;
                    xf5Var3.mo11013g(null);
                    return str;
                }
            }
            return ap1Var;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m5003l() {
        String str;
        rb0 rb0Var = this.f14331y;
        if (rb0Var != null) {
            if (!rb0Var.f30254h) {
                rb0Var = null;
            }
            if (rb0Var != null && (str = rb0Var.f30247a) != null) {
                return str;
            }
        }
        return this.f14332z;
    }

    /* JADX INFO: renamed from: m */
    public final String m5004m() {
        String str;
        rb0 rb0Var = this.f14331y;
        return (rb0Var == null || (str = rb0Var.f30252f) == null) ? m5003l() : str;
    }

    /* JADX INFO: renamed from: n */
    public final long m5005n() {
        return ((Number) this.f14306F.getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:27:0x0064, B:29:0x006c, B:31:0x0076, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:38:0x008f, B:40:0x00a0, B:39:0x0098), top: B:54:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:27:0x0064, B:29:0x006c, B:31:0x0076, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:38:0x008f, B:40:0x00a0, B:39:0x0098), top: B:54:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:27:0x0064, B:29:0x006c, B:31:0x0076, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:38:0x008f, B:40:0x00a0, B:39:0x0098), top: B:54:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:27:0x0064, B:29:0x006c, B:31:0x0076, B:32:0x007a, B:34:0x0080, B:36:0x0086, B:38:0x008f, B:40:0x00a0, B:39:0x0098), top: B:54:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m5006o(String str, String str2, nn1 nn1Var) throws Throwable {
        pc0 pc0Var;
        String str3;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        String strM5641b;
        if (nn1Var instanceof pc0) {
            pc0Var = (pc0) nn1Var;
            int i = pc0Var.f27098q;
            if ((i & Integer.MIN_VALUE) != 0) {
                pc0Var.f27098q = i - Integer.MIN_VALUE;
            } else {
                pc0Var = new pc0(this, nn1Var);
            }
        } else {
            pc0Var = new pc0(this, nn1Var);
        }
        Object obj = pc0Var.f27096o;
        int i2 = pc0Var.f27098q;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                if (this.f14301A || !jd0.f16061b.contains(str2)) {
                    return dc9Var;
                }
                pc0Var.f27093l = str;
                pc0Var.f27094m = str2;
                xf5 xf5Var3 = this.f14325s;
                pc0Var.f27095n = xf5Var3;
                pc0Var.f27098q = 1;
                if (xf5Var3.mo11012f(pc0Var) != obj2) {
                    str3 = str;
                    xf5Var = xf5Var3;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = pc0Var.f27095n;
                try {
                    yy4.m12769w(obj);
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = pc0Var.f27095n;
            str2 = pc0Var.f27094m;
            str3 = pc0Var.f27093l;
            yy4.m12769w(obj);
            if (z14.m12812k(str2, "SESSION_REQUIRED")) {
                String strM5003l = (String) this.f14319m.getValue();
                if (strM5003l == null) {
                    strM5003l = m5003l();
                }
                if (z14.m12812k(str3, strM5003l)) {
                    if (m5012w(str3)) {
                        if (z14.m12812k(str2, "USER_BLOCKED_OR_NOT_FOUND")) {
                            strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                        } else {
                            strM5641b = jd4.m5641b(mc4.f21837pe, new Object[0]);
                        }
                        pc0Var.f27093l = null;
                        pc0Var.f27094m = null;
                        pc0Var.f27095n = xf5Var;
                        pc0Var.f27098q = 2;
                        if (m4996d(strM5641b, pc0Var) != obj2) {
                            xf5Var2 = xf5Var;
                            xf5Var = xf5Var2;
                        }
                        return obj2;
                    }
                }
            } else if (m5012w(str3)) {
                if (z14.m12812k(str2, "USER_BLOCKED_OR_NOT_FOUND")) {
                    strM5641b = jd4.m5641b(mc4.f21321Hc, new Object[0]);
                } else {
                    strM5641b = jd4.m5641b(mc4.f21837pe, new Object[0]);
                }
                pc0Var.f27093l = null;
                pc0Var.f27094m = null;
                pc0Var.f27095n = xf5Var;
                pc0Var.f27098q = 2;
                if (m4996d(strM5641b, pc0Var) != obj2) {
                    xf5Var2 = xf5Var;
                    xf5Var = xf5Var2;
                }
                return obj2;
            }
            xf5Var.mo11013g(null);
            return dc9Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ae A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:101:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8 A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1 A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cc A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d3 A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e1 A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[Catch: all -> 0x01f1, IOException -> 0x01f4, PHI: r1 r3
  0x00ca: PHI (r1v9 te5) = (r1v8 te5), (r1v13 te5) binds: [B:49:0x00c8, B:35:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r3v8 ??) = (r3v37 ??), (r3v10 ??) binds: [B:49:0x00c8, B:35:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[Catch: all -> 0x01f1, IOException -> 0x01f4, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3 A[Catch: all -> 0x01f1, IOException -> 0x01f4, TRY_LEAVE, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9 A[Catch: all -> 0x01f1, IOException -> 0x01f4, TRY_ENTER, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f A[Catch: all -> 0x01f1, IOException -> 0x01f4, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0119 A[Catch: all -> 0x01f1, IOException -> 0x01f4, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124 A[Catch: all -> 0x01f1, IOException -> 0x01f4, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x015a A[Catch: all -> 0x01f1, IOException -> 0x01f4, PHI: r1 r3
  0x015a: PHI (r1v24 rb0) = (r1v15 rb0), (r1v19 rb0), (r1v25 rb0) binds: [B:67:0x010d, B:79:0x0159, B:78:0x0156] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r3v15 ??) = (r3v34 ??), (r3v35 ??), (r3v17 ??) binds: [B:67:0x010d, B:79:0x0159, B:78:0x0156] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0170 A[DONT_INVERT, PHI: r1 r3
  0x0170: PHI (r1v26 rb0) = (r1v24 rb0), (r1v29 rb0) binds: [B:81:0x016e, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r3v19 ??) = (r3v33 ??), (r3v23 ??) binds: [B:81:0x016e, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0172 A[Catch: all -> 0x01f1, IOException -> 0x01f4, TRY_LEAVE, TryCatch #11 {IOException -> 0x01f4, all -> 0x01f1, blocks: (B:83:0x0172, B:80:0x015a, B:66:0x010b, B:68:0x010f, B:70:0x0119, B:75:0x0124, B:50:0x00ca, B:52:0x00ce, B:56:0x00df, B:58:0x00e3, B:63:0x00f9, B:40:0x008c, B:48:0x00b9), top: B:142:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0185  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e  */
    /* JADX WARN: Code duplicated, block: B:91:0x019c A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a5 A[Catch: IOException -> 0x01fa, all -> 0x020e, TryCatch #3 {IOException -> 0x01fa, blocks: (B:13:0x0039, B:87:0x018b, B:89:0x0191, B:91:0x019c, B:93:0x01a0, B:95:0x01a5, B:100:0x01ae, B:102:0x01b2, B:104:0x01b8, B:109:0x01c1, B:111:0x01c5, B:113:0x01cc, B:117:0x01d3, B:119:0x01dd, B:123:0x01ea, B:120:0x01e1, B:121:0x01e8, B:31:0x0074, B:61:0x00f1), top: B:139:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ab  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [aw1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [xf5] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4, types: [xf5] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r25v0, types: [id0] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [nn1, qc0] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v8, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v0, types: [ih] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: r */
    public final Object m5007r(nn1 nn1Var) throws Throwable {
        ?? qc0Var;
        ?? r2;
        ?? r1;
        Object objM6767t;
        ?? r3;
        te5 te5Var;
        ?? r12;
        ?? r4;
        boolean z;
        Object objM5100a;
        te5 te5Var2;
        ?? r5;
        ?? r6;
        rb0 rb0Var;
        String str;
        String str2;
        rb0 rb0Var2;
        ?? r7;
        rb0 rb0Var3;
        ?? r8;
        C0650rh c0650rh;
        ?? r9;
        ?? r10;
        rb0 rb0Var4;
        String str3;
        Object objM4990I;
        ?? r11;
        String str4;
        String str5;
        t07 t07Var;
        String str6;
        long jM5005n;
        rb0 rb0Var5;
        rb0 rb0Var6;
        String str7;
        if (nn1Var instanceof qc0) {
            qc0 qc0Var2 = (qc0) nn1Var;
            int i = qc0Var2.f28591r;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc0Var2.f28591r = i - Integer.MIN_VALUE;
                qc0Var = qc0Var2;
            } else {
                qc0Var = new qc0(this, nn1Var);
            }
        } else {
            qc0Var = new qc0(this, nn1Var);
        }
        Object obj = qc0Var.f28589p;
        int i2 = qc0Var.f28591r;
        ?? r13 = this.f14312f;
        gv1 gv1Var = this.f14308b;
        mg8 mg8Var = this.f14327u;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    switch (i2) {
                        case 0:
                            yy4.m12769w(obj);
                            ?? r14 = this.f14325s;
                            qc0Var.f28585l = r14;
                            qc0Var.f28591r = 1;
                            Object objMo11012f = r14.mo11012f(qc0Var);
                            r1 = r14;
                            if (objMo11012f != ap1Var) {
                                try {
                                    ex2 data = gv1Var.getData();
                                    qc0Var.f28585l = r1;
                                    qc0Var.f28591r = 2;
                                    objM6767t = ld0.m6767t(data, qc0Var);
                                    if (objM6767t != ap1Var) {
                                        r3 = r1;
                                        obj = objM6767t;
                                        te5Var = (te5) obj;
                                        r12 = this.f14309c;
                                        qc0Var.f28585l = r3;
                                        qc0Var.f28586m = te5Var;
                                        qc0Var.f28591r = 3;
                                        r4 = r3;
                                        if (r12.m650c(qc0Var) != ap1Var) {
                                            if (!this.f14329w || z14.m12812k(te5Var.m10259c(f14300I), Boolean.TRUE)) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            this.f14329w = z;
                                            if (z) {
                                                qc0Var.f28585l = r4;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28591r = 4;
                                                if (m4998f(true, qc0Var) != ap1Var) {
                                                    r5 = r4;
                                                    m4995c();
                                                    mg8Var.m7180l(null);
                                                    r2 = r5;
                                                    dc9 dc9Var = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var;
                                                }
                                            } else {
                                                qc0Var.f28585l = r4;
                                                qc0Var.f28586m = te5Var;
                                                qc0Var.f28591r = 5;
                                                objM5100a = r13.m5100a(qc0Var);
                                                if (objM5100a != ap1Var) {
                                                    te5Var2 = te5Var;
                                                    obj = objM5100a;
                                                    r6 = r4;
                                                    rb0Var = (rb0) obj;
                                                    r8 = r6;
                                                    if (rb0Var != null) {
                                                        c0650rh = new C0650rh(2, null, (byte) 2);
                                                        qc0Var.f28585l = r8;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = rb0Var;
                                                        qc0Var.f28588o = null;
                                                        qc0Var.f28591r = 7;
                                                        r9 = r8;
                                                        if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                            if (rb0Var != null) {
                                                                qc0Var.f28585l = r9;
                                                                qc0Var.f28586m = null;
                                                                qc0Var.f28587n = null;
                                                                qc0Var.f28588o = rb0Var;
                                                                qc0Var.f28591r = 8;
                                                                objM4990I = m4990I(rb0Var, qc0Var);
                                                                if (objM4990I != ap1Var) {
                                                                    ?? r24 = r9;
                                                                    rb0Var4 = rb0Var;
                                                                    obj = objM4990I;
                                                                    r11 = r24;
                                                                    str3 = (String) obj;
                                                                    r10 = r11;
                                                                }
                                                            } else {
                                                                r10 = r9;
                                                                rb0Var4 = rb0Var;
                                                                str3 = null;
                                                            }
                                                            this.f14331y = rb0Var4;
                                                            this.f14302B.m7181m(null, co2.f4694i);
                                                            if (rb0Var4 != null && (str7 = rb0Var4.f30247a) != null) {
                                                                m4986E(str7);
                                                            }
                                                            if (rb0Var4 == null) {
                                                                str4 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var6 = rb0Var4;
                                                                } else {
                                                                    rb0Var6 = null;
                                                                }
                                                                if (rb0Var6 != null) {
                                                                    str4 = rb0Var6.f30247a;
                                                                } else {
                                                                    str4 = null;
                                                                }
                                                            }
                                                            this.f14332z = str4;
                                                            mg8 mg8Var2 = this.f14319m;
                                                            if (rb0Var4 == null) {
                                                                str5 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var5 = null;
                                                                } else {
                                                                    rb0Var5 = rb0Var4;
                                                                }
                                                                if (rb0Var5 != null) {
                                                                    str5 = rb0Var5.f30247a;
                                                                } else {
                                                                    str5 = null;
                                                                }
                                                            }
                                                            mg8Var2.m7180l(str5);
                                                            mg8 mg8Var3 = this.f14321o;
                                                            if (rb0Var4 == null) {
                                                                t07Var = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var4 = null;
                                                                }
                                                                if (rb0Var4 != null) {
                                                                    str6 = rb0Var4.f30252f;
                                                                    jM5005n = m5005n();
                                                                    if (str3 != null) {
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    t07Var = new t07(jM5005n, str6, str3);
                                                                } else {
                                                                    t07Var = null;
                                                                }
                                                            }
                                                            mg8Var3.m7180l(t07Var);
                                                            mg8Var.m7180l(null);
                                                            r2 = r10;
                                                            dc9 dc9Var2 = dc9.f5870a;
                                                            r2.mo11013g(null);
                                                            return dc9Var2;
                                                        }
                                                    } else {
                                                        str = (String) te5Var2.m10259c(f14298G);
                                                        if (str != null) {
                                                            if (nl8.m7654p0(str)) {
                                                                str2 = null;
                                                            } else {
                                                                str2 = str;
                                                            }
                                                            if (str2 != null) {
                                                                rb0Var2 = new rb0(str2, null, null, null, null, (String) this.f14315i.mo240b(), false, null, null, null, 8158);
                                                                qc0Var.f28585l = r6;
                                                                qc0Var.f28586m = null;
                                                                qc0Var.f28587n = null;
                                                                qc0Var.f28588o = rb0Var2;
                                                                qc0Var.f28591r = 6;
                                                                if (r13.m5101b(rb0Var2, qc0Var) != ap1Var) {
                                                                    r7 = r6;
                                                                    rb0Var3 = rb0Var2;
                                                                    rb0Var = rb0Var3;
                                                                    r8 = r7;
                                                                    c0650rh = new C0650rh(2, null, (byte) 2);
                                                                    qc0Var.f28585l = r8;
                                                                    qc0Var.f28586m = null;
                                                                    qc0Var.f28587n = rb0Var;
                                                                    qc0Var.f28588o = null;
                                                                    qc0Var.f28591r = 7;
                                                                    r9 = r8;
                                                                    if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                                        if (rb0Var != null) {
                                                                            qc0Var.f28585l = r9;
                                                                            qc0Var.f28586m = null;
                                                                            qc0Var.f28587n = null;
                                                                            qc0Var.f28588o = rb0Var;
                                                                            qc0Var.f28591r = 8;
                                                                            objM4990I = m4990I(rb0Var, qc0Var);
                                                                            if (objM4990I != ap1Var) {
                                                                                ?? r25 = r9;
                                                                                rb0Var4 = rb0Var;
                                                                                obj = objM4990I;
                                                                                r11 = r25;
                                                                                str3 = (String) obj;
                                                                                r10 = r11;
                                                                            }
                                                                        } else {
                                                                            r10 = r9;
                                                                            rb0Var4 = rb0Var;
                                                                            str3 = null;
                                                                        }
                                                                        this.f14331y = rb0Var4;
                                                                        this.f14302B.m7181m(null, co2.f4694i);
                                                                        if (rb0Var4 != null) {
                                                                            m4986E(str7);
                                                                        }
                                                                        if (rb0Var4 == null) {
                                                                            str4 = null;
                                                                        } else {
                                                                            if (rb0Var4.f30254h) {
                                                                                rb0Var6 = rb0Var4;
                                                                            } else {
                                                                                rb0Var6 = null;
                                                                            }
                                                                            if (rb0Var6 != null) {
                                                                                str4 = rb0Var6.f30247a;
                                                                            } else {
                                                                                str4 = null;
                                                                            }
                                                                        }
                                                                        this.f14332z = str4;
                                                                        mg8 mg8Var4 = this.f14319m;
                                                                        if (rb0Var4 == null) {
                                                                            str5 = null;
                                                                        } else {
                                                                            if (rb0Var4.f30254h) {
                                                                                rb0Var5 = rb0Var4;
                                                                            } else {
                                                                                rb0Var5 = null;
                                                                            }
                                                                            if (rb0Var5 != null) {
                                                                                str5 = rb0Var5.f30247a;
                                                                            } else {
                                                                                str5 = null;
                                                                            }
                                                                        }
                                                                        mg8Var4.m7180l(str5);
                                                                        mg8 mg8Var5 = this.f14321o;
                                                                        if (rb0Var4 == null) {
                                                                            t07Var = null;
                                                                        } else {
                                                                            if (rb0Var4.f30254h) {
                                                                                rb0Var4 = null;
                                                                            }
                                                                            if (rb0Var4 != null) {
                                                                                str6 = rb0Var4.f30252f;
                                                                                jM5005n = m5005n();
                                                                                if (str3 != null) {
                                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                                }
                                                                                t07Var = new t07(jM5005n, str6, str3);
                                                                            } else {
                                                                                t07Var = null;
                                                                            }
                                                                        }
                                                                        mg8Var5.m7180l(t07Var);
                                                                        mg8Var.m7180l(null);
                                                                        r2 = r10;
                                                                        dc9 dc9Var3 = dc9.f5870a;
                                                                        r2.mo11013g(null);
                                                                        return dc9Var3;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        rb0Var = null;
                                                        r8 = r6;
                                                        c0650rh = new C0650rh(2, null, (byte) 2);
                                                        qc0Var.f28585l = r8;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = rb0Var;
                                                        qc0Var.f28588o = null;
                                                        qc0Var.f28591r = 7;
                                                        r9 = r8;
                                                        if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                            if (rb0Var != null) {
                                                                qc0Var.f28585l = r9;
                                                                qc0Var.f28586m = null;
                                                                qc0Var.f28587n = null;
                                                                qc0Var.f28588o = rb0Var;
                                                                qc0Var.f28591r = 8;
                                                                objM4990I = m4990I(rb0Var, qc0Var);
                                                                if (objM4990I != ap1Var) {
                                                                    ?? r26 = r9;
                                                                    rb0Var4 = rb0Var;
                                                                    obj = objM4990I;
                                                                    r11 = r26;
                                                                    str3 = (String) obj;
                                                                    r10 = r11;
                                                                }
                                                            } else {
                                                                r10 = r9;
                                                                rb0Var4 = rb0Var;
                                                                str3 = null;
                                                            }
                                                            this.f14331y = rb0Var4;
                                                            this.f14302B.m7181m(null, co2.f4694i);
                                                            if (rb0Var4 != null) {
                                                                m4986E(str7);
                                                            }
                                                            if (rb0Var4 == null) {
                                                                str4 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var6 = rb0Var4;
                                                                } else {
                                                                    rb0Var6 = null;
                                                                }
                                                                if (rb0Var6 != null) {
                                                                    str4 = rb0Var6.f30247a;
                                                                } else {
                                                                    str4 = null;
                                                                }
                                                            }
                                                            this.f14332z = str4;
                                                            mg8 mg8Var6 = this.f14319m;
                                                            if (rb0Var4 == null) {
                                                                str5 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var5 = rb0Var4;
                                                                } else {
                                                                    rb0Var5 = null;
                                                                }
                                                                if (rb0Var5 != null) {
                                                                    str5 = rb0Var5.f30247a;
                                                                } else {
                                                                    str5 = null;
                                                                }
                                                            }
                                                            mg8Var6.m7180l(str5);
                                                            mg8 mg8Var7 = this.f14321o;
                                                            if (rb0Var4 == null) {
                                                                t07Var = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var4 = null;
                                                                }
                                                                if (rb0Var4 != null) {
                                                                    str6 = rb0Var4.f30252f;
                                                                    jM5005n = m5005n();
                                                                    if (str3 != null) {
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    t07Var = new t07(jM5005n, str6, str3);
                                                                } else {
                                                                    t07Var = null;
                                                                }
                                                            }
                                                            mg8Var7.m7180l(t07Var);
                                                            mg8Var.m7180l(null);
                                                            r2 = r10;
                                                            dc9 dc9Var4 = dc9.f5870a;
                                                            r2.mo11013g(null);
                                                            return dc9Var4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (IOException unused) {
                                    qc0Var = r1;
                                    m4995c();
                                    mg8Var.m7180l(jd4.m5641b(mc4.f21966y3, new Object[0]));
                                    r2 = qc0Var;
                                } catch (Throwable th) {
                                    th = th;
                                    qc0Var = r1;
                                    qc0Var.mo11013g(null);
                                    throw th;
                                }
                            }
                            return ap1Var;
                        case 1:
                            xf5 xf5Var = qc0Var.f28585l;
                            yy4.m12769w(obj);
                            r1 = xf5Var;
                            ex2 data2 = gv1Var.getData();
                            qc0Var.f28585l = r1;
                            qc0Var.f28591r = 2;
                            objM6767t = ld0.m6767t(data2, qc0Var);
                            if (objM6767t != ap1Var) {
                                r3 = r1;
                                obj = objM6767t;
                                te5Var = (te5) obj;
                                r12 = this.f14309c;
                                qc0Var.f28585l = r3;
                                qc0Var.f28586m = te5Var;
                                qc0Var.f28591r = 3;
                                r4 = r3;
                                if (r12.m650c(qc0Var) != ap1Var) {
                                    if (this.f14329w) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    this.f14329w = z;
                                    if (z) {
                                        qc0Var.f28585l = r4;
                                        qc0Var.f28586m = null;
                                        qc0Var.f28591r = 4;
                                        if (m4998f(true, qc0Var) != ap1Var) {
                                            r5 = r4;
                                            m4995c();
                                            mg8Var.m7180l(null);
                                            r2 = r5;
                                            dc9 dc9Var5 = dc9.f5870a;
                                            r2.mo11013g(null);
                                            return dc9Var5;
                                        }
                                    } else {
                                        qc0Var.f28585l = r4;
                                        qc0Var.f28586m = te5Var;
                                        qc0Var.f28591r = 5;
                                        objM5100a = r13.m5100a(qc0Var);
                                        if (objM5100a != ap1Var) {
                                            te5Var2 = te5Var;
                                            obj = objM5100a;
                                            r6 = r4;
                                            rb0Var = (rb0) obj;
                                            r8 = r6;
                                            if (rb0Var != null) {
                                                c0650rh = new C0650rh(2, null, (byte) 2);
                                                qc0Var.f28585l = r8;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28587n = rb0Var;
                                                qc0Var.f28588o = null;
                                                qc0Var.f28591r = 7;
                                                r9 = r8;
                                                if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                    if (rb0Var != null) {
                                                        qc0Var.f28585l = r9;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var;
                                                        qc0Var.f28591r = 8;
                                                        objM4990I = m4990I(rb0Var, qc0Var);
                                                        if (objM4990I != ap1Var) {
                                                            ?? r27 = r9;
                                                            rb0Var4 = rb0Var;
                                                            obj = objM4990I;
                                                            r11 = r27;
                                                            str3 = (String) obj;
                                                            r10 = r11;
                                                        }
                                                    } else {
                                                        r10 = r9;
                                                        rb0Var4 = rb0Var;
                                                        str3 = null;
                                                    }
                                                    this.f14331y = rb0Var4;
                                                    this.f14302B.m7181m(null, co2.f4694i);
                                                    if (rb0Var4 != null) {
                                                        m4986E(str7);
                                                    }
                                                    if (rb0Var4 == null) {
                                                        str4 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var6 = rb0Var4;
                                                        } else {
                                                            rb0Var6 = null;
                                                        }
                                                        if (rb0Var6 != null) {
                                                            str4 = rb0Var6.f30247a;
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                    this.f14332z = str4;
                                                    mg8 mg8Var8 = this.f14319m;
                                                    if (rb0Var4 == null) {
                                                        str5 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var5 = rb0Var4;
                                                        } else {
                                                            rb0Var5 = null;
                                                        }
                                                        if (rb0Var5 != null) {
                                                            str5 = rb0Var5.f30247a;
                                                        } else {
                                                            str5 = null;
                                                        }
                                                    }
                                                    mg8Var8.m7180l(str5);
                                                    mg8 mg8Var9 = this.f14321o;
                                                    if (rb0Var4 == null) {
                                                        t07Var = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var4 = null;
                                                        }
                                                        if (rb0Var4 != null) {
                                                            str6 = rb0Var4.f30252f;
                                                            jM5005n = m5005n();
                                                            if (str3 != null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            t07Var = new t07(jM5005n, str6, str3);
                                                        } else {
                                                            t07Var = null;
                                                        }
                                                    }
                                                    mg8Var9.m7180l(t07Var);
                                                    mg8Var.m7180l(null);
                                                    r2 = r10;
                                                    dc9 dc9Var6 = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var6;
                                                }
                                            } else {
                                                str = (String) te5Var2.m10259c(f14298G);
                                                if (str != null) {
                                                    if (nl8.m7654p0(str)) {
                                                        str2 = str;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (str2 != null) {
                                                        rb0Var2 = new rb0(str2, null, null, null, null, (String) this.f14315i.mo240b(), false, null, null, null, 8158);
                                                        qc0Var.f28585l = r6;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var2;
                                                        qc0Var.f28591r = 6;
                                                        if (r13.m5101b(rb0Var2, qc0Var) != ap1Var) {
                                                            r7 = r6;
                                                            rb0Var3 = rb0Var2;
                                                            rb0Var = rb0Var3;
                                                            r8 = r7;
                                                            c0650rh = new C0650rh(2, null, (byte) 2);
                                                            qc0Var.f28585l = r8;
                                                            qc0Var.f28586m = null;
                                                            qc0Var.f28587n = rb0Var;
                                                            qc0Var.f28588o = null;
                                                            qc0Var.f28591r = 7;
                                                            r9 = r8;
                                                            if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                                if (rb0Var != null) {
                                                                    qc0Var.f28585l = r9;
                                                                    qc0Var.f28586m = null;
                                                                    qc0Var.f28587n = null;
                                                                    qc0Var.f28588o = rb0Var;
                                                                    qc0Var.f28591r = 8;
                                                                    objM4990I = m4990I(rb0Var, qc0Var);
                                                                    if (objM4990I != ap1Var) {
                                                                        ?? r28 = r9;
                                                                        rb0Var4 = rb0Var;
                                                                        obj = objM4990I;
                                                                        r11 = r28;
                                                                        str3 = (String) obj;
                                                                        r10 = r11;
                                                                    }
                                                                } else {
                                                                    r10 = r9;
                                                                    rb0Var4 = rb0Var;
                                                                    str3 = null;
                                                                }
                                                                this.f14331y = rb0Var4;
                                                                this.f14302B.m7181m(null, co2.f4694i);
                                                                if (rb0Var4 != null) {
                                                                    m4986E(str7);
                                                                }
                                                                if (rb0Var4 == null) {
                                                                    str4 = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var6 = rb0Var4;
                                                                    } else {
                                                                        rb0Var6 = null;
                                                                    }
                                                                    if (rb0Var6 != null) {
                                                                        str4 = rb0Var6.f30247a;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                }
                                                                this.f14332z = str4;
                                                                mg8 mg8Var10 = this.f14319m;
                                                                if (rb0Var4 == null) {
                                                                    str5 = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var5 = rb0Var4;
                                                                    } else {
                                                                        rb0Var5 = null;
                                                                    }
                                                                    if (rb0Var5 != null) {
                                                                        str5 = rb0Var5.f30247a;
                                                                    } else {
                                                                        str5 = null;
                                                                    }
                                                                }
                                                                mg8Var10.m7180l(str5);
                                                                mg8 mg8Var11 = this.f14321o;
                                                                if (rb0Var4 == null) {
                                                                    t07Var = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var4 = null;
                                                                    }
                                                                    if (rb0Var4 != null) {
                                                                        str6 = rb0Var4.f30252f;
                                                                        jM5005n = m5005n();
                                                                        if (str3 != null) {
                                                                            throw new IllegalArgumentException("Required value was null.");
                                                                        }
                                                                        t07Var = new t07(jM5005n, str6, str3);
                                                                    } else {
                                                                        t07Var = null;
                                                                    }
                                                                }
                                                                mg8Var11.m7180l(t07Var);
                                                                mg8Var.m7180l(null);
                                                                r2 = r10;
                                                                dc9 dc9Var7 = dc9.f5870a;
                                                                r2.mo11013g(null);
                                                                return dc9Var7;
                                                            }
                                                        }
                                                    }
                                                }
                                                rb0Var = null;
                                                r8 = r6;
                                                c0650rh = new C0650rh(2, null, (byte) 2);
                                                qc0Var.f28585l = r8;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28587n = rb0Var;
                                                qc0Var.f28588o = null;
                                                qc0Var.f28591r = 7;
                                                r9 = r8;
                                                if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                    if (rb0Var != null) {
                                                        qc0Var.f28585l = r9;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var;
                                                        qc0Var.f28591r = 8;
                                                        objM4990I = m4990I(rb0Var, qc0Var);
                                                        if (objM4990I != ap1Var) {
                                                            ?? r29 = r9;
                                                            rb0Var4 = rb0Var;
                                                            obj = objM4990I;
                                                            r11 = r29;
                                                            str3 = (String) obj;
                                                            r10 = r11;
                                                        }
                                                    } else {
                                                        r10 = r9;
                                                        rb0Var4 = rb0Var;
                                                        str3 = null;
                                                    }
                                                    this.f14331y = rb0Var4;
                                                    this.f14302B.m7181m(null, co2.f4694i);
                                                    if (rb0Var4 != null) {
                                                        m4986E(str7);
                                                    }
                                                    if (rb0Var4 == null) {
                                                        str4 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var6 = rb0Var4;
                                                        } else {
                                                            rb0Var6 = null;
                                                        }
                                                        if (rb0Var6 != null) {
                                                            str4 = rb0Var6.f30247a;
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                    this.f14332z = str4;
                                                    mg8 mg8Var12 = this.f14319m;
                                                    if (rb0Var4 == null) {
                                                        str5 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var5 = rb0Var4;
                                                        } else {
                                                            rb0Var5 = null;
                                                        }
                                                        if (rb0Var5 != null) {
                                                            str5 = rb0Var5.f30247a;
                                                        } else {
                                                            str5 = null;
                                                        }
                                                    }
                                                    mg8Var12.m7180l(str5);
                                                    mg8 mg8Var13 = this.f14321o;
                                                    if (rb0Var4 == null) {
                                                        t07Var = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var4 = null;
                                                        }
                                                        if (rb0Var4 != null) {
                                                            str6 = rb0Var4.f30252f;
                                                            jM5005n = m5005n();
                                                            if (str3 != null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            t07Var = new t07(jM5005n, str6, str3);
                                                        } else {
                                                            t07Var = null;
                                                        }
                                                    }
                                                    mg8Var13.m7180l(t07Var);
                                                    mg8Var.m7180l(null);
                                                    r2 = r10;
                                                    dc9 dc9Var8 = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var8;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return ap1Var;
                        case 2:
                            xf5 xf5Var2 = qc0Var.f28585l;
                            try {
                                yy4.m12769w(obj);
                                r3 = xf5Var2;
                                te5Var = (te5) obj;
                                r12 = this.f14309c;
                                qc0Var.f28585l = r3;
                                qc0Var.f28586m = te5Var;
                                qc0Var.f28591r = 3;
                                r4 = r3;
                                if (r12.m650c(qc0Var) != ap1Var) {
                                    if (this.f14329w) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    this.f14329w = z;
                                    if (z) {
                                        qc0Var.f28585l = r4;
                                        qc0Var.f28586m = null;
                                        qc0Var.f28591r = 4;
                                        if (m4998f(true, qc0Var) != ap1Var) {
                                            r5 = r4;
                                            m4995c();
                                            mg8Var.m7180l(null);
                                            r2 = r5;
                                            dc9 dc9Var9 = dc9.f5870a;
                                            r2.mo11013g(null);
                                            return dc9Var9;
                                        }
                                    } else {
                                        qc0Var.f28585l = r4;
                                        qc0Var.f28586m = te5Var;
                                        qc0Var.f28591r = 5;
                                        objM5100a = r13.m5100a(qc0Var);
                                        if (objM5100a != ap1Var) {
                                            te5Var2 = te5Var;
                                            obj = objM5100a;
                                            r6 = r4;
                                            rb0Var = (rb0) obj;
                                            r8 = r6;
                                            if (rb0Var != null) {
                                                c0650rh = new C0650rh(2, null, (byte) 2);
                                                qc0Var.f28585l = r8;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28587n = rb0Var;
                                                qc0Var.f28588o = null;
                                                qc0Var.f28591r = 7;
                                                r9 = r8;
                                                if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                    if (rb0Var != null) {
                                                        qc0Var.f28585l = r9;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var;
                                                        qc0Var.f28591r = 8;
                                                        objM4990I = m4990I(rb0Var, qc0Var);
                                                        if (objM4990I != ap1Var) {
                                                            ?? r210 = r9;
                                                            rb0Var4 = rb0Var;
                                                            obj = objM4990I;
                                                            r11 = r210;
                                                            str3 = (String) obj;
                                                            r10 = r11;
                                                        }
                                                    } else {
                                                        r10 = r9;
                                                        rb0Var4 = rb0Var;
                                                        str3 = null;
                                                    }
                                                    this.f14331y = rb0Var4;
                                                    this.f14302B.m7181m(null, co2.f4694i);
                                                    if (rb0Var4 != null) {
                                                        m4986E(str7);
                                                    }
                                                    if (rb0Var4 == null) {
                                                        str4 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var6 = rb0Var4;
                                                        } else {
                                                            rb0Var6 = null;
                                                        }
                                                        if (rb0Var6 != null) {
                                                            str4 = rb0Var6.f30247a;
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                    this.f14332z = str4;
                                                    mg8 mg8Var14 = this.f14319m;
                                                    if (rb0Var4 == null) {
                                                        str5 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var5 = rb0Var4;
                                                        } else {
                                                            rb0Var5 = null;
                                                        }
                                                        if (rb0Var5 != null) {
                                                            str5 = rb0Var5.f30247a;
                                                        } else {
                                                            str5 = null;
                                                        }
                                                    }
                                                    mg8Var14.m7180l(str5);
                                                    mg8 mg8Var15 = this.f14321o;
                                                    if (rb0Var4 == null) {
                                                        t07Var = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var4 = null;
                                                        }
                                                        if (rb0Var4 != null) {
                                                            str6 = rb0Var4.f30252f;
                                                            jM5005n = m5005n();
                                                            if (str3 != null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            t07Var = new t07(jM5005n, str6, str3);
                                                        } else {
                                                            t07Var = null;
                                                        }
                                                    }
                                                    mg8Var15.m7180l(t07Var);
                                                    mg8Var.m7180l(null);
                                                    r2 = r10;
                                                    dc9 dc9Var10 = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var10;
                                                }
                                            } else {
                                                str = (String) te5Var2.m10259c(f14298G);
                                                if (str != null) {
                                                    if (nl8.m7654p0(str)) {
                                                        str2 = str;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (str2 != null) {
                                                        rb0Var2 = new rb0(str2, null, null, null, null, (String) this.f14315i.mo240b(), false, null, null, null, 8158);
                                                        qc0Var.f28585l = r6;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var2;
                                                        qc0Var.f28591r = 6;
                                                        if (r13.m5101b(rb0Var2, qc0Var) != ap1Var) {
                                                            r7 = r6;
                                                            rb0Var3 = rb0Var2;
                                                            rb0Var = rb0Var3;
                                                            r8 = r7;
                                                            c0650rh = new C0650rh(2, null, (byte) 2);
                                                            qc0Var.f28585l = r8;
                                                            qc0Var.f28586m = null;
                                                            qc0Var.f28587n = rb0Var;
                                                            qc0Var.f28588o = null;
                                                            qc0Var.f28591r = 7;
                                                            r9 = r8;
                                                            if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                                if (rb0Var != null) {
                                                                    qc0Var.f28585l = r9;
                                                                    qc0Var.f28586m = null;
                                                                    qc0Var.f28587n = null;
                                                                    qc0Var.f28588o = rb0Var;
                                                                    qc0Var.f28591r = 8;
                                                                    objM4990I = m4990I(rb0Var, qc0Var);
                                                                    if (objM4990I != ap1Var) {
                                                                        ?? r211 = r9;
                                                                        rb0Var4 = rb0Var;
                                                                        obj = objM4990I;
                                                                        r11 = r211;
                                                                        str3 = (String) obj;
                                                                        r10 = r11;
                                                                    }
                                                                } else {
                                                                    r10 = r9;
                                                                    rb0Var4 = rb0Var;
                                                                    str3 = null;
                                                                }
                                                                this.f14331y = rb0Var4;
                                                                this.f14302B.m7181m(null, co2.f4694i);
                                                                if (rb0Var4 != null) {
                                                                    m4986E(str7);
                                                                }
                                                                if (rb0Var4 == null) {
                                                                    str4 = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var6 = rb0Var4;
                                                                    } else {
                                                                        rb0Var6 = null;
                                                                    }
                                                                    if (rb0Var6 != null) {
                                                                        str4 = rb0Var6.f30247a;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                }
                                                                this.f14332z = str4;
                                                                mg8 mg8Var16 = this.f14319m;
                                                                if (rb0Var4 == null) {
                                                                    str5 = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var5 = rb0Var4;
                                                                    } else {
                                                                        rb0Var5 = null;
                                                                    }
                                                                    if (rb0Var5 != null) {
                                                                        str5 = rb0Var5.f30247a;
                                                                    } else {
                                                                        str5 = null;
                                                                    }
                                                                }
                                                                mg8Var16.m7180l(str5);
                                                                mg8 mg8Var17 = this.f14321o;
                                                                if (rb0Var4 == null) {
                                                                    t07Var = null;
                                                                } else {
                                                                    if (rb0Var4.f30254h) {
                                                                        rb0Var4 = null;
                                                                    }
                                                                    if (rb0Var4 != null) {
                                                                        str6 = rb0Var4.f30252f;
                                                                        jM5005n = m5005n();
                                                                        if (str3 != null) {
                                                                            throw new IllegalArgumentException("Required value was null.");
                                                                        }
                                                                        t07Var = new t07(jM5005n, str6, str3);
                                                                    } else {
                                                                        t07Var = null;
                                                                    }
                                                                }
                                                                mg8Var17.m7180l(t07Var);
                                                                mg8Var.m7180l(null);
                                                                r2 = r10;
                                                                dc9 dc9Var11 = dc9.f5870a;
                                                                r2.mo11013g(null);
                                                                return dc9Var11;
                                                            }
                                                        }
                                                    }
                                                }
                                                rb0Var = null;
                                                r8 = r6;
                                                c0650rh = new C0650rh(2, null, (byte) 2);
                                                qc0Var.f28585l = r8;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28587n = rb0Var;
                                                qc0Var.f28588o = null;
                                                qc0Var.f28591r = 7;
                                                r9 = r8;
                                                if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                    if (rb0Var != null) {
                                                        qc0Var.f28585l = r9;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var;
                                                        qc0Var.f28591r = 8;
                                                        objM4990I = m4990I(rb0Var, qc0Var);
                                                        if (objM4990I != ap1Var) {
                                                            ?? r212 = r9;
                                                            rb0Var4 = rb0Var;
                                                            obj = objM4990I;
                                                            r11 = r212;
                                                            str3 = (String) obj;
                                                            r10 = r11;
                                                        }
                                                    } else {
                                                        r10 = r9;
                                                        rb0Var4 = rb0Var;
                                                        str3 = null;
                                                    }
                                                    this.f14331y = rb0Var4;
                                                    this.f14302B.m7181m(null, co2.f4694i);
                                                    if (rb0Var4 != null) {
                                                        m4986E(str7);
                                                    }
                                                    if (rb0Var4 == null) {
                                                        str4 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var6 = rb0Var4;
                                                        } else {
                                                            rb0Var6 = null;
                                                        }
                                                        if (rb0Var6 != null) {
                                                            str4 = rb0Var6.f30247a;
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                    this.f14332z = str4;
                                                    mg8 mg8Var18 = this.f14319m;
                                                    if (rb0Var4 == null) {
                                                        str5 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var5 = rb0Var4;
                                                        } else {
                                                            rb0Var5 = null;
                                                        }
                                                        if (rb0Var5 != null) {
                                                            str5 = rb0Var5.f30247a;
                                                        } else {
                                                            str5 = null;
                                                        }
                                                    }
                                                    mg8Var18.m7180l(str5);
                                                    mg8 mg8Var19 = this.f14321o;
                                                    if (rb0Var4 == null) {
                                                        t07Var = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var4 = null;
                                                        }
                                                        if (rb0Var4 != null) {
                                                            str6 = rb0Var4.f30252f;
                                                            jM5005n = m5005n();
                                                            if (str3 != null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            t07Var = new t07(jM5005n, str6, str3);
                                                        } else {
                                                            t07Var = null;
                                                        }
                                                    }
                                                    mg8Var19.m7180l(t07Var);
                                                    mg8Var.m7180l(null);
                                                    r2 = r10;
                                                    dc9 dc9Var12 = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var12;
                                                }
                                            }
                                        }
                                    }
                                }
                                return ap1Var;
                            } catch (IOException unused2) {
                                qc0Var = xf5Var2;
                                m4995c();
                                mg8Var.m7180l(jd4.m5641b(mc4.f21966y3, new Object[0]));
                                r2 = qc0Var;
                            } catch (Throwable th2) {
                                th = th2;
                                qc0Var = xf5Var2;
                                qc0Var.mo11013g(null);
                                throw th;
                            }
                            break;
                        case 3:
                            te5 te5Var3 = qc0Var.f28586m;
                            xf5 xf5Var3 = qc0Var.f28585l;
                            try {
                                yy4.m12769w(obj);
                                te5Var = te5Var3;
                                r4 = xf5Var3;
                                if (this.f14329w) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                this.f14329w = z;
                                if (z) {
                                    qc0Var.f28585l = r4;
                                    qc0Var.f28586m = null;
                                    qc0Var.f28591r = 4;
                                    if (m4998f(true, qc0Var) != ap1Var) {
                                        r5 = r4;
                                        m4995c();
                                        mg8Var.m7180l(null);
                                        r2 = r5;
                                        dc9 dc9Var13 = dc9.f5870a;
                                        r2.mo11013g(null);
                                        return dc9Var13;
                                    }
                                } else {
                                    qc0Var.f28585l = r4;
                                    qc0Var.f28586m = te5Var;
                                    qc0Var.f28591r = 5;
                                    objM5100a = r13.m5100a(qc0Var);
                                    if (objM5100a != ap1Var) {
                                        te5Var2 = te5Var;
                                        obj = objM5100a;
                                        r6 = r4;
                                        rb0Var = (rb0) obj;
                                        r8 = r6;
                                        if (rb0Var != null) {
                                            c0650rh = new C0650rh(2, null, (byte) 2);
                                            qc0Var.f28585l = r8;
                                            qc0Var.f28586m = null;
                                            qc0Var.f28587n = rb0Var;
                                            qc0Var.f28588o = null;
                                            qc0Var.f28591r = 7;
                                            r9 = r8;
                                            if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                if (rb0Var != null) {
                                                    qc0Var.f28585l = r9;
                                                    qc0Var.f28586m = null;
                                                    qc0Var.f28587n = null;
                                                    qc0Var.f28588o = rb0Var;
                                                    qc0Var.f28591r = 8;
                                                    objM4990I = m4990I(rb0Var, qc0Var);
                                                    if (objM4990I != ap1Var) {
                                                        ?? r213 = r9;
                                                        rb0Var4 = rb0Var;
                                                        obj = objM4990I;
                                                        r11 = r213;
                                                        str3 = (String) obj;
                                                        r10 = r11;
                                                    }
                                                } else {
                                                    r10 = r9;
                                                    rb0Var4 = rb0Var;
                                                    str3 = null;
                                                }
                                                this.f14331y = rb0Var4;
                                                this.f14302B.m7181m(null, co2.f4694i);
                                                if (rb0Var4 != null) {
                                                    m4986E(str7);
                                                }
                                                if (rb0Var4 == null) {
                                                    str4 = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var6 = rb0Var4;
                                                    } else {
                                                        rb0Var6 = null;
                                                    }
                                                    if (rb0Var6 != null) {
                                                        str4 = rb0Var6.f30247a;
                                                    } else {
                                                        str4 = null;
                                                    }
                                                }
                                                this.f14332z = str4;
                                                mg8 mg8Var110 = this.f14319m;
                                                if (rb0Var4 == null) {
                                                    str5 = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var5 = rb0Var4;
                                                    } else {
                                                        rb0Var5 = null;
                                                    }
                                                    if (rb0Var5 != null) {
                                                        str5 = rb0Var5.f30247a;
                                                    } else {
                                                        str5 = null;
                                                    }
                                                }
                                                mg8Var110.m7180l(str5);
                                                mg8 mg8Var111 = this.f14321o;
                                                if (rb0Var4 == null) {
                                                    t07Var = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var4 = null;
                                                    }
                                                    if (rb0Var4 != null) {
                                                        str6 = rb0Var4.f30252f;
                                                        jM5005n = m5005n();
                                                        if (str3 != null) {
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        t07Var = new t07(jM5005n, str6, str3);
                                                    } else {
                                                        t07Var = null;
                                                    }
                                                }
                                                mg8Var111.m7180l(t07Var);
                                                mg8Var.m7180l(null);
                                                r2 = r10;
                                                dc9 dc9Var14 = dc9.f5870a;
                                                r2.mo11013g(null);
                                                return dc9Var14;
                                            }
                                        } else {
                                            str = (String) te5Var2.m10259c(f14298G);
                                            if (str != null) {
                                                if (nl8.m7654p0(str)) {
                                                    str2 = str;
                                                } else {
                                                    str2 = null;
                                                }
                                                if (str2 != null) {
                                                    rb0Var2 = new rb0(str2, null, null, null, null, (String) this.f14315i.mo240b(), false, null, null, null, 8158);
                                                    qc0Var.f28585l = r6;
                                                    qc0Var.f28586m = null;
                                                    qc0Var.f28587n = null;
                                                    qc0Var.f28588o = rb0Var2;
                                                    qc0Var.f28591r = 6;
                                                    if (r13.m5101b(rb0Var2, qc0Var) != ap1Var) {
                                                        r7 = r6;
                                                        rb0Var3 = rb0Var2;
                                                        rb0Var = rb0Var3;
                                                        r8 = r7;
                                                        c0650rh = new C0650rh(2, null, (byte) 2);
                                                        qc0Var.f28585l = r8;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = rb0Var;
                                                        qc0Var.f28588o = null;
                                                        qc0Var.f28591r = 7;
                                                        r9 = r8;
                                                        if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                            if (rb0Var != null) {
                                                                qc0Var.f28585l = r9;
                                                                qc0Var.f28586m = null;
                                                                qc0Var.f28587n = null;
                                                                qc0Var.f28588o = rb0Var;
                                                                qc0Var.f28591r = 8;
                                                                objM4990I = m4990I(rb0Var, qc0Var);
                                                                if (objM4990I != ap1Var) {
                                                                    ?? r214 = r9;
                                                                    rb0Var4 = rb0Var;
                                                                    obj = objM4990I;
                                                                    r11 = r214;
                                                                    str3 = (String) obj;
                                                                    r10 = r11;
                                                                }
                                                            } else {
                                                                r10 = r9;
                                                                rb0Var4 = rb0Var;
                                                                str3 = null;
                                                            }
                                                            this.f14331y = rb0Var4;
                                                            this.f14302B.m7181m(null, co2.f4694i);
                                                            if (rb0Var4 != null) {
                                                                m4986E(str7);
                                                            }
                                                            if (rb0Var4 == null) {
                                                                str4 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var6 = rb0Var4;
                                                                } else {
                                                                    rb0Var6 = null;
                                                                }
                                                                if (rb0Var6 != null) {
                                                                    str4 = rb0Var6.f30247a;
                                                                } else {
                                                                    str4 = null;
                                                                }
                                                            }
                                                            this.f14332z = str4;
                                                            mg8 mg8Var112 = this.f14319m;
                                                            if (rb0Var4 == null) {
                                                                str5 = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var5 = rb0Var4;
                                                                } else {
                                                                    rb0Var5 = null;
                                                                }
                                                                if (rb0Var5 != null) {
                                                                    str5 = rb0Var5.f30247a;
                                                                } else {
                                                                    str5 = null;
                                                                }
                                                            }
                                                            mg8Var112.m7180l(str5);
                                                            mg8 mg8Var113 = this.f14321o;
                                                            if (rb0Var4 == null) {
                                                                t07Var = null;
                                                            } else {
                                                                if (rb0Var4.f30254h) {
                                                                    rb0Var4 = null;
                                                                }
                                                                if (rb0Var4 != null) {
                                                                    str6 = rb0Var4.f30252f;
                                                                    jM5005n = m5005n();
                                                                    if (str3 != null) {
                                                                        throw new IllegalArgumentException("Required value was null.");
                                                                    }
                                                                    t07Var = new t07(jM5005n, str6, str3);
                                                                } else {
                                                                    t07Var = null;
                                                                }
                                                            }
                                                            mg8Var113.m7180l(t07Var);
                                                            mg8Var.m7180l(null);
                                                            r2 = r10;
                                                            dc9 dc9Var15 = dc9.f5870a;
                                                            r2.mo11013g(null);
                                                            return dc9Var15;
                                                        }
                                                    }
                                                }
                                            }
                                            rb0Var = null;
                                            r8 = r6;
                                            c0650rh = new C0650rh(2, null, (byte) 2);
                                            qc0Var.f28585l = r8;
                                            qc0Var.f28586m = null;
                                            qc0Var.f28587n = rb0Var;
                                            qc0Var.f28588o = null;
                                            qc0Var.f28591r = 7;
                                            r9 = r8;
                                            if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                if (rb0Var != null) {
                                                    qc0Var.f28585l = r9;
                                                    qc0Var.f28586m = null;
                                                    qc0Var.f28587n = null;
                                                    qc0Var.f28588o = rb0Var;
                                                    qc0Var.f28591r = 8;
                                                    objM4990I = m4990I(rb0Var, qc0Var);
                                                    if (objM4990I != ap1Var) {
                                                        ?? r215 = r9;
                                                        rb0Var4 = rb0Var;
                                                        obj = objM4990I;
                                                        r11 = r215;
                                                        str3 = (String) obj;
                                                        r10 = r11;
                                                    }
                                                } else {
                                                    r10 = r9;
                                                    rb0Var4 = rb0Var;
                                                    str3 = null;
                                                }
                                                this.f14331y = rb0Var4;
                                                this.f14302B.m7181m(null, co2.f4694i);
                                                if (rb0Var4 != null) {
                                                    m4986E(str7);
                                                }
                                                if (rb0Var4 == null) {
                                                    str4 = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var6 = rb0Var4;
                                                    } else {
                                                        rb0Var6 = null;
                                                    }
                                                    if (rb0Var6 != null) {
                                                        str4 = rb0Var6.f30247a;
                                                    } else {
                                                        str4 = null;
                                                    }
                                                }
                                                this.f14332z = str4;
                                                mg8 mg8Var114 = this.f14319m;
                                                if (rb0Var4 == null) {
                                                    str5 = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var5 = rb0Var4;
                                                    } else {
                                                        rb0Var5 = null;
                                                    }
                                                    if (rb0Var5 != null) {
                                                        str5 = rb0Var5.f30247a;
                                                    } else {
                                                        str5 = null;
                                                    }
                                                }
                                                mg8Var114.m7180l(str5);
                                                mg8 mg8Var115 = this.f14321o;
                                                if (rb0Var4 == null) {
                                                    t07Var = null;
                                                } else {
                                                    if (rb0Var4.f30254h) {
                                                        rb0Var4 = null;
                                                    }
                                                    if (rb0Var4 != null) {
                                                        str6 = rb0Var4.f30252f;
                                                        jM5005n = m5005n();
                                                        if (str3 != null) {
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        t07Var = new t07(jM5005n, str6, str3);
                                                    } else {
                                                        t07Var = null;
                                                    }
                                                }
                                                mg8Var115.m7180l(t07Var);
                                                mg8Var.m7180l(null);
                                                r2 = r10;
                                                dc9 dc9Var16 = dc9.f5870a;
                                                r2.mo11013g(null);
                                                return dc9Var16;
                                            }
                                        }
                                    }
                                }
                                return ap1Var;
                            } catch (IOException unused3) {
                                qc0Var = xf5Var3;
                                m4995c();
                                mg8Var.m7180l(jd4.m5641b(mc4.f21966y3, new Object[0]));
                                r2 = qc0Var;
                            } catch (Throwable th3) {
                                th = th3;
                                qc0Var = xf5Var3;
                                qc0Var.mo11013g(null);
                                throw th;
                            }
                            break;
                        case 4:
                            xf5 xf5Var4 = qc0Var.f28585l;
                            yy4.m12769w(obj);
                            r5 = xf5Var4;
                            m4995c();
                            mg8Var.m7180l(null);
                            r2 = r5;
                            dc9 dc9Var17 = dc9.f5870a;
                            r2.mo11013g(null);
                            return dc9Var17;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            te5 te5Var4 = qc0Var.f28586m;
                            xf5 xf5Var5 = qc0Var.f28585l;
                            try {
                                yy4.m12769w(obj);
                                te5Var2 = te5Var4;
                                r6 = xf5Var5;
                                rb0Var = (rb0) obj;
                                r8 = r6;
                                if (rb0Var != null) {
                                    c0650rh = new C0650rh(2, null, (byte) 2);
                                    qc0Var.f28585l = r8;
                                    qc0Var.f28586m = null;
                                    qc0Var.f28587n = rb0Var;
                                    qc0Var.f28588o = null;
                                    qc0Var.f28591r = 7;
                                    r9 = r8;
                                    if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                        if (rb0Var != null) {
                                            qc0Var.f28585l = r9;
                                            qc0Var.f28586m = null;
                                            qc0Var.f28587n = null;
                                            qc0Var.f28588o = rb0Var;
                                            qc0Var.f28591r = 8;
                                            objM4990I = m4990I(rb0Var, qc0Var);
                                            if (objM4990I != ap1Var) {
                                                ?? r216 = r9;
                                                rb0Var4 = rb0Var;
                                                obj = objM4990I;
                                                r11 = r216;
                                                str3 = (String) obj;
                                                r10 = r11;
                                            }
                                        } else {
                                            r10 = r9;
                                            rb0Var4 = rb0Var;
                                            str3 = null;
                                        }
                                        this.f14331y = rb0Var4;
                                        this.f14302B.m7181m(null, co2.f4694i);
                                        if (rb0Var4 != null) {
                                            m4986E(str7);
                                        }
                                        if (rb0Var4 == null) {
                                            str4 = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var6 = rb0Var4;
                                            } else {
                                                rb0Var6 = null;
                                            }
                                            if (rb0Var6 != null) {
                                                str4 = rb0Var6.f30247a;
                                            } else {
                                                str4 = null;
                                            }
                                        }
                                        this.f14332z = str4;
                                        mg8 mg8Var116 = this.f14319m;
                                        if (rb0Var4 == null) {
                                            str5 = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var5 = rb0Var4;
                                            } else {
                                                rb0Var5 = null;
                                            }
                                            if (rb0Var5 != null) {
                                                str5 = rb0Var5.f30247a;
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        mg8Var116.m7180l(str5);
                                        mg8 mg8Var117 = this.f14321o;
                                        if (rb0Var4 == null) {
                                            t07Var = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var4 = null;
                                            }
                                            if (rb0Var4 != null) {
                                                str6 = rb0Var4.f30252f;
                                                jM5005n = m5005n();
                                                if (str3 != null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                t07Var = new t07(jM5005n, str6, str3);
                                            } else {
                                                t07Var = null;
                                            }
                                        }
                                        mg8Var117.m7180l(t07Var);
                                        mg8Var.m7180l(null);
                                        r2 = r10;
                                        dc9 dc9Var18 = dc9.f5870a;
                                        r2.mo11013g(null);
                                        return dc9Var18;
                                    }
                                } else {
                                    str = (String) te5Var2.m10259c(f14298G);
                                    if (str != null) {
                                        if (nl8.m7654p0(str)) {
                                            str2 = str;
                                        } else {
                                            str2 = null;
                                        }
                                        if (str2 != null) {
                                            rb0Var2 = new rb0(str2, null, null, null, null, (String) this.f14315i.mo240b(), false, null, null, null, 8158);
                                            qc0Var.f28585l = r6;
                                            qc0Var.f28586m = null;
                                            qc0Var.f28587n = null;
                                            qc0Var.f28588o = rb0Var2;
                                            qc0Var.f28591r = 6;
                                            if (r13.m5101b(rb0Var2, qc0Var) != ap1Var) {
                                                r7 = r6;
                                                rb0Var3 = rb0Var2;
                                                rb0Var = rb0Var3;
                                                r8 = r7;
                                                c0650rh = new C0650rh(2, null, (byte) 2);
                                                qc0Var.f28585l = r8;
                                                qc0Var.f28586m = null;
                                                qc0Var.f28587n = rb0Var;
                                                qc0Var.f28588o = null;
                                                qc0Var.f28591r = 7;
                                                r9 = r8;
                                                if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                                    if (rb0Var != null) {
                                                        qc0Var.f28585l = r9;
                                                        qc0Var.f28586m = null;
                                                        qc0Var.f28587n = null;
                                                        qc0Var.f28588o = rb0Var;
                                                        qc0Var.f28591r = 8;
                                                        objM4990I = m4990I(rb0Var, qc0Var);
                                                        if (objM4990I != ap1Var) {
                                                            ?? r217 = r9;
                                                            rb0Var4 = rb0Var;
                                                            obj = objM4990I;
                                                            r11 = r217;
                                                            str3 = (String) obj;
                                                            r10 = r11;
                                                        }
                                                    } else {
                                                        r10 = r9;
                                                        rb0Var4 = rb0Var;
                                                        str3 = null;
                                                    }
                                                    this.f14331y = rb0Var4;
                                                    this.f14302B.m7181m(null, co2.f4694i);
                                                    if (rb0Var4 != null) {
                                                        m4986E(str7);
                                                    }
                                                    if (rb0Var4 == null) {
                                                        str4 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var6 = rb0Var4;
                                                        } else {
                                                            rb0Var6 = null;
                                                        }
                                                        if (rb0Var6 != null) {
                                                            str4 = rb0Var6.f30247a;
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                    this.f14332z = str4;
                                                    mg8 mg8Var118 = this.f14319m;
                                                    if (rb0Var4 == null) {
                                                        str5 = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var5 = rb0Var4;
                                                        } else {
                                                            rb0Var5 = null;
                                                        }
                                                        if (rb0Var5 != null) {
                                                            str5 = rb0Var5.f30247a;
                                                        } else {
                                                            str5 = null;
                                                        }
                                                    }
                                                    mg8Var118.m7180l(str5);
                                                    mg8 mg8Var119 = this.f14321o;
                                                    if (rb0Var4 == null) {
                                                        t07Var = null;
                                                    } else {
                                                        if (rb0Var4.f30254h) {
                                                            rb0Var4 = null;
                                                        }
                                                        if (rb0Var4 != null) {
                                                            str6 = rb0Var4.f30252f;
                                                            jM5005n = m5005n();
                                                            if (str3 != null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            t07Var = new t07(jM5005n, str6, str3);
                                                        } else {
                                                            t07Var = null;
                                                        }
                                                    }
                                                    mg8Var119.m7180l(t07Var);
                                                    mg8Var.m7180l(null);
                                                    r2 = r10;
                                                    dc9 dc9Var19 = dc9.f5870a;
                                                    r2.mo11013g(null);
                                                    return dc9Var19;
                                                }
                                            }
                                        }
                                    }
                                    rb0Var = null;
                                    r8 = r6;
                                    c0650rh = new C0650rh(2, null, (byte) 2);
                                    qc0Var.f28585l = r8;
                                    qc0Var.f28586m = null;
                                    qc0Var.f28587n = rb0Var;
                                    qc0Var.f28588o = null;
                                    qc0Var.f28591r = 7;
                                    r9 = r8;
                                    if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                        if (rb0Var != null) {
                                            qc0Var.f28585l = r9;
                                            qc0Var.f28586m = null;
                                            qc0Var.f28587n = null;
                                            qc0Var.f28588o = rb0Var;
                                            qc0Var.f28591r = 8;
                                            objM4990I = m4990I(rb0Var, qc0Var);
                                            if (objM4990I != ap1Var) {
                                                ?? r218 = r9;
                                                rb0Var4 = rb0Var;
                                                obj = objM4990I;
                                                r11 = r218;
                                                str3 = (String) obj;
                                                r10 = r11;
                                            }
                                        } else {
                                            r10 = r9;
                                            rb0Var4 = rb0Var;
                                            str3 = null;
                                        }
                                        this.f14331y = rb0Var4;
                                        this.f14302B.m7181m(null, co2.f4694i);
                                        if (rb0Var4 != null) {
                                            m4986E(str7);
                                        }
                                        if (rb0Var4 == null) {
                                            str4 = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var6 = rb0Var4;
                                            } else {
                                                rb0Var6 = null;
                                            }
                                            if (rb0Var6 != null) {
                                                str4 = rb0Var6.f30247a;
                                            } else {
                                                str4 = null;
                                            }
                                        }
                                        this.f14332z = str4;
                                        mg8 mg8Var1110 = this.f14319m;
                                        if (rb0Var4 == null) {
                                            str5 = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var5 = rb0Var4;
                                            } else {
                                                rb0Var5 = null;
                                            }
                                            if (rb0Var5 != null) {
                                                str5 = rb0Var5.f30247a;
                                            } else {
                                                str5 = null;
                                            }
                                        }
                                        mg8Var1110.m7180l(str5);
                                        mg8 mg8Var1111 = this.f14321o;
                                        if (rb0Var4 == null) {
                                            t07Var = null;
                                        } else {
                                            if (rb0Var4.f30254h) {
                                                rb0Var4 = null;
                                            }
                                            if (rb0Var4 != null) {
                                                str6 = rb0Var4.f30252f;
                                                jM5005n = m5005n();
                                                if (str3 != null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                t07Var = new t07(jM5005n, str6, str3);
                                            } else {
                                                t07Var = null;
                                            }
                                        }
                                        mg8Var1111.m7180l(t07Var);
                                        mg8Var.m7180l(null);
                                        r2 = r10;
                                        dc9 dc9Var110 = dc9.f5870a;
                                        r2.mo11013g(null);
                                        return dc9Var110;
                                    }
                                }
                                return ap1Var;
                            } catch (IOException unused4) {
                                qc0Var = xf5Var5;
                                m4995c();
                                mg8Var.m7180l(jd4.m5641b(mc4.f21966y3, new Object[0]));
                                r2 = qc0Var;
                            } catch (Throwable th4) {
                                th = th4;
                                qc0Var = xf5Var5;
                                qc0Var.mo11013g(null);
                                throw th;
                            }
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            rb0Var3 = qc0Var.f28588o;
                            xf5 xf5Var6 = qc0Var.f28585l;
                            yy4.m12769w(obj);
                            r7 = xf5Var6;
                            rb0Var = rb0Var3;
                            r8 = r7;
                            c0650rh = new C0650rh(2, null, (byte) 2);
                            qc0Var.f28585l = r8;
                            qc0Var.f28586m = null;
                            qc0Var.f28587n = rb0Var;
                            qc0Var.f28588o = null;
                            qc0Var.f28591r = 7;
                            r9 = r8;
                            if (fy4.m3733T(gv1Var, c0650rh, qc0Var) != ap1Var) {
                                if (rb0Var != null) {
                                    qc0Var.f28585l = r9;
                                    qc0Var.f28586m = null;
                                    qc0Var.f28587n = null;
                                    qc0Var.f28588o = rb0Var;
                                    qc0Var.f28591r = 8;
                                    objM4990I = m4990I(rb0Var, qc0Var);
                                    if (objM4990I != ap1Var) {
                                        ?? r219 = r9;
                                        rb0Var4 = rb0Var;
                                        obj = objM4990I;
                                        r11 = r219;
                                        str3 = (String) obj;
                                        r10 = r11;
                                    }
                                } else {
                                    r10 = r9;
                                    rb0Var4 = rb0Var;
                                    str3 = null;
                                }
                                this.f14331y = rb0Var4;
                                this.f14302B.m7181m(null, co2.f4694i);
                                if (rb0Var4 != null) {
                                    m4986E(str7);
                                }
                                if (rb0Var4 == null) {
                                    str4 = null;
                                } else {
                                    if (rb0Var4.f30254h) {
                                        rb0Var6 = rb0Var4;
                                    } else {
                                        rb0Var6 = null;
                                    }
                                    if (rb0Var6 != null) {
                                        str4 = rb0Var6.f30247a;
                                    } else {
                                        str4 = null;
                                    }
                                }
                                this.f14332z = str4;
                                mg8 mg8Var1112 = this.f14319m;
                                if (rb0Var4 == null) {
                                    str5 = null;
                                } else {
                                    if (rb0Var4.f30254h) {
                                        rb0Var5 = rb0Var4;
                                    } else {
                                        rb0Var5 = null;
                                    }
                                    if (rb0Var5 != null) {
                                        str5 = rb0Var5.f30247a;
                                    } else {
                                        str5 = null;
                                    }
                                }
                                mg8Var1112.m7180l(str5);
                                mg8 mg8Var1113 = this.f14321o;
                                if (rb0Var4 == null) {
                                    t07Var = null;
                                } else {
                                    if (rb0Var4.f30254h) {
                                        rb0Var4 = null;
                                    }
                                    if (rb0Var4 != null) {
                                        str6 = rb0Var4.f30252f;
                                        jM5005n = m5005n();
                                        if (str3 != null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        t07Var = new t07(jM5005n, str6, str3);
                                    } else {
                                        t07Var = null;
                                    }
                                }
                                mg8Var1113.m7180l(t07Var);
                                mg8Var.m7180l(null);
                                r2 = r10;
                                dc9 dc9Var111 = dc9.f5870a;
                                r2.mo11013g(null);
                                return dc9Var111;
                            }
                            return ap1Var;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            rb0 rb0Var7 = qc0Var.f28587n;
                            xf5 xf5Var7 = qc0Var.f28585l;
                            yy4.m12769w(obj);
                            rb0Var = rb0Var7;
                            r9 = xf5Var7;
                            if (rb0Var != null) {
                                qc0Var.f28585l = r9;
                                qc0Var.f28586m = null;
                                qc0Var.f28587n = null;
                                qc0Var.f28588o = rb0Var;
                                qc0Var.f28591r = 8;
                                objM4990I = m4990I(rb0Var, qc0Var);
                                if (objM4990I != ap1Var) {
                                    ?? r2110 = r9;
                                    rb0Var4 = rb0Var;
                                    obj = objM4990I;
                                    r11 = r2110;
                                    str3 = (String) obj;
                                    r10 = r11;
                                }
                                return ap1Var;
                            }
                            r10 = r9;
                            rb0Var4 = rb0Var;
                            str3 = null;
                            this.f14331y = rb0Var4;
                            this.f14302B.m7181m(null, co2.f4694i);
                            if (rb0Var4 != null) {
                                m4986E(str7);
                            }
                            if (rb0Var4 == null) {
                                str4 = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var6 = rb0Var4;
                                } else {
                                    rb0Var6 = null;
                                }
                                if (rb0Var6 != null) {
                                    str4 = rb0Var6.f30247a;
                                } else {
                                    str4 = null;
                                }
                            }
                            this.f14332z = str4;
                            mg8 mg8Var1114 = this.f14319m;
                            if (rb0Var4 == null) {
                                str5 = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var5 = rb0Var4;
                                } else {
                                    rb0Var5 = null;
                                }
                                if (rb0Var5 != null) {
                                    str5 = rb0Var5.f30247a;
                                } else {
                                    str5 = null;
                                }
                            }
                            mg8Var1114.m7180l(str5);
                            mg8 mg8Var1115 = this.f14321o;
                            if (rb0Var4 == null) {
                                t07Var = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var4 = null;
                                }
                                if (rb0Var4 != null) {
                                    str6 = rb0Var4.f30252f;
                                    jM5005n = m5005n();
                                    if (str3 != null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    t07Var = new t07(jM5005n, str6, str3);
                                } else {
                                    t07Var = null;
                                }
                            }
                            mg8Var1115.m7180l(t07Var);
                            mg8Var.m7180l(null);
                            r2 = r10;
                            dc9 dc9Var112 = dc9.f5870a;
                            r2.mo11013g(null);
                            return dc9Var112;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            rb0Var4 = qc0Var.f28588o;
                            xf5 xf5Var8 = qc0Var.f28585l;
                            yy4.m12769w(obj);
                            r11 = xf5Var8;
                            str3 = (String) obj;
                            r10 = r11;
                            this.f14331y = rb0Var4;
                            this.f14302B.m7181m(null, co2.f4694i);
                            if (rb0Var4 != null) {
                                m4986E(str7);
                            }
                            if (rb0Var4 == null) {
                                str4 = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var6 = rb0Var4;
                                } else {
                                    rb0Var6 = null;
                                }
                                if (rb0Var6 != null) {
                                    str4 = rb0Var6.f30247a;
                                } else {
                                    str4 = null;
                                }
                            }
                            this.f14332z = str4;
                            mg8 mg8Var1116 = this.f14319m;
                            if (rb0Var4 == null) {
                                str5 = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var5 = rb0Var4;
                                } else {
                                    rb0Var5 = null;
                                }
                                if (rb0Var5 != null) {
                                    str5 = rb0Var5.f30247a;
                                } else {
                                    str5 = null;
                                }
                            }
                            mg8Var1116.m7180l(str5);
                            mg8 mg8Var1117 = this.f14321o;
                            if (rb0Var4 == null) {
                                t07Var = null;
                            } else {
                                if (rb0Var4.f30254h) {
                                    rb0Var4 = null;
                                }
                                if (rb0Var4 != null) {
                                    str6 = rb0Var4.f30252f;
                                    jM5005n = m5005n();
                                    if (str3 != null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    t07Var = new t07(jM5005n, str6, str3);
                                } else {
                                    t07Var = null;
                                }
                            }
                            mg8Var1117.m7180l(t07Var);
                            mg8Var.m7180l(null);
                            r2 = r10;
                            dc9 dc9Var113 = dc9.f5870a;
                            r2.mo11013g(null);
                            return dc9Var113;
                        default:
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (IOException unused5) {
                    qc0Var = r13;
                } catch (Throwable th5) {
                    th = th5;
                    qc0Var = r13;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException unused6) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r11 != r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r11 != r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r11 == r6) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c1, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5008s(java.lang.String r10, p000.pn1 r11) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m5008s(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r11 != r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r11 != r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r11 == r6) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c1, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5009t(java.lang.String r10, p000.nn1 r11) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m5009t(java.lang.String, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [nn1, tc0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [vf5] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2, types: [xf5] */
    /* JADX WARN: Type inference failed for: r11v3, types: [xf5] */
    /* JADX WARN: Type inference failed for: r11v5, types: [xf5] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v11, types: [xf5] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [xf5] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: u */
    public final Object m5010u(pn1 pn1Var) throws Throwable {
        ?? tc0Var;
        ?? r11;
        ?? r1;
        om5 om5Var;
        C0045b4 c0045b4;
        qq7 qq7Var;
        om5 om5Var2;
        C0045b4 c0045b5;
        qq7 qq7Var2;
        ?? r0;
        if (pn1Var instanceof tc0) {
            tc0 tc0Var2 = (tc0) pn1Var;
            int i = tc0Var2.f33677p;
            if ((i & Integer.MIN_VALUE) != 0) {
                tc0Var2.f33677p = i - Integer.MIN_VALUE;
                tc0Var = tc0Var2;
            } else {
                tc0Var = new tc0(this, pn1Var);
            }
        } else {
            tc0Var = new tc0(this, pn1Var);
        }
        Object obj = tc0Var.f33675n;
        int i2 = tc0Var.f33677p;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    if (i2 == 0) {
                        yy4.m12769w(obj);
                        ?? r12 = this.f14325s;
                        tc0Var.f33673l = r12;
                        tc0Var.f33677p = 1;
                        Object objMo11012f = r12.mo11012f(tc0Var);
                        r11 = r12;
                        if (objMo11012f != ap1Var) {
                        }
                        return ap1Var;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r1 = tc0Var.f33673l;
                            try {
                                yy4.m12769w(obj);
                                r1 = r1;
                                qq7Var = (qq7) obj;
                                try {
                                    om5Var2 = om5.f25906j;
                                    c0045b5 = new C0045b4(this, null, (byte) 4);
                                    tc0Var.f33673l = r1;
                                    tc0Var.f33674m = qq7Var;
                                    tc0Var.f33677p = 3;
                                    if (e65.m2782O(om5Var2, c0045b5, tc0Var) != ap1Var) {
                                        qq7Var2 = qq7Var;
                                        r0 = r1;
                                    }
                                    return ap1Var;
                                } catch (Throwable th) {
                                    th = th;
                                    tc0Var = r1;
                                    tc0Var.mo11013g(null);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                ?? r9 = r1;
                                th = th2;
                                r11 = r9;
                                om5Var = om5.f25906j;
                                c0045b4 = new C0045b4(this, null, (byte) 4);
                                tc0Var.f33673l = r11;
                                tc0Var.f33674m = th;
                                tc0Var.f33677p = 4;
                                if (e65.m2782O(om5Var, c0045b4, tc0Var) != ap1Var) {
                                    throw th;
                                }
                            }
                        } else {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                Throwable th3 = (Throwable) tc0Var.f33674m;
                                xf5 xf5Var = tc0Var.f33673l;
                                yy4.m12769w(obj);
                                throw th3;
                            }
                            qq7Var2 = (qq7) tc0Var.f33674m;
                            xf5 xf5Var2 = tc0Var.f33673l;
                            yy4.m12769w(obj);
                            r0 = xf5Var2;
                        }
                        r0.mo11013g(null);
                        return qq7Var2;
                    }
                    xf5 xf5Var3 = tc0Var.f33673l;
                    yy4.m12769w(obj);
                    r11 = xf5Var3;
                    om5 om5Var3 = om5.f25906j;
                    uc0 uc0Var = new uc0(this, null, (byte) 0);
                    tc0Var.f33673l = r11;
                    tc0Var.f33677p = 2;
                    Object objM2782O = e65.m2782O(om5Var3, uc0Var, tc0Var);
                    if (objM2782O != ap1Var) {
                        r1 = r11;
                        obj = objM2782O;
                        qq7Var = (qq7) obj;
                        om5Var2 = om5.f25906j;
                        c0045b5 = new C0045b4(this, null, (byte) 4);
                        tc0Var.f33673l = r1;
                        tc0Var.f33674m = qq7Var;
                        tc0Var.f33677p = 3;
                        if (e65.m2782O(om5Var2, c0045b5, tc0Var) != ap1Var) {
                            qq7Var2 = qq7Var;
                            r0 = r1;
                            r0.mo11013g(null);
                            return qq7Var2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    om5Var = om5.f25906j;
                    c0045b4 = new C0045b4(this, null, (byte) 4);
                    tc0Var.f33673l = r11;
                    tc0Var.f33674m = th;
                    tc0Var.f33677p = 4;
                    if (e65.m2782O(om5Var, c0045b4, tc0Var) != ap1Var) {
                        throw th;
                    }
                }
                this.f14329w = true;
                return ap1Var;
            } catch (Throwable th5) {
                th = th5;
                tc0Var = obj;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m5011v(rb0 rb0Var, pn1 pn1Var) throws Throwable {
        vc0 vc0Var;
        String str;
        String str2;
        rb0 rb0Var2;
        Long l;
        String str3;
        Long l2;
        String str4;
        String str5;
        if (pn1Var instanceof vc0) {
            vc0Var = (vc0) pn1Var;
            int i = vc0Var.f36846r;
            if ((i & Integer.MIN_VALUE) != 0) {
                vc0Var.f36846r = i - Integer.MIN_VALUE;
            } else {
                vc0Var = new vc0(this, pn1Var);
            }
        } else {
            vc0Var = new vc0(this, pn1Var);
        }
        Object obj = vc0Var.f36844p;
        int i2 = vc0Var.f36846r;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String str6 = rb0Var.f30249c;
            if (str6 == null) {
                fr2.m3618q("Required value was null.");
                return null;
            }
            str = (String) this.f14315i.mo240b();
            Long l3 = (Long) this.f14314h.mo240b();
            ec0 ec0Var = rb0Var.f30253g;
            if (ec0Var == null || (str3 = ec0Var.f7451d) == null) {
                n52 n52Var = rb0Var.f30258l;
                if (n52Var != null) {
                    str3 = n52Var.f23253b;
                } else {
                    vc0Var.f36840l = rb0Var;
                    vc0Var.f36841m = str6;
                    vc0Var.f36842n = str;
                    vc0Var.f36843o = l3;
                    vc0Var.f36846r = 1;
                    Object objM5002k = m5002k(vc0Var);
                    Object obj2 = ap1.f1423i;
                    if (objM5002k == obj2) {
                        return obj2;
                    }
                    str2 = str6;
                    obj = objM5002k;
                    rb0Var2 = rb0Var;
                    l = l3;
                }
            }
            l2 = l3;
            str4 = str3;
            str5 = str6;
            String str7 = str;
            String str8 = rb0Var.f30252f;
            Long l4 = new Long(m5005n());
            jk7 jk7Var = rb0Var.f30257k;
            return new ec0(str5, str7, l2, str4, str8, l4, jk7Var != null ? new Integer(jk7Var.f16376a) : null);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l = vc0Var.f36843o;
        str = vc0Var.f36842n;
        str2 = vc0Var.f36841m;
        rb0Var2 = vc0Var.f36840l;
        yy4.m12769w(obj);
        l2 = l;
        rb0Var = rb0Var2;
        str5 = str2;
        str4 = (String) obj;
        String str9 = str;
        String str10 = rb0Var.f30252f;
        Long l5 = new Long(m5005n());
        jk7 jk7Var2 = rb0Var.f30257k;
        return new ec0(str5, str9, l2, str4, str10, l5, jk7Var2 != null ? new Integer(jk7Var2.f16376a) : null);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m5012w(String str) {
        str.getClass();
        return str.equals(this.f14319m.getValue()) || str.equals(m5003l()) || ((Set) this.f14302B.getValue()).contains(str);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m5013x(rb0 rb0Var, long j) {
        return m5005n() == j && z14.m12812k(this.f14331y, rb0Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x0198 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:99:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v28, types: [int, short] */
    /* JADX WARN: Type inference failed for: r15v22, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int, short] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01b8 -> B:88:0x01bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y */
    public final java.lang.Object m5014y(java.lang.String r17, p000.pn1 r18) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id0.m5014y(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public final Object m5015z(rb0 rb0Var, nn1 nn1Var) {
        xc0 xc0Var;
        boolean z;
        String str;
        Object objM4990I;
        String str2;
        String str3;
        long jM5005n;
        if (nn1Var instanceof xc0) {
            xc0Var = (xc0) nn1Var;
            int i = xc0Var.f40086p;
            if ((i & Integer.MIN_VALUE) != 0) {
                xc0Var.f40086p = i - Integer.MIN_VALUE;
            } else {
                xc0Var = new xc0(this, nn1Var);
            }
        } else {
            xc0Var = new xc0(this, nn1Var);
        }
        Object obj = xc0Var.f40084n;
        int i2 = xc0Var.f40086p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            rb0 rb0Var2 = this.f14331y;
            z = (rb0Var2 == null || !rb0Var2.f30254h || rb0Var.f30254h) ? false : true;
            if (z) {
                xc0Var.f40082l = rb0Var;
                xc0Var.f40083m = z;
                xc0Var.f40086p = 1;
                objM4990I = m4990I(rb0Var, xc0Var);
                Object obj2 = ap1.f1423i;
                if (objM4990I == obj2) {
                    return obj2;
                }
            } else {
                str = null;
            }
            this.f14331y = rb0Var;
            str2 = rb0Var.f30247a;
            m4986E(str2);
            if (rb0Var.f30254h) {
                this.f14332z = str2;
            } else {
                this.f14319m.m7180l(str2);
            }
            if (z) {
                this.f14332z = null;
                str3 = rb0Var.f30252f;
                jM5005n = m5005n();
                if (str != null) {
                    fr2.m3618q("Required value was null.");
                    return null;
                }
                this.f14321o.m7181m(null, new t07(jM5005n, str3, str));
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z2 = xc0Var.f40083m;
        rb0 rb0Var3 = xc0Var.f40082l;
        yy4.m12769w(obj);
        z = z2;
        rb0Var = rb0Var3;
        objM4990I = obj;
        str = (String) objM4990I;
        this.f14331y = rb0Var;
        str2 = rb0Var.f30247a;
        m4986E(str2);
        if (rb0Var.f30254h) {
            this.f14332z = str2;
        } else {
            this.f14319m.m7180l(str2);
        }
        if (z) {
            this.f14332z = null;
            str3 = rb0Var.f30252f;
            jM5005n = m5005n();
            if (str != null) {
                fr2.m3618q("Required value was null.");
                return null;
            }
            this.f14321o.m7181m(null, new t07(jM5005n, str3, str));
        }
        return dc9.f5870a;
    }
}
