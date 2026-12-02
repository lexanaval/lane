package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ly8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20584m;

    /* JADX INFO: renamed from: n */
    public boolean f20585n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f20586o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ly8(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20584m = b;
        this.f20586o = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20584m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((ly8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((ly8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                ((ly8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 3:
                ((ly8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            default:
                return ((ly8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20584m;
        Object obj2 = this.f20586o;
        switch (b) {
            case 0:
                return new ly8((my8) obj2, nn1Var, (byte) 0);
            case 1:
                return new ly8((C0934z5) obj2, nn1Var, (byte) 1);
            case 2:
                return new ly8((r39) obj2, nn1Var, (byte) 2);
            case 3:
                return new ly8((hy5) obj2, nn1Var, (byte) 3);
            default:
                return new ly8((mg4) obj2, nn1Var, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0048 -> B:22:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x002e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ly8.mo7w(java.lang.Object):java.lang.Object");
    }
}
