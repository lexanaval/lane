package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wq0 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f39127k;

    /* JADX INFO: renamed from: l */
    public byte f39128l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f39129m;

    /* JADX INFO: renamed from: n */
    public Object f39130n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f39131o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq0(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39127k = b;
        this.f39130n = obj;
        this.f39131o = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39127k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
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
        return ((wq0) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f39127k;
        Object obj2 = this.f39131o;
        switch (b) {
            case 0:
                wq0 wq0Var = new wq0((ChoreographerFrameCallbackC0539oi) this.f39130n, (Float) obj2, nn1Var, (byte) 0);
                wq0Var.f39129m = (nn1) obj;
                return wq0Var;
            case 1:
                wq0 wq0Var2 = new wq0((qo1) this.f39130n, (m83) obj2, nn1Var, (byte) 1);
                wq0Var2.f39129m = obj;
                return wq0Var2;
            case 2:
                wq0 wq0Var3 = new wq0((ef5) this.f39130n, (ef5) obj2, nn1Var, (byte) 2);
                wq0Var3.f39129m = (nn1) obj;
                return wq0Var3;
            case 3:
                wq0 wq0Var4 = new wq0((rs8) obj2, nn1Var);
                wq0Var4.f39129m = (nn1) obj;
                return wq0Var4;
            default:
                wq0 wq0Var5 = new wq0((gt6) this.f39130n, (ck7) obj2, nn1Var, (byte) 4);
                wq0Var5.f39129m = (nn1) obj;
                return wq0Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x023c A[PHI: r5
  0x023c: PHI (r5v8 ??) = (r5v37 ??), (r5v38 ??), (r5v10 ??), (r5v39 ??) binds: [B:123:0x0269, B:117:0x0257, B:111:0x023b, B:105:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x0242 A[Catch: CancellationException -> 0x025a, TRY_ENTER, TryCatch #2 {CancellationException -> 0x025a, blocks: (B:114:0x0242, B:116:0x024f, B:105:0x0227, B:108:0x0230), top: B:152:0x020d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x024f A[Catch: CancellationException -> 0x025a, PHI: r5
  0x024f: PHI (r5v7 ??) = (r5v40 ??), (r5v41 ??) binds: [B:115:0x024d, B:108:0x0230] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {CancellationException -> 0x025a, blocks: (B:114:0x0242, B:116:0x024f, B:105:0x0227, B:108:0x0230), top: B:152:0x020d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [m83] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [dc9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ep8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [ep8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0257 -> B:112:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0269 -> B:112:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b3 -> B:33:0x00b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0144 -> B:57:0x0148). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01c4 -> B:82:0x01c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wq0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq0(rs8 rs8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39127k = (byte) 3;
        this.f39131o = rs8Var;
    }
}
