package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zs0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43836m;

    /* JADX INFO: renamed from: n */
    public byte f43837n;

    /* JADX INFO: renamed from: o */
    public Object f43838o;

    /* JADX INFO: renamed from: p */
    public Object f43839p;

    /* JADX INFO: renamed from: q */
    public Object f43840q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f43841r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs0(o88 o88Var, ex2 ex2Var, mg8 mg8Var, Object obj, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43836m = (byte) 4;
        this.f43840q = o88Var;
        this.f43839p = ex2Var;
        this.f43841r = mg8Var;
        this.f43838o = obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:7:0x0015, B:15:0x0037, B:17:0x0041, B:20:0x0058, B:12:0x002c), top: B:29:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:15:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: A */
    private final java.lang.Object m13100A(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f43841r
            z69 r0 = (p000.z69) r0
            byte r1 = r8.f43837n
            r2 = 2
            r3 = 1
            r4 = 0
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L30
            if (r1 == r3) goto L20
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r8.f43838o
            zo1 r1 = (p000.zo1) r1
            p000.yy4.m12769w(r9)     // Catch: java.lang.Throwable -> L70
            r9 = r1
            goto L37
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            return r4
        L20:
            java.lang.Object r1 = r8.f43839p
            zy7 r1 = (p000.zy7) r1
            java.lang.Object r6 = r8.f43840q
            z69 r6 = (p000.z69) r6
            java.lang.Object r7 = r8.f43838o
            zo1 r7 = (p000.zo1) r7
            p000.yy4.m12769w(r9)     // Catch: java.lang.Throwable -> L70
            goto L58
        L30:
            p000.yy4.m12769w(r9)
            java.lang.Object r9 = r8.f43838o
            zo1 r9 = (p000.zo1) r9
        L37:
            qo1 r1 = r9.mo672f()     // Catch: java.lang.Throwable -> L70
            boolean r1 = p000.b04.m742F(r1)     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L6b
            java.lang.Object r1 = r0.f35129b     // Catch: java.lang.Throwable -> L70
            zy7 r1 = (p000.zy7) r1     // Catch: java.lang.Throwable -> L70
            f11 r6 = r0.f42969f     // Catch: java.lang.Throwable -> L70
            r8.f43838o = r9     // Catch: java.lang.Throwable -> L70
            r8.f43840q = r0     // Catch: java.lang.Throwable -> L70
            r8.f43839p = r1     // Catch: java.lang.Throwable -> L70
            r8.f43837n = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r6 = r6.mo3268s(r8)     // Catch: java.lang.Throwable -> L70
            if (r6 == r5) goto L68
            r7 = r9
            r9 = r6
            r6 = r0
        L58:
            x69 r9 = (p000.x69) r9     // Catch: java.lang.Throwable -> L70
            r8.f43838o = r7     // Catch: java.lang.Throwable -> L70
            r8.f43840q = r4     // Catch: java.lang.Throwable -> L70
            r8.f43839p = r4     // Catch: java.lang.Throwable -> L70
            r8.f43837n = r2     // Catch: java.lang.Throwable -> L70
            java.lang.Object r9 = r6.m12896E(r1, r9, r8)     // Catch: java.lang.Throwable -> L70
            if (r9 != r5) goto L69
        L68:
            return r5
        L69:
            r9 = r7
            goto L37
        L6b:
            r0.f42970g = r4
            dc9 r8 = p000.dc9.f5870a
            return r8
        L70:
            r8 = move-exception
            r0.f42970g = r4
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zs0.m13100A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r8 != r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r8 == r3) goto L21;
     */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m13101B(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f43839p
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r7.f43841r
            ig9 r1 = (p000.ig9) r1
            tx9 r1 = r1.f14551a
            java.lang.Object r2 = r7.f43838o
            java.lang.String r2 = (java.lang.String) r2
            byte r3 = r7.f43837n
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L27
            if (r3 == r6) goto L23
            if (r3 != r5) goto L1d
            p000.yy4.m12769w(r8)
            goto L42
        L1d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r4
        L23:
            p000.yy4.m12769w(r8)
            goto L54
        L27:
            p000.yy4.m12769w(r8)
            java.lang.Object r8 = r7.f43840q
            dg7 r8 = (p000.dg7) r8
            int r8 = r8.ordinal()
            ap1 r3 = p000.ap1.f1423i
            if (r8 == 0) goto L49
            if (r8 != r6) goto L45
            r7.f43838o = r4
            r7.f43837n = r5
            java.lang.Object r8 = r1.m10441D(r0, r2, r7)
            if (r8 == r3) goto L53
        L42:
            v02 r8 = (p000.v02) r8
            return r8
        L45:
            p000.fr2.m3615n()
            return r4
        L49:
            r7.f43838o = r4
            r7.f43837n = r6
            java.lang.Object r8 = r1.m10444E(r0, r2, r7)
            if (r8 != r3) goto L54
        L53:
            return r3
        L54:
            v02 r8 = (p000.v02) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zs0.m13101B(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: y */
    private final Object m13102y(Object obj) throws Throwable {
        z58 z58Var;
        Throwable th;
        z58 z58Var2;
        m83 m83Var;
        AtomicReference atomicReference = (AtomicReference) this.f43839p;
        byte b = this.f43837n;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (b == 0) {
                    yy4.m12769w(obj);
                    zo1 zo1Var = (zo1) this.f43838o;
                    z58Var = new z58(b04.m737A(zo1Var.mo672f()), ((y73) this.f43840q).mo37c(zo1Var));
                    z58 z58Var3 = (z58) atomicReference.getAndSet(z58Var);
                    if (z58Var3 != null) {
                        p34 p34Var = z58Var3.f42951a;
                        this.f43838o = z58Var;
                        this.f43837n = (byte) 1;
                        p34Var.mo895i(null);
                        Object objMo906t = p34Var.mo906t(this);
                        if (objMo906t != ap1Var) {
                            objMo906t = dc9.f5870a;
                        }
                        if (objMo906t != ap1Var) {
                        }
                    }
                    return ap1Var;
                }
                if (b != 1) {
                    if (b != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z58Var2 = (z58) this.f43838o;
                    try {
                        yy4.m12769w(obj);
                        while (!atomicReference.compareAndSet(z58Var2, null) && atomicReference.get() == z58Var2) {
                        }
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        while (!atomicReference.compareAndSet(z58Var2, null) && atomicReference.get() == z58Var2) {
                        }
                        throw th;
                    }
                }
                z58Var = (z58) this.f43838o;
                yy4.m12769w(obj);
                Object obj2 = z58Var.f42952b;
                this.f43838o = z58Var;
                this.f43837n = (byte) 2;
                obj = m83Var.mo5o(obj2, this);
                if (obj != ap1Var) {
                    z58Var2 = z58Var;
                    while (!atomicReference.compareAndSet(z58Var2, null)) {
                    }
                    return obj;
                }
                return ap1Var;
            } catch (Throwable th3) {
                th = th3;
                z58Var2 = z58Var;
                while (!atomicReference.compareAndSet(z58Var2, null)) {
                }
                throw th;
            }
            m83Var = (m83) this.f43841r;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f43836m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((zs0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 1:
                return ((zs0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((zs0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                return ((zs0) mo6u((nn1) obj2, (os7) obj)).mo7w(dc9Var);
            case 12:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((zs0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 15:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((zs0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                return ((zs0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((zs0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43836m;
        Object obj2 = this.f43841r;
        switch (b) {
            case 0:
                zs0 zs0Var = new zs0((String) this.f43839p, (zt0) obj2, nn1Var, (byte) 0);
                zs0Var.f43838o = obj;
                return zs0Var;
            case 1:
                zs0 zs0Var2 = new zs0(this.f43840q, this.f43839p, obj2, nn1Var, (byte) 1);
                zs0Var2.f43838o = obj;
                return zs0Var2;
            case 2:
                zs0 zs0Var3 = new zs0((tc2) obj2, nn1Var, (byte) 2);
                zs0Var3.f43838o = obj;
                return zs0Var3;
            case 3:
                return new zs0((du2) obj2, nn1Var, (byte) 3);
            case 4:
                return new zs0((o88) this.f43840q, (ex2) this.f43839p, (mg8) obj2, this.f43838o, nn1Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zs0 zs0Var4 = new zs0((ef5) this.f43839p, (cy3) obj2, nn1Var, (byte) 5);
                zs0Var4.f43838o = obj;
                return zs0Var4;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new zs0(this.f43838o, this.f43839p, obj2, nn1Var, (byte) 6, false);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                zs0 zs0Var5 = new zs0((ck7) this.f43840q, (uz4) this.f43839p, (rn5) obj2, nn1Var, (byte) 7);
                zs0Var5.f43838o = obj;
                return zs0Var5;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                zs0 zs0Var6 = new zs0((v18) this.f43840q, (bi5) this.f43839p, (b89) obj2, nn1Var, (byte) 8);
                zs0Var6.f43838o = obj;
                return zs0Var6;
            case 9:
                return new zs0(this.f43838o, this.f43839p, obj2, nn1Var, (byte) 9, false);
            case 10:
                return new zs0((a56) this.f43839p, (m83) obj2, nn1Var, (byte) 10);
            case 11:
                zs0 zs0Var7 = new zs0(this.f43840q, obj2, (String) this.f43839p, nn1Var, (byte) 11);
                zs0Var7.f43838o = obj;
                return zs0Var7;
            case 12:
                return new zs0((ef5) this.f43840q, (ef5) this.f43838o, (ef5) this.f43839p, (yi4) obj2, nn1Var, (byte) 12);
            case 13:
                return new zs0((m27) this.f43840q, (l27) this.f43838o, (t07) this.f43839p, (d27) obj2, nn1Var, (byte) 13);
            case 14:
                zs0 zs0Var8 = new zs0((String) this.f43839p, (l57) this.f43840q, (String) obj2, nn1Var);
                zs0Var8.f43838o = obj;
                return zs0Var8;
            case 15:
                return new zs0(this.f43838o, this.f43839p, obj2, nn1Var, (byte) 15, false);
            case 16:
                return new zs0((xf5) this.f43839p, (m83) obj2, nn1Var, (byte) 16);
            case 17:
                zs0 zs0Var9 = new zs0((y73) this.f43840q, (AtomicReference) this.f43839p, (m83) obj2, nn1Var, (byte) 17);
                zs0Var9.f43838o = obj;
                return zs0Var9;
            case 18:
                zs0 zs0Var10 = new zs0((z69) obj2, nn1Var, (byte) 18);
                zs0Var10.f43838o = obj;
                return zs0Var10;
            case 19:
                zs0 zs0Var11 = new zs0(this.f43840q, obj2, (String) this.f43839p, nn1Var, (byte) 19);
                zs0Var11.f43838o = obj;
                return zs0Var11;
            default:
                zs0 zs0Var12 = new zs0(this.f43840q, obj2, (String) this.f43839p, nn1Var, (byte) 20);
                zs0Var12.f43838o = obj;
                return zs0Var12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:372:0x07ef A[PHI: r6
  0x07ef: PHI (r6v10 zo1) = (r6v4 zo1), (r6v4 zo1), (r6v4 zo1), (r6v8 zo1), (r6v13 zo1) binds: [B:395:0x0857, B:397:0x0864, B:392:0x0852, B:404:0x0878, B:371:0x07ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:374:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:376:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:378:0x080c  */
    /* JADX WARN: Code duplicated, block: B:383:0x081c  */
    /* JADX WARN: Code duplicated, block: B:385:0x082c  */
    /* JADX WARN: Code duplicated, block: B:388:0x083f A[PHI: r0 r3
  0x083f: PHI (r0v41 ck7) = (r0v36 ck7), (r0v49 ck7) binds: [B:366:0x07c2, B:387:0x083d] A[DONT_GENERATE, DONT_INLINE]
  0x083f: PHI (r3v16 zo1) = (r3v13 zo1), (r3v18 zo1) binds: [B:366:0x07c2, B:387:0x083d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:394:0x0855 A[Catch: CancellationException -> 0x0867, TryCatch #2 {CancellationException -> 0x0867, blocks: (B:389:0x0840, B:391:0x0846, B:394:0x0855, B:396:0x0859), top: B:453:0x0840 }] */
    /* JADX WARN: Code duplicated, block: B:396:0x0859 A[Catch: CancellationException -> 0x0867, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0867, blocks: (B:389:0x0840, B:391:0x0846, B:394:0x0855, B:396:0x0859), top: B:453:0x0840 }] */
    /* JADX WARN: Code duplicated, block: B:427:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:428:0x08f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v161 */
    /* JADX WARN: Type inference failed for: r0v162, types: [m83] */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v115, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v120, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v126 */
    /* JADX WARN: Type inference failed for: r1v127 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v12, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v46, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v49, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:203:0x0400 -> B:205:0x0404). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:280:0x05ef -> B:275:0x05cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:298:0x066d -> B:301:0x068b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:300:0x0689 -> B:301:0x068b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:392:0x0852 -> B:372:0x07ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:395:0x0857 -> B:372:0x07ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:397:0x0864 -> B:372:0x07ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:402:0x0874 -> B:371:0x07ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:404:0x0878 -> B:372:0x07ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zs0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43841r = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43839p = obj;
        this.f43841r = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43840q = obj;
        this.f43839p = obj2;
        this.f43841r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b, boolean z) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43838o = obj;
        this.f43839p = obj2;
        this.f43841r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43840q = obj;
        this.f43838o = obj2;
        this.f43839p = obj3;
        this.f43841r = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs0(Object obj, Object obj2, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43836m = b;
        this.f43840q = obj;
        this.f43841r = obj2;
        this.f43839p = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs0(String str, l57 l57Var, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43836m = (byte) 14;
        this.f43839p = str;
        this.f43840q = l57Var;
        this.f43841r = str2;
    }
}
