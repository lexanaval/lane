package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rh6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f30499m;

    /* JADX INFO: renamed from: n */
    public boolean f30500n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f30501o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f30502p;

    /* JADX INFO: renamed from: q */
    public Object f30503q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f30504r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh6(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30499m = b;
        this.f30503q = obj;
        this.f30501o = obj2;
        this.f30502p = obj3;
        this.f30504r = obj4;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30499m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((rh6) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 1:
                return ((rh6) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((rh6) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 3:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((rh6) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((rh6) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((rh6) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            case 11:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((rh6) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 13:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((rh6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f30499m;
        Object obj2 = this.f30504r;
        Object obj3 = this.f30502p;
        switch (b) {
            case 0:
                rh6 rh6Var = new rh6((sh6) obj3, (List) obj2, nn1Var, (byte) 0);
                rh6Var.f30501o = obj;
                return rh6Var;
            case 1:
                rh6 rh6Var2 = new rh6((sh6) obj3, (String) this.f30503q, (String) obj2, nn1Var);
                rh6Var2.f30501o = obj;
                return rh6Var2;
            case 2:
                rh6 rh6Var3 = new rh6((sh6) obj3, (String) obj2, nn1Var, (byte) 2);
                rh6Var3.f30501o = obj;
                return rh6Var3;
            case 3:
                return new rh6((jo5) this.f30503q, (nk6) this.f30501o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 3);
            case 4:
                return new rh6((fz6) this.f30503q, (ef5) this.f30501o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                rh6 rh6Var4 = new rh6((fz6) obj3, (gm2) obj2, nn1Var, (byte) 5);
                rh6Var4.f30501o = obj;
                return rh6Var4;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new rh6((zz6) this.f30503q, (xz6) this.f30501o, (m83) obj3, (qz6) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                rh6 rh6Var5 = new rh6((xh7) this.f30503q, (EnumC0527o6) obj3, (String) obj2, nn1Var, (byte) 7);
                rh6Var5.f30501o = obj;
                return rh6Var5;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                rh6 rh6Var6 = new rh6((qn4) this.f30503q, (en4) obj3, (m83) obj2, nn1Var, (byte) 8);
                rh6Var6.f30501o = obj;
                return rh6Var6;
            case 9:
                rh6 rh6Var7 = new rh6((cs7) this.f30503q, (t61) obj3, (qu1) obj2, nn1Var, (byte) 9);
                rh6Var7.f30501o = obj;
                return rh6Var7;
            case 10:
                rh6 rh6Var8 = new rh6((dl8) this.f30503q, (ArrayList) obj3, (zz1) obj2, nn1Var, (byte) 10);
                rh6Var8.f30501o = obj;
                return rh6Var8;
            case 11:
                return new rh6((ot8) this.f30503q, (pv8) this.f30501o, (rt6) obj3, (my6) obj2, nn1Var, (byte) 11);
            case 12:
                rh6 rh6Var9 = new rh6((a29) this.f30503q, (String) obj3, (u54) obj2, nn1Var, (byte) 12);
                rh6Var9.f30501o = obj;
                return rh6Var9;
            case 13:
                return new rh6((ef5) this.f30503q, (ef5) this.f30501o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 13);
            default:
                return new rh6((ck7) this.f30503q, (oj7) this.f30501o, (mn4) obj3, (bo9) obj2, nn1Var, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:309:0x06b3 A[LOOP:5: B:307:0x06ad->B:309:0x06b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:379:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        l54 l54Var;
        Object objM6230j;
        ArrayList arrayList;
        Iterator it;
        l54 l54Var2;
        Object objM6230j2;
        ao5 ao5VarM3047e;
        nk6 nk6Var;
        bz6 bz6Var;
        Object objMo359p;
        Object objM13195x;
        Object value;
        String str;
        String str2;
        nn1 nn1Var;
        Object objM2782O;
        byte b = this.f30499m;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        boolean z = true;
        Object obj2 = this.f30502p;
        Object obj3 = this.f30504r;
        switch (b) {
            case 0:
                sh6 sh6Var = (sh6) obj2;
                v02 v02Var = (v02) this.f30501o;
                boolean z2 = this.f30500n;
                if (z2) {
                    if (z2) {
                        l54 l54Var3 = (l54) this.f30503q;
                        yy4.m12769w(obj);
                        l54Var = l54Var3;
                        objM6230j = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54Var = sh6Var.f32305f;
                this.f30501o = null;
                this.f30503q = l54Var;
                this.f30500n = true;
                objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(r11.Companion.serializer(), (String) objM6230j);
                List list = (List) obj3;
                r11 r11Var = (r11) objM2762b;
                List list2 = r11Var.f29716a;
                Map map = r11Var.f29717b;
                List list3 = r11Var.f29718c;
                Set setM12046Y0 = xb1.m12046Y0(list2);
                if (setM12046Y0.size() != r11Var.f29716a.size() || !xb1.m12063n0(setM12046Y0, map.keySet()).isEmpty() || !i15.m4848r(setM12046Y0, map.keySet()).equals(xb1.m12046Y0(list))) {
                    px7.m8574k("Invalid invitation result");
                } else {
                    if (list3.isEmpty()) {
                        return objM2762b;
                    }
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((zn8) it2.next()).f43656a);
                    }
                    if (xb1.m12046Y0(arrayList2).equals(setM12046Y0) && list3.size() == setM12046Y0.size()) {
                        if (list3.isEmpty()) {
                            arrayList = new ArrayList(yb1.m12566V(list3, 10));
                            it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((zn8) it.next()).f43657b);
                            }
                            if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list3.size()) {
                                return objM2762b;
                            }
                        } else {
                            Iterator it3 = list3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String str3 = ((zn8) it3.next()).f43657b;
                                    sh6Var.getClass();
                                    if (sh6.m9792h(str3)) {
                                    }
                                } else {
                                    arrayList = new ArrayList(yb1.m12566V(list3, 10));
                                    it = list3.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((zn8) it.next()).f43657b);
                                    }
                                    if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list3.size()) {
                                        return objM2762b;
                                    }
                                }
                            }
                        }
                    }
                    px7.m8574k("Invalid invitation identifiers");
                }
                return null;
            case 1:
                String str4 = (String) this.f30501o;
                boolean z3 = this.f30500n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f30501o = null;
                this.f30500n = true;
                Object objM10546o1 = ((sh6) obj2).f32300a.m10546o1((String) this.f30503q, (String) obj3, str4, this);
                return objM10546o1 == ap1Var ? ap1Var : objM10546o1;
            case 2:
                v02 v02Var2 = (v02) this.f30501o;
                boolean z4 = this.f30500n;
                if (z4) {
                    if (z4) {
                        l54 l54Var4 = (l54) this.f30503q;
                        yy4.m12769w(obj);
                        l54Var2 = l54Var4;
                        objM6230j2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54Var2 = ((sh6) obj2).f32305f;
                this.f30501o = null;
                this.f30503q = l54Var2;
                this.f30500n = true;
                objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                if (objM6230j2 == ap1Var) {
                    return ap1Var;
                }
                l54Var2.getClass();
                Object objM2762b2 = l54Var2.m2762b(yh6.Companion.serializer(), (String) objM6230j2);
                if (z14.m12812k(((yh6) objM2762b2).f41885a, (String) obj3)) {
                    return objM2762b2;
                }
                px7.m8574k("Unexpected collaboration playlist");
                return null;
            case 3:
                ef5 ef5Var = (ef5) obj2;
                nk6 nk6Var2 = (nk6) this.f30501o;
                jo5 jo5Var = (jo5) this.f30503q;
                boolean z5 = this.f30500n;
                if (!z5) {
                    yy4.m12769w(obj);
                    nk6Var2.getClass();
                    eo5 eo5Var = jo5Var.f16518f;
                    mg8 mg8Var = eo5Var.f8094k;
                    String str5 = nk6Var2.f23997a;
                    if (!eo5Var.f8098o && !nl8.m7654p0(str5) && !nl8.m7654p0(nk6Var2.f23998b) && (ao5VarM3047e = eo5Var.m3047e()) != null) {
                        if (!ao5VarM3047e.equals(eo5Var.f8096m)) {
                            eo5Var.m3048f(null);
                        }
                        eo5Var.f8096m = ao5VarM3047e;
                        if (!eo5Var.f8078B.contains(str5)) {
                            ok6 ok6Var = ((fo5) mg8Var.getValue()).f9718j;
                            if (!z14.m12812k((ok6Var == null || (nk6Var = ok6Var.f25714a) == null) ? null : nk6Var.f23997a, str5)) {
                                if (ok6Var == null || !ok6Var.f25716c) {
                                    while (true) {
                                        Object value2 = mg8Var.getValue();
                                        fo5 fo5Var = (fo5) value2;
                                        ao5 ao5Var = ao5VarM3047e;
                                        long j = ao5Var.f1400b;
                                        p34 p34Var = (p34) eo5Var.f8077A.get(str5);
                                        boolean z6 = (p34Var == null || p34Var.mo892g() != z) ? false : z;
                                        String str6 = str5;
                                        if (!mg8Var.m7179k(value2, fo5.m3597a(fo5Var, null, null, false, false, false, null, null, false, null, new ok6(nk6Var2, j, z6, null, false, false), 511))) {
                                            str5 = str6;
                                            ao5VarM3047e = ao5Var;
                                            z = true;
                                        }
                                    }
                                }
                            }
                            se7 se7Var = jo5Var.f16519g;
                            C0905yd c0905yd = new C0905yd(nk6Var2, null, (byte) 29);
                            this.f30500n = true;
                            if (ld0.m6768u(se7Var, c0905yd, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                    ((w73) ef5Var.getValue()).mo240b();
                    return dc9Var;
                }
                if (!z5) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (((Boolean) ((ef5) obj3).getValue()).booleanValue()) {
                    return dc9Var;
                }
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 4:
                boolean z7 = this.f30500n;
                if (z7) {
                    if (z7) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                fz6 fz6Var = (fz6) this.f30503q;
                se7 se7Var2 = fz6Var.f10274j;
                c81 c81Var = new c81(fz6Var, (ef5) this.f30501o, (ef5) obj2, (ef5) obj3, (byte) 8);
                this.f30500n = true;
                se7Var2.f32186i.mo418a(c81Var, this);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fz6 fz6Var2 = (fz6) obj2;
                se7 se7Var3 = fz6Var2.f10266b;
                String str7 = (String) this.f30501o;
                boolean z8 = this.f30500n;
                if (!z8) {
                    yy4.m12769w(obj);
                    bz6Var = fz6Var2.f10272h;
                    if (bz6Var != null) {
                        cz6 cz6Var = bz6Var.f3472a;
                        String str8 = cz6Var.f5302c;
                        t07 t07Var = cz6Var.f5300a;
                        if (z14.m12812k(t07Var, se7Var3.f32186i.getValue()) && z14.m12812k(t07Var, fz6Var2.f10270f)) {
                            String str9 = cz6Var.f5301b;
                            jz6 jz6Var = ((az6) fz6Var2.f10268d.getValue()).f1879a;
                            if (z14.m12812k(str9, jz6Var != null ? jz6Var.f17053a : null) && str8.equals(str7)) {
                                String str10 = cz6Var.f5301b;
                                String str11 = cz6Var.f5303d;
                                String str12 = bz6Var.f3473b;
                                this.f30501o = null;
                                this.f30503q = bz6Var;
                                this.f30500n = true;
                                objMo359p = ((gm2) obj3).mo359p(str10, str8, str11, str12, this);
                                if (objMo359p == ap1Var) {
                                    return ap1Var;
                                }
                            }
                        }
                    }
                    return new nq7(sk5.f32500i);
                }
                if (!z8) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bz6 bz6Var2 = (bz6) this.f30503q;
                yy4.m12769w(obj);
                bz6Var = bz6Var2;
                objMo359p = obj;
                qq7 qq7Var = (qq7) objMo359p;
                nq7 nq7Var = qq7Var instanceof nq7 ? (nq7) qq7Var : null;
                uk5 uk5Var = nq7Var != null ? (uk5) nq7Var.f24238a : null;
                pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
                if (pk5Var == null || pk5Var.f27406i != 410 || !z14.m12812k(pk5Var.f27409l, "PAYMENT_SESSION_EXPIRED") || !z14.m12812k(fz6Var2.f10272h, bz6Var) || !z14.m12812k(fz6Var2.f10270f, bz6Var.f3472a.f5300a) || !z14.m12812k(se7Var3.f32186i.getValue(), fz6Var2.f10270f)) {
                    return qq7Var;
                }
                fz6Var2.f10272h = null;
                return qq7Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                xz6 xz6Var = (xz6) this.f30501o;
                zz6 zz6Var = (zz6) this.f30503q;
                boolean z9 = this.f30500n;
                if (!z9) {
                    yy4.m12769w(obj);
                    if (!zz6Var.m13193v(xz6Var)) {
                        return dc9Var;
                    }
                    C0007a6 c0007a6 = new C0007a6((m83) obj2, (qz6) obj3, null, (byte) 26);
                    this.f30500n = true;
                    objM13195x = zz6Var.m13195x(c0007a6, this);
                    if (objM13195x == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM13195x = obj;
                }
                qq7 qq7Var2 = (qq7) objM13195x;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!zz6Var.m13193v(xz6Var)) {
                    return dc9Var;
                }
                pq7 pq7Var = qq7Var2 instanceof pq7 ? (pq7) qq7Var2 : null;
                dr1 dr1Var = pq7Var != null ? (dr1) pq7Var.f27693a : null;
                if (dr1Var != null) {
                    String str13 = dr1Var.f6548a;
                    String str14 = dr1Var.f6549b;
                    if (!nl8.m7654p0(str13) && dr1Var.f6550c > ((Number) zz6Var.f44143f.mo240b()).longValue() && !nl8.m7654p0(str14) && str14.length() <= 8192) {
                        int i = 0;
                        while (true) {
                            if (i < str14.length()) {
                                char cCharAt = str14.charAt(i);
                                if (cCharAt > ' ' && cCharAt != 127) {
                                    i++;
                                }
                            } else {
                                try {
                                    vd9 vd9VarM8844c = qp4.m8844c(str14);
                                    if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) && !nl8.m7654p0(vd9VarM8844c.f36919i) && (((str = vd9VarM8844c.f36923m) == null || str.length() == 0) && ((str2 = vd9VarM8844c.f36924n) == null || str2.length() == 0))) {
                                        mg8 mg8Var2 = zz6Var.f44146i;
                                        long j2 = zz6Var.f44150m + 1;
                                        zz6Var.f44150m = j2;
                                        sz6 sz6Var = new sz6(j2, xz6Var.f41086a, xz6Var.f41087b, dr1Var.f6549b, dr1Var.f6550c);
                                        mg8Var2.getClass();
                                        mg8Var2.m7181m(null, sz6Var);
                                        return dc9Var;
                                    }
                                } catch (cb9 | IllegalArgumentException unused) {
                                }
                            }
                        }
                    }
                }
                mg8 mg8Var3 = zz6Var.f44144g;
                do {
                    value = mg8Var3.getValue();
                } while (!mg8Var3.m7179k(value, wz6.m11730a((wz6) value, false, null, null, false, jd4.m5641b(mc4.f21340J1, new Object[0]), 7)));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str15 = (String) this.f30501o;
                boolean z10 = this.f30500n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((xh7) this.f30503q).f40312a;
                String lowerCase = ((EnumC0527o6) obj2).name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                this.f30501o = null;
                this.f30500n = true;
                Object objM10552q1 = tx9Var.m10552q1(lowerCase, (String) obj3, str15, this);
                return objM10552q1 == ap1Var ? ap1Var : objM10552q1;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z11 = this.f30500n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f30501o;
                f22 f22Var = p92.f26968a;
                ge3 ge3Var = sv4.f32931a.f10964n;
                C0879xo c0879xo = new C0879xo((qn4) this.f30503q, (en4) obj2, zo1Var, (m83) obj3, (nn1) null, (byte) 14);
                this.f30500n = true;
                return e65.m2782O(ge3Var, c0879xo, this) == ap1Var ? ap1Var : dc9Var;
            case 9:
                boolean z12 = this.f30500n;
                if (!z12) {
                    yy4.m12769w(obj);
                    oo1 oo1VarMo89O = ((zo1) this.f30501o).mo672f().mo89O(fv7.f10078I);
                    oo1VarMo89O.getClass();
                    so1 so1Var = (so1) oo1VarMo89O;
                    cs7 cs7Var = (cs7) this.f30503q;
                    qo1 qo1VarM11770E = x11.m11770E(so1Var, new d79(so1Var));
                    qo1 qo1VarMo88J = qo1VarM11770E.mo88J(new yx8(qo1VarM11770E, cs7Var.f5054h));
                    nn1Var = (t61) obj2;
                    this.f30501o = nn1Var;
                    this.f30500n = true;
                    objM2782O = e65.m2782O(qo1VarMo88J, (qu1) obj3, this);
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nn1 nn1Var2 = (nn1) this.f30501o;
                    yy4.m12769w(obj);
                    nn1Var = nn1Var2;
                    objM2782O = obj;
                }
                nn1Var.mo913k(objM2782O);
                return dc9Var;
            case 10:
                fo7 fo7Var = (fo7) this.f30501o;
                boolean z13 = this.f30500n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f30501o = null;
                this.f30500n = true;
                Object objM9520s = s05.m9520s((dl8) this.f30503q, (ArrayList) obj2, (zz1) obj3, fo7Var, this);
                return objM9520s == ap1Var ? ap1Var : objM9520s;
            case 11:
                boolean z14 = this.f30500n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ot8 ot8Var = (ot8) this.f30503q;
                ee5 ee5Var = ot8Var.f26226H;
                pv8 pv8Var = (pv8) this.f30501o;
                rt6 rt6Var = (rt6) obj2;
                ft8 ft8Var = new ft8(ot8Var, (byte) 11);
                this.f30500n = true;
                pv8Var.getClass();
                qv8 qv8Var = new qv8(ee5Var, pv8Var, null, (byte) 0);
                iv7 iv7Var = new iv7((my6) obj3, pv8Var, ft8Var, (byte) 8);
                dd2 dd2Var = pq8.f27694a;
                Object objM5370t = iz1.m5370t(new C0280hh(rt6Var, qv8Var, iv7Var, new b37(rt6Var), null, (byte) 29), this);
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                return objM5370t == ap1Var ? ap1Var : dc9Var;
            case 12:
                String str16 = (String) this.f30501o;
                boolean z15 = this.f30500n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f30501o = null;
                this.f30500n = true;
                Object objM10558s1 = ((a29) this.f30503q).f86a.m10558s1(this, (u54) obj3, (String) obj2, str16);
                return objM10558s1 == ap1Var ? ap1Var : objM10558s1;
            case 13:
                boolean z16 = this.f30500n;
                if (!z16) {
                    yy4.m12769w(obj);
                    this.f30500n = true;
                    return j59.m5519m((ef5) this.f30503q, (ef5) this.f30501o, (ef5) obj2, (ef5) obj3, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z16) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                bo9 bo9Var = (bo9) obj3;
                mn4 mn4Var = (mn4) obj2;
                oj7 oj7Var = (oj7) this.f30501o;
                boolean z17 = this.f30500n;
                try {
                    if (!z17) {
                        yy4.m12769w(obj);
                        ic5 ic5Var = (ic5) ((ck7) this.f30503q).f4584i;
                        if (ic5Var != null) {
                            ic5Var.f14287j = iz1.m5358e(oj7Var.f25593x);
                        }
                        this.f30500n = true;
                        nj7 nj7Var = new nj7(oj7Var, null);
                        qo1Var.getClass();
                        Object objM2782O2 = e65.m2782O(oj7Var.f25570a, new C0280hh(oj7Var, nj7Var, rq4.m9396n(qo1Var), null, (byte) 26), this);
                        if (objM2782O2 != ap1Var) {
                            objM2782O2 = dc9Var;
                        }
                        if (objM2782O2 != ap1Var) {
                            objM2782O2 = dc9Var;
                        }
                        if (objM2782O2 == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z17) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    mn4Var.mo1185g().m8805f(bo9Var);
                    return dc9Var;
                } catch (Throwable th) {
                    mn4Var.mo1185g().m8805f(bo9Var);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh6(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30499m = b;
        this.f30502p = obj;
        this.f30504r = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh6(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30499m = b;
        this.f30503q = obj;
        this.f30502p = obj2;
        this.f30504r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh6(sh6 sh6Var, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30499m = (byte) 1;
        this.f30502p = sh6Var;
        this.f30503q = str;
        this.f30504r = str2;
    }
}
