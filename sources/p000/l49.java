package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l49 {

    /* JADX INFO: renamed from: a */
    public final tx9 f19128a;

    /* JADX INFO: renamed from: b */
    public final k77 f19129b;

    /* JADX INFO: renamed from: c */
    public final k77 f19130c;

    /* JADX INFO: renamed from: d */
    public final w73 f19131d;

    /* JADX INFO: renamed from: e */
    public final w73 f19132e;

    /* JADX INFO: renamed from: f */
    public final l54 f19133f;

    /* JADX INFO: renamed from: g */
    public final xf5 f19134g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap f19135h;

    /* JADX INFO: renamed from: i */
    public String f19136i;

    /* JADX INFO: renamed from: j */
    public long f19137j;

    public l49(tx9 tx9Var, id0 id0Var) {
        k77 k77Var = new k77(id0Var, (byte) 12);
        k77 k77Var2 = new k77(id0Var, (byte) 13);
        k77 k77Var3 = new k77(id0Var, (byte) 14);
        w39 w39Var = new w39((byte) 3);
        this.f19128a = tx9Var;
        this.f19129b = k77Var;
        this.f19130c = k77Var2;
        this.f19131d = w39Var;
        this.f19132e = k77Var3;
        this.f19133f = yb4.m12578h(new nw8((byte) 23));
        this.f19134g = new xf5();
        this.f19135h = new LinkedHashMap();
        this.f19137j = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m6534a() {
        String strM5004m = this.f19129b.f17399j.m5004m();
        long jLongValue = ((Number) this.f19130c.mo240b()).longValue();
        if (z14.m12812k(this.f19136i, strM5004m) && this.f19137j == jLongValue) {
            return;
        }
        this.f19135h.clear();
        this.f19136i = strM5004m;
        this.f19137j = jLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:142:0x032a  */
    /* JADX WARN: Code duplicated, block: B:144:0x032e  */
    /* JADX WARN: Code duplicated, block: B:148:0x034d  */
    /* JADX WARN: Code duplicated, block: B:151:0x035b A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0361 A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0365 A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0389 A[Catch: all -> 0x03c1, LOOP:0: B:155:0x0381->B:157:0x0389, LOOP_END, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x039a A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x039e A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03a7 A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ad A[Catch: all -> 0x03c1, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03bb A[Catch: all -> 0x03c1, TRY_ENTER, TryCatch #1 {all -> 0x03c1, blocks: (B:149:0x0352, B:151:0x035b, B:152:0x0361, B:154:0x0365, B:155:0x0381, B:157:0x0389, B:158:0x039a, B:160:0x039e, B:162:0x03a7, B:165:0x03ad, B:167:0x03b3, B:170:0x03bb, B:171:0x03c0), top: B:183:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135 A[Catch: all -> 0x03ce, TRY_LEAVE, TryCatch #11 {all -> 0x03ce, blocks: (B:44:0x012c, B:46:0x0135, B:50:0x0141, B:52:0x0149, B:58:0x016a), top: B:184:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d3 A[Catch: Exception -> 0x027e, m48 -> 0x0280, m58 -> 0x0282, qa1 -> 0x0284, kd0 -> 0x0287, IOException -> 0x02bb, CancellationException -> 0x03cc, TryCatch #17 {CancellationException -> 0x03cc, blocks: (B:16:0x0085, B:78:0x0207, B:83:0x0231, B:85:0x0239, B:87:0x023d, B:88:0x023f, B:90:0x0245, B:91:0x0249, B:93:0x024f, B:99:0x0267, B:103:0x0277, B:96:0x025e, B:97:0x0265, B:81:0x021b, B:19:0x0098, B:73:0x01c7, B:75:0x01d3, B:76:0x01f1, B:64:0x0186, B:66:0x0190, B:68:0x019a, B:70:0x01a8, B:101:0x026d), top: B:185:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01f1 A[Catch: Exception -> 0x027e, m48 -> 0x0280, m58 -> 0x0282, qa1 -> 0x0284, kd0 -> 0x0287, IOException -> 0x02bb, CancellationException -> 0x03cc, TryCatch #17 {CancellationException -> 0x03cc, blocks: (B:16:0x0085, B:78:0x0207, B:83:0x0231, B:85:0x0239, B:87:0x023d, B:88:0x023f, B:90:0x0245, B:91:0x0249, B:93:0x024f, B:99:0x0267, B:103:0x0277, B:96:0x025e, B:97:0x0265, B:81:0x021b, B:19:0x0098, B:73:0x01c7, B:75:0x01d3, B:76:0x01f1, B:64:0x0186, B:66:0x0190, B:68:0x019a, B:70:0x01a8, B:101:0x026d), top: B:185:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02e0, code lost:
    
        if (r0 != r12) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0306, code lost:
    
        if (r0 != r12) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0205, code lost:
    
        if (r0 != r12) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [l49] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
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
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [long] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [k77] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [long] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v26, types: [long] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3, types: [long] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [long] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6535b(java.lang.String r24, boolean r25, p000.nn1 r26) {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.l49.m6535b(java.lang.String, boolean, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6536c(long j, String str) {
        return z14.m12812k(this.f19129b.f17399j.m5004m(), str) && ((Number) this.f19130c.mo240b()).longValue() == j;
    }
}
