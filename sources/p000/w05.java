package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w05 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37898m;

    /* JADX INFO: renamed from: n */
    public boolean f37899n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f37900o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w05(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f37898m = b;
        this.f37900o = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37898m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 3:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 4:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 9:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 10:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 11:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 12:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 13:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 14:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 15:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 16:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 17:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 18:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 19:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 20:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 21:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 22:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 23:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 24:
                ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 25:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 26:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 27:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 28:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                return ((w05) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f37898m;
        Object obj2 = this.f37900o;
        switch (b) {
            case 0:
                return new w05((x05) obj2, nn1Var, (byte) 0);
            case 1:
                return new w05((yc5) obj2, nn1Var, (byte) 1);
            case 2:
                return new w05((y22) obj2, nn1Var, (byte) 2);
            case 3:
                return new w05((zg5) obj2, nn1Var, (byte) 3);
            case 4:
                return new w05((jo5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new w05((ir5) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new w05((it5) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new w05((pa6) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new w05((bj6) obj2, nn1Var, (byte) 8);
            case 9:
                return new w05((ly6) obj2, nn1Var, (byte) 9);
            case 10:
                return new w05((zz6) obj2, nn1Var, (byte) 10);
            case 11:
                return new w05((f17) obj2, nn1Var, (byte) 11);
            case 12:
                return new w05((l27) obj2, nn1Var, (byte) 12);
            case 13:
                return new w05((l57) obj2, nn1Var, (byte) 13);
            case 14:
                return new w05((y57) obj2, nn1Var, (byte) 14);
            case 15:
                return new w05((u67) obj2, nn1Var, (byte) 15);
            case 16:
                return new w05((d01) obj2, nn1Var, (byte) 16);
            case 17:
                return new w05((qw3) obj2, nn1Var, (byte) 17);
            case 18:
                return new w05((ca7) obj2, nn1Var, (byte) 18);
            case 19:
                return new w05((Map) obj2, nn1Var, (byte) 19);
            case 20:
                return new w05((j05) obj2, nn1Var, (byte) 20);
            case 21:
                return new w05((v18) obj2, nn1Var, (byte) 21);
            case 22:
                return new w05((C0585pr) obj2, nn1Var, (byte) 22);
            case 23:
                return new w05((k98) obj2, nn1Var, (byte) 23);
            case 24:
                return new w05((ai8) obj2, nn1Var, (byte) 24);
            case 25:
                return new w05((at8) obj2, nn1Var, (byte) 25);
            case 26:
                return new w05((hu1) obj2, nn1Var, (byte) 26);
            case 27:
                return new w05((mu8) obj2, nn1Var, (byte) 27);
            case 28:
                return new w05((yu8) obj2, nn1Var, (byte) 28);
            default:
                return new w05((vo4) obj2, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM5080d;
        va1 va1Var;
        byte b = this.f37898m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f37900o;
        ap1 ap1Var = ap1.f1423i;
        C0699st c0699stM3345m = null;
        switch (b) {
            case 0:
                x05 x05Var = (x05) obj2;
                boolean z = this.f37899n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G = s05.m9492G(new xh2(x05Var, (byte) 25));
                C0177ep c0177ep = new C0177ep(x05Var, null, (byte) 11);
                this.f37899n = true;
                return jo7.m5810q(iw1VarM9492G, c0177ep, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f37899n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                f11 f11Var = ((yc5) obj2).f41680g;
                this.f37899n = true;
                Object objM5370t = iz1.m5370t(new tw3(f11Var, null, (byte) 22), this);
                return objM5370t == ap1Var ? ap1Var : objM5370t;
            case 2:
                boolean z3 = this.f37899n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f37899n = true;
                    return ((b44) ((y22) obj2)).mo906t(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f37899n;
                if (z4) {
                    if (z4) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zg5 zg5Var = (zg5) obj2;
                se7 se7Var = zg5Var.f43351b.f14322p;
                C0005a4 c0005a4 = new C0005a4(zg5Var, (byte) 23);
                this.f37899n = true;
                se7Var.f32186i.mo418a(c0005a4, this);
                return ap1Var;
            case 4:
                boolean z5 = this.f37899n;
                if (z5) {
                    if (z5) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                jo5 jo5Var = (jo5) obj2;
                se7 se7Var2 = jo5Var.f16514b.f14322p;
                ho5 ho5Var = new ho5(jo5Var, (byte) 0);
                this.f37899n = true;
                se7Var2.f32186i.mo418a(ho5Var, this);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ir5 ir5Var = (ir5) obj2;
                Map map = ir5Var.f15058q;
                boolean z6 = this.f37899n;
                try {
                    if (!z6) {
                        yy4.m12769w(obj);
                        p34 p34VarM737A = b04.m737A(ir5Var.f15056o);
                        this.f37899n = true;
                        if (p34VarM737A.mo906t(this) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z6) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        er5 er5Var = (er5) ((Map.Entry) it.next()).getValue();
                        er5Var.f8283C.m808o();
                        er5Var.f8284a.m9594B().shutdown();
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        er5 er5Var2 = (er5) ((Map.Entry) it2.next()).getValue();
                        er5Var2.f8283C.m808o();
                        er5Var2.f8284a.m9594B().shutdown();
                    }
                    throw th;
                }
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                it5 it5Var = (it5) obj2;
                boolean z7 = this.f37899n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        objM5080d = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                it5Var.f15167d.m7181m(null, ft5.f9982a);
                km2 km2Var = new km2((String) it5Var.f15172i.getValue(), (String) it5Var.f15174k.getValue(), (String) it5Var.f15179p.getValue(), "", (String) it5Var.f15178o.getValue());
                ig9 ig9Var = it5Var.f15165b;
                this.f37899n = true;
                objM5080d = ig9Var.m5080d(km2Var, this);
                if (objM5080d == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objM5080d;
                if (qq7Var instanceof pq7) {
                    it5Var.f15167d.m7181m(null, et5.f8375a);
                    it5Var.f15169f.m7181m(null, new Integer(2));
                    return dc9Var;
                }
                if (qq7Var instanceof nq7) {
                    it5Var.f15167d.m7181m(null, new ct5(((nq7) qq7Var).f24238a.toString()));
                    return dc9Var;
                }
                fr2.m3615n();
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f37899n;
                if (!z8) {
                    yy4.m12769w(obj);
                    ja6 ja6Var = ((pa6) obj2).f27010b;
                    this.f37899n = true;
                    return ja6Var.m5554a(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z8) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                bj6 bj6Var = (bj6) obj2;
                boolean z9 = this.f37899n;
                try {
                    if (z9) {
                        if (!z9) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        throw new sf1();
                    }
                    yy4.m12769w(obj);
                    se7 se7Var3 = bj6Var.f2741e;
                    C0005a4 c0005a5 = new C0005a4(bj6Var, (byte) 27);
                    this.f37899n = true;
                    se7Var3.mo418a(c0005a5, this);
                    return ap1Var;
                } catch (Throwable th2) {
                    if (!bj6Var.f2762z) {
                        bj6Var.f2762z = true;
                        bj6Var.m1195d();
                        iz1.m5366m(bj6Var.f2751o, null);
                    }
                    throw th2;
                }
            case 9:
                boolean z10 = this.f37899n;
                if (z10) {
                    if (z10) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ly6 ly6Var = (ly6) obj2;
                se7 se7Var4 = ly6Var.f20558b;
                jy6 jy6Var = new jy6(ly6Var, (byte) 0);
                this.f37899n = true;
                se7Var4.mo418a(jy6Var, this);
                return ap1Var;
            case 10:
                boolean z11 = this.f37899n;
                if (z11) {
                    if (z11) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zz6 zz6Var = (zz6) obj2;
                se7 se7Var5 = zz6Var.f44139b;
                jy6 jy6Var2 = new jy6(zz6Var, (byte) 1);
                this.f37899n = true;
                se7Var5.mo418a(jy6Var2, this);
                return ap1Var;
            case 11:
                boolean z12 = this.f37899n;
                if (!z12) {
                    yy4.m12769w(obj);
                    this.f37899n = true;
                    if (C0860x5.m11865s(2500L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ((jf5) ((f17) obj2).f8718b.getValue()).m5687H1(Boolean.FALSE);
                return dc9Var;
            case 12:
                boolean z13 = this.f37899n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0548or c0548or = ((l27) obj2).f19012i;
                this.f37899n = true;
                c0548or.mo37c(this);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            case 13:
                boolean z14 = this.f37899n;
                if (z14) {
                    if (z14) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                l57 l57Var = (l57) obj2;
                se7 se7Var6 = l57Var.f19156b;
                jy6 jy6Var3 = new jy6(l57Var, (byte) 3);
                this.f37899n = true;
                se7Var6.mo418a(jy6Var3, this);
                return ap1Var;
            case 14:
                boolean z15 = this.f37899n;
                if (z15) {
                    if (z15) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                y57 y57Var = (y57) obj2;
                se7 se7Var7 = y57Var.f41353b;
                jy6 jy6Var4 = new jy6(y57Var, (byte) 4);
                this.f37899n = true;
                se7Var7.mo418a(jy6Var4, this);
                return ap1Var;
            case 15:
                boolean z16 = this.f37899n;
                if (z16) {
                    if (z16) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                u67 u67Var = (u67) obj2;
                se7 se7Var8 = u67Var.f35193b;
                jy6 jy6Var5 = new jy6(u67Var, (byte) 6);
                this.f37899n = true;
                se7Var8.mo418a(jy6Var5, this);
                return ap1Var;
            case 16:
                boolean z17 = this.f37899n;
                if (!z17) {
                    yy4.m12769w(obj);
                    this.f37899n = true;
                    return ((d01) obj2).m2187a(null, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z17) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                boolean z18 = this.f37899n;
                if (z18) {
                    if (z18) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qw3 qw3Var = (qw3) obj2;
                se7 se7Var9 = ((t17) qw3Var.f29457r).f33233f;
                jy6 jy6Var6 = new jy6(qw3Var, (byte) 9);
                this.f37899n = true;
                se7Var9.f32186i.mo418a(jy6Var6, this);
                return ap1Var;
            case 18:
                boolean z19 = this.f37899n;
                if (z19) {
                    if (z19) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ca7 ca7Var = (ca7) obj2;
                mg8 mg8Var = ca7Var.f3986f;
                aa7 aa7Var = new aa7(ca7Var, (byte) 0);
                this.f37899n = true;
                mg8Var.mo418a(aa7Var, this);
                return ap1Var;
            case 19:
                boolean z20 = this.f37899n;
                if (!z20) {
                    yy4.m12769w(obj);
                    this.f37899n = true;
                    Object objM5419z = uc7.f35428b.m5419z((Map) obj2, this);
                    return objM5419z == ap1Var ? ap1Var : objM5419z;
                }
                if (z20) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                boolean z21 = this.f37899n;
                if (z21) {
                    if (z21) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var10 = (se7) ((j05) obj2).f15463k;
                C0650rh c0650rh = new C0650rh(2, null, (byte) 15);
                this.f37899n = true;
                Object objM6768u = ld0.m6768u(se7Var10, c0650rh, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            case 21:
                boolean z22 = this.f37899n;
                if (!z22) {
                    yy4.m12769w(obj);
                    this.f37899n = true;
                    return ((v18) obj2).m10920K1(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z22) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                boolean z23 = this.f37899n;
                if (!z23) {
                    yy4.m12769w(obj);
                    Float f = new Float(0.0f);
                    this.f37899n = true;
                    return C0585pr.m8474b((C0585pr) obj2, f, null, null, null, this, 14) == ap1Var ? ap1Var : dc9Var;
                }
                if (z23) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                boolean z24 = this.f37899n;
                if (z24) {
                    if (z24) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                k98 k98Var = (k98) obj2;
                this.f37899n = true;
                Object objM8474b = C0585pr.m8474b(k98Var.f17512e, new Float(1.0f), k98Var.f17508a, null, null, this, 12);
                if (objM8474b != ap1Var) {
                    objM8474b = dc9Var;
                }
                return objM8474b == ap1Var ? ap1Var : dc9Var;
            case 24:
                boolean z25 = this.f37899n;
                if (z25) {
                    if (z25) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ai8 ai8Var = (ai8) obj2;
                se7 se7Var11 = ai8Var.f872c.f14322p;
                jy6 jy6Var7 = new jy6(ai8Var, (byte) 13);
                this.f37899n = true;
                se7Var11.f32186i.mo418a(jy6Var7, this);
                return ap1Var;
            case 25:
                at8 at8Var = (at8) obj2;
                boolean z26 = this.f37899n;
                if (z26) {
                    if (z26) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ak7 ak7Var = new ak7();
                ak7Var.f987i = 1;
                iw1 iw1VarM9492G2 = s05.m9492G(new my6(at8Var, ak7Var, (byte) 23));
                hi4 hi4Var = new hi4(at8Var, (nn1) null, (byte) 2);
                this.f37899n = true;
                return jo7.m5810q(iw1VarM9492G2, hi4Var, this) == ap1Var ? ap1Var : dc9Var;
            case 26:
                boolean z27 = this.f37899n;
                if (z27) {
                    if (z27) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                hu1 hu1Var = (hu1) obj2;
                this.f37899n = true;
                hu1Var.getClass();
                Object objM5370t2 = iz1.m5370t(new C0905yd(hu1Var, null, (byte) 9), this);
                if (objM5370t2 != ap1Var) {
                    objM5370t2 = dc9Var;
                }
                return objM5370t2 == ap1Var ? ap1Var : dc9Var;
            case 27:
                boolean z28 = this.f37899n;
                if (z28) {
                    if (z28) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr = ((mu8) obj2).f22801D;
                nq5 nq5Var = new nq5(9205357640488583168L);
                this.f37899n = true;
                return c0585pr.m8480g(this, nq5Var) == ap1Var ? ap1Var : dc9Var;
            case 28:
                yu8 yu8Var = (yu8) obj2;
                boolean z29 = this.f37899n;
                if (z29) {
                    if (z29) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!dx8.m2611d(yu8Var.m12732l().f3362b) && yu8Var.m12728h()) {
                    c0699stM3345m = f95.m3345m(yu8Var.m12732l());
                    C0699st c0699stM3348p = f95.m3348p(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length());
                    C0699st c0699stM3347o = f95.m3347o(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length());
                    C0624qt c0624qt = new C0624qt(c0699stM3348p);
                    c0624qt.m8929a(c0699stM3347o);
                    C0699st c0699stM8933e = c0624qt.m8933e();
                    int iM2614g = dx8.m2614g(yu8Var.m12732l().f3362b);
                    yu8Var.f42383c.mo37c(yu8.m12721b(c0699stM8933e, qr4.m8900c(iM2614g, iM2614g)));
                    yu8Var.m12738r(ee3.f7584i);
                    yu8Var.f42381a.f41656e = true;
                }
                if (c0699stM3345m == null || (va1Var = yu8Var.f42387g) == null) {
                    return dc9Var;
                }
                ta1 ta1VarM6218C = kf2.m6218C(c0699stM3345m);
                this.f37899n = true;
                ((C0873xi) va1Var).m12176a(ta1VarM6218C);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z30 = this.f37899n;
                if (z30) {
                    if (z30) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                vo4 vo4Var = (vo4) obj2;
                this.f37899n = true;
                vo4Var.getClass();
                vo4Var.f37359a.f7591a.mo418a(new s10(new pe5(), vo4Var, (byte) 13), this);
                return ap1Var;
        }
    }
}
