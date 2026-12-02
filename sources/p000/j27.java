package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j27 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15613m;

    /* JADX INFO: renamed from: n */
    public boolean f15614n;

    /* JADX INFO: renamed from: o */
    public Object f15615o;

    /* JADX INFO: renamed from: p */
    public Object f15616p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f15617q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(sn8 sn8Var, boolean z, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15613m = (byte) 16;
        this.f15615o = sn8Var;
        this.f15614n = z;
        this.f15616p = ef5Var;
        this.f15617q = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f15613m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case 2:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 4:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((j27) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
            case 11:
                return ((j27) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
            case 12:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((j27) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            case 15:
                return ((j27) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            case 16:
                ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 17:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 20:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 23:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 24:
                return ((j27) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 25:
                ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                return ((j27) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15613m;
        Object obj2 = this.f15617q;
        switch (b) {
            case 0:
                return new j27((l27) this.f15615o, (qq7) this.f15616p, (h17) obj2, nn1Var, (byte) 0);
            case 1:
                return new j27((se7) this.f15615o, (f11) this.f15616p, (se7) obj2, nn1Var, (byte) 1);
            case 2:
                return new j27((v71) this.f15615o, (f11) this.f15616p, (se7) obj2, nn1Var, (byte) 2);
            case 3:
                j27 j27Var = new j27((l57) this.f15616p, (c67) obj2, nn1Var, (byte) 3);
                j27Var.f15615o = obj;
                return j27Var;
            case 4:
                return new j27((l57) this.f15615o, (z22) this.f15616p, (t07) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                j27 j27Var2 = new j27((ff7) this.f15616p, (br3) obj2, nn1Var, (byte) 5);
                j27Var2.f15615o = obj;
                return j27Var2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                j27 j27Var3 = new j27((xh7) this.f15616p, (nd9) obj2, nn1Var, (byte) 6);
                j27Var3.f15615o = obj;
                return j27Var3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new j27((mi7) this.f15615o, (nd9) this.f15616p, (ki7) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                j27 j27Var4 = new j27((nj7) this.f15616p, (C0733tq) obj2, nn1Var, (byte) 8);
                j27Var4.f15615o = obj;
                return j27Var4;
            case 9:
                return new j27((oo7) this.f15615o, (String) this.f15616p, (qb1) obj2, nn1Var, (byte) 9);
            case 10:
                j27 j27Var5 = new j27((C0314ie) this.f15616p, (zy7) obj2, nn1Var, (byte) 10);
                j27Var5.f15615o = obj;
                return j27Var5;
            case 11:
                j27 j27Var6 = new j27((zy7) this.f15616p, (m83) obj2, nn1Var, (byte) 11);
                j27Var6.f15615o = obj;
                return j27Var6;
            case 12:
                j27 j27Var7 = new j27((jg8) this.f15616p, (C0585pr) obj2, nn1Var, (byte) 12);
                j27Var7.f15615o = obj;
                return j27Var7;
            case 13:
                return new j27((rt6) this.f15615o, (ee5) this.f15616p, (dc8) obj2, nn1Var, (byte) 13);
            case 14:
                j27 j27Var8 = new j27((vk8) this.f15616p, (zz1) obj2, nn1Var, (byte) 14);
                j27Var8.f15615o = obj;
                return j27Var8;
            case 15:
                j27 j27Var9 = new j27((dl8) this.f15616p, (zz1) obj2, nn1Var, (byte) 15);
                j27Var9.f15615o = obj;
                return j27Var9;
            case 16:
                return new j27((sn8) this.f15615o, this.f15614n, (ef5) this.f15616p, (ef5) obj2, nn1Var);
            case 17:
                return new j27((pv8) this.f15615o, (rt6) this.f15616p, (my6) obj2, nn1Var, (byte) 17);
            case 18:
                j27 j27Var10 = new j27((pv8) this.f15616p, (rt6) obj2, this.f15614n, nn1Var);
                j27Var10.f15615o = obj;
                return j27Var10;
            case 19:
                j27 j27Var11 = new j27((a29) this.f15616p, (String) obj2, nn1Var, (byte) 19);
                j27Var11.f15615o = obj;
                return j27Var11;
            case 20:
                return new j27((r39) this.f15615o, (k39) this.f15616p, (t39) obj2, nn1Var, (byte) 20);
            case 21:
                return new j27((iv0) obj2, nn1Var);
            case 22:
                j27 j27Var12 = new j27((ig9) this.f15616p, (km2) obj2, nn1Var, (byte) 22);
                j27Var12.f15615o = obj;
                return j27Var12;
            case 23:
                j27 j27Var13 = new j27((ig9) this.f15616p, (List) obj2, nn1Var, (byte) 23);
                j27Var13.f15615o = obj;
                return j27Var13;
            case 24:
                j27 j27Var14 = new j27((ig9) this.f15616p, (ld5) obj2, nn1Var, (byte) 24);
                j27Var14.f15615o = obj;
                return j27Var14;
            case 25:
                return new j27(this.f15614n, (xi5) this.f15615o, (bi5) this.f15616p, (ef5) obj2, nn1Var);
            default:
                return new j27((kp9) this.f15615o, (yi4) this.f15616p, (ef5) obj2, nn1Var, (byte) 26);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objMo5o;
        Object value;
        Object value2;
        ai7 ai7Var;
        xf5 xf5Var;
        byte b = this.f15613m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f15617q;
        switch (b) {
            case 0:
                boolean z = this.f15614n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f15614n = true;
                    return ((l27) this.f15615o).f19013j.mo25g(((nq7) ((qq7) this.f15616p)).f24238a, (h17) obj2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f15614n;
                if (z2) {
                    if (z2) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = (se7) this.f15615o;
                q27 q27Var = new q27((f11) this.f15616p, (se7) obj2, (byte) 0);
                this.f15614n = true;
                se7Var.mo418a(q27Var, this);
                return ap1Var;
            case 2:
                boolean z3 = this.f15614n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                v71 v71Var = (v71) this.f15615o;
                q27 q27Var2 = new q27((f11) this.f15616p, (se7) obj2, (byte) 1);
                this.f15614n = true;
                return v71Var.mo418a(q27Var2, this) == ap1Var ? ap1Var : dc9Var;
            case 3:
                String str = (String) this.f15615o;
                boolean z4 = this.f15614n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                l57 l57Var = (l57) this.f15616p;
                tx9 tx9Var = l57Var.f19155a;
                u54 u54VarM1591g = c54.m1591g(l57Var.f19159e.m2763c(c67.Companion.serializer(), (c67) obj2));
                this.f15615o = null;
                this.f15614n = true;
                Object objM10481Q1 = tx9Var.m10481Q1(u54VarM1591g, str, this);
                return objM10481Q1 == ap1Var ? ap1Var : objM10481Q1;
            case 4:
                boolean z5 = this.f15614n;
                if (!z5) {
                    yy4.m12769w(obj);
                    se7 se7Var2 = ((l57) this.f15615o).f19156b;
                    yt0 yt0Var = new yt0((t07) obj2, null, (byte) 1);
                    this.f15614n = true;
                    if (ld0.m6768u(se7Var2, yt0Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ((z22) this.f15616p).mo895i(null);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                br3 br3Var = (br3) obj2;
                ff7 ff7Var = (ff7) this.f15616p;
                zo1 zo1Var = (zo1) this.f15615o;
                boolean z6 = this.f15614n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                z22 z22VarM2788l = e65.m2788l(zo1Var, (qo1) ff7Var.f9312a.f6059c.getValue(), null, new h86(ff7Var, br3Var, (nn1) null, (byte) 24), 2);
                d65 d65Var = br3Var.f3159c;
                this.f15615o = null;
                this.f15614n = true;
                Object objM866C = z22VarM2788l.m866C(this);
                return objM866C == ap1Var ? ap1Var : objM866C;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str2 = (String) this.f15615o;
                boolean z7 = this.f15614n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM10484R1 = ((xh7) this.f15616p).f40312a.m10484R1((nd9) obj2, str2, this);
                return objM10484R1 == ap1Var ? ap1Var : objM10484R1;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                mi7 mi7Var = (mi7) this.f15615o;
                boolean z8 = this.f15614n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        objMo5o = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                zh6 zh6Var = mi7Var.f22278c;
                nd9 nd9Var = (nd9) this.f15616p;
                this.f15614n = true;
                objMo5o = zh6Var.mo5o(nd9Var, this);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo5o;
                boolean zM7192a = mi7Var.m7192a((ki7) obj2);
                mg8 mg8Var = mi7Var.f22282g;
                if (!zM7192a) {
                    return dc9Var;
                }
                if (qq7Var instanceof pq7) {
                    do {
                        value2 = mg8Var.getValue();
                        ai7Var = (ai7) ((pq7) qq7Var).f27693a;
                        ai7Var.getClass();
                    } while (!mg8Var.m7179k(value2, ni7.m7579a((ni7) value2, false, ai7Var, new ci7(ai7Var.f865a, xb1.m12046Y0(ai7Var.f866b), xb1.m12066q0(ai7Var.f867c, ", ", null, null, null, 62), xb1.m12066q0(ai7Var.f868d, ", ", null, null, null, 62), ai7Var.f869e), null, false, null, null, null, true, 241)));
                    return dc9Var;
                }
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                    mi7Var.m7196e();
                    return dc9Var;
                }
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, ni7.m7579a((ni7) value, false, null, null, null, false, null, null, vz4.m11211y((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21319Ha, new Object[0])), false, 253)));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f15614n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zo1 zo1Var2 = (zo1) this.f15615o;
                this.f15614n = true;
                ((nj7) this.f15616p).mo25g(zo1Var2, (C0733tq) obj2, this);
                return ap1Var;
            case 9:
                boolean z10 = this.f15614n;
                if (!z10) {
                    yy4.m12769w(obj);
                    this.f15614n = true;
                    Object objM8094b = ((oo7) this.f15615o).m8094b((String) this.f15616p, (qb1) obj2, this);
                    return objM8094b == ap1Var ? ap1Var : objM8094b;
                }
                if (z10) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                boolean z11 = this.f15614n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                xy7 xy7Var = (xy7) this.f15615o;
                C0314ie c0314ie = (C0314ie) this.f15616p;
                xw7 xw7Var = new xw7(xy7Var, (zy7) obj2, (byte) 1);
                this.f15614n = true;
                return c0314ie.mo5o(xw7Var, this) == ap1Var ? ap1Var : dc9Var;
            case 11:
                boolean z12 = this.f15614n;
                if (z12) {
                    if (z12) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iy7 iy7Var = (iy7) this.f15615o;
                zy7 zy7Var = (zy7) this.f15616p;
                zy7Var.f44116k = iy7Var;
                xy7 xy7Var2 = zy7Var.f44117l;
                this.f15614n = true;
                return ((m83) obj2).mo5o(xy7Var2, this) == ap1Var ? ap1Var : dc9Var;
            case 12:
                boolean z13 = this.f15614n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zo1 zo1Var3 = (zo1) this.f15615o;
                iw1 iw1VarM9492G = s05.m9492G(new h50((jg8) this.f15616p, (byte) 21));
                b73 b73Var = new b73((C0585pr) obj2, zo1Var3);
                this.f15614n = true;
                return iw1VarM9492G.mo418a(b73Var, this) == ap1Var ? ap1Var : dc9Var;
            case 13:
                dc8 dc8Var = (dc8) obj2;
                boolean z14 = this.f15614n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                rt6 rt6Var = (rt6) this.f15615o;
                fu3 fu3Var = new fu3((ee5) this.f15616p, dc8Var, null, (byte) 1);
                xb8 xb8Var = new xb8(dc8Var, (byte) 3);
                this.f15614n = true;
                return pq8.m8468d(rt6Var, null, fu3Var, xb8Var, this, 3) == ap1Var ? ap1Var : dc9Var;
            case 14:
                fo7 fo7Var = (fo7) this.f15615o;
                boolean z15 = this.f15614n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM3766n0 = fy4.m3766n0((vk8) this.f15616p, (zz1) obj2, fo7Var, this);
                return objM3766n0 == ap1Var ? ap1Var : objM3766n0;
            case 15:
                fo7 fo7Var2 = (fo7) this.f15615o;
                boolean z16 = this.f15614n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM9519r = s05.m9519r((dl8) this.f15616p, (zz1) obj2, fo7Var2, this);
                return objM9519r == ap1Var ? ap1Var : objM9519r;
            case 16:
                yy4.m12769w(obj);
                ef5 ef5Var = (ef5) this.f15616p;
                List list = kn8.f18327d;
                long jLongValue = ((Number) ef5Var.getValue()).longValue();
                long j = ((sn8) this.f15615o).f32622q;
                if (jLongValue != j || !this.f15614n) {
                    ((ef5) obj2).setValue(null);
                }
                ef5Var.setValue(Long.valueOf(j));
                return dc9Var;
            case 17:
                boolean z17 = this.f15614n;
                if (z17) {
                    if (z17) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                pv8 pv8Var = (pv8) this.f15615o;
                rt6 rt6Var2 = (rt6) this.f15616p;
                my6 my6Var = (my6) obj2;
                this.f15614n = true;
                pv8Var.getClass();
                Object objM6945d = lq4.m6945d(rt6Var2, new fv8(pv8Var, my6Var), new gv8(pv8Var, my6Var), this);
                if (objM6945d != ap1Var) {
                    objM6945d = dc9Var;
                }
                if (objM6945d != ap1Var) {
                    objM6945d = dc9Var;
                }
                if (objM6945d != ap1Var) {
                    objM6945d = dc9Var;
                }
                return objM6945d == ap1Var ? ap1Var : dc9Var;
            case 18:
                yy4.m12769w(obj);
                zo1 zo1Var4 = (zo1) this.f15615o;
                pv8 pv8Var2 = (pv8) this.f15616p;
                rt6 rt6Var3 = (rt6) obj2;
                mt8 mt8Var = new mt8(pv8Var2, rt6Var3, null, (byte) 4);
                cp1 cp1Var = cp1.f4897l;
                e65.m2776G(zo1Var4, null, cp1Var, mt8Var, 1);
                boolean z18 = this.f15614n;
                e65.m2776G(zo1Var4, null, cp1Var, new nv8(rt6Var3, pv8Var2, z18, (nn1) null), 1).mo878S(new zv0(pv8Var2, (byte) 2));
                return e65.m2776G(zo1Var4, null, cp1Var, new nv8(pv8Var2, rt6Var3, z18, (nn1) null), 1);
            case 19:
                String str3 = (String) this.f15615o;
                boolean z19 = this.f15614n;
                if (z19) {
                    if (z19) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM10571x = ((a29) this.f15616p).f86a.m10571x((String) obj2, str3, this);
                return objM10571x == ap1Var ? ap1Var : objM10571x;
            case 20:
                r39 r39Var = (r39) this.f15615o;
                boolean z20 = this.f15614n;
                if (!z20) {
                    yy4.m12769w(obj);
                    this.f15614n = true;
                    if (C0860x5.m11865s(4000L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z20) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (!r39Var.m9196j((k39) this.f15616p)) {
                    return dc9Var;
                }
                r39Var.m9195i(((t39) obj2).f33310a);
                return dc9Var;
            case 21:
                iv0 iv0Var = (iv0) obj2;
                boolean z21 = this.f15614n;
                if (!z21) {
                    yy4.m12769w(obj);
                    v18 v18Var = (v18) iv0Var;
                    he8 he8Var = v18Var.f36416p;
                    if (he8Var != null) {
                        he8Var.m4495d(v18Var.f36415o, l14.f18904B, v18Var);
                    }
                    xf5Var = v18Var.f36419s;
                    this.f15615o = xf5Var;
                    this.f15616p = iv0Var;
                    this.f15614n = true;
                    if (xf5Var.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z21) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iv0Var = (iv0) this.f15616p;
                    xf5Var = (xf5) this.f15615o;
                    yy4.m12769w(obj);
                }
                xf5 xf5Var2 = xf5Var;
                try {
                    ((v18) iv0Var).f36412l = ((v18) iv0Var).f36410j.getValue();
                    t61 t61Var = ((v18) iv0Var).f36418r;
                    if (t61Var != null) {
                        t61Var.mo913k(((v18) iv0Var).f36410j.getValue());
                    }
                    ((v18) iv0Var).f36418r = null;
                    return dc9Var;
                } finally {
                    xf5Var2.mo11013g(null);
                }
            case 22:
                String str4 = (String) this.f15615o;
                boolean z22 = this.f15614n;
                if (z22) {
                    if (z22) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM10438C = ((ig9) this.f15616p).f14551a.m10438C((km2) obj2, str4, this);
                return objM10438C == ap1Var ? ap1Var : objM10438C;
            case 23:
                String str5 = (String) this.f15615o;
                boolean z23 = this.f15614n;
                if (z23) {
                    if (z23) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = ((ig9) this.f15616p).f14551a;
                bn8 bn8Var = new bn8((List) obj2);
                this.f15615o = null;
                this.f15614n = true;
                Object objM10447F = tx9Var2.m10447F(bn8Var, str5, this);
                return objM10447F == ap1Var ? ap1Var : objM10447F;
            case 24:
                String str6 = (String) this.f15615o;
                boolean z24 = this.f15614n;
                if (z24) {
                    if (z24) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f15615o = null;
                this.f15614n = true;
                Object objM10490T1 = ((ig9) this.f15616p).f14551a.m10490T1((ld5) obj2, str6, this);
                return objM10490T1 == ap1Var ? ap1Var : objM10490T1;
            case 25:
                xi5 xi5Var = (xi5) this.f15615o;
                yy4.m12769w(obj);
                if ((((Boolean) ((ef5) obj2).getValue()).booleanValue() || this.f15614n) && z14.m12812k(xi5Var.f40371b.m5113f(), (bi5) this.f15616p)) {
                    xi5Var.m12196e(fk7.m3566a(cf1.class), false);
                }
                return dc9Var;
            default:
                boolean z25 = this.f15614n;
                if (z25) {
                    if (z25) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                kp9 kp9Var = (kp9) this.f15615o;
                if (!kp9Var.f18447h || kp9Var.f18445f || kp9Var.f18446g || kp9Var.f18448i != null) {
                    return dc9Var;
                }
                iw1 iw1VarM9492G2 = s05.m9492G(new ip9((yi4) this.f15616p, (byte) 1));
                C0942zd c0942zd = new C0942zd((ef5) obj2, (byte) 15);
                this.f15614n = true;
                return iw1VarM9492G2.mo418a(c0942zd, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(iv0 iv0Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15613m = (byte) 21;
        this.f15617q = iv0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(pv8 pv8Var, rt6 rt6Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15613m = (byte) 18;
        this.f15616p = pv8Var;
        this.f15617q = rt6Var;
        this.f15614n = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j27(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15613m = b;
        this.f15616p = obj;
        this.f15617q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j27(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15613m = b;
        this.f15615o = obj;
        this.f15616p = obj2;
        this.f15617q = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(boolean z, xi5 xi5Var, bi5 bi5Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15613m = (byte) 25;
        this.f15614n = z;
        this.f15615o = xi5Var;
        this.f15616p = bi5Var;
        this.f15617q = ef5Var;
    }
}
