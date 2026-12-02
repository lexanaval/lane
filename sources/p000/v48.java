package p000;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v48 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public long f36571m;

    /* JADX INFO: renamed from: n */
    public byte f36572n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f36573o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ l58 f36574p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f36575q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ cb6 f36576r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f36577s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f36578t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ long f36579u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v48(l58 l58Var, String str, cb6 cb6Var, boolean z, String str2, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36574p = l58Var;
        this.f36575q = str;
        this.f36576r = cb6Var;
        this.f36577s = z;
        this.f36578t = str2;
        this.f36579u = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((v48) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        v48 v48Var = new v48(this.f36574p, this.f36575q, this.f36576r, this.f36577s, this.f36578t, this.f36579u, nn1Var);
        v48Var.f36573o = ((Number) obj).longValue();
        return v48Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:103:0x0275  */
    /* JADX WARN: Code duplicated, block: B:104:0x0279  */
    /* JADX WARN: Code duplicated, block: B:107:0x029d  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:123:0x030a A[LOOP:2: B:101:0x0268->B:123:0x030a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x030e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0248 A[EDGE_INSN: B:136:0x0248->B:98:0x0248 BREAK  A[LOOP:1: B:81:0x01ab->B:97:0x0239], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0302 A[EDGE_INSN: B:139:0x0302->B:121:0x0302 BREAK  A[LOOP:2: B:101:0x0268->B:123:0x030a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0118  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0134  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0172  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x020c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0233  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v24, types: [long] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [long] */
    /* JADX WARN: Type inference failed for: r11v8, types: [long] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [long] */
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
        Object nq7Var;
        Object nq7Var2;
        Object obj2;
        Object objM6409a;
        Object objM6409a2;
        ?? r11;
        ?? r12;
        ?? r26;
        m51 m51Var;
        long jLongValue;
        LinkedHashMap linkedHashMap;
        dz3 dz3Var;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        boolean zHasNext;
        String str;
        long jLongValue2;
        mg8 mg8Var;
        Object value;
        bb6 bb6VarM999a;
        long j;
        String str2;
        j51 j51Var;
        long j2;
        n56 n56Var;
        boolean z;
        h66 h66Var;
        String str3;
        long jMin;
        ?? r13;
        ?? r14;
        Object objM12945c;
        Object objM10501Z;
        l58 l58Var = this.f36574p;
        w73 w73Var = l58Var.f19174h;
        long j3 = this.f36573o;
        byte b = this.f36572n;
        String str4 = this.f36575q;
        ?? r15 = 4;
        r15 = 4;
        r15 = 4;
        r15 = 4;
        r15 = 4;
        r15 = 4;
        boolean z2 = this.f36577s;
        cb6 cb6Var = this.f36576r;
        Object obj3 = ap1.f1423i;
        try {
            try {
                if (b != 0) {
                    if (b == 1) {
                        long j4 = this.f36571m;
                        yy4.m12769w(obj);
                        objM12945c = obj;
                        r15 = j4;
                    } else {
                        if (b != 2) {
                            if (b == 3) {
                                long j5 = this.f36571m;
                                yy4.m12769w(obj);
                                r11 = j5;
                                objM6409a = obj;
                                nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                                r13 = r11;
                                nq7Var2 = nq7Var;
                                r12 = r13;
                                r26 = r12;
                                if (!(nq7Var2 instanceof nq7)) {
                                    return nq7Var2;
                                }
                                if (nq7Var2 instanceof pq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                qo1 qo1Var = this.f27540j;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                m51Var = (m51) ((pq7) nq7Var2).f27693a;
                                if (l58Var.m6570r(this.f36579u, this.f36578t)) {
                                    return new nq7(sk5.f32500i);
                                }
                                if (!z14.m12812k(m51Var.f20890a, str4)) {
                                    return new nq7(new rk5("Invalid cached playlist streams response"));
                                }
                                jLongValue = ((Number) w73Var.mo240b()).longValue();
                                Map map = m51Var.f20891b;
                                linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : map.entrySet()) {
                                    if (((s51) entry.getValue()).f31598h == cb6Var.m1658a()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                dz3Var = l58Var.f19168b;
                                linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
                                it = linkedHashMap.entrySet().iterator();
                                while (true) {
                                    zHasNext = it.hasNext();
                                    str = this.f36578t;
                                    if (zHasNext) {
                                        break;
                                        break;
                                    }
                                    Map.Entry entry2 = (Map.Entry) it.next();
                                    Object key = entry2.getKey();
                                    s51 s51Var = (s51) entry2.getValue();
                                    if (z2) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    String str5 = s51Var.f31591a;
                                    Iterator it2 = it;
                                    String str6 = s51Var.f31592b;
                                    Double d = s51Var.f31593c;
                                    Double d2 = s51Var.f31594d;
                                    String str7 = s51Var.f31595e;
                                    q90 q90Var = s51Var.f31596f;
                                    String str8 = s51Var.f31597g;
                                    Long l = new Long(jLongValue);
                                    long j6 = jLongValue;
                                    boolean z3 = s51Var.f31598h;
                                    if (z) {
                                        h66Var = new h66(this.f36579u, str, (long) r26);
                                    } else {
                                        h66Var = null;
                                    }
                                    n56 n56Var2 = new n56(str5, str6, d, d2, str7, q90Var, str8, l, z3, h66Var, z, 128);
                                    str3 = s51Var.f31591a;
                                    boolean z4 = z2;
                                    jMin = m51Var.f20892c;
                                    xk7 xk7Var = db6.f5817a;
                                    cb6 cb6Var2 = cb6Var;
                                    if (nl8.m7641c0(nl8.m7634G0(str3, '?'), "/telegram/stream/", true)) {
                                        jMin = Math.min(jMin, 240L);
                                    }
                                    linkedHashMap2.put(key, new j51(n56Var2, jMin));
                                    z2 = z4;
                                    jLongValue = j6;
                                    cb6Var = cb6Var2;
                                    it = it2;
                                }
                                cb6 cb6Var3 = cb6Var;
                                cb6Var3.getClass();
                                dz3Var.m2694d(j3);
                                if (!linkedHashMap2.isEmpty()) {
                                    jLongValue2 = ((Number) ((w73) dz3Var.f6937j).mo240b()).longValue();
                                    mg8Var = (mg8) dz3Var.f6938k;
                                    while (true) {
                                        value = mg8Var.getValue();
                                        bb6VarM999a = (bb6) value;
                                        if (bb6VarM999a.f2423a != j3) {
                                            j = jLongValue2;
                                        } else {
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(bb6VarM999a.f2424b);
                                            xb1.m12075z0(linkedHashMap3.entrySet(), new C0541ok((byte) 5, jLongValue2));
                                            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                                str2 = (String) entry3.getKey();
                                                j51Var = (j51) entry3.getValue();
                                                if (nl8.m7654p0(str2)) {
                                                    j2 = jLongValue2;
                                                } else {
                                                    n56Var = j51Var.f15713a;
                                                    n56 n56Var3 = j51Var.f15713a;
                                                    if (nl8.m7654p0(n56Var.f23283a)) {
                                                        j2 = jLongValue2;
                                                    } else {
                                                        j2 = jLongValue2;
                                                    }
                                                }
                                                jLongValue2 = j2;
                                            }
                                            j = jLongValue2;
                                            bb6VarM999a = bb6.m999a(bb6VarM999a, linkedHashMap3);
                                        }
                                        if (mg8Var.m7179k(value, bb6VarM999a)) {
                                            break;
                                            break;
                                        }
                                        jLongValue2 = j;
                                    }
                                }
                                return new pq7(dc9.f5870a);
                            }
                            if (b != 4) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            long j7 = this.f36571m;
                            yy4.m12769w(obj);
                            r14 = j7;
                            objM6409a2 = obj;
                            nq7Var = new nq7((InterfaceC0518ny) objM6409a2);
                            r13 = r14;
                            nq7Var2 = nq7Var;
                            r12 = r13;
                            r26 = r12;
                            if (!(nq7Var2 instanceof nq7)) {
                                return nq7Var2;
                            }
                            if (nq7Var2 instanceof pq7) {
                                fr2.m3615n();
                                return null;
                            }
                            qo1 qo1Var2 = this.f27540j;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            m51Var = (m51) ((pq7) nq7Var2).f27693a;
                            if (l58Var.m6570r(this.f36579u, this.f36578t)) {
                                return new nq7(sk5.f32500i);
                            }
                            if (!z14.m12812k(m51Var.f20890a, str4)) {
                                return new nq7(new rk5("Invalid cached playlist streams response"));
                            }
                            jLongValue = ((Number) w73Var.mo240b()).longValue();
                            Map map2 = m51Var.f20891b;
                            linkedHashMap = new LinkedHashMap();
                            while (r3.hasNext()) {
                                if (((s51) entry.getValue()).f31598h == cb6Var.m1658a()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            dz3Var = l58Var.f19168b;
                            linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
                            it = linkedHashMap.entrySet().iterator();
                            while (true) {
                                zHasNext = it.hasNext();
                                str = this.f36578t;
                                if (zHasNext) {
                                    break;
                                }
                                Map.Entry entry4 = (Map.Entry) it.next();
                                Object key2 = entry4.getKey();
                                s51 s51Var2 = (s51) entry4.getValue();
                                if (z2 || !s51Var2.f31599i || str == null) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                String str9 = s51Var2.f31591a;
                                Iterator it3 = it;
                                String str10 = s51Var2.f31592b;
                                Double d3 = s51Var2.f31593c;
                                Double d4 = s51Var2.f31594d;
                                String str11 = s51Var2.f31595e;
                                q90 q90Var2 = s51Var2.f31596f;
                                String str12 = s51Var2.f31597g;
                                Long l2 = new Long(jLongValue);
                                long j8 = jLongValue;
                                boolean z5 = s51Var2.f31598h;
                                if (z) {
                                    h66Var = new h66(this.f36579u, str, (long) r26);
                                } else {
                                    h66Var = null;
                                }
                                n56 n56Var4 = new n56(str9, str10, d3, d4, str11, q90Var2, str12, l2, z5, h66Var, z, 128);
                                str3 = s51Var2.f31591a;
                                boolean z6 = z2;
                                jMin = m51Var.f20892c;
                                xk7 xk7Var2 = db6.f5817a;
                                cb6 cb6Var4 = cb6Var;
                                if (nl8.m7641c0(nl8.m7634G0(str3, '?'), "/telegram/stream/", true)) {
                                    jMin = Math.min(jMin, 240L);
                                }
                                linkedHashMap2.put(key2, new j51(n56Var4, jMin));
                                z2 = z6;
                                jLongValue = j8;
                                cb6Var = cb6Var4;
                                it = it3;
                            }
                            cb6 cb6Var5 = cb6Var;
                            cb6Var5.getClass();
                            dz3Var.m2694d(j3);
                            if (!linkedHashMap2.isEmpty()) {
                                jLongValue2 = ((Number) ((w73) dz3Var.f6937j).mo240b()).longValue();
                                mg8Var = (mg8) dz3Var.f6938k;
                                while (true) {
                                    value = mg8Var.getValue();
                                    bb6VarM999a = (bb6) value;
                                    if (bb6VarM999a.f2423a != j3) {
                                        j = jLongValue2;
                                    } else {
                                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(bb6VarM999a.f2424b);
                                        xb1.m12075z0(linkedHashMap4.entrySet(), new C0541ok((byte) 5, jLongValue2));
                                        while (r7.hasNext()) {
                                            str2 = (String) entry3.getKey();
                                            j51Var = (j51) entry3.getValue();
                                            if (nl8.m7654p0(str2)) {
                                                n56Var = j51Var.f15713a;
                                                n56 n56Var5 = j51Var.f15713a;
                                                if (nl8.m7654p0(n56Var.f23283a) || nl8.m7654p0(n56Var5.f23284b)) {
                                                    j2 = jLongValue2;
                                                } else {
                                                    j2 = jLongValue2;
                                                    if (j51Var.f15714b > 30) {
                                                        linkedHashMap4.put(new ab6(str, str2, this.f36575q, e19.f7035j, cb6Var5), new za6(n56Var5, j2, j51Var.f15714b));
                                                    }
                                                }
                                            } else {
                                                j2 = jLongValue2;
                                            }
                                            jLongValue2 = j2;
                                        }
                                        j = jLongValue2;
                                        bb6VarM999a = bb6.m999a(bb6VarM999a, linkedHashMap4);
                                    }
                                    if (mg8Var.m7179k(value, bb6VarM999a)) {
                                        break;
                                    }
                                    jLongValue2 = j;
                                }
                            }
                            return new pq7(dc9.f5870a);
                        }
                        long j9 = this.f36571m;
                        yy4.m12769w(obj);
                        objM10501Z = obj;
                        obj2 = obj3;
                        obj3 = obj3;
                        r15 = j9;
                    }
                    nq7Var = new pq7((m51) objM10501Z);
                    r13 = r15;
                    nq7Var2 = nq7Var;
                    r12 = r13;
                    r26 = r12;
                    if (!(nq7Var2 instanceof nq7)) {
                        return nq7Var2;
                    }
                    if (nq7Var2 instanceof pq7) {
                        fr2.m3615n();
                        return null;
                    }
                    qo1 qo1Var3 = this.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    m51Var = (m51) ((pq7) nq7Var2).f27693a;
                    if (l58Var.m6570r(this.f36579u, this.f36578t)) {
                        return new nq7(sk5.f32500i);
                    }
                    if (!z14.m12812k(m51Var.f20890a, str4)) {
                        return new nq7(new rk5("Invalid cached playlist streams response"));
                    }
                    jLongValue = ((Number) w73Var.mo240b()).longValue();
                    Map map3 = m51Var.f20891b;
                    linkedHashMap = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (((s51) entry.getValue()).f31598h == cb6Var.m1658a()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    dz3Var = l58Var.f19168b;
                    linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
                    it = linkedHashMap.entrySet().iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        str = this.f36578t;
                        if (zHasNext) {
                            break;
                            break;
                        }
                        Map.Entry entry5 = (Map.Entry) it.next();
                        Object key3 = entry5.getKey();
                        s51 s51Var3 = (s51) entry5.getValue();
                        if (z2) {
                            z = false;
                        } else {
                            z = false;
                        }
                        String str13 = s51Var3.f31591a;
                        Iterator it4 = it;
                        String str14 = s51Var3.f31592b;
                        Double d5 = s51Var3.f31593c;
                        Double d6 = s51Var3.f31594d;
                        String str15 = s51Var3.f31595e;
                        q90 q90Var3 = s51Var3.f31596f;
                        String str16 = s51Var3.f31597g;
                        Long l3 = new Long(jLongValue);
                        long j10 = jLongValue;
                        boolean z7 = s51Var3.f31598h;
                        if (z) {
                            h66Var = new h66(this.f36579u, str, (long) r26);
                        } else {
                            h66Var = null;
                        }
                        n56 n56Var6 = new n56(str13, str14, d5, d6, str15, q90Var3, str16, l3, z7, h66Var, z, 128);
                        str3 = s51Var3.f31591a;
                        boolean z8 = z2;
                        jMin = m51Var.f20892c;
                        xk7 xk7Var3 = db6.f5817a;
                        cb6 cb6Var6 = cb6Var;
                        if (nl8.m7641c0(nl8.m7634G0(str3, '?'), "/telegram/stream/", true)) {
                            jMin = Math.min(jMin, 240L);
                        }
                        linkedHashMap2.put(key3, new j51(n56Var6, jMin));
                        z2 = z8;
                        jLongValue = j10;
                        cb6Var = cb6Var6;
                        it = it4;
                    }
                    cb6 cb6Var7 = cb6Var;
                    cb6Var7.getClass();
                    dz3Var.m2694d(j3);
                    if (!linkedHashMap2.isEmpty()) {
                        jLongValue2 = ((Number) ((w73) dz3Var.f6937j).mo240b()).longValue();
                        mg8Var = (mg8) dz3Var.f6938k;
                        while (true) {
                            value = mg8Var.getValue();
                            bb6VarM999a = (bb6) value;
                            if (bb6VarM999a.f2423a != j3) {
                                j = jLongValue2;
                            } else {
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap(bb6VarM999a.f2424b);
                                xb1.m12075z0(linkedHashMap5.entrySet(), new C0541ok((byte) 5, jLongValue2));
                                while (r7.hasNext()) {
                                    str2 = (String) entry3.getKey();
                                    j51Var = (j51) entry3.getValue();
                                    if (nl8.m7654p0(str2)) {
                                        n56Var = j51Var.f15713a;
                                        n56 n56Var7 = j51Var.f15713a;
                                        if (nl8.m7654p0(n56Var.f23283a)) {
                                            j2 = jLongValue2;
                                        } else {
                                            j2 = jLongValue2;
                                        }
                                    } else {
                                        j2 = jLongValue2;
                                    }
                                    jLongValue2 = j2;
                                }
                                j = jLongValue2;
                                bb6VarM999a = bb6.m999a(bb6VarM999a, linkedHashMap5);
                            }
                            if (mg8Var.m7179k(value, bb6VarM999a)) {
                                break;
                                break;
                            }
                            jLongValue2 = j;
                        }
                    }
                    return new pq7(dc9.f5870a);
                }
                yy4.m12769w(obj);
                long jLongValue3 = ((Number) w73Var.mo240b()).longValue();
                zg5 zg5Var = l58Var.f19172f;
                this.f36573o = j3;
                this.f36571m = jLongValue3;
                this.f36572n = (byte) 1;
                objM12945c = zg5Var.m12945c(str4, cb6Var, z2, this);
                r15 = jLongValue3;
                if (objM12945c == obj3) {
                    return obj3;
                }
                nq7Var2 = (qq7) objM12945c;
                r12 = r15;
                if (nq7Var2 == null) {
                    String str17 = this.f36575q;
                    tx9 tx9Var = l58Var.f19167a;
                    String strM6554a = l58Var.m6554a();
                    try {
                        String str18 = cb6Var.f4044i;
                        String str19 = z2 ? "1" : null;
                        this.f36573o = j3;
                        this.f36571m = r15;
                        this.f36572n = (byte) 2;
                        obj2 = obj3;
                        try {
                            objM10501Z = tx9Var.m10501Z(str17, strM6554a, str18, str19, this);
                            obj3 = str18;
                            r15 = r15;
                            obj2 = obj2;
                            if (objM10501Z == obj2) {
                                return obj2;
                            }
                            nq7Var = new pq7((m51) objM10501Z);
                            r13 = r15;
                        } catch (m58 e) {
                            e = e;
                            this.f36573o = j3;
                            this.f36571m = r15;
                            this.f36572n = (byte) 4;
                            objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                            r14 = r15;
                            if (objM6409a2 == obj2) {
                                return obj2;
                            }
                            nq7Var = new nq7((InterfaceC0518ny) objM6409a2);
                            r13 = r14;
                        } catch (qa1 e2) {
                            e = e2;
                            this.f36573o = j3;
                            this.f36571m = r15;
                            this.f36572n = (byte) 3;
                            objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                            r11 = r15;
                            if (objM6409a == obj2) {
                                return obj2;
                            }
                            nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                            r13 = r11;
                        }
                    } catch (m58 e3) {
                        e = e3;
                        obj2 = obj3;
                        this.f36573o = j3;
                        this.f36571m = r15;
                        this.f36572n = (byte) 4;
                        objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                        r14 = r15;
                        if (objM6409a2 == obj2) {
                            return obj2;
                        }
                        nq7Var = new nq7((InterfaceC0518ny) objM6409a2);
                        r13 = r14;
                    } catch (qa1 e4) {
                        e = e4;
                        obj2 = obj3;
                        this.f36573o = j3;
                        this.f36571m = r15;
                        this.f36572n = (byte) 3;
                        objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                        r11 = r15;
                        if (objM6409a == obj2) {
                            return obj2;
                        }
                        nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                        r13 = r11;
                    }
                    nq7Var2 = nq7Var;
                    r12 = r13;
                }
            } catch (kd0 e5) {
                nq7Var = new nq7(e5.f17620i);
                r13 = r15;
            } catch (IOException unused) {
                nq7Var2 = new nq7(qk5.f28926i);
                r12 = r15;
            } catch (CancellationException e6) {
                throw e6;
            } catch (m48 e7) {
                String message = e7.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
                r13 = r15;
            } catch (Exception e8) {
                nq7Var = new nq7(new tk5(e8));
                r13 = r15;
            }
        } catch (m58 e9) {
            e = e9;
            obj2 = obj3;
        } catch (qa1 e10) {
            e = e10;
            obj2 = obj3;
        }
        r26 = r12;
        if (!(nq7Var2 instanceof nq7)) {
            return nq7Var2;
        }
        if (nq7Var2 instanceof pq7) {
            fr2.m3615n();
            return null;
        }
        qo1 qo1Var4 = this.f27540j;
        qo1Var4.getClass();
        b04.m782t(qo1Var4);
        m51Var = (m51) ((pq7) nq7Var2).f27693a;
        if (l58Var.m6570r(this.f36579u, this.f36578t)) {
            return new nq7(sk5.f32500i);
        }
        if (!z14.m12812k(m51Var.f20890a, str4)) {
            return new nq7(new rk5("Invalid cached playlist streams response"));
        }
        jLongValue = ((Number) w73Var.mo240b()).longValue();
        Map map4 = m51Var.f20891b;
        linkedHashMap = new LinkedHashMap();
        while (r3.hasNext()) {
            if (((s51) entry.getValue()).f31598h == cb6Var.m1658a()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        dz3Var = l58Var.f19168b;
        linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
        it = linkedHashMap.entrySet().iterator();
        while (true) {
            zHasNext = it.hasNext();
            str = this.f36578t;
            if (zHasNext) {
                break;
                break;
            }
            Map.Entry entry6 = (Map.Entry) it.next();
            Object key4 = entry6.getKey();
            s51 s51Var4 = (s51) entry6.getValue();
            if (z2) {
                z = false;
            } else {
                z = false;
            }
            String str110 = s51Var4.f31591a;
            Iterator it5 = it;
            String str111 = s51Var4.f31592b;
            Double d7 = s51Var4.f31593c;
            Double d8 = s51Var4.f31594d;
            String str112 = s51Var4.f31595e;
            q90 q90Var4 = s51Var4.f31596f;
            String str113 = s51Var4.f31597g;
            Long l4 = new Long(jLongValue);
            long j11 = jLongValue;
            boolean z9 = s51Var4.f31598h;
            if (z) {
                h66Var = new h66(this.f36579u, str, (long) r26);
            } else {
                h66Var = null;
            }
            n56 n56Var8 = new n56(str110, str111, d7, d8, str112, q90Var4, str113, l4, z9, h66Var, z, 128);
            str3 = s51Var4.f31591a;
            boolean z10 = z2;
            jMin = m51Var.f20892c;
            xk7 xk7Var4 = db6.f5817a;
            cb6 cb6Var8 = cb6Var;
            if (nl8.m7641c0(nl8.m7634G0(str3, '?'), "/telegram/stream/", true)) {
                jMin = Math.min(jMin, 240L);
            }
            linkedHashMap2.put(key4, new j51(n56Var8, jMin));
            z2 = z10;
            jLongValue = j11;
            cb6Var = cb6Var8;
            it = it5;
        }
        cb6 cb6Var9 = cb6Var;
        cb6Var9.getClass();
        dz3Var.m2694d(j3);
        if (!linkedHashMap2.isEmpty()) {
            jLongValue2 = ((Number) ((w73) dz3Var.f6937j).mo240b()).longValue();
            mg8Var = (mg8) dz3Var.f6938k;
            while (true) {
                value = mg8Var.getValue();
                bb6VarM999a = (bb6) value;
                if (bb6VarM999a.f2423a != j3) {
                    j = jLongValue2;
                } else {
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap(bb6VarM999a.f2424b);
                    xb1.m12075z0(linkedHashMap6.entrySet(), new C0541ok((byte) 5, jLongValue2));
                    while (r7.hasNext()) {
                        str2 = (String) entry3.getKey();
                        j51Var = (j51) entry3.getValue();
                        if (nl8.m7654p0(str2)) {
                            n56Var = j51Var.f15713a;
                            n56 n56Var9 = j51Var.f15713a;
                            if (nl8.m7654p0(n56Var.f23283a)) {
                                j2 = jLongValue2;
                            } else {
                                j2 = jLongValue2;
                            }
                        } else {
                            j2 = jLongValue2;
                        }
                        jLongValue2 = j2;
                    }
                    j = jLongValue2;
                    bb6VarM999a = bb6.m999a(bb6VarM999a, linkedHashMap6);
                }
                if (mg8Var.m7179k(value, bb6VarM999a)) {
                    break;
                    break;
                }
                jLongValue2 = j;
            }
        }
        return new pq7(dc9.f5870a);
    }
}
