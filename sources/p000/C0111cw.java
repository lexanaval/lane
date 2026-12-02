package p000;

/* JADX INFO: renamed from: cw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0111cw extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5156m = 2;

    /* JADX INFO: renamed from: n */
    public byte f5157n;

    /* JADX INFO: renamed from: o */
    public long f5158o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f5159p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f5160q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f5161r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0111cw(x77 x77Var, long j, long j2, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5160q = x77Var;
        this.f5158o = j;
        this.f5159p = j2;
        this.f5161r = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5156m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0111cw) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5156m;
        Object obj2 = this.f5161r;
        switch (b) {
            case 0:
                C0111cw c0111cw = new C0111cw((C0147dw) obj2, this.f5159p, nn1Var);
                c0111cw.f5160q = obj;
                return c0111cw;
            case 1:
                return new C0111cw((x77) this.f5160q, this.f5158o, this.f5159p, (String) obj2, nn1Var);
            default:
                return new C0111cw((b45) this.f5160q, (c39) obj2, this.f5158o, this.f5159p, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0413  */
    /* JADX WARN: Code duplicated, block: B:113:0x042a  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0426 -> B:115:0x0438). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0436 -> B:115:0x0438). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r58) {
        /*
            Method dump skipped, instruction units count: 1094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0111cw.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0111cw(b45 b45Var, c39 c39Var, long j, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5160q = b45Var;
        this.f5161r = c39Var;
        this.f5158o = j;
        this.f5159p = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0111cw(C0147dw c0147dw, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5161r = c0147dw;
        this.f5159p = j;
    }
}
