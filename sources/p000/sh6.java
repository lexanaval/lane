package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sh6 {

    /* JADX INFO: renamed from: a */
    public final tx9 f32300a;

    /* JADX INFO: renamed from: b */
    public final g84 f32301b;

    /* JADX INFO: renamed from: c */
    public final g84 f32302c;

    /* JADX INFO: renamed from: d */
    public final bt5 f32303d;

    /* JADX INFO: renamed from: e */
    public final r60 f32304e;

    /* JADX INFO: renamed from: f */
    public final l54 f32305f;

    /* JADX INFO: renamed from: g */
    public final mg8 f32306g;

    /* JADX INFO: renamed from: h */
    public final se7 f32307h;

    public sh6(tx9 tx9Var, id0 id0Var, wo6 wo6Var) {
        g84 g84Var = new g84(id0Var, (byte) 18);
        g84 g84Var2 = new g84(id0Var, (byte) 19);
        bt5 bt5Var = new bt5(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 16);
        r60 r60Var = new r60(4, wo6Var, wo6.class, "invalidateCollaboration", "invalidateCollaboration(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5);
        this.f32300a = tx9Var;
        this.f32301b = g84Var;
        this.f32302c = g84Var2;
        this.f32303d = bt5Var;
        this.f32304e = r60Var;
        this.f32305f = yb4.m12578h(new ec6((byte) 23));
        mg8 mg8VarM51e = a25.m51e(0L);
        this.f32306g = mg8VarM51e;
        this.f32307h = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m9789d(sh6 sh6Var, m83 m83Var, String str, m83 m83Var2, nn1 nn1Var, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        String str2 = str;
        boolean z = true;
        if ((i & 4) != 0 && str2 == null) {
            z = false;
        }
        return sh6Var.m9796c(m83Var, str2, z, m83Var2, nn1Var);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m9790e(sh6 sh6Var, String str, long j) {
        return z14.m12812k(sh6Var.f32301b.f10697j.m5004m(), str) && ((Number) sh6Var.f32302c.mo240b()).longValue() == j;
    }

    /* JADX INFO: renamed from: f */
    public static nq7 m9791f(String str) {
        return new nq7(new pk5(400, str, null, null, 12));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m9792h(String str) {
        if (!nl8.m7654p0(str) && str.length() <= 512) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) >= ' ') {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036 A[LOOP:0: B:12:0x0030->B:14:0x0036, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[RETURN] */
    /* JADX INFO: renamed from: i */
    public static void m9793i(List list) {
        ArrayList arrayList;
        Iterator it;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (m9792h(((re9) it2.next()).f30389g)) {
                }
            }
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((re9) it.next()).f30389g);
            }
            if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list.size()) {
                return;
            }
        } else {
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((re9) it.next()).f30389g);
            }
            if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list.size()) {
                return;
            }
        }
        px7.m8574k("Invalid playlist participants");
    }

    /* JADX INFO: renamed from: a */
    public final Object m9794a(String str, nn1 nn1Var) {
        return !m9792h(str) ? m9791f("Invalid invitation ID") : m9789d(this, new oh6(this, str, null, (byte) 0), null, new C0006a5(2, null, (byte) 23), nn1Var, 2);
    }

    /* JADX INFO: renamed from: b */
    public final Object m9795b(String str, nn1 nn1Var) {
        return !m9792h(str) ? m9791f("Invalid playlist ID") : m9789d(this, new oh6(this, str, null, (byte) 1), null, new ph6(this, null, (byte) 0), nn1Var, 6);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f2 A[Catch: Exception -> 0x0230, m48 -> 0x0233, IOException -> 0x0237, m58 -> 0x023a, qa1 -> 0x023d, kd0 -> 0x0240, CancellationException -> 0x039d, TryCatch #5 {CancellationException -> 0x039d, blocks: (B:17:0x0065, B:98:0x01e0, B:100:0x01f2, B:102:0x01fa, B:104:0x0202, B:106:0x020a, B:107:0x0210, B:109:0x0215, B:20:0x007b, B:95:0x01c6, B:29:0x009d, B:90:0x01a4, B:43:0x00ce, B:69:0x015d, B:85:0x0182, B:87:0x018c, B:92:0x01ac, B:84:0x0180, B:59:0x0122, B:61:0x0130, B:64:0x013d, B:66:0x0149), top: B:214:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0282  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x0302  */
    /* JADX WARN: Code duplicated, block: B:174:0x0308  */
    /* JADX WARN: Code duplicated, block: B:176:0x030c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0314  */
    /* JADX WARN: Code duplicated, block: B:179:0x0318  */
    /* JADX WARN: Code duplicated, block: B:181:0x031b  */
    /* JADX WARN: Code duplicated, block: B:183:0x031f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0323  */
    /* JADX WARN: Code duplicated, block: B:187:0x032c  */
    /* JADX WARN: Code duplicated, block: B:188:0x032f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0332  */
    /* JADX WARN: Code duplicated, block: B:195:0x0358  */
    /* JADX WARN: Code duplicated, block: B:198:0x0362  */
    /* JADX WARN: Code duplicated, block: B:206:0x0393  */
    /* JADX WARN: Code duplicated, block: B:208:0x0399  */
    /* JADX WARN: Code duplicated, block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x018c A[Catch: Exception -> 0x0244, m48 -> 0x0249, IOException -> 0x024e, m58 -> 0x0252, qa1 -> 0x0257, kd0 -> 0x025d, CancellationException -> 0x039d, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x039d, blocks: (B:17:0x0065, B:98:0x01e0, B:100:0x01f2, B:102:0x01fa, B:104:0x0202, B:106:0x020a, B:107:0x0210, B:109:0x0215, B:20:0x007b, B:95:0x01c6, B:29:0x009d, B:90:0x01a4, B:43:0x00ce, B:69:0x015d, B:85:0x0182, B:87:0x018c, B:92:0x01ac, B:84:0x0180, B:59:0x0122, B:61:0x0130, B:64:0x013d, B:66:0x0149), top: B:214:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac A[Catch: Exception -> 0x0244, m48 -> 0x0249, IOException -> 0x024e, m58 -> 0x0252, qa1 -> 0x0257, kd0 -> 0x025d, CancellationException -> 0x039d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x039d, blocks: (B:17:0x0065, B:98:0x01e0, B:100:0x01f2, B:102:0x01fa, B:104:0x0202, B:106:0x020a, B:107:0x0210, B:109:0x0215, B:20:0x007b, B:95:0x01c6, B:29:0x009d, B:90:0x01a4, B:43:0x00ce, B:69:0x015d, B:85:0x0182, B:87:0x018c, B:92:0x01ac, B:84:0x0180, B:59:0x0122, B:61:0x0130, B:64:0x013d, B:66:0x0149), top: B:214:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dd  */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0336, code lost:
    
        if (r0.f27406i == 409) goto L192;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00de: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:223), block:B:46:0x00dd */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00e3: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:228), block:B:48:0x00e2 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00e7: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:232), block:B:49:0x00e6 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00ec: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:237), block:B:51:0x00eb */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r22v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r2v10, types: [long] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [long] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [long] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [m83] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45, types: [long] */
    /* JADX WARN: Type inference failed for: r2v46, types: [long] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [long] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [long] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v51, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Type inference failed for: r4v83 */
    /* JADX WARN: Type inference failed for: r4v84 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [long] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9796c(p000.m83 r19, java.lang.String r20, boolean r21, p000.m83 r22, p000.nn1 r23) {
        /*
            Method dump skipped, instruction units count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sh6.m9796c(m83, java.lang.String, boolean, m83, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: g */
    public final Object m9797g(String str, nn1 nn1Var) {
        return !m9792h(str) ? m9791f("Invalid playlist ID") : m9789d(this, new oh6(this, str, null, (byte) 4), null, new ph6(this, null, (byte) 3), nn1Var, 6);
    }
}
