package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x24 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f39615m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f39616n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y24 f39617o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f39618p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f39619q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ z24 f39620r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(y24 y24Var, z24 z24Var, String str, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39617o = y24Var;
        this.f39620r = z24Var;
        this.f39618p = str;
        this.f39619q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39615m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((x24) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f39615m) {
            case 0:
                return new x24(this.f39617o, this.f39620r, this.f39618p, this.f39619q, nn1Var);
            default:
                return new x24(this.f39617o, this.f39618p, this.f39619q, this.f39620r, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0343  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0276  */
    /* JADX WARN: Code duplicated, block: B:71:0x0279  */
    /* JADX WARN: Code duplicated, block: B:74:0x0292  */
    /* JADX WARN: Code duplicated, block: B:76:0x029b  */
    /* JADX WARN: Code duplicated, block: B:77:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x02df A[LOOP:6: B:72:0x027b->B:80:0x02df, LOOP_END] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v18 java.lang.Object, still in use, count: 2, list:
          (r1v18 java.lang.Object) from 0x0272: PHI (r1 I:??) = (r1v14 java.lang.Object), (r1v18 java.lang.Object) binds: [B:67:0x0270, B:164:0x0272] A[DONT_GENERATE, DONT_INLINE]
          (r1v18 java.lang.Object) from 0x0265: CHECK_CAST (zn8) (r1v18 java.lang.Object)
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
    public final java.lang.Object mo7w(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 1154
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x24.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(y24 y24Var, String str, long j, z24 z24Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39617o = y24Var;
        this.f39618p = str;
        this.f39619q = j;
        this.f39620r = z24Var;
    }
}
