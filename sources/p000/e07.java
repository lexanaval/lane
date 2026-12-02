package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e07 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f6984m = 1;

    /* JADX INFO: renamed from: n */
    public byte f6985n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f6986o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f6987p;

    /* JADX INFO: renamed from: q */
    public int f6988q;

    /* JADX INFO: renamed from: r */
    public Object f6989r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f6990s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e07(boolean z, ig9 ig9Var, String str, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6987p = z;
        this.f6989r = ig9Var;
        this.f6990s = str;
        this.f6988q = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f6984m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((e07) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((e07) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f6984m) {
            case 0:
                e07 e07Var = new e07(this.f6987p, (C0585pr) this.f6990s, nn1Var);
                e07Var.f6986o = obj;
                return e07Var;
            default:
                e07 e07Var2 = new e07(this.f6987p, (ig9) this.f6989r, (String) this.f6990s, this.f6988q, nn1Var);
                e07Var2.f6986o = obj;
                return e07Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0119 -> B:30:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.e07.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e07(boolean z, C0585pr c0585pr, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6987p = z;
        this.f6990s = c0585pr;
    }
}
