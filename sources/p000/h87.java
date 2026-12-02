package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h87 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f12373k;

    /* JADX INFO: renamed from: l */
    public nt6 f12374l;

    /* JADX INFO: renamed from: m */
    public byte f12375m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ nn1 f12376n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f12377o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h87(ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12373k = b;
        this.f12377o = ef5Var;
    }

    /* JADX INFO: renamed from: A */
    public static final void m4452A(ep8 ep8Var, ef5 ef5Var, long j) {
        fp8 fp8Var = ep8Var.f8176m;
        long j2 = fp8Var.f9783G;
        if (((int) (j2 >> 32)) <= 0 || ((int) (j2 & 4294967295L)) <= 0) {
            return;
        }
        ((m83) ef5Var.getValue()).mo5o(Float.valueOf(nv4.m7751j(Float.intBitsToFloat((int) (j >> 32)) / ((int) (fp8Var.f9783G >> 32)), 0.0f, 1.0f)), Float.valueOf(1.0f - nv4.m7751j(Float.intBitsToFloat((int) (j & 4294967295L)) / ((int) (fp8Var.f9783G & 4294967295L)), 0.0f, 1.0f)));
    }

    /* JADX INFO: renamed from: y */
    public static final void m4453y(ep8 ep8Var, ef5 ef5Var, float f) {
        if (((int) (ep8Var.f8176m.f9783G >> 32)) > 0) {
            ((y73) ef5Var.getValue()).mo37c(Float.valueOf(nv4.m7751j((f / ((int) (ep8Var.f8176m.f9783G >> 32))) * 359.999f, 0.0f, 359.999f)));
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12373k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((h87) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12373k;
        ef5 ef5Var = this.f12377o;
        switch (b) {
            case 0:
                h87 h87Var = new h87(ef5Var, nn1Var, (byte) 0);
                h87Var.f12376n = (nn1) obj;
                return h87Var;
            default:
                h87 h87Var2 = new h87(ef5Var, nn1Var, (byte) 1);
                h87Var2.f12376n = (nn1) obj;
                return h87Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0055 -> B:17:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d3 -> B:42:0x00d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v5 java.lang.Object, still in use, count: 2, list:
          (r6v5 java.lang.Object) from 0x00f8: PHI (r6 I:??) = (r6v2 java.lang.Object), (r6v5 java.lang.Object) binds: [B:48:0x00f7, B:58:0x00f8] A[DONT_GENERATE, DONT_INLINE]
          (r6v5 java.lang.Object) from 0x00ea: CHECK_CAST (nt6) (r6v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.h87.mo7w(java.lang.Object):java.lang.Object");
    }
}
