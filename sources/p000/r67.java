package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r67 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public t38 f30053m;

    /* JADX INFO: renamed from: n */
    public u67 f30054n;

    /* JADX INFO: renamed from: o */
    public t07 f30055o;

    /* JADX INFO: renamed from: p */
    public Object f30056p;

    /* JADX INFO: renamed from: q */
    public String f30057q;

    /* JADX INFO: renamed from: r */
    public long f30058r;

    /* JADX INFO: renamed from: s */
    public long f30059s;

    /* JADX INFO: renamed from: t */
    public byte f30060t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ u67 f30061u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ long f30062v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String f30063w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ long f30064x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ t07 f30065y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ C0092cf f30066z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r67(u67 u67Var, long j, String str, long j2, t07 t07Var, C0092cf c0092cf, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30061u = u67Var;
        this.f30062v = j;
        this.f30063w = str;
        this.f30064x = j2;
        this.f30065y = t07Var;
        this.f30066z = c0092cf;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((r67) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new r67(this.f30061u, this.f30062v, this.f30063w, this.f30064x, this.f30065y, this.f30066z, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:33:0x00c3, B:35:0x00cf, B:37:0x00de, B:39:0x00e2, B:41:0x00e8, B:47:0x00f7, B:49:0x0101, B:51:0x0107, B:52:0x010b, B:54:0x0111, B:56:0x0121, B:58:0x013e, B:60:0x0152, B:59:0x0148, B:20:0x008f, B:22:0x0093, B:24:0x0099, B:29:0x00a4), top: B:82:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013e A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:33:0x00c3, B:35:0x00cf, B:37:0x00de, B:39:0x00e2, B:41:0x00e8, B:47:0x00f7, B:49:0x0101, B:51:0x0107, B:52:0x010b, B:54:0x0111, B:56:0x0121, B:58:0x013e, B:60:0x0152, B:59:0x0148, B:20:0x008f, B:22:0x0093, B:24:0x0099, B:29:0x00a4), top: B:82:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0148 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:33:0x00c3, B:35:0x00cf, B:37:0x00de, B:39:0x00e2, B:41:0x00e8, B:47:0x00f7, B:49:0x0101, B:51:0x0107, B:52:0x010b, B:54:0x0111, B:56:0x0121, B:58:0x013e, B:60:0x0152, B:59:0x0148, B:20:0x008f, B:22:0x0093, B:24:0x0099, B:29:0x00a4), top: B:82:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x016e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:88:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:0: B:52:0x010b->B:89:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [long] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [long] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [long] */
    /* JADX WARN: Type inference failed for: r3v5, types: [long] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        t38 t38Var;
        m83 m83Var;
        long j;
        t07 t07Var;
        String str;
        u67 u67Var;
        ?? r3;
        ?? r20;
        Object objMo5o;
        t07 t07Var2;
        long j2;
        u67 u67Var2;
        ?? r4;
        qq7 qq7Var;
        boolean z;
        mg8 mg8Var;
        List list;
        Iterator it;
        Object value;
        v67 v67Var;
        Map map;
        mu0 mu0Var;
        Map map2;
        u67 u67Var3 = this.f30061u;
        LinkedHashMap linkedHashMap = u67Var3.f35212u;
        byte b = this.f30060t;
        qo1 qo1Var = this.f27540j;
        String str2 = this.f30063w;
        ?? r10 = this.f30062v;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    try {
                        if (b == 0) {
                            yy4.m12769w(obj);
                            t38 t38Var2 = u67Var3.f35214w;
                            long j3 = this.f30064x;
                            t07 t07Var3 = this.f30065y;
                            m83Var = this.f30066z;
                            this.f30053m = t38Var2;
                            this.f30054n = u67Var3;
                            this.f30055o = t07Var3;
                            this.f30056p = m83Var;
                            this.f30057q = str2;
                            this.f30058r = j3;
                            this.f30059s = r10;
                            this.f30060t = (byte) 1;
                            if (t38Var2.m9574a(this) != ap1Var) {
                                j = j3;
                                t07Var = t07Var3;
                                str = str2;
                                u67Var = u67Var3;
                                t38Var = t38Var2;
                                r3 = r10;
                            }
                            return ap1Var;
                        }
                        if (b == 1) {
                            long j4 = this.f30059s;
                            long j5 = this.f30058r;
                            String str3 = this.f30057q;
                            m83 m83Var2 = (m83) this.f30056p;
                            t07 t07Var4 = this.f30055o;
                            u67 u67Var4 = this.f30054n;
                            t38 t38Var3 = this.f30053m;
                            yy4.m12769w(obj);
                            u67Var = u67Var4;
                            m83Var = m83Var2;
                            t38Var = t38Var3;
                            r3 = j4;
                            t07Var = t07Var4;
                            str = str3;
                            j = j5;
                        } else {
                            if (b != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            long j6 = this.f30059s;
                            j2 = this.f30058r;
                            str = (String) this.f30056p;
                            t07Var2 = this.f30055o;
                            u67Var2 = this.f30054n;
                            t38Var = this.f30053m;
                            yy4.m12769w(obj);
                            objMo5o = obj;
                            qo1Var = qo1Var;
                            r20 = r10;
                            r4 = j6;
                            r10 = r10;
                        }
                        qq7Var = (qq7) objMo5o;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if ((qq7Var instanceof pq7) && z14.m12812k(((kl0) ((pq7) qq7Var).f27693a).f18227a, str)) {
                            if (!u67Var2.f35203l && u67Var2.f35211t == r4 && u67Var2.m10634e(j2, t07Var2)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mg8Var = u67Var2.f35198g;
                            if (z && ((list = ((v67) mg8Var.getValue()).f36663a) == null || !list.isEmpty())) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (z14.m12812k(((yp0) it.next()).f42176b.f25985m, str)) {
                                        do {
                                            value = mg8Var.getValue();
                                            v67Var = (v67) value;
                                            map = v67Var.f36670h;
                                            mu0Var = ((kl0) ((pq7) qq7Var).f27693a).f18229c.f24014a;
                                            map.getClass();
                                            if (map.isEmpty()) {
                                                Map mapSingletonMap = Collections.singletonMap(str, mu0Var);
                                                mapSingletonMap.getClass();
                                                map2 = mapSingletonMap;
                                            } else {
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                                                linkedHashMap2.put(str, mu0Var);
                                                map2 = linkedHashMap2;
                                            }
                                        } while (!mg8Var.m7179k(value, v67.m10959a(v67Var, null, false, false, false, null, null, map2, 127)));
                                    }
                                }
                            }
                        }
                        t38Var.m9576c();
                        if (u67Var3.f35211t == r20) {
                            linkedHashMap.remove(str2);
                        }
                        return dc9.f5870a;
                        if (u67Var.f35203l && u67Var.f35211t == r3 && u67Var.m10634e(j, t07Var)) {
                            this.f30053m = t38Var;
                            this.f30054n = u67Var;
                            this.f30055o = t07Var;
                            this.f30056p = str;
                            this.f30057q = null;
                            this.f30058r = j;
                            this.f30059s = r3;
                            r10 = 2;
                            this.f30060t = (byte) 2;
                            objMo5o = m83Var.mo5o(str, this);
                            if (objMo5o != ap1Var) {
                                long j7 = j;
                                t07Var2 = t07Var;
                                j2 = j7;
                                u67Var2 = u67Var;
                                r4 = r3;
                                r20 = r20;
                                qq7Var = (qq7) objMo5o;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (qq7Var instanceof pq7) {
                                    if (!u67Var2.f35203l) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    mg8Var = u67Var2.f35198g;
                                    if (z) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (z14.m12812k(((yp0) it.next()).f42176b.f25985m, str)) {
                                                do {
                                                    value = mg8Var.getValue();
                                                    v67Var = (v67) value;
                                                    map = v67Var.f36670h;
                                                    mu0Var = ((kl0) ((pq7) qq7Var).f27693a).f18229c.f24014a;
                                                    map.getClass();
                                                    if (map.isEmpty()) {
                                                        Map mapSingletonMap2 = Collections.singletonMap(str, mu0Var);
                                                        mapSingletonMap2.getClass();
                                                        map2 = mapSingletonMap2;
                                                    } else {
                                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(map);
                                                        linkedHashMap3.put(str, mu0Var);
                                                        map2 = linkedHashMap3;
                                                    }
                                                } while (!mg8Var.m7179k(value, v67.m10959a(v67Var, null, false, false, false, null, null, map2, 127)));
                                            }
                                        }
                                    }
                                }
                            }
                            return ap1Var;
                        }
                        t38Var.m9576c();
                        if (u67Var3.f35211t == r20) {
                            linkedHashMap.remove(str2);
                        }
                        return dc9.f5870a;
                    } catch (Throwable th) {
                        th = th;
                        t38Var.m9576c();
                        throw th;
                    }
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    r20 = r10;
                } catch (Throwable th2) {
                    th = th2;
                    if (u67Var3.f35211t == r10) {
                        linkedHashMap.remove(str2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (u67Var3.f35211t == r10) {
                    linkedHashMap.remove(str2);
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
