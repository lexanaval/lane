package p000;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x42 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f39705m;

    /* JADX INFO: renamed from: n */
    public boolean f39706n;

    /* JADX INFO: renamed from: o */
    public Object f39707o;

    /* JADX INFO: renamed from: p */
    public Object f39708p;

    /* JADX INFO: renamed from: q */
    public Object f39709q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x42(boolean z, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39705m = (byte) 15;
        this.f39706n = z;
        this.f39709q = ef5Var;
        this.f39707o = ef5Var2;
        this.f39708p = ef5Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws IOException {
        byte b = this.f39705m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((x42) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((x42) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 11:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 16:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((x42) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 19:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 21:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((x42) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 25:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 26:
                return ((x42) mo6u((nn1) obj2, (r86) obj)).mo7w(dc9Var);
            case 27:
                return ((x42) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 28:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((x42) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f39705m) {
            case 0:
                return new x42((c82) this.f39707o, (y73) this.f39708p, (ef5) this.f39709q, nn1Var, (byte) 0);
            case 1:
                return new x42((dg2) this.f39709q, nn1Var, (byte) 1);
            case 2:
                x42 x42Var = new x42((g05) this.f39708p, (C0314ie) this.f39709q, nn1Var, (byte) 2);
                x42Var.f39707o = obj;
                return x42Var;
            case 3:
                x42 x42Var2 = new x42((mx2) this.f39708p, (fx2) this.f39709q, nn1Var, (byte) 3);
                x42Var2.f39707o = obj;
                return x42Var2;
            case 4:
                x42 x42Var3 = new x42((qn4) this.f39708p, (ex2) this.f39709q, nn1Var, (byte) 4);
                x42Var3.f39707o = obj;
                return x42Var3;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new x42((ee5) this.f39707o, (a14) this.f39708p, (z92) this.f39709q, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new x42((r03) this.f39707o, (C0206fh) this.f39708p, (C0356jl) this.f39709q, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new x42((ig9) this.f39707o, (id0) this.f39708p, (u73) this.f39709q, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new x42((f11) this.f39709q, nn1Var, (byte) 8);
            case 9:
                return new x42((Long) this.f39707o, (ho3) this.f39708p, (co8) this.f39709q, nn1Var, (byte) 9);
            case 10:
                x42 x42Var4 = new x42((ex2) this.f39708p, (hu3) this.f39709q, nn1Var, (byte) 10);
                x42Var4.f39707o = obj;
                return x42Var4;
            case 11:
                return new x42((yi4) this.f39707o, (pv3) this.f39708p, (w73) this.f39709q, nn1Var, (byte) 11);
            case 12:
                return new x42((List) this.f39707o, (z44) this.f39708p, (String) this.f39709q, nn1Var, (byte) 12);
            case 13:
                return new x42((ch4) this.f39707o, (k99) this.f39708p, (dd3) this.f39709q, nn1Var, (byte) 13);
            case 14:
                return new x42((sk4) this.f39707o, (ef5) this.f39708p, nn1Var);
            case 15:
                return new x42(this.f39706n, (ef5) this.f39709q, (ef5) this.f39707o, (ef5) this.f39708p, nn1Var);
            case 16:
                return new x42((uz4) this.f39707o, (kg8) this.f39708p, (r69) this.f39709q, nn1Var, (byte) 16);
            case 17:
                return new x42(this.f39707o, (ef5) this.f39709q, (ef5) this.f39708p, nn1Var, (byte) 17);
            case 18:
                x42 x42Var5 = new x42((rn5) this.f39708p, (String) this.f39709q, nn1Var, (byte) 18);
                x42Var5.f39707o = obj;
                return x42Var5;
            case 19:
                return new x42(this.f39707o, (ef5) this.f39709q, (ef5) this.f39708p, nn1Var, (byte) 19);
            case 20:
                return new x42((id0) this.f39707o, (jq5) this.f39708p, (hq5) this.f39709q, nn1Var, (byte) 20);
            case 21:
                return new x42((it5) this.f39707o, (String) this.f39708p, (byte[]) this.f39709q, nn1Var, (byte) 21);
            case 22:
                return new x42((l86) this.f39707o, (o86) this.f39708p, (u56) this.f39709q, nn1Var, (byte) 22);
            case 23:
                return new x42((pa6) this.f39709q, (y73) this.f39708p, nn1Var);
            case 24:
                x42 x42Var6 = new x42((ex2) this.f39708p, (md6) this.f39709q, nn1Var, (byte) 24);
                x42Var6.f39707o = obj;
                return x42Var6;
            case 25:
                return new x42((md6) this.f39707o, (l86) this.f39708p, (ef5) this.f39709q, nn1Var, (byte) 25);
            case 26:
                x42 x42Var7 = new x42((xq2) this.f39708p, (l86) this.f39709q, nn1Var, (byte) 26);
                x42Var7.f39707o = obj;
                return x42Var7;
            case 27:
                x42 x42Var8 = new x42((n83) this.f39708p, (s86) this.f39709q, nn1Var, (byte) 27);
                x42Var8.f39707o = obj;
                return x42Var8;
            case 28:
                return new x42((bj6) this.f39707o, (String) this.f39708p, (String) this.f39709q, nn1Var, (byte) 28);
            default:
                return new x42((ck7) this.f39708p, (bu6) this.f39709q, nn1Var, (byte) 29);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x069a */
    /* JADX WARN: Code duplicated, block: B:278:0x0663  */
    /* JADX WARN: Code duplicated, block: B:281:0x066d A[Catch: all -> 0x069a, TryCatch #4 {, blocks: (B:271:0x063e, B:279:0x0665, B:281:0x066d, B:282:0x067a, B:289:0x068a, B:276:0x0657, B:291:0x068d, B:293:0x0692, B:294:0x0693, B:275:0x0652, B:283:0x067b, B:285:0x0681), top: B:443:0x0632, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0681 A[Catch: all -> 0x0691, TRY_LEAVE, TryCatch #1 {all -> 0x0691, blocks: (B:283:0x067b, B:285:0x0681), top: B:437:0x067b, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x068d A[Catch: all -> 0x069a, TryCatch #4 {, blocks: (B:271:0x063e, B:279:0x0665, B:281:0x066d, B:282:0x067a, B:289:0x068a, B:276:0x0657, B:291:0x068d, B:293:0x0692, B:294:0x0693, B:275:0x0652, B:283:0x067b, B:285:0x0681), top: B:443:0x0632, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:437:0x067b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:285:0x0681, B:288:0x0689], limit reached: 523 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v28, types: [u71] */
    /* JADX WARN: Type inference failed for: r2v30, types: [f11] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [u71] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:277:0x0661 -> B:279:0x0665). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x42.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x42(pa6 pa6Var, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39705m = (byte) 23;
        this.f39709q = pa6Var;
        this.f39708p = y73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x42(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39705m = b;
        this.f39709q = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x42(Object obj, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39705m = b;
        this.f39707o = obj;
        this.f39709q = ef5Var;
        this.f39708p = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x42(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39705m = b;
        this.f39708p = obj;
        this.f39709q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x42(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39705m = b;
        this.f39707o = obj;
        this.f39708p = obj2;
        this.f39709q = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x42(sk4 sk4Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39705m = (byte) 14;
        this.f39707o = sk4Var;
        this.f39708p = ef5Var;
    }
}
