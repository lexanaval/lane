package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ l86 f39877A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ String f39878B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ String f39879C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ long f39880D;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ String f39881E;

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ String f39882F;

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ u62 f39883G;

    /* JADX INFO: renamed from: m */
    public Long f39884m;

    /* JADX INFO: renamed from: n */
    public dj9 f39885n;

    /* JADX INFO: renamed from: o */
    public l86 f39886o;

    /* JADX INFO: renamed from: p */
    public String f39887p;

    /* JADX INFO: renamed from: q */
    public String f39888q;

    /* JADX INFO: renamed from: r */
    public String f39889r;

    /* JADX INFO: renamed from: s */
    public long f39890s;

    /* JADX INFO: renamed from: t */
    public int f39891t;

    /* JADX INFO: renamed from: u */
    public int f39892u;

    /* JADX INFO: renamed from: v */
    public int f39893v;

    /* JADX INFO: renamed from: w */
    public byte f39894w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Long f39895x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ y22 f39896y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ String f39897z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x76(Long l, y22 y22Var, String str, l86 l86Var, String str2, String str3, long j, String str4, String str5, u62 u62Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39895x = l;
        this.f39896y = y22Var;
        this.f39897z = str;
        this.f39877A = l86Var;
        this.f39878B = str2;
        this.f39879C = str3;
        this.f39880D = j;
        this.f39881E = str4;
        this.f39882F = str5;
        this.f39883G = u62Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((x76) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new x76(this.f39895x, this.f39896y, this.f39897z, this.f39877A, this.f39878B, this.f39879C, this.f39880D, this.f39881E, this.f39882F, this.f39883G, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:162:0x0308 A[Catch: all -> 0x042d, CancellationException -> 0x0431, TRY_LEAVE, TryCatch #12 {all -> 0x042d, blocks: (B:160:0x02fc, B:162:0x0308, B:164:0x030c, B:168:0x0337, B:170:0x033f, B:172:0x0343, B:189:0x03cc), top: B:266:0x02fc }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Code duplicated, block: B:170:0x033f A[Catch: CancellationException -> 0x0429, all -> 0x042d, TryCatch #12 {all -> 0x042d, blocks: (B:160:0x02fc, B:162:0x0308, B:164:0x030c, B:168:0x0337, B:170:0x033f, B:172:0x0343, B:189:0x03cc), top: B:266:0x02fc }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0343 A[Catch: CancellationException -> 0x0429, all -> 0x042d, TRY_LEAVE, TryCatch #12 {all -> 0x042d, blocks: (B:160:0x02fc, B:162:0x0308, B:164:0x030c, B:168:0x0337, B:170:0x033f, B:172:0x0343, B:189:0x03cc), top: B:266:0x02fc }] */
    /* JADX WARN: Code duplicated, block: B:176:0x039c A[Catch: CancellationException -> 0x03c0, all -> 0x0444, TryCatch #24 {CancellationException -> 0x03c0, blocks: (B:174:0x0352, B:176:0x039c, B:179:0x03a3, B:181:0x03ad), top: B:282:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x039f  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a3 A[Catch: CancellationException -> 0x03c0, all -> 0x0444, TryCatch #24 {CancellationException -> 0x03c0, blocks: (B:174:0x0352, B:176:0x039c, B:179:0x03a3, B:181:0x03ad), top: B:282:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:198:0x041d A[Catch: all -> 0x0425, CancellationException -> 0x0427, TryCatch #38 {CancellationException -> 0x0427, all -> 0x0425, blocks: (B:195:0x0402, B:191:0x03d2, B:198:0x041d, B:199:0x0424), top: B:304:0x0402 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x02fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0352 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:271:0x0028, B:33:0x00f0], limit reached: 301 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object, qo1] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, qo1] */
    /* JADX WARN: Type inference failed for: r13v20, types: [qo1] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30, types: [qo1] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v24 */
    /* JADX WARN: Type inference failed for: r25v38 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object, qo1] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v38, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [ap1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [po1] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0264 -> B:294:0x01b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x0402 -> B:156:0x02ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 1229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x76.mo7w(java.lang.Object):java.lang.Object");
    }
}
