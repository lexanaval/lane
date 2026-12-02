package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: m8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0455m8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20994m;

    /* JADX INFO: renamed from: n */
    public boolean f20995n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f20996o;

    /* JADX INFO: renamed from: p */
    public long f20997p;

    /* JADX INFO: renamed from: q */
    public Object f20998q;

    /* JADX INFO: renamed from: r */
    public Object f20999r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f21000s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0455m8(Object obj, Object obj2, long j, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20994m = b;
        this.f20998q = obj;
        this.f20999r = obj2;
        this.f20997p = j;
        this.f20996o = obj3;
        this.f21000s = obj4;
    }

    /* JADX INFO: renamed from: A */
    private final Object m7115A(Object obj) {
        Map mapSingletonMap;
        Map mapSingletonMap2;
        Map mapSingletonMap3;
        Map mapSingletonMap4;
        long j = this.f20997p;
        k39 k39Var = (k39) this.f20996o;
        s39 s39Var = (s39) this.f20999r;
        r39 r39Var = (r39) this.f20998q;
        LinkedHashSet linkedHashSet = r39Var.f29941s;
        mg8 mg8Var = r39Var.f29935m;
        LinkedHashMap linkedHashMap = r39Var.f29940r;
        boolean z = this.f20995n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                if (r39Var.m9187a(s39Var, k39Var, j)) {
                    n83 n83Var = (n83) this.f21000s;
                    Long l = new Long(j);
                    this.f20995n = true;
                    Object objMo25g = n83Var.mo25g(k39Var, l, this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo25g == ap1Var) {
                        return ap1Var;
                    }
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            l39 l39Var = (l39) linkedHashMap.get(s39Var);
            if (l39Var != null && l39Var.f19097a == j) {
                linkedHashMap.remove(s39Var);
                if (r39Var.m9196j(k39Var)) {
                    Map map = (Map) mg8Var.getValue();
                    u39 u39Var = (u39) ((Map) mg8Var.getValue()).get(s39Var);
                    if (u39Var == null) {
                        u39Var = new u39();
                    }
                    u39 u39VarM10602a = u39.m10602a(u39Var, false, false, false, false, null, 25);
                    map.getClass();
                    if (map.isEmpty()) {
                        mapSingletonMap3 = Collections.singletonMap(s39Var, u39VarM10602a);
                        mapSingletonMap3.getClass();
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                        linkedHashMap2.put(s39Var, u39VarM10602a);
                        mapSingletonMap3 = linkedHashMap2;
                    }
                    mg8Var.m7181m(null, mapSingletonMap3);
                    if (linkedHashSet.remove(s39Var)) {
                        Map map2 = (Map) mg8Var.getValue();
                        u39 u39Var2 = (u39) ((Map) mg8Var.getValue()).get(s39Var);
                        if (u39Var2 == null) {
                            u39Var2 = new u39();
                        }
                        u39 u39VarM10602a2 = u39.m10602a(u39Var2, false, false, false, false, null, 23);
                        map2.getClass();
                        if (map2.isEmpty()) {
                            mapSingletonMap4 = Collections.singletonMap(s39Var, u39VarM10602a2);
                            mapSingletonMap4.getClass();
                        } else {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(map2);
                            linkedHashMap3.put(s39Var, u39VarM10602a2);
                            mapSingletonMap4 = linkedHashMap3;
                        }
                        mg8Var.m7181m(null, mapSingletonMap4);
                        r39Var.m9197k(s39Var);
                    }
                }
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            l39 l39Var2 = (l39) linkedHashMap.get(s39Var);
            if (l39Var2 != null && l39Var2.f19097a == j) {
                linkedHashMap.remove(s39Var);
                if (r39Var.m9196j(k39Var)) {
                    Map map3 = (Map) mg8Var.getValue();
                    u39 u39Var3 = (u39) ((Map) mg8Var.getValue()).get(s39Var);
                    if (u39Var3 == null) {
                        u39Var3 = new u39();
                    }
                    u39 u39VarM10602a3 = u39.m10602a(u39Var3, false, false, false, false, null, 25);
                    map3.getClass();
                    if (map3.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap(s39Var, u39VarM10602a3);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(map3);
                        linkedHashMap4.put(s39Var, u39VarM10602a3);
                        mapSingletonMap = linkedHashMap4;
                    }
                    mg8Var.m7181m(null, mapSingletonMap);
                    if (linkedHashSet.remove(s39Var)) {
                        Map map4 = (Map) mg8Var.getValue();
                        u39 u39Var4 = (u39) ((Map) mg8Var.getValue()).get(s39Var);
                        if (u39Var4 == null) {
                            u39Var4 = new u39();
                        }
                        u39 u39VarM10602a4 = u39.m10602a(u39Var4, false, false, false, false, null, 23);
                        map4.getClass();
                        if (map4.isEmpty()) {
                            mapSingletonMap2 = Collections.singletonMap(s39Var, u39VarM10602a4);
                            mapSingletonMap2.getClass();
                        } else {
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap(map4);
                            linkedHashMap5.put(s39Var, u39VarM10602a4);
                            mapSingletonMap2 = linkedHashMap5;
                        }
                        mg8Var.m7181m(null, mapSingletonMap2);
                        r39Var.m9197k(s39Var);
                    }
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    private final Object m7116y(Object obj) {
        Object value;
        Object objMo272m;
        Object value2;
        Object value3;
        Object value4;
        long j = this.f20997p;
        vm7 vm7Var = (vm7) this.f20998q;
        mg8 mg8Var = vm7Var.f37306e;
        boolean z = this.f20995n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                r60 r60Var = vm7Var.f37305d;
                String str = (String) this.f20999r;
                ul6 ul6Var = (ul6) this.f20996o;
                List list = (List) this.f21000s;
                this.f20995n = true;
                objMo272m = r60Var.mo272m(str, ul6Var, list, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo272m == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo272m = obj;
            }
            qq7 qq7Var = (qq7) objMo272m;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            long j2 = vm7Var.f37308g;
            if (j2 == j) {
                if (qq7Var instanceof pq7) {
                    vm7Var.f37309h = (ul6) ((pq7) qq7Var).f27693a;
                    vm7Var.f37310i = wn2.f38991i;
                    do {
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, xm7.m12240a((xm7) value3, null, ((ul6) ((pq7) qq7Var).f27693a).f35865c, ((ul6) ((pq7) qq7Var).f27693a).f35865c, null, false, false, false, false, false, false, null, (ul6) ((pq7) qq7Var).f27693a, 3833)));
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        throw new sf1();
                    }
                    vm7Var.m11086b((nr6) ((nq7) qq7Var).f24238a);
                }
                if (vm7Var.f37308g == j) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, xm7.m12240a((xm7) value2, null, null, null, null, false, false, false, false, false, false, null, null, 8063)));
                }
            } else if (j2 == j) {
                do {
                    value4 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value4, xm7.m12240a((xm7) value4, null, null, null, null, false, false, false, false, false, false, null, null, 8063)));
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            if (vm7Var.f37308g == j) {
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, false, false, false, false, false, false, null, null, 8063)));
            }
            throw th;
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20994m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0455m8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0455m8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0455m8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20994m;
        Object obj2 = this.f21000s;
        switch (b) {
            case 0:
                C0455m8 c0455m8 = new C0455m8((C0715t8) obj2, this.f20997p, nn1Var);
                c0455m8.f20996o = obj;
                return c0455m8;
            case 1:
                C0455m8 c0455m9 = new C0455m8((hm1) this.f20998q, (bd9) this.f20999r, (k01) obj2, this.f20997p, nn1Var);
                c0455m9.f20996o = obj;
                return c0455m9;
            case 2:
                return new C0455m8((dq1) this.f20998q, (cq1) this.f20999r, this.f20997p, (ox5) this.f20996o, (C0864x9) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0455m8((fm2) this.f20998q, (cq1) this.f20999r, (jk4) this.f20996o, this.f20997p, (ox5) obj2, nn1Var, (byte) 3);
            case 4:
                C0455m8 c0455m10 = new C0455m8((id0) this.f20999r, (ig9) obj2, nn1Var, (byte) 4);
                c0455m10.f20996o = obj;
                return c0455m10;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0455m8((String) this.f20998q, (id0) this.f20999r, this.f20997p, (t17) this.f20996o, (String) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0455m8 c0455m11 = new C0455m8((id0) this.f20999r, (qx7) obj2, nn1Var, (byte) 6);
                c0455m11.f20996o = obj;
                return c0455m11;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0455m8((l86) this.f20998q, (i76) this.f20999r, (ArrayList) this.f20996o, (cb6) obj2, this.f20997p, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0455m8((fr6) this.f20998q, (String) this.f20999r, (String) this.f20996o, (es6) obj2, this.f20997p, nn1Var, (byte) 8);
            case 9:
                return new C0455m8((vm7) this.f20998q, (String) this.f20999r, (ul6) this.f20996o, (List) obj2, this.f20997p, nn1Var, (byte) 9);
            case 10:
                return new C0455m8((r39) this.f20998q, (s39) this.f20999r, (k39) this.f20996o, this.f20997p, (n83) obj2, nn1Var, (byte) 10);
            default:
                return new C0455m8((ig9) this.f20998q, (fm4) this.f20999r, (String) this.f20996o, (String) obj2, this.f20997p, nn1Var, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [fr6] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [fr6] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v65, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v49, types: [fr6] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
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
        z22 z22VarM2788l;
        CancellationException cancellationException;
        z22 z22VarM2788l2;
        Object objMo272m;
        Object value;
        dq1 dq1Var;
        String strM5641b;
        Object value2;
        Object value3;
        Object objMo359p;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        long jM5005n;
        Object objM7612c;
        String str;
        boolean z;
        long jM5005n2;
        Object objM5082f;
        t07 t07Var;
        C0561p3 c0561p3;
        ?? r10;
        ?? r13;
        Object value8;
        Object objMo1172s;
        ?? r14;
        ?? r11;
        Object value9;
        Object value10;
        Object value11;
        byte b = this.f20994m;
        sk5 sk5Var = sk5.f32500i;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f21000s;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                long j = this.f20997p;
                C0715t8 c0715t8 = (C0715t8) obj2;
                zo1 zo1Var = (zo1) this.f20996o;
                boolean z2 = this.f20995n;
                if (z2) {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z22 z22Var = (z22) this.f20999r;
                    z22 z22Var2 = (z22) this.f20998q;
                    try {
                        yy4.m12769w(obj);
                        z22VarM2788l = z22Var2;
                        z22VarM2788l2 = z22Var;
                        cancellationException = null;
                        z22VarM2788l.mo895i(cancellationException);
                        z22VarM2788l2.mo895i(cancellationException);
                        return dc9Var;
                    } catch (Throwable th) {
                        th = th;
                        z22VarM2788l = z22Var2;
                        z22VarM2788l2 = z22Var;
                        cancellationException = null;
                        z22VarM2788l.mo895i(cancellationException);
                        z22VarM2788l2.mo895i(cancellationException);
                        throw th;
                    }
                }
                yy4.m12769w(obj);
                if (((Number) c0715t8.f33514o.getValue()).longValue() != j) {
                    return dc9Var;
                }
                z22VarM2788l = e65.m2788l(zo1Var, null, null, new C0381k8(c0715t8, null, (byte) 0), 3);
                cancellationException = null;
                z22VarM2788l2 = e65.m2788l(zo1Var, null, null, new C0121d5(c0715t8, j, null, (byte) 2), 3);
                try {
                    qo1Var.getClass();
                    f28 f28Var = new f28(qo1Var);
                    f28Var.m3292h(z22VarM2788l.m879T(), new C0006a5(2, null, (byte) 4));
                    f28Var.m3292h(z22VarM2788l2.m879T(), new C0006a5(2, null, (byte) 5));
                    this.f20996o = null;
                    this.f20998q = z22VarM2788l;
                    this.f20999r = z22VarM2788l2;
                    this.f20995n = true;
                    if (f28.m3285d(f28Var, this) == ap1Var) {
                        return ap1Var;
                    }
                    z22VarM2788l.mo895i(cancellationException);
                    z22VarM2788l2.mo895i(cancellationException);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    z22VarM2788l.mo895i(cancellationException);
                    z22VarM2788l2.mo895i(cancellationException);
                    throw th;
                }
            case 1:
                hm1 hm1Var = (hm1) this.f20998q;
                vk1 vk1Var = hm1Var.f12995B;
                boolean z3 = this.f20995n;
                try {
                    try {
                        if (!z3) {
                            yy4.m12769w(obj);
                            p34 p34VarM737A = b04.m737A(((zo1) this.f20996o).mo672f());
                            hm1Var.f12998E = true;
                            zy7 zy7Var = hm1Var.f13000x;
                            nf5 nf5Var = nf5.f23753i;
                            try {
                                C0160e8 c0160e8 = new C0160e8((bd9) this.f20999r, hm1Var, (k01) obj2, this.f20997p, p34VarM737A, null);
                                this.f20995n = true;
                                if (zy7Var.m13172g(nf5Var, c0160e8, this) == ap1Var) {
                                    return ap1Var;
                                }
                            } catch (CancellationException e) {
                                e = e;
                                throw e;
                            } catch (Throwable th3) {
                                th = th3;
                                hm1Var = hm1Var;
                                hm1Var.f12998E = false;
                                vk1Var.m11063s(null);
                                hm1Var.f12996C = false;
                                throw th;
                            }
                        } else {
                            if (!z3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        vk1Var.m11057K();
                        hm1Var.f12998E = false;
                        vk1Var.m11063s(null);
                        hm1Var.f12996C = false;
                        return dc9Var;
                    } catch (CancellationException e2) {
                        e = e2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 2:
                dq1 dq1Var2 = (dq1) this.f20998q;
                b45 b45Var = dq1Var2.f6503c;
                cq1 cq1Var = (cq1) this.f20999r;
                boolean z4 = this.f20995n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        objMo272m = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                fi6 fi6Var = b45Var != null ? new fi6(b45Var.f2059a, b45Var.f2060b) : null;
                r60 r60Var = (r60) cq1Var.f4946o;
                String str2 = dq1Var2.f6501a;
                String str3 = dq1Var2.f6502b;
                this.f20995n = true;
                objMo272m = r60Var.mo272m(str2, str3, fi6Var, this);
                if (objMo272m == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo272m;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM2048d = cq1Var.m2048d(this.f20997p, (ox5) this.f20996o);
                mg8 mg8Var = cq1Var.f4938g;
                if (!zM2048d) {
                    return dc9Var;
                }
                cq1Var.f4943l = null;
                if (qq7Var instanceof pq7) {
                    ((C0864x9) obj2).mo37c(((pq7) qq7Var).f27693a);
                    return dc9Var;
                }
                if (qq7Var instanceof nq7) {
                    if (b45Var != null && C0823w5.m11384u(b45Var) && C0823w5.m11386y((uk5) ((nq7) qq7Var).f24238a)) {
                        cq1Var.f4945n = 0L;
                        cq1Var.m2051g(b45Var);
                    } else {
                        do {
                            value = mg8Var.getValue();
                            dq1Var = (dq1) value;
                            uk5 uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                            if (z14.m12812k(uk5Var, qk5.f28926i)) {
                                strM5641b = jd4.m5641b(mc4.f21362K8, new Object[0]);
                            } else if (z14.m12812k(uk5Var, sk5Var)) {
                                strM5641b = jd4.m5641b(mc4.f21246Cc, new Object[0]);
                            } else if (uk5Var instanceof pk5) {
                                int i = ((pk5) uk5Var).f27406i;
                                strM5641b = i != 400 ? i != 413 ? jd4.m5641b(mc4.f21460R1, new Object[0]) : jd4.m5641b(mc4.f21560Xb, new Object[0]) : jd4.m5641b(mc4.f21279F0, new Object[0]);
                            } else if (uk5Var instanceof rk5) {
                                strM5641b = jd4.m5641b(mc4.f21795n4, new Object[0]);
                            } else if (uk5Var instanceof tk5) {
                                strM5641b = jd4.m5641b(mc4.f21460R1, new Object[0]);
                            } else {
                                fr2.m3615n();
                            }
                        } while (!mg8Var.m7179k(value, dq1.m2444a(dq1Var, null, null, null, false, strM5641b, false, null, 111)));
                    }
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, dq1.m2444a((dq1) value2, null, null, null, false, null, false, null, 119)));
                    return dc9Var;
                }
                fr2.m3615n();
                return null;
            case 3:
                ox5 ox5Var = (ox5) obj2;
                long j2 = this.f20997p;
                fm2 fm2Var = (fm2) this.f20998q;
                b45 b45Var2 = fm2Var.f9585d;
                cq1 cq1Var2 = (cq1) this.f20999r;
                boolean z5 = this.f20995n;
                try {
                    if (!z5) {
                        yy4.m12769w(obj);
                        fi6 fi6Var2 = b45Var2 != null ? new fi6(b45Var2.f2059a, b45Var2.f2060b) : null;
                        gm2 gm2Var = (gm2) cq1Var2.f4946o;
                        jk4 jk4Var = (jk4) this.f20996o;
                        String str4 = fm2Var.f9583b;
                        String str5 = fm2Var.f9584c;
                        this.f20995n = true;
                        objMo359p = gm2Var.mo359p(jk4Var, str4, str5, fi6Var2, this);
                        if (objMo359p == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo359p = obj;
                    }
                    qq7 qq7Var2 = (qq7) objMo359p;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    boolean zM2048d2 = cq1Var2.m2048d(j2, ox5Var);
                    mg8 mg8Var2 = cq1Var2.f4938g;
                    if (!zM2048d2) {
                        if (!cq1Var2.m2048d(j2, ox5Var)) {
                            return dc9Var;
                        }
                        do {
                            value7 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value7, fm2.m3578a((fm2) value7, null, null, null, false, null, null, false, null, 495)));
                        return dc9Var;
                    }
                    if (qq7Var2 instanceof pq7) {
                        do {
                            value6 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value6, fm2.m3578a((fm2) value6, null, null, null, false, null, (jk4) ((pq7) qq7Var2).f27693a, false, null, 447)));
                    } else {
                        if (!(qq7Var2 instanceof nq7)) {
                            throw new sf1();
                        }
                        if (b45Var2 != null && C0823w5.m11384u(b45Var2) && C0823w5.m11386y((uk5) ((nq7) qq7Var2).f24238a)) {
                            cq1Var2.f4945n = 0L;
                            cq1Var2.m2051g(b45Var2);
                        } else {
                            do {
                                value4 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value4, fm2.m3578a((fm2) value4, null, null, null, false, fy5.m3805O((uk5) ((nq7) qq7Var2).f24238a), null, false, null, 479)));
                        }
                    }
                    if (!cq1Var2.m2048d(j2, ox5Var)) {
                        return dc9Var;
                    }
                    do {
                        value5 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value5, fm2.m3578a((fm2) value5, null, null, null, false, null, null, false, null, 495)));
                    return dc9Var;
                } catch (Throwable th5) {
                    if (cq1Var2.m2048d(j2, ox5Var)) {
                        mg8 mg8Var3 = cq1Var2.f4938g;
                        do {
                            value3 = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value3, fm2.m3578a((fm2) value3, null, null, null, false, null, null, false, null, 495)));
                    }
                    throw th5;
                }
            case 4:
                id0 id0Var = (id0) this.f20999r;
                String str6 = (String) this.f20996o;
                boolean z6 = this.f20995n;
                if (z6) {
                    if (z6) {
                        long j3 = this.f20997p;
                        str = (String) this.f20998q;
                        yy4.m12769w(obj);
                        jM5005n = j3;
                        objM7612c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                String strM5004m = id0Var.m5004m();
                jM5005n = id0Var.m5005n();
                this.f20996o = str6;
                this.f20998q = strM5004m;
                this.f20997p = jM5005n;
                this.f20995n = true;
                objM7612c = ((ig9) obj2).f14560j.m7612c(false, this);
                if (objM7612c == ap1Var) {
                    return ap1Var;
                }
                str = strM5004m;
                qq7 qq7Var3 = (qq7) objM7612c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!z14.m12812k(id0Var.m5004m(), str) || id0Var.m5005n() != jM5005n) {
                    return new nq7(sk5Var);
                }
                if (qq7Var3 instanceof nq7) {
                    return qq7Var3;
                }
                if (!(qq7Var3 instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                List<ul4> list = ((zl4) ((pq7) qq7Var3).f27693a).f43537a;
                if (list == null || !list.isEmpty()) {
                    for (ul4 ul4Var : list) {
                        if (ul4Var.f35841a == fm4.f9596l && z14.m12812k(ul4Var.f35842b, str6)) {
                            z = true;
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                return new pq7(Boolean.valueOf(z));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                id0 id0Var2 = (id0) this.f20999r;
                String str7 = (String) this.f20998q;
                boolean z7 = this.f20995n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (str7 == null || !z14.m12812k(id0Var2.m5004m(), str7) || id0Var2.m5005n() != this.f20997p) {
                    return dc9Var;
                }
                this.f20995n = true;
                return ((t17) this.f20996o).m10003b((String) obj2, true, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                id0 id0Var3 = (id0) this.f20999r;
                se7 se7Var = id0Var3.f14322p;
                String str8 = (String) this.f20996o;
                boolean z8 = this.f20995n;
                if (!z8) {
                    yy4.m12769w(obj);
                    jM5005n2 = id0Var3.m5005n();
                    t07 t07Var2 = (t07) se7Var.f32186i.getValue();
                    if (t07Var2 != null && z14.m12812k(t07Var2.f33186c, str8) && z14.m12812k(t07Var2.f33184a, id0Var3.m5004m()) && t07Var2.f33185b == jM5005n2 && !id0Var3.f14301A) {
                        ig9 ig9Var = (ig9) ((qx7) obj2).m9028e(fk7.m3566a(ig9.class), null, null);
                        this.f20996o = null;
                        this.f20998q = t07Var2;
                        this.f20997p = jM5005n2;
                        this.f20995n = true;
                        objM5082f = ig9Var.m5082f(this);
                        if (objM5082f == ap1Var) {
                            return ap1Var;
                        }
                        t07Var = t07Var2;
                        c0561p3 = (C0561p3) objM5082f;
                        if (z14.m12812k(se7Var.f32186i.getValue(), t07Var)) {
                            return c0561p3.f26708c;
                        }
                    }
                } else if (z8) {
                    long j4 = this.f20997p;
                    t07Var = (t07) this.f20998q;
                    yy4.m12769w(obj);
                    jM5005n2 = j4;
                    objM5082f = obj;
                    c0561p3 = (C0561p3) objM5082f;
                    if (z14.m12812k(se7Var.f32186i.getValue(), t07Var) && z14.m12812k(id0Var3.m5004m(), t07Var.f33184a) && id0Var3.m5005n() == jM5005n2 && !id0Var3.f14301A && c0561p3 != null) {
                        return c0561p3.f26708c;
                    }
                } else {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                cb6 cb6Var = (cb6) obj2;
                ArrayList arrayList = (ArrayList) this.f20996o;
                i76 i76Var = (i76) this.f20999r;
                l86 l86Var = (l86) this.f20998q;
                boolean z9 = this.f20995n;
                if (!z9) {
                    yy4.m12769w(obj);
                    a86 a86Var = new a86(arrayList, l86Var, i76Var, cb6Var, this.f20997p, null);
                    this.f20995n = true;
                    if (iz1.m5370t(a86Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (!l86Var.f19390t0.isEmpty() || !z14.m12812k(l86Var.f19388s0, i76Var)) {
                    return dc9Var;
                }
                l86.m6599W(l86Var, arrayList, i76Var, cb6Var, this.f20997p);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                es6 es6Var = (es6) obj2;
                long j5 = this.f20997p;
                ?? M3631f = (String) this.f20999r;
                ?? r2 = (fr6) this.f20998q;
                boolean z10 = this.f20995n;
                try {
                    if (!z10) {
                        yy4.m12769w(obj);
                        ks6 ks6Var = r2.f9871b;
                        String str9 = (String) this.f20999r;
                        try {
                            Integer num = new Integer(1);
                            try {
                                Boolean bool = Boolean.FALSE;
                                String str10 = (String) this.f20996o;
                                this.f20995n = true;
                                r13 = r2;
                                r10 = M3631f;
                                try {
                                    objMo1172s = ks6Var.mo1172s(str9, num, bool, str10, es6Var, this);
                                    r2 = num;
                                    r11 = r10;
                                    r14 = r13;
                                    if (objMo1172s == ap1Var) {
                                        return ap1Var;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    boolean zM3631f = r13.m3631f(j5, r10);
                                    mg8 mg8Var4 = r13.f9881l;
                                    if (zM3631f) {
                                        do {
                                            value8 = mg8Var4.getValue();
                                        } while (!mg8Var4.m7179k(value8, fs6.m3650b((fs6) value8, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435439)));
                                        String str11 = ((fs6) mg8Var4.getValue()).f9925c.f5040a;
                                        qo1Var.getClass();
                                        if (b04.m742F(qo1Var) && !nl8.m7654p0(str11)) {
                                            r13.m3638q(1, 0L, str11, false);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                r13 = r2;
                                r10 = M3631f;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            r10 = M3631f;
                            r13 = r2;
                        }
                    } else {
                        if (!z10) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo1172s = obj;
                        r11 = M3631f;
                        r14 = r2;
                        r2 = r2;
                    }
                    Object nq7Var = (qq7) objMo1172s;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    M3631f = r14.m3631f(j5, r11);
                    mg8 mg8Var5 = r14.f9881l;
                    if (M3631f == 0) {
                        if (!r14.m3631f(j5, r11)) {
                            return dc9Var;
                        }
                        do {
                            value11 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value11, fs6.m3650b((fs6) value11, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435439)));
                        String str12 = ((fs6) mg8Var5.getValue()).f9925c.f5040a;
                        if (!b04.m742F(qo1Var) || nl8.m7654p0(str12)) {
                            return dc9Var;
                        }
                        r14.m3638q(1, 0L, str12, false);
                        return dc9Var;
                    }
                    if ((nq7Var instanceof pq7) && ((cl6) ((pq7) nq7Var).f27693a).f4618b.f18782c != 1) {
                        nq7Var = new nq7(new rk5("Unexpected sorted playlist page"));
                    }
                    if (nq7Var instanceof nq7) {
                        do {
                            value10 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value10, fs6.m3650b((fs6) value10, null, null, null, r14.f9887r, false, false, 0L, null, false, false, false, false, false, jd4.m5641b(mc4.f21792n1, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268419063)));
                    } else {
                        if (!(nq7Var instanceof pq7)) {
                            throw new sf1();
                        }
                        kx5 kx5Var = ((cl6) ((pq7) nq7Var).f27693a).f4618b;
                        r14.f9887r = es6Var;
                        r14.f9890u = 1;
                        r14.f9891v = kx5Var.f18784e;
                        while (true) {
                            Object value12 = mg8Var5.getValue();
                            fs6 fs6Var = (fs6) value12;
                            Object obj3 = nq7Var;
                            if (!mg8Var5.m7179k(value12, fs6.m3650b(fs6Var, ((cl6) ((pq7) nq7Var).f27693a).f4617a, v15.m10870B(kx5Var.f18780a), null, null, false, false, kx5Var.f18781b, ((cl6) ((pq7) nq7Var).f27693a).f4619c, false, false, false, kx5Var.f18782c < kx5Var.f18784e, false, null, fs6Var.f9938p || ((cl6) ((pq7) obj3).f27693a).f4620d, false, false, null, false, null, false, null, ((cl6) ((pq7) obj3).f27693a).f4620d, ((cl6) ((pq7) obj3).f27693a).f4621e, ((cl6) ((pq7) obj3).f27693a).f4622f, ((cl6) ((pq7) nq7Var).f27693a).f4623g, 16723772))) {
                                nq7Var = obj3;
                            } else if (!((cl6) ((pq7) obj3).f27693a).f4620d) {
                                r14.m3637p(r11, j5, ((cl6) ((pq7) obj3).f27693a).f4617a);
                            }
                        }
                    }
                    if (!r14.m3631f(j5, r11)) {
                        return dc9Var;
                    }
                    do {
                        value9 = mg8Var5.getValue();
                    } while (!mg8Var5.m7179k(value9, fs6.m3650b((fs6) value9, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435439)));
                    String str13 = ((fs6) mg8Var5.getValue()).f9925c.f5040a;
                    if (!b04.m742F(qo1Var) || nl8.m7654p0(str13)) {
                        return dc9Var;
                    }
                    r14.m3638q(1, 0L, str13, false);
                    return dc9Var;
                } catch (Throwable th9) {
                    th = th9;
                    r10 = M3631f;
                    r13 = r2;
                }
                break;
            case 9:
                return m7116y(obj);
            case 10:
                return m7115A(obj);
            default:
                boolean z11 = this.f20995n;
                if (!z11) {
                    yy4.m12769w(obj);
                    long j6 = this.f20997p;
                    this.f20995n = true;
                    return ((ig9) this.f20998q).f14560j.m7619k((fm4) this.f20999r, (String) this.f20996o, (String) obj2, j6, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z11) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0455m8(id0 id0Var, Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20994m = b;
        this.f20999r = id0Var;
        this.f21000s = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0455m8(hm1 hm1Var, bd9 bd9Var, k01 k01Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20994m = (byte) 1;
        this.f20998q = hm1Var;
        this.f20999r = bd9Var;
        this.f21000s = k01Var;
        this.f20997p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0455m8(C0715t8 c0715t8, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20994m = (byte) 0;
        this.f21000s = c0715t8;
        this.f20997p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0455m8(Object obj, Object obj2, Object obj3, long j, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20994m = b;
        this.f20998q = obj;
        this.f20999r = obj2;
        this.f20996o = obj3;
        this.f20997p = j;
        this.f21000s = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0455m8(Object obj, Object obj2, Object obj3, Object obj4, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20994m = b;
        this.f20998q = obj;
        this.f20999r = obj2;
        this.f20996o = obj3;
        this.f21000s = obj4;
        this.f20997p = j;
    }
}
