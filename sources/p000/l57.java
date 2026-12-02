package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l57 {

    /* JADX INFO: renamed from: m */
    public static final xk7 f19152m = new xk7("#[0-9a-fA-F]{6}");

    /* JADX INFO: renamed from: n */
    public static final xk7 f19153n = new xk7("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    /* JADX INFO: renamed from: o */
    public static final Set f19154o = r00.m9108q0(new String[]{"NOT_FOUND", "ROUTE_NOT_FOUND", "ENDPOINT_NOT_FOUND", "APPEARANCE_UNSUPPORTED"});

    /* JADX INFO: renamed from: a */
    public final tx9 f19155a;

    /* JADX INFO: renamed from: b */
    public final se7 f19156b;

    /* JADX INFO: renamed from: c */
    public final p84 f19157c;

    /* JADX INFO: renamed from: d */
    public final g84 f19158d;

    /* JADX INFO: renamed from: e */
    public final l54 f19159e;

    /* JADX INFO: renamed from: f */
    public final xf5 f19160f;

    /* JADX INFO: renamed from: g */
    public final xf5 f19161g;

    /* JADX INFO: renamed from: h */
    public final xf5 f19162h;

    /* JADX INFO: renamed from: i */
    public final mg8 f19163i;

    /* JADX INFO: renamed from: j */
    public final se7 f19164j;

    /* JADX INFO: renamed from: k */
    public t07 f19165k;

    /* JADX INFO: renamed from: l */
    public xf8 f19166l;

    public l57(tx9 tx9Var, id0 id0Var, p84 p84Var) {
        se7 se7Var = id0Var.f14322p;
        g84 g84Var = new g84(id0Var, (byte) 28);
        this.f19155a = tx9Var;
        this.f19156b = se7Var;
        this.f19157c = p84Var;
        this.f19158d = g84Var;
        this.f19159e = yb4.m12578h(new yy6((byte) 19));
        this.f19160f = new xf5();
        this.f19161g = new xf5();
        this.f19162h = new xf5();
        mg8 mg8VarM51e = a25.m51e(xn2.f40641i);
        this.f19163i = mg8VarM51e;
        this.f19164j = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public static Object m6541a(l57 l57Var, boolean z, zo8 zo8Var, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return l57Var.m6552l(new g57(l57Var, null, z, null), zo8Var);
    }

    /* JADX INFO: renamed from: b */
    public static nq7 m6542b() {
        return new nq7(new rk5(jd4.m5641b(mc4.f21360K6, new Object[0])));
    }

    /* JADX INFO: renamed from: c */
    public static uk5 m6543c(uk5 uk5Var) {
        if (!(uk5Var instanceof pk5)) {
            return uk5Var;
        }
        pk5 pk5Var = (pk5) uk5Var;
        String str = pk5Var.f27409l;
        int i = pk5Var.f27406i;
        if (i != 405) {
            if (i != 404) {
                return uk5Var;
            }
            if (str != null && !nl8.m7654p0(str) && !f19154o.contains(str)) {
                return uk5Var;
            }
        }
        return pk5.m8441e(pk5Var, jd4.m5641b(mc4.f21588Z9, new Object[0]), null, "APPEARANCE_UNSUPPORTED", 5);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6544e(String str) {
        try {
            vd9 vd9VarM8844c = qp4.m8844c(str);
            if (!z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) || nl8.m7654p0(vd9VarM8844c.f36919i)) {
                return false;
            }
            String str2 = vd9VarM8844c.f36923m;
            if (str2 != null && str2.length() != 0) {
                return false;
            }
            String str3 = vd9VarM8844c.f36924n;
            return str3 == null || str3.length() == 0;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final List m6545g(e57 e57Var) {
        vp0 vp0Var;
        List<wg0> list = e57Var.f7155e;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (wg0 wg0Var : list) {
            int i = wg0Var.f38650a;
            qg0 qg0Var = wg0Var.f38651b;
            yp0 yp0Var = wg0Var.f38652c;
            arrayList.add(new zg0(i, qg0Var, (yp0Var == null || (vp0Var = yp0Var.f42175a) == null) ? null : vp0Var.f37393a, wg0Var.f38653d));
        }
        return xb1.m12032L0(arrayList, new vk4((byte) 8));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d A[RETURN] */
    /* JADX INFO: renamed from: i */
    public static boolean m6546i(ch0 ch0Var) {
        int iOrdinal;
        boolean zIsEmpty;
        float f = ch0Var.f4275c;
        List list = ch0Var.f4274b;
        if (Math.abs(f) <= Float.MAX_VALUE) {
            float f2 = ch0Var.f4275c;
            if (0.0f <= f2 && f2 <= 360.0f) {
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!f19152m.m12222d((String) it.next())) {
                        }
                    }
                    iOrdinal = ch0Var.f4273a.ordinal();
                    if (iOrdinal != 0 || iOrdinal == 1) {
                        zIsEmpty = list.isEmpty();
                    } else if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            fr2.m3615n();
                            return false;
                        }
                        int size = list.size();
                        if (2 > size || size >= 4) {
                            zIsEmpty = false;
                        } else {
                            zIsEmpty = true;
                        }
                    } else if (list.size() == 1) {
                        zIsEmpty = true;
                    } else {
                        zIsEmpty = false;
                    }
                    if (zIsEmpty) {
                        return true;
                    }
                } else {
                    iOrdinal = ch0Var.f4273a.ordinal();
                    if (iOrdinal != 0) {
                        zIsEmpty = list.isEmpty();
                    } else {
                        zIsEmpty = list.isEmpty();
                    }
                    if (zIsEmpty) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6547j(String str) {
        if (!nl8.m7654p0(str) && str.length() <= 256) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!vv6.m11133s(cCharAt) && !Character.isISOControl(cCharAt) && cCharAt != '/' && cCharAt != '\\' && cCharAt != '?' && cCharAt != '#') {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m6548k(List list) {
        String str;
        if (list.size() > 2) {
            return false;
        }
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((zg0) it.next()).f43330a));
        }
        if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() != list.size()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zg0 zg0Var = (zg0) it2.next();
                int i = zg0Var.f43330a;
                float f = zg0Var.f43333d;
                if (1 > i || i >= 3 || Math.abs(f) > Float.MAX_VALUE || -180.0f > f || f > 180.0f || (str = zg0Var.f43332c) == null || !m6547j(str) || !hashSet.add(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0208  */
    /* JADX WARN: Code duplicated, block: B:106:0x020e A[Catch: Exception -> 0x023b, m48 -> 0x0247, IOException -> 0x025a, m58 -> 0x0260, qa1 -> 0x027f, kd0 -> 0x029d, CancellationException -> 0x0382, TRY_ENTER, TryCatch #4 {CancellationException -> 0x0382, kd0 -> 0x029d, IOException -> 0x025a, m48 -> 0x0247, m58 -> 0x0260, qa1 -> 0x027f, Exception -> 0x023b, blocks: (B:15:0x0055, B:108:0x0221, B:106:0x020e), top: B:195:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02af  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:140:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:142:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0376  */
    /* JADX WARN: Code duplicated, block: B:183:0x0379  */
    /* JADX WARN: Code duplicated, block: B:185:0x037e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0384  */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x014b  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171 A[Catch: Exception -> 0x0186, m48 -> 0x0193, IOException -> 0x01a6, m58 -> 0x01ac, qa1 -> 0x01c6, kd0 -> 0x01e0, CancellationException -> 0x020c, TRY_ENTER, TryCatch #5 {IOException -> 0x01a6, CancellationException -> 0x020c, kd0 -> 0x01e0, m48 -> 0x0193, m58 -> 0x01ac, qa1 -> 0x01c6, Exception -> 0x0186, blocks: (B:19:0x006c, B:73:0x017e, B:71:0x0171), top: B:195:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f8  */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x021f, code lost:
    
        if (r15 != r9) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        if (r15 != r9) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017c, code lost:
    
        if (r15 != r9) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01bc, code lost:
    
        if (r15 != r9) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d6, code lost:
    
        if (r15 != r9) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v60 */
    /* JADX WARN: Type inference failed for: r11v61 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v74 */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* JADX WARN: Type inference failed for: r11v76 */
    /* JADX WARN: Type inference failed for: r11v77 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, t07] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [t07] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [t07] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r12v59 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v60 */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r12v68 */
    /* JADX WARN: Type inference failed for: r12v69 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [t07] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Object, t07] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3, types: [t07] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6549d(p000.t07 r12, java.lang.String r13, p000.m83 r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l57.m6549d(t07, java.lang.String, m83, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:17:0x004c, B:19:0x0057, B:20:0x0060, B:22:0x0070, B:24:0x0078, B:26:0x0081, B:31:0x009b, B:29:0x008d, B:32:0x00a0, B:33:0x00b0, B:35:0x00b8, B:36:0x00c6), top: B:42:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[Catch: all -> 0x00d2, LOOP:0: B:33:0x00b0->B:35:0x00b8, LOOP_END, TryCatch #0 {all -> 0x00d2, blocks: (B:17:0x004c, B:19:0x0057, B:20:0x0060, B:22:0x0070, B:24:0x0078, B:26:0x0081, B:31:0x009b, B:29:0x008d, B:32:0x00a0, B:33:0x00b0, B:35:0x00b8, B:36:0x00c6), top: B:42:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: f */
    public final Object m6550f(t07 t07Var, e57 e57Var, pn1 pn1Var) {
        i57 i57Var;
        xf5 xf5Var;
        LinkedHashMap linkedHashMapM9498M;
        Object pq7Var;
        mg8 mg8Var = this.f19163i;
        if (pn1Var instanceof i57) {
            i57Var = (i57) pn1Var;
            int i = i57Var.f13787q;
            if ((i & Integer.MIN_VALUE) != 0) {
                i57Var.f13787q = i - Integer.MIN_VALUE;
            } else {
                i57Var = new i57(this, pn1Var);
            }
        } else {
            i57Var = new i57(this, pn1Var);
        }
        Object obj = i57Var.f13785o;
        int i2 = i57Var.f13787q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            i57Var.f13782l = t07Var;
            i57Var.f13783m = e57Var;
            xf5Var = this.f19160f;
            i57Var.f13784n = xf5Var;
            i57Var.f13787q = 1;
            Object objMo11012f = xf5Var.mo11012f(i57Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = i57Var.f13784n;
            e57Var = i57Var.f13783m;
            t07 t07Var2 = i57Var.f13782l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            t07Var = t07Var2;
        }
        try {
            m6551h();
            if (z14.m12812k(this.f19165k, t07Var)) {
                Map map = (Map) mg8Var.getValue();
                String str = e57Var.f7151a;
                e57 e57Var2 = (e57) map.get(str);
                if (e57Var2 != null) {
                    long j = e57Var2.f7152b;
                    long j2 = e57Var.f7152b;
                    if (j > j2) {
                        pq7Var = new pq7(e57Var2);
                    } else if (j != j2) {
                        linkedHashMapM9498M = s05.m9498M((Map) mg8Var.getValue());
                        linkedHashMapM9498M.remove(str);
                        linkedHashMapM9498M.put(str, e57Var);
                        while (linkedHashMapM9498M.size() > 64) {
                            linkedHashMapM9498M.remove(xb1.m12057h0(linkedHashMapM9498M.keySet()));
                        }
                        mg8Var.m7181m(null, linkedHashMapM9498M);
                        pq7Var = new pq7(e57Var);
                    } else {
                        if (!z14.m12812k(e57Var2.f7154d, e57Var.f7154d) ? false : m6545g(e57Var2).equals(m6545g(e57Var))) {
                            linkedHashMapM9498M = s05.m9498M((Map) mg8Var.getValue());
                            linkedHashMapM9498M.remove(str);
                            linkedHashMapM9498M.put(str, e57Var);
                            while (linkedHashMapM9498M.size() > 64) {
                                linkedHashMapM9498M.remove(xb1.m12057h0(linkedHashMapM9498M.keySet()));
                            }
                            mg8Var.m7181m(null, linkedHashMapM9498M);
                            pq7Var = new pq7(e57Var);
                        } else {
                            pq7Var = m6542b();
                        }
                    }
                } else {
                    linkedHashMapM9498M = s05.m9498M((Map) mg8Var.getValue());
                    linkedHashMapM9498M.remove(str);
                    linkedHashMapM9498M.put(str, e57Var);
                    while (linkedHashMapM9498M.size() > 64) {
                        linkedHashMapM9498M.remove(xb1.m12057h0(linkedHashMapM9498M.keySet()));
                    }
                    mg8Var.m7181m(null, linkedHashMapM9498M);
                    pq7Var = new pq7(e57Var);
                }
            } else {
                pq7Var = new nq7(sk5.f32500i);
            }
            return pq7Var;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6551h() {
        t07 t07Var = (t07) this.f19156b.f32186i.getValue();
        if (z14.m12812k(this.f19165k, t07Var)) {
            return;
        }
        this.f19165k = t07Var;
        this.f19163i.m7181m(null, xn2.f40641i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final Object m6552l(m83 m83Var, nn1 nn1Var) {
        k57 k57Var;
        m83 m83Var2;
        xf5 xf5Var;
        nn1 nn1Var2;
        if (nn1Var instanceof k57) {
            k57Var = (k57) nn1Var;
            int i = k57Var.f17335p;
            if ((i & Integer.MIN_VALUE) != 0) {
                k57Var.f17335p = i - Integer.MIN_VALUE;
            } else {
                k57Var = new k57(this, nn1Var);
            }
        } else {
            k57Var = new k57(this, nn1Var);
        }
        Object obj = k57Var.f17333n;
        int i2 = k57Var.f17335p;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                k57Var.f17331l = (zo8) m83Var;
                xf5 xf5Var2 = this.f19160f;
                k57Var.f17332m = xf5Var2;
                k57Var.f17335p = 1;
                if (xf5Var2.mo11012f(k57Var) != ap1Var) {
                    m83Var2 = m83Var;
                    xf5Var = xf5Var2;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                return obj;
            }
            xf5Var = k57Var.f17332m;
            m83 m83Var3 = (m83) k57Var.f17331l;
            yy4.m12769w(obj);
            m83Var2 = m83Var3;
            m6551h();
            t07 t07Var = this.f19165k;
            xf5Var.mo11013g(null);
            if (t07Var == null) {
                return new nq7(sk5.f32500i);
            }
            on0 on0Var = new on0((Object) this, t07Var, m83Var2, nn1Var2, (byte) 3);
            k57Var.f17331l = null;
            k57Var.f17332m = null;
            k57Var.f17335p = 2;
            Object objM5370t = iz1.m5370t(on0Var, k57Var);
            return objM5370t == ap1Var ? ap1Var : objM5370t;
        } catch (Throwable th) {
            xf5Var.mo11013g(null);
            throw th;
        }
        nn1Var2 = null;
    }
}
