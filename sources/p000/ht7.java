package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ht7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13309m = 0;

    /* JADX INFO: renamed from: n */
    public byte f13310n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f13311o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f13312p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht7(boolean z, C0585pr c0585pr, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13311o = z;
        this.f13312p = c0585pr;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13309m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ht7 ht7Var = new ht7((it7) this.f13312p, (nn1) obj2);
                ht7Var.f13311o = zBooleanValue;
                return ht7Var.mo7w(dc9Var);
            default:
                return ((ht7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f13309m;
        Object obj2 = this.f13312p;
        switch (b) {
            case 0:
                ht7 ht7Var = new ht7((it7) obj2, nn1Var);
                ht7Var.f13311o = ((Boolean) obj).booleanValue();
                return ht7Var;
            default:
                return new ht7(this.f13311o, (C0585pr) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00bf -> B:28:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cb -> B:28:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ht7.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht7(it7 it7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13312p = it7Var;
    }
}
