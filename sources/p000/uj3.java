package p000;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uj3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35765m = 0;

    /* JADX INFO: renamed from: n */
    public int f35766n;

    /* JADX INFO: renamed from: o */
    public byte f35767o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f35768p;

    /* JADX INFO: renamed from: q */
    public Object f35769q;

    /* JADX INFO: renamed from: r */
    public Object f35770r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f35771s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f35772t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Serializable f35773u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f35774v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f35775w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Object f35776x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj3(Context context, String str, ff7 ff7Var, e42 e42Var, ce4 ce4Var, ArrayList arrayList, int i, x47 x47Var, bl9 bl9Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35770r = context;
        this.f35768p = str;
        this.f35771s = ff7Var;
        this.f35772t = e42Var;
        this.f35773u = ce4Var;
        this.f35774v = arrayList;
        this.f35766n = i;
        this.f35775w = x47Var;
        this.f35776x = bl9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35765m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((uj3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((uj3) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35765m;
        Object obj2 = this.f35776x;
        Object obj3 = this.f35775w;
        Object obj4 = this.f35774v;
        Serializable serializable = this.f35773u;
        Object obj5 = this.f35772t;
        switch (b) {
            case 0:
                return new uj3((Context) this.f35770r, this.f35768p, (ff7) this.f35771s, (e42) obj5, (ce4) serializable, (ArrayList) obj4, this.f35766n, (x47) obj3, (bl9) obj2, nn1Var);
            default:
                uj3 uj3Var = new uj3((ck7) obj5, (ck7) serializable, (bm3) obj4, (C0663ru) obj3, this.f35768p, (ak7) obj2, nn1Var);
                uj3Var.f35771s = obj;
                return uj3Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x021a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0235  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x022b -> B:94:0x022d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uj3.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj3(ck7 ck7Var, ck7 ck7Var2, bm3 bm3Var, C0663ru c0663ru, String str, ak7 ak7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35772t = ck7Var;
        this.f35773u = ck7Var2;
        this.f35774v = bm3Var;
        this.f35775w = c0663ru;
        this.f35768p = str;
        this.f35776x = ak7Var;
    }
}
