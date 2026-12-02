package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rn5 {

    /* JADX INFO: renamed from: a */
    public final tx9 f30821a;

    /* JADX INFO: renamed from: b */
    public final g84 f30822b;

    /* JADX INFO: renamed from: c */
    public final g84 f30823c;

    /* JADX INFO: renamed from: d */
    public final v84 f30824d;

    /* JADX INFO: renamed from: e */
    public final l54 f30825e;

    /* JADX INFO: renamed from: f */
    public final mg8 f30826f;

    /* JADX INFO: renamed from: g */
    public final se7 f30827g;

    public rn5(tx9 tx9Var, id0 id0Var) {
        g84 g84Var = new g84(id0Var, (byte) 12);
        g84 g84Var2 = new g84(id0Var, (byte) 13);
        v84 v84Var = new v84(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 23);
        this.f30821a = tx9Var;
        this.f30822b = g84Var;
        this.f30823c = g84Var2;
        this.f30824d = v84Var;
        this.f30825e = yb4.m12578h(new wl5((byte) 4));
        mg8 mg8VarM51e = a25.m51e(0L);
        this.f30826f = mg8VarM51e;
        this.f30827g = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m9355d(String str) {
        if (!nl8.m7654p0(str) && str.length() <= 512) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) >= ' ') {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0217  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100 A[Catch: m58 -> 0x0119, Exception -> 0x018e, m48 -> 0x019c, IOException -> 0x01b0, qa1 -> 0x01dc, kd0 -> 0x01fe, CancellationException -> 0x0249, TRY_ENTER, TryCatch #3 {qa1 -> 0x01dc, blocks: (B:15:0x005e, B:18:0x006d, B:21:0x007c, B:57:0x0113, B:55:0x0100, B:51:0x00ef), top: B:127:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011d A[Catch: qa1 -> 0x018c, Exception -> 0x018e, m48 -> 0x019c, IOException -> 0x01b0, m58 -> 0x01b8, kd0 -> 0x01fe, CancellationException -> 0x0249, TRY_ENTER, TryCatch #8 {m58 -> 0x01b8, blocks: (B:66:0x014c, B:68:0x015e, B:70:0x0166, B:72:0x016e, B:74:0x0176, B:75:0x017d, B:76:0x0181, B:63:0x0130, B:53:0x00f6, B:61:0x011d, B:51:0x00ef), top: B:132:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0130 A[Catch: qa1 -> 0x018c, Exception -> 0x018e, m48 -> 0x019c, IOException -> 0x01b0, m58 -> 0x01b8, kd0 -> 0x01fe, CancellationException -> 0x0249, PHI: r0 r5 r10 r12 r13
  0x0130: PHI (r0v57 java.lang.Object) = (r0v52 java.lang.Object), (r0v1 java.lang.Object) binds: [B:62:0x012e, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r5v32 ??) = (r5v59 ??), (r5v60 ??) binds: [B:62:0x012e, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r10v21 long) = (r10v16 long), (r10v22 long) binds: [B:62:0x012e, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r12v14 v02) = (r12v7 v02), (r12v18 v02) binds: [B:62:0x012e, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r13v21 java.lang.String) = (r13v16 java.lang.String), (r13v22 java.lang.String) binds: [B:62:0x012e, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {m58 -> 0x01b8, blocks: (B:66:0x014c, B:68:0x015e, B:70:0x0166, B:72:0x016e, B:74:0x0176, B:75:0x017d, B:76:0x0181, B:63:0x0130, B:53:0x00f6, B:61:0x011d, B:51:0x00ef), top: B:132:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[Catch: qa1 -> 0x018c, Exception -> 0x018e, m48 -> 0x019c, IOException -> 0x01b0, m58 -> 0x01b8, kd0 -> 0x01fe, CancellationException -> 0x0249, TryCatch #8 {m58 -> 0x01b8, blocks: (B:66:0x014c, B:68:0x015e, B:70:0x0166, B:72:0x016e, B:74:0x0176, B:75:0x017d, B:76:0x0181, B:63:0x0130, B:53:0x00f6, B:61:0x011d, B:51:0x00ef), top: B:132:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0111, code lost:
    
        if (r0 != r9) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v10, types: [m83] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [gd, java.lang.Object, zo8] */
    /* JADX WARN: Type inference failed for: r15v3, types: [gd, java.lang.Object, zo8] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r18v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r20v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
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
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9356a(p000.m83 r18, boolean r19, p000.m83 r20, p000.nn1 r21) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rn5.m9356a(m83, boolean, m83, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final void m9357b() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f30826f;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
    }

    /* JADX INFO: renamed from: c */
    public final Object m9358c(String str, nn1 nn1Var) {
        if (!m9355d(str)) {
            return new nq7(new pk5(400, "Invalid notification ID", null, null, 12));
        }
        nn1 nn1Var2 = null;
        return m9356a(new x42(this, str, nn1Var2, (byte) 18), true, new C0006a5(2, nn1Var2, (byte) 20), nn1Var);
    }
}
