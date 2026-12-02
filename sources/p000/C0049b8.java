package p000;

/* JADX INFO: renamed from: b8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0049b8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2230m = 1;

    /* JADX INFO: renamed from: n */
    public byte f2231n;

    /* JADX INFO: renamed from: o */
    public Object f2232o;

    /* JADX INFO: renamed from: p */
    public int f2233p;

    /* JADX INFO: renamed from: q */
    public Object f2234q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f2235r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0049b8(c02 c02Var, String str, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2234q = c02Var;
        this.f2235r = str;
        this.f2233p = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f2230m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0049b8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            default:
                return ((C0049b8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2230m;
        Object obj2 = this.f2235r;
        switch (b) {
            case 0:
                return new C0049b8((C0197f8) obj2, nn1Var);
            default:
                C0049b8 c0049b8 = new C0049b8((c02) this.f2234q, (String) obj2, this.f2233p, nn1Var);
                c0049b8.f2232o = obj;
                return c0049b8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x0293 A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0297 A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b6 A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e2 A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0140 A[Catch: all -> 0x0354, TRY_ENTER, TryCatch #1 {all -> 0x0354, blocks: (B:38:0x00d5, B:70:0x0150, B:74:0x0173, B:67:0x0140, B:76:0x0178, B:78:0x0188, B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:139:0x02f3, B:142:0x031f, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:149:0x034f, B:150:0x0353, B:41:0x00e0, B:147:0x034d, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121, B:63:0x0135, B:64:0x0139, B:73:0x0161), top: B:158:0x00ae, inners: #0, #7 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178 A[Catch: all -> 0x0354, TryCatch #1 {all -> 0x0354, blocks: (B:38:0x00d5, B:70:0x0150, B:74:0x0173, B:67:0x0140, B:76:0x0178, B:78:0x0188, B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:139:0x02f3, B:142:0x031f, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:149:0x034f, B:150:0x0353, B:41:0x00e0, B:147:0x034d, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121, B:63:0x0135, B:64:0x0139, B:73:0x0161), top: B:158:0x00ae, inners: #0, #7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0198 A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TRY_ENTER, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ba A[Catch: Exception -> 0x02f3, IOException -> 0x031f, CancellationException -> 0x034b, all -> 0x0354, TryCatch #0 {CancellationException -> 0x034b, blocks: (B:81:0x0198, B:83:0x019c, B:85:0x01b2, B:126:0x02b6, B:129:0x02cf, B:132:0x02de, B:134:0x02e2, B:86:0x01ba, B:88:0x01be, B:90:0x01dc, B:92:0x01f9, B:93:0x0202, B:95:0x021b, B:97:0x0223, B:99:0x0239, B:101:0x023f, B:109:0x0267, B:111:0x026b, B:113:0x0271, B:114:0x0275, B:116:0x027b, B:103:0x0245, B:104:0x0249, B:106:0x024f, B:120:0x0293, B:122:0x0297, B:137:0x02ed, B:138:0x02f2, B:41:0x00e0, B:44:0x00eb, B:47:0x00f5, B:50:0x0100, B:53:0x010b, B:56:0x0116, B:59:0x0121), top: B:158:0x00ae, outer: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [f8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [w7] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object, w7] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [f8] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, w7] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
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
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v7, types: [w7] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x02cb -> B:70:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x02e0 -> B:70:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:134:0x02e2 -> B:70:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x031c -> B:70:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x0348 -> B:70:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0196 -> B:70:0x0150). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0049b8.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0049b8(C0197f8 c0197f8, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2235r = c0197f8;
    }
}
