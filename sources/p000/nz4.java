package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24596m = 3;

    /* JADX INFO: renamed from: n */
    public boolean f24597n;

    /* JADX INFO: renamed from: o */
    public Object f24598o;

    /* JADX INFO: renamed from: p */
    public long f24599p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f24600q;

    /* JADX INFO: renamed from: r */
    public long f24601r;

    /* JADX INFO: renamed from: s */
    public Object f24602s;

    /* JADX INFO: renamed from: t */
    public Object f24603t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(long j, long j2, nn1 nn1Var, jk4 jk4Var, fr6 fr6Var, String str, String str2) {
        super(2, nn1Var);
        this.f24598o = fr6Var;
        this.f24602s = jk4Var;
        this.f24599p = j;
        this.f24600q = str;
        this.f24603t = str2;
        this.f24601r = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24596m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((nz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f24596m;
        Object obj2 = this.f24600q;
        switch (b) {
            case 0:
                return new nz4((uz4) this.f24598o, (sa6) this.f24602s, (y73) this.f24603t, this.f24599p, this.f24601r, (String) obj2, nn1Var);
            case 1:
                return new nz4((uz4) this.f24598o, (fg3) this.f24602s, (lh4) this.f24603t, this.f24599p, (String) obj2, this.f24601r, nn1Var);
            case 2:
                return new nz4((bj6) obj2, nn1Var);
            case 3:
                fr6 fr6Var = (fr6) this.f24598o;
                jk4 jk4Var = (jk4) this.f24602s;
                String str = (String) this.f24603t;
                return new nz4(this.f24599p, this.f24601r, nn1Var, jk4Var, fr6Var, (String) obj2, str);
            default:
                return new nz4((u67) this.f24598o, (q67) this.f24602s, (String) obj2, this.f24599p, (t07) this.f24603t, this.f24601r, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0321  */
    /* JADX WARN: Code duplicated, block: B:110:0x0327  */
    /* JADX WARN: Code duplicated, block: B:158:0x046b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0476  */
    /* JADX WARN: Code duplicated, block: B:164:0x048a  */
    /* JADX WARN: Code duplicated, block: B:174:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:252:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [wn2] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM3511f;
        String str;
        uz4 uz4Var;
        Object objM11051E;
        ni6 ni6Var;
        long j;
        long j2;
        xf8 xf8Var;
        ni6 ni6Var2;
        xf8 xf8Var2;
        bj6 bj6Var;
        boolean zM1192a;
        mg8 mg8Var;
        uj6 uj6Var;
        jk4 jk4Var;
        hj6 hj6Var;
        List list;
        Set set;
        LinkedHashSet linkedHashSetM12063n0;
        xf8 xf8Var3;
        ArrayList arrayList;
        Object value;
        Object objMo5o;
        Object value2;
        Object value3;
        Object value4;
        fs6 fs6Var;
        jk4 jk4Var2;
        Object value5;
        Object value6;
        Object objMo25g;
        Object value7;
        Object value8;
        v67 v67Var;
        ArrayList arrayList2;
        byte b = this.f24596m;
        ?? arrayList3 = wn2.f38991i;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f24600q;
        dc9 dc9Var = dc9.f5870a;
        String str2 = null;
        switch (b) {
            case 0:
                y73 y73Var = (y73) this.f24603t;
                String str3 = (String) obj2;
                sa6 sa6Var = (sa6) this.f24602s;
                uz4 uz4Var2 = (uz4) this.f24598o;
                boolean z = this.f24597n;
                if (!z) {
                    yy4.m12769w(obj);
                    fh3 fh3Var = uz4Var2.f36313e;
                    this.f24597n = true;
                    objM3511f = fh3Var.m3511f(this);
                    if (objM3511f == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM3511f = obj;
                }
                qq7 qq7Var = (qq7) objM3511f;
                if (uz4.m10837v(this.f24599p, this.f24601r, (uz4) this.f24598o, str3)) {
                    se7 se7Var = uz4Var2.f36317i;
                    se7 se7Var2 = uz4Var2.f36317i;
                    if (((sa6) se7Var.f32186i.getValue()).f32007a == sa6Var.f32007a && ((sa6) se7Var2.f32186i.getValue()).f32008b == sa6Var.f32008b && ((sa6) se7Var2.f32186i.getValue()).f32011e == sa6Var.f32011e) {
                        if (qq7Var instanceof pq7) {
                            uz4.m10838w((uz4) this.f24598o, this.f24599p, this.f24601r, str3, y73Var, (qh3) ((pq7) qq7Var).f27693a, false);
                        } else {
                            y73Var.mo37c(jd4.m5641b(mc4.f21778m3, new Object[0]));
                        }
                        if (this.f24599p == uz4Var2.f36322n) {
                            uz4Var2.f36321m = null;
                        }
                    }
                }
                return dc9Var;
            case 1:
                String str4 = (String) obj2;
                uz4 uz4Var3 = (uz4) this.f24598o;
                boolean z2 = this.f24597n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objM11051E = obj;
                        str = str4;
                        uz4Var = uz4Var3;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                vk1 vk1Var = uz4Var3.f36319k;
                fg3 fg3Var = (fg3) this.f24602s;
                str = str4;
                uz4Var = uz4Var3;
                oz4 oz4Var = new oz4(this.f24599p, this.f24601r, uz4Var, str);
                this.f24597n = true;
                objM11051E = vk1Var.m11051E(fg3Var, oz4Var, this);
                if (objM11051E == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objM11051E;
                if (qq7Var2 instanceof pq7) {
                    l86 l86Var = uz4Var.f36312d;
                    fj3 fj3Var = (fj3) ((pq7) qq7Var2).f27693a;
                    l86.m6592G(l86Var, fj3Var.f9504a, fj3Var.f9505b, fj3Var.f9506c, 2);
                } else {
                    if (!(qq7Var2 instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    uz4 uz4Var4 = uz4Var;
                    uz4Var = uz4Var4;
                    if (uz4.m10839x(this.f24599p, this.f24601r, uz4Var4, str) && !z14.m12812k(((nq7) qq7Var2).f24238a, sk5.f32500i)) {
                        ((lh4) this.f24603t).mo240b();
                    }
                }
                if (this.f24599p == uz4Var.f36322n) {
                    uz4Var.f36321m = null;
                }
                return dc9Var;
            case 2:
                bj6 bj6Var2 = (bj6) obj2;
                boolean z3 = this.f24597n;
                if (!z3) {
                    yy4.m12769w(obj);
                    bj6Var2.m1208s();
                    ni6Var = bj6Var2.f2760x;
                    j = bj6Var2.f2731C;
                    j2 = bj6Var2.f2729A;
                    if (((uj6) bj6Var2.f2752p.getValue()).f35794o && (xf8Var = bj6Var2.f2735G) != null) {
                        this.f24598o = ni6Var;
                        this.f24602s = bj6Var2;
                        this.f24603t = xf8Var;
                        this.f24599p = j;
                        this.f24601r = j2;
                        this.f24597n = true;
                        if (xf8Var.mo906t(this) == ap1Var) {
                            return ap1Var;
                        }
                        ni6Var2 = ni6Var;
                        xf8Var2 = xf8Var;
                        bj6Var = bj6Var2;
                    }
                    zM1192a = bj6Var2.m1192a(ni6Var);
                    mg8Var = bj6Var2.f2752p;
                    if (zM1192a && j == bj6Var2.f2731C && j2 == bj6Var2.f2729A) {
                        uj6Var = (uj6) mg8Var.getValue();
                        jk4Var = uj6Var.f35781b;
                        hj6Var = uj6Var.f35795p;
                        list = uj6Var.f35782c;
                        set = uj6Var.f35783d;
                        if (jk4Var != null && bj6Var2.m1192a(bj6Var2.f2760x) && bj6Var2.f2735G == null && !uj6Var.f35785f && !set.isEmpty() && (uj6Var.f35796q != null || !bj6Var2.f2758v.contains(cr4.m2084u(jk4Var, null)))) {
                            linkedHashSetM12063n0 = xb1.m12063n0(set, bj6.m1189g(uj6Var, hj6Var));
                            if (!linkedHashSetM12063n0.isEmpty()) {
                                bj6Var2.f2730B++;
                                xf8Var3 = bj6Var2.f2734F;
                                if (xf8Var3 != null) {
                                    xf8Var3.mo895i(null);
                                }
                                bj6Var2.f2734F = null;
                                arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (linkedHashSetM12063n0.contains(lq4.m6950j((j39) obj3))) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (bj6Var2.f2736H && hj6Var == hj6.f12914i) {
                                    arrayList3 = new ArrayList();
                                    for (Object obj4 : list) {
                                        if (uj6Var.f35784e.contains(lq4.m6950j((j39) obj4))) {
                                            arrayList3.add(obj4);
                                        }
                                    }
                                }
                                ni6 ni6Var3 = bj6Var2.f2760x;
                                long j3 = bj6Var2.f2731C + 1;
                                bj6Var2.f2731C = j3;
                                uj6 uj6VarM10725a = uj6.m10725a(uj6Var, false, null, null, linkedHashSetM12063n0, null, true, 0, 0, null, 0L, 0L, 0L, null, false, null, linkedHashSetM12063n0, 98871);
                                mg8Var.getClass();
                                mg8Var.m7181m(null, uj6VarM10725a);
                                xf8 xf8VarM2776G = e65.m2776G(bj6Var2.f2751o, null, cp1.f4895j, new uw3(bj6Var2, ni6Var3, j3, jk4Var, arrayList, uj6Var, arrayList3, null, (byte) 4), 1);
                                bj6Var2.f2735G = xf8VarM2776G;
                                xf8VarM2776G.start();
                            }
                        }
                    }
                    return dc9Var;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = this.f24601r;
                j = this.f24599p;
                xf8Var2 = (xf8) this.f24603t;
                bj6Var = (bj6) this.f24602s;
                ni6Var2 = (ni6) this.f24598o;
                yy4.m12769w(obj);
                bj6Var.m1200j(ni6Var2, j, xf8Var2);
                ni6Var = ni6Var2;
                zM1192a = bj6Var2.m1192a(ni6Var);
                mg8Var = bj6Var2.f2752p;
                if (zM1192a) {
                    uj6Var = (uj6) mg8Var.getValue();
                    jk4Var = uj6Var.f35781b;
                    hj6Var = uj6Var.f35795p;
                    list = uj6Var.f35782c;
                    set = uj6Var.f35783d;
                    if (jk4Var != null) {
                        linkedHashSetM12063n0 = xb1.m12063n0(set, bj6.m1189g(uj6Var, hj6Var));
                        if (!linkedHashSetM12063n0.isEmpty()) {
                            bj6Var2.f2730B++;
                            xf8Var3 = bj6Var2.f2734F;
                            if (xf8Var3 != null) {
                                xf8Var3.mo895i(null);
                            }
                            bj6Var2.f2734F = null;
                            arrayList = new ArrayList();
                            while (r10.hasNext()) {
                                if (linkedHashSetM12063n0.contains(lq4.m6950j((j39) obj3))) {
                                    arrayList.add(obj3);
                                }
                            }
                            if (bj6Var2.f2736H) {
                                arrayList3 = new ArrayList();
                                while (r3.hasNext()) {
                                    if (uj6Var.f35784e.contains(lq4.m6950j((j39) obj4))) {
                                        arrayList3.add(obj4);
                                    }
                                }
                            }
                            ni6 ni6Var4 = bj6Var2.f2760x;
                            long j4 = bj6Var2.f2731C + 1;
                            bj6Var2.f2731C = j4;
                            uj6 uj6VarM10725a2 = uj6.m10725a(uj6Var, false, null, null, linkedHashSetM12063n0, null, true, 0, 0, null, 0L, 0L, 0L, null, false, null, linkedHashSetM12063n0, 98871);
                            mg8Var.getClass();
                            mg8Var.m7181m(null, uj6VarM10725a2);
                            xf8 xf8VarM2776G2 = e65.m2776G(bj6Var2.f2751o, null, cp1.f4895j, new uw3(bj6Var2, ni6Var4, j4, jk4Var, arrayList, uj6Var, arrayList3, null, (byte) 4), 1);
                            bj6Var2.f2735G = xf8VarM2776G2;
                            xf8VarM2776G2.start();
                        }
                    }
                }
                return dc9Var;
            case 3:
                String str5 = (String) obj2;
                long j5 = this.f24599p;
                fr6 fr6Var = (fr6) this.f24598o;
                boolean z4 = this.f24597n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        m83 m83Var = fr6Var.f9878i;
                        jk4 jk4Var3 = (jk4) this.f24602s;
                        this.f24597n = true;
                        objMo5o = m83Var.mo5o(jk4Var3, this);
                        if (objMo5o == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo5o = obj;
                    }
                    qq7 qq7Var3 = (qq7) objMo5o;
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    mg8 mg8Var2 = fr6Var.f9881l;
                    mg8 mg8Var3 = fr6Var.f9881l;
                    jk4 jk4Var4 = ((fs6) mg8Var2.getValue()).f9923a;
                    if (fr6Var.f9867K == j5 && z14.m12812k(fr6Var.f9885p, str5) && z14.m12812k(fr6Var.f9876g.mo240b(), (String) this.f24603t) && ((Number) fr6Var.f9877h.mo240b()).longValue() == this.f24601r && !((fs6) mg8Var3.getValue()).f9947y && !z14.m12812k(fr6Var.f9861E, Boolean.TRUE) && jk4Var4 != null && z14.m12812k(jk4Var4.f16351a, str5)) {
                        lk4 lk4Var = jk4Var4.f16365o;
                        lk4 lk4Var2 = lk4.f19990k;
                        if (lk4Var == lk4Var2) {
                            if (qq7Var3 instanceof nq7) {
                                do {
                                    value6 = mg8Var3.getValue();
                                } while (!mg8Var3.m7179k(value6, fs6.m3650b((fs6) value6, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, v15.m10884P((uk5) ((nq7) qq7Var3).f24238a), false, null, null, false, 260046847)));
                            } else {
                                if (!(qq7Var3 instanceof pq7)) {
                                    throw new sf1();
                                }
                                jk4 jk4Var5 = (jk4) ((pq7) qq7Var3).f27693a;
                                String str6 = jk4Var5.f16351a;
                                long j6 = jk4Var5.f16360j;
                                if (z14.m12812k(str6, str5) && jk4Var5.f16365o == lk4Var2 && jk4Var5.f16366p.f11325c && j6 >= 0) {
                                    do {
                                        value4 = mg8Var3.getValue();
                                        fs6Var = (fs6) value4;
                                        jk4Var2 = fs6Var.f9923a;
                                    } while (!mg8Var3.m7179k(value4, fs6.m3650b(fs6Var, jk4Var2 != null ? jk4.m5723a(jk4Var2, null, null, null, null, null, null, 0, Math.max(jk4Var2.f16360j, j6), null, null, null, gk4.m4126a(jk4Var2.f16366p), false, 97791) : null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435454)));
                                } else {
                                    do {
                                        value3 = mg8Var3.getValue();
                                    } while (!mg8Var3.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, jd4.m5641b(mc4.f21875s4, new Object[0]), false, null, null, false, 260046847)));
                                }
                            }
                            if (fr6Var.f9867K == j5) {
                                fr6Var.f9866J = null;
                                do {
                                    value5 = mg8Var3.getValue();
                                } while (!mg8Var3.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 264241151)));
                            }
                        } else if (fr6Var.f9867K == j5) {
                            fr6Var.f9866J = null;
                            do {
                                value2 = mg8Var3.getValue();
                            } while (!mg8Var3.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 264241151)));
                        }
                    } else if (fr6Var.f9867K == j5) {
                        fr6Var.f9866J = null;
                        do {
                            value2 = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 264241151)));
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    if (fr6Var.f9867K == j5) {
                        fr6Var.f9866J = null;
                        mg8 mg8Var4 = fr6Var.f9881l;
                        do {
                            value = mg8Var4.getValue();
                        } while (!mg8Var4.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 264241151)));
                    }
                    throw th;
                }
            default:
                String str7 = (String) obj2;
                u67 u67Var = (u67) this.f24598o;
                mg8 mg8Var5 = u67Var.f35198g;
                boolean z5 = this.f24597n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        objMo25g = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                ba7 ba7Var = u67Var.f35194c;
                q67 q67Var = (q67) this.f24602s;
                String str8 = q67Var.f28434a;
                if (q67Var.f28435b) {
                    str8 = null;
                }
                this.f24597n = true;
                objMo25g = ba7Var.mo25g(str8, str7, this);
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var4 = (qq7) objMo25g;
                if (u67Var.m10634e(this.f24599p, (t07) this.f24603t) && u67Var.f35207p == this.f24601r) {
                    if (qq7Var4 instanceof pq7) {
                        yn0 yn0Var = (yn0) ((pq7) qq7Var4).f27693a;
                        ?? r2 = arrayList3;
                        if (str7 != null) {
                            r2 = ((v67) mg8Var5.getValue()).f36663a;
                        }
                        String str9 = yn0Var.f42089b;
                        if (str9 != null && !str9.equals(str7)) {
                            str2 = str9;
                        }
                        u67Var.f35205n = str2;
                        u67Var.f35204m = false;
                        do {
                            value8 = mg8Var5.getValue();
                            v67Var = (v67) value8;
                            ArrayList arrayListM12073x0 = xb1.m12073x0(r2, yn0Var.f42088a);
                            HashSet hashSet = new HashSet();
                            arrayList2 = new ArrayList();
                            int size = arrayListM12073x0.size();
                            int i = 0;
                            while (i < size) {
                                Object obj5 = arrayListM12073x0.get(i);
                                i++;
                                if (hashSet.add(((yp0) obj5).f42175a.f37393a)) {
                                    arrayList2.add(obj5);
                                }
                            }
                        } while (!mg8Var5.m7179k(value8, v67.m10959a(v67Var, arrayList2, false, false, u67Var.f35205n != null, null, null, null, 194)));
                        u67Var.m10636g();
                    } else {
                        if (!(qq7Var4 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        do {
                            value7 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value7, v67.m10959a((v67) value7, null, false, false, false, sd5.m9719E((zo0) ((nq7) qq7Var4).f24238a), null, null, 211)));
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(uz4 uz4Var, fg3 fg3Var, lh4 lh4Var, long j, String str, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24598o = uz4Var;
        this.f24602s = fg3Var;
        this.f24603t = lh4Var;
        this.f24599p = j;
        this.f24600q = str;
        this.f24601r = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(uz4 uz4Var, sa6 sa6Var, y73 y73Var, long j, long j2, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24598o = uz4Var;
        this.f24602s = sa6Var;
        this.f24603t = y73Var;
        this.f24599p = j;
        this.f24601r = j2;
        this.f24600q = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(bj6 bj6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24600q = bj6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz4(u67 u67Var, q67 q67Var, String str, long j, t07 t07Var, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24598o = u67Var;
        this.f24602s = q67Var;
        this.f24600q = str;
        this.f24599p = j;
        this.f24603t = t07Var;
        this.f24601r = j2;
    }
}
