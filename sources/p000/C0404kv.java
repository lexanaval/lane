package p000;

/* JADX INFO: renamed from: kv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0404kv extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f18605m;

    /* JADX INFO: renamed from: n */
    public byte f18606n;

    /* JADX INFO: renamed from: o */
    public Object f18607o;

    /* JADX INFO: renamed from: p */
    public Object f18608p;

    /* JADX INFO: renamed from: q */
    public Object f18609q;

    /* JADX INFO: renamed from: r */
    public Object f18610r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f18611s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0404kv(bm3 bm3Var, ck7 ck7Var, C0663ru c0663ru, ck7 ck7Var2, ak7 ak7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18605m = (byte) 2;
        this.f18607o = bm3Var;
        this.f18608p = ck7Var;
        this.f18609q = c0663ru;
        this.f18610r = ck7Var2;
        this.f18611s = ak7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f18605m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0404kv) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 4:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0404kv) mo6u((nn1) obj2, (fx2) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0404kv) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f18605m;
        Object obj2 = this.f18611s;
        switch (b) {
            case 0:
                return new C0404kv((C0552ov) this.f18609q, (String) obj2, nn1Var, (byte) 0);
            case 1:
                C0404kv c0404kv = new C0404kv((m83) this.f18610r, (g31) obj2, nn1Var);
                c0404kv.f18609q = obj;
                return c0404kv;
            case 2:
                return new C0404kv((bm3) this.f18607o, (ck7) this.f18608p, (C0663ru) this.f18609q, (ck7) this.f18610r, (ak7) obj2, nn1Var);
            case 3:
                C0404kv c0404kv2 = new C0404kv((zg5) this.f18609q, (fa0) obj2, nn1Var, (byte) 3);
                c0404kv2.f18608p = obj;
                return c0404kv2;
            case 4:
                return new C0404kv((vr7) this.f18609q, (String) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0404kv((qs7) this.f18609q, (String) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0404kv((v18) this.f18609q, this.f18610r, (b89) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0404kv c0404kv3 = new C0404kv((w73) obj2, nn1Var);
                c0404kv3.f18610r = obj;
                return c0404kv3;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0404kv((t07) this.f18608p, (id0) this.f18609q, (ig9) this.f18610r, (ef5) obj2, nn1Var);
            default:
                C0404kv c0404kv4 = new C0404kv((ib0) this.f18609q, (m98) this.f18610r, (j39) obj2, nn1Var, (byte) 9);
                c0404kv4.f18608p = obj;
                return c0404kv4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:104:0x0234  */
    /* JADX WARN: Code duplicated, block: B:106:0x023e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242  */
    /* JADX WARN: Code duplicated, block: B:110:0x024a  */
    /* JADX WARN: Code duplicated, block: B:111:0x024f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0255  */
    /* JADX WARN: Code duplicated, block: B:116:0x025d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0260  */
    /* JADX WARN: Code duplicated, block: B:119:0x0270  */
    /* JADX WARN: Code duplicated, block: B:120:0x0272  */
    /* JADX WARN: Code duplicated, block: B:124:0x027e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0289  */
    /* JADX WARN: Code duplicated, block: B:129:0x0291  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:237:0x0559 A[Catch: all -> 0x0583, TRY_LEAVE, TryCatch #0 {all -> 0x0583, blocks: (B:230:0x0517, B:235:0x0548, B:237:0x0559, B:233:0x052b), top: B:302:0x04e3 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0574 A[Catch: all -> 0x05ac, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:247:0x059d, B:226:0x0509, B:240:0x0574), top: B:302:0x04e3 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x061f  */
    /* JADX WARN: Code duplicated, block: B:341:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0146 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #10 {all -> 0x0159, blocks: (B:42:0x00e4, B:53:0x013c, B:51:0x012c, B:55:0x0146, B:45:0x00f6, B:48:0x0113), top: B:319:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v138 */
    /* JADX WARN: Type inference failed for: r0v20, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r1v32, types: [iv0] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v59, types: [u71] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.lang.Object, u71] */
    /* JADX WARN: Type inference failed for: r2v65, types: [java.lang.Object, u71] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10, types: [b44] */
    /* JADX WARN: Type inference failed for: r3v12, types: [b44, r34] */
    /* JADX WARN: Type inference failed for: r3v36, types: [jl9] */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object, jl9] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0144 -> B:51:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0157 -> B:51:0x012c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:55:0x0146
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0404kv.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0404kv(m83 m83Var, g31 g31Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18605m = (byte) 1;
        this.f18610r = m83Var;
        this.f18611s = g31Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0404kv(w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18605m = (byte) 7;
        this.f18611s = w73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0404kv(t07 t07Var, id0 id0Var, ig9 ig9Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18605m = (byte) 8;
        this.f18608p = t07Var;
        this.f18609q = id0Var;
        this.f18610r = ig9Var;
        this.f18611s = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0404kv(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f18605m = b;
        this.f18609q = obj;
        this.f18611s = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0404kv(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f18605m = b;
        this.f18609q = obj;
        this.f18610r = obj2;
        this.f18611s = obj3;
    }
}
