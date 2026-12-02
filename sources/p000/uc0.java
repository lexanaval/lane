package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uc0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35405m;

    /* JADX INFO: renamed from: n */
    public byte f35406n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f35407o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uc0(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35405m = b;
        this.f35407o = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f35405m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                long j = ((nq5) obj).f24231a;
                return new uc0((pv8) this.f35407o, (nn1) obj2, (byte) 1).mo7w(dc9Var);
            case 2:
                return ((uc0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 3:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((uc0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35405m;
        Object obj2 = this.f35407o;
        switch (b) {
            case 0:
                return new uc0((id0) obj2, nn1Var, (byte) 0);
            case 1:
                return new uc0((pv8) obj2, nn1Var, (byte) 1);
            case 2:
                return new uc0((p12) obj2, nn1Var, (byte) 2);
            case 3:
                return new uc0((t62) obj2, nn1Var, (byte) 3);
            case 4:
                return new uc0((c82) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new uc0((u73) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new uc0((lv4) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new uc0((d01) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new uc0((ji6) obj2, nn1Var, (byte) 8);
            case 9:
                return new uc0((gc7) obj2, nn1Var, (byte) 9);
            default:
                return new uc0((fp8) obj2, nn1Var, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x00ec -> B:63:0x00de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0109 -> B:72:0x010c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:248:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uc0.mo7w(java.lang.Object):java.lang.Object");
    }
}
