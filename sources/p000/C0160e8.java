package p000;

import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: e8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0160e8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f7291m;

    /* JADX INFO: renamed from: n */
    public boolean f7292n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f7293o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f7294p;

    /* JADX INFO: renamed from: q */
    public Object f7295q;

    /* JADX INFO: renamed from: r */
    public Object f7296r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f7297s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f7298t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160e8(k47 k47Var, kd9 kd9Var, j47 j47Var, long j, b47 b47Var, kd9 kd9Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7291m = (byte) 3;
        this.f7295q = k47Var;
        this.f7296r = kd9Var;
        this.f7293o = j47Var;
        this.f7294p = j;
        this.f7297s = b47Var;
        this.f7298t = kd9Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7291m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0160e8) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
            case 2:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0160e8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f7291m;
        Object obj2 = this.f7297s;
        Object obj3 = this.f7298t;
        switch (b) {
            case 0:
                C0160e8 c0160e8 = new C0160e8((C0197f8) obj2, this.f7294p, (String) obj3, nn1Var);
                c0160e8.f7293o = obj;
                return c0160e8;
            case 1:
                C0160e8 c0160e9 = new C0160e8((bd9) this.f7295q, (hm1) this.f7296r, (k01) obj2, this.f7294p, (p34) obj3, nn1Var);
                c0160e9.f7293o = obj;
                return c0160e9;
            case 2:
                return new C0160e8((ej3) this.f7295q, (String) obj3, this.f7294p, (String) this.f7296r, (oe9) this.f7293o, (ox5) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0160e8((k47) this.f7295q, (kd9) this.f7296r, (j47) this.f7293o, this.f7294p, (b47) obj2, (kd9) obj3, nn1Var);
            case 4:
                return new C0160e8((x46) this.f7295q, (String) obj3, this.f7294p, (dx8) this.f7296r, (yu8) this.f7293o, (wq5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0160e8((c69) this.f7295q, this.f7294p, (h19) this.f7296r, (ib0) this.f7293o, (m98) obj2, (j39) obj3, nn1Var);
            default:
                return new C0160e8((ig9) this.f7295q, (fm4) this.f7296r, (String) obj3, (pq7) this.f7293o, (String) obj2, this.f7294p, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:92:0x0201  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v112, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v113 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object, xf8] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v27, types: [mg8] */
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
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        CancellationException cancellationException;
        z22 z22VarM2788l;
        z22 z22Var;
        Object objMo5o;
        Object value;
        Object value2;
        hj3 hj3Var;
        Object value3;
        og3 og3Var;
        Object value4;
        Object objMo272m;
        Object value5;
        l47 l47Var;
        af9 af9Var;
        Object value6;
        l47 l47Var2;
        Object objM2782O;
        xf8 xf8Var;
        Object objM5370t;
        String strM5641b;
        ?? r0;
        byte b = this.f7291m;
        sk5 sk5Var = sk5.f32500i;
        qo1 qo1Var = this.f27540j;
        long j = this.f7294p;
        dc9 dc9Var = dc9.f5870a;
        ?? r10 = this.f7297s;
        Object obj2 = this.f7298t;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                C0197f8 c0197f8 = (C0197f8) r10;
                zo1 zo1Var = (zo1) this.f7293o;
                boolean z = this.f7292n;
                if (z) {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z22 z22Var2 = (z22) this.f7296r;
                    z22Var = (z22) this.f7295q;
                    try {
                        yy4.m12769w(obj);
                        z22VarM2788l = z22Var2;
                        cancellationException = null;
                        z22Var.mo895i(cancellationException);
                        z22VarM2788l.mo895i(cancellationException);
                        return dc9Var;
                    } catch (Throwable th) {
                        th = th;
                        z22VarM2788l = z22Var2;
                        cancellationException = null;
                        z22Var.mo895i(cancellationException);
                        z22VarM2788l.mo895i(cancellationException);
                        throw th;
                    }
                }
                yy4.m12769w(obj);
                cancellationException = null;
                z22 z22VarM2788l2 = e65.m2788l(zo1Var, null, null, new C0121d5(c0197f8, this.f7294p, null, (byte) 1), 3);
                z22VarM2788l = e65.m2788l(zo1Var, null, null, new C0520o(c0197f8, (String) obj2, null, (byte) 2), 3);
                try {
                    qo1Var.getClass();
                    f28 f28Var = new f28(qo1Var);
                    f28Var.m3292h(z22VarM2788l2.m879T(), new C0006a5(2, null, (byte) 2));
                    f28Var.m3292h(z22VarM2788l.m879T(), new C0006a5(2, null, (byte) 3));
                    this.f7293o = null;
                    this.f7295q = z22VarM2788l2;
                    this.f7296r = z22VarM2788l;
                    this.f7292n = true;
                    if (f28.m3285d(f28Var, this) == ap1Var) {
                        return ap1Var;
                    }
                    z22Var = z22VarM2788l2;
                    z22Var.mo895i(cancellationException);
                    z22VarM2788l.mo895i(cancellationException);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    z22Var = z22VarM2788l2;
                    z22Var.mo895i(cancellationException);
                    z22VarM2788l.mo895i(cancellationException);
                    throw th;
                }
            case 1:
                k01 k01Var = (k01) r10;
                hm1 hm1Var = (hm1) this.f7296r;
                bd9 bd9Var = (bd9) this.f7295q;
                boolean z2 = this.f7292n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                xy7 xy7Var = (xy7) this.f7293o;
                bd9Var.f2539e = hm1Var.m4615n1(k01Var, j);
                C0643ra c0643ra = new C0643ra(hm1Var, bd9Var, (p34) obj2, xy7Var);
                C0053bc c0053bc = new C0053bc(hm1Var, bd9Var, k01Var, (byte) 19);
                this.f7292n = true;
                return bd9Var.m1119a(c0643ra, c0053bc, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                String str = (String) obj2;
                ej3 ej3Var = (ej3) this.f7295q;
                boolean z3 = this.f7292n;
                if (!z3) {
                    yy4.m12769w(obj);
                    m83 m83Var = ej3Var.f7817h;
                    this.f7292n = true;
                    objMo5o = m83Var.mo5o(str, this);
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo5o = obj;
                }
                qq7 qq7Var = (qq7) objMo5o;
                long j2 = ej3Var.f7793A;
                LinkedHashSet linkedHashSet = ej3Var.f7797E;
                mg8 mg8Var = ej3Var.f7829t;
                if (j2 != j || !z14.m12812k(ej3Var.f7812c.mo240b(), (String) this.f7296r)) {
                    return dc9Var;
                }
                if (!(qq7Var instanceof pq7)) {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    uk5 uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                    boolean z4 = uk5Var instanceof pk5;
                    if (z4 && ((pk5) uk5Var).f27406i == 409) {
                        ej3.m2941d(ej3Var, true, false, false, 6);
                        return dc9Var;
                    }
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, hj3.m4570a((hj3) value, null, null, null, null, false, false, false, false, false, null, null, x11.m11798t(uk5Var, false), null, 23551)));
                    if (!z4) {
                        return dc9Var;
                    }
                    pk5 pk5Var = (pk5) uk5Var;
                    if (pk5Var.f27406i != 429) {
                        return dc9Var;
                    }
                    Long l = pk5Var.f27408k;
                    long jLongValue = l != null ? l.longValue() : 1000L;
                    ej3Var.f7801I = ej3Var.m2944b(jLongValue >= 1000 ? jLongValue : 1000L);
                    ej3.m2942o(ej3Var, ej3Var.f7801I - ej3Var.m2948g(), str, false, 4);
                    return dc9Var;
                }
                oe9 oe9Var = (oe9) ((pq7) qq7Var).f27693a;
                String str2 = oe9Var.f25267f;
                String str3 = oe9Var.f25264c;
                if (z14.m12812k(str2, "preparing")) {
                    ej3Var.f7807O = true;
                    do {
                        value4 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value4, hj3.m4570a((hj3) value4, null, null, null, null, false, false, false, false, false, null, null, null, null, 31743)));
                    ej3 ej3Var2 = (ej3) this.f7295q;
                    Long l2 = oe9Var.f25269h;
                    long jLongValue2 = l2 != null ? l2.longValue() : 2000L;
                    ej3.m2942o(ej3Var2, jLongValue2 < 1000 ? 1000L : jLongValue2, null, false, 6);
                    return dc9Var;
                }
                if (!z14.m12812k(str3, ((oe9) this.f7293o).f25264c)) {
                    ej3.m2941d(ej3Var, true, false, false, 6);
                    return dc9Var;
                }
                ng3 ng3Var = (ng3) ej3Var.f7821l.mo240b();
                if (z14.m12812k((ng3Var == null || (og3Var = (og3) xb1.m12068s0(ng3Var.f23783b)) == null) ? null : og3Var.f25343a, oe9Var)) {
                    ej3Var.m2943a();
                    do {
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, hj3.m4570a((hj3) value3, null, null, null, null, false, false, false, false, false, null, null, null, null, 23551)));
                    ej3Var.m2953l(oe9Var);
                    ej3Var.m2954m();
                    return dc9Var;
                }
                if (!linkedHashSet.add((ox5) r10)) {
                    return dc9Var;
                }
                String str4 = oe9Var.f25271j;
                String str5 = (str4 == null || nl8.m7654p0(str4) || linkedHashSet.contains(new ox5(str3, str4))) ? null : str4;
                do {
                    value2 = mg8Var.getValue();
                    hj3Var = (hj3) value2;
                } while (!mg8Var.m7179k(value2, hj3.m4570a(hj3Var, oe9.m8001a(oe9Var, null, str5, 511), null, xb1.m12073x0(hj3Var.f12898e, x11.m11796r(oe9Var)), null, false, false, false, false, false, null, null, null, null, 23534)));
                ej3Var.m2953l(oe9Var);
                return dc9Var;
            case 3:
                b47 b47Var = (b47) r10;
                j47 j47Var = (j47) this.f7293o;
                k47 k47Var = (k47) this.f7295q;
                boolean z5 = this.f7292n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        objMo272m = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                m47 m47Var = k47Var.f17295c;
                kd9 kd9Var = (kd9) this.f7296r;
                String str6 = j47Var.f15698a;
                Long l3 = new Long(j47Var.f15699b);
                this.f7292n = true;
                objMo272m = m47Var.mo272m(kd9Var, str6, l3, this);
                if (objMo272m == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objMo272m;
                boolean zM6021a = k47Var.m6021a(j47Var, j);
                mg8 mg8Var2 = k47Var.f17298f;
                if (!zM6021a) {
                    return dc9Var;
                }
                if (qq7Var2 instanceof pq7) {
                    do {
                        value6 = mg8Var2.getValue();
                        l47Var2 = (l47) value6;
                    } while (!mg8Var2.m7179k(value6, l47.m6533a(l47Var2, null, i15.m4845o(l47Var2.f19125c, b47Var), null, 27)));
                    return dc9Var;
                }
                if (!(qq7Var2 instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                if (z14.m12812k(interfaceC0518ny, sk5Var)) {
                    k47Var.m6024d();
                    return dc9Var;
                }
                kd9 kd9Var2 = (kd9) obj2;
                do {
                    value5 = mg8Var2.getValue();
                    l47Var = (l47) value5;
                    af9Var = l47Var.f19124b;
                } while (!mg8Var2.m7179k(value5, l47.m6533a(l47Var, af9Var != null ? af9Var.m289b(kd9Var2) : null, i15.m4845o(l47Var.f19125c, b47Var), qr4.m8916s((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21334Ia, new Object[0])), 9)));
                return dc9Var;
            case 4:
                wq5 wq5Var = (wq5) r10;
                String str7 = (String) obj2;
                yu8 yu8Var = (yu8) this.f7293o;
                boolean z6 = this.f7292n;
                if (!z6) {
                    yy4.m12769w(obj);
                    x46 x46Var = (x46) this.f7295q;
                    this.f7292n = true;
                    a56 a56Var = (a56) x46Var;
                    a56Var.getClass();
                    if (str7.length() != 0) {
                        long j3 = this.f7294p;
                        if (dx8.m2611d(j3)) {
                            objM2782O = null;
                        } else {
                            objM2782O = e65.m2782O(a56Var.f174a, new zs0(a56Var, new z46(str7, j3, a56Var, null), (nn1) null, (byte) 10), this);
                        }
                    } else {
                        objM2782O = null;
                    }
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM2782O = obj;
                }
                dx8 dx8Var = (dx8) objM2782O;
                if (dx8Var == null) {
                    return dc9Var;
                }
                long j4 = dx8Var.f6870a;
                long jM8900c = qr4.m8900c(wq5Var.mo10782c((int) (j4 >> 32)), wq5Var.mo10782c((int) (j4 & 4294967295L)));
                if (dx8.m2609b(jM8900c, (dx8) this.f7296r) || !z14.m12812k(yu8Var.m12732l().f3361a.f32825j, str7) || wq5Var != yu8Var.f42382b) {
                    return dc9Var;
                }
                yu8Var.f42383c.mo37c(yu8.m12721b(yu8Var.m12732l().f3361a, jM8900c));
                yu8Var.f42402v = new dx8(jM8900c);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                c69 c69Var = (c69) this.f7295q;
                ?? r1 = c69Var.f3778b;
                boolean z7 = this.f7292n;
                try {
                    try {
                        if (!z7) {
                            yy4.m12769w(obj);
                            C0404kv c0404kv = new C0404kv((ib0) this.f7293o, (m98) r10, (j39) obj2, (nn1) null, (byte) 9);
                            xf8Var = null;
                            try {
                                this.f7292n = true;
                                objM5370t = iz1.m5370t(c0404kv, this);
                                if (objM5370t == ap1Var) {
                                    return ap1Var;
                                }
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception unused) {
                                if (c69Var.m1596a(j)) {
                                    r1.m7181m(xf8Var, new d69(1, jd4.m5641b(mc4.f21445Q1, new Object[0])));
                                }
                                if (!c69Var.m1596a(j)) {
                                    return dc9Var;
                                }
                            }
                        } else {
                            if (!z7) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            objM5370t = obj;
                            xf8Var = null;
                        }
                        qq7 qq7Var3 = (qq7) objM5370t;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (c69Var.m1596a(j)) {
                            if (qq7Var3 instanceof pq7) {
                                if (nl8.m7654p0(((wc4) ((pq7) qq7Var3).f27693a).f38513a)) {
                                    r1.m7181m(xf8Var, new d69(1, jd4.m5641b(mc4.f21445Q1, new Object[0])));
                                } else {
                                    ((h19) this.f7296r).mo37c(((pq7) qq7Var3).f27693a);
                                }
                            } else {
                                if (!(qq7Var3 instanceof nq7)) {
                                    throw new sf1();
                                }
                                uk5 uk5Var2 = (uk5) ((nq7) qq7Var3).f24238a;
                                if (z14.m12812k(uk5Var2, sk5Var)) {
                                    r0 = xf8Var;
                                } else {
                                    if (z14.m12812k(uk5Var2, qk5.f28926i)) {
                                        strM5641b = jd4.m5641b(mc4.f21272E8, new Object[0]);
                                    } else if (!(uk5Var2 instanceof pk5)) {
                                        strM5641b = jd4.m5641b(mc4.f21445Q1, new Object[0]);
                                    } else if (((pk5) uk5Var2).f27406i == 429) {
                                        strM5641b = jd4.m5641b(mc4.f21651dd, new Object[0]);
                                    } else {
                                        strM5641b = (r00.m9108q0(new Integer[]{new Integer(400), new Integer(404)}).contains(new Integer(((pk5) uk5Var2).f27406i)) || z14.m12812k(((pk5) uk5Var2).f27409l, "INVALID_WAVE_SEED")) ? jd4.m5641b(mc4.f21663ea, new Object[0]) : jd4.m5641b(mc4.f21445Q1, new Object[0]);
                                    }
                                    r0 = strM5641b;
                                }
                                r1.m7181m(xf8Var, new d69(1, (String) r0));
                            }
                            if (!c69Var.m1596a(j)) {
                                return dc9Var;
                            }
                        } else if (!c69Var.m1596a(j)) {
                            return dc9Var;
                        }
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        xf8Var = null;
                    } catch (Throwable th3) {
                        th = th3;
                        r10 = 0;
                        if (c69Var.m1596a(j)) {
                            c69Var.f3783g = r10;
                            r1.m7181m(r10, d69.m2271a((d69) r1.getValue(), 2));
                        }
                        throw th;
                    }
                    c69Var.f3783g = xf8Var;
                    r1.m7181m(xf8Var, d69.m2271a((d69) r1.getValue(), 2));
                    return dc9Var;
                } catch (Throwable th4) {
                    th = th4;
                    if (c69Var.m1596a(j)) {
                        c69Var.f3783g = r10;
                        r1.m7181m(r10, d69.m2271a((d69) r1.getValue(), 2));
                    }
                    throw th;
                }
            default:
                boolean z8 = this.f7292n;
                if (!z8) {
                    yy4.m12769w(obj);
                    this.f7292n = true;
                    return ((ig9) this.f7295q).f14560j.m7626r((fm4) this.f7296r, (String) obj2, (Long) ((pq7) this.f7293o).f27693a, (String) r10, this.f7294p, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z8) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160e8(C0197f8 c0197f8, long j, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7291m = (byte) 0;
        this.f7297s = c0197f8;
        this.f7294p = j;
        this.f7298t = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160e8(c69 c69Var, long j, h19 h19Var, ib0 ib0Var, m98 m98Var, j39 j39Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7291m = (byte) 5;
        this.f7295q = c69Var;
        this.f7294p = j;
        this.f7296r = h19Var;
        this.f7293o = ib0Var;
        this.f7297s = m98Var;
        this.f7298t = j39Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160e8(bd9 bd9Var, hm1 hm1Var, k01 k01Var, long j, p34 p34Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7291m = (byte) 1;
        this.f7295q = bd9Var;
        this.f7296r = hm1Var;
        this.f7297s = k01Var;
        this.f7294p = j;
        this.f7298t = p34Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0160e8(ig9 ig9Var, fm4 fm4Var, String str, pq7 pq7Var, String str2, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7291m = (byte) 6;
        this.f7295q = ig9Var;
        this.f7296r = fm4Var;
        this.f7298t = str;
        this.f7293o = pq7Var;
        this.f7297s = str2;
        this.f7294p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0160e8(Object obj, String str, long j, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f7291m = b;
        this.f7295q = obj;
        this.f7298t = str;
        this.f7294p = j;
        this.f7296r = obj2;
        this.f7293o = obj3;
        this.f7297s = obj4;
    }
}
