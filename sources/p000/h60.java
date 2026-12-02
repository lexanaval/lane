package p000;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12223m = 3;

    /* JADX INFO: renamed from: n */
    public boolean f12224n;

    /* JADX INFO: renamed from: o */
    public Object f12225o;

    /* JADX INFO: renamed from: p */
    public Object f12226p;

    /* JADX INFO: renamed from: q */
    public Object f12227q;

    /* JADX INFO: renamed from: r */
    public Object f12228r;

    /* JADX INFO: renamed from: s */
    public Object f12229s;

    /* JADX INFO: renamed from: t */
    public Object f12230t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f12231u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f12232v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(ef5 ef5Var, yi4 yi4Var, yi4 yi4Var2, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, e53 e53Var, ef5 ef5Var5, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12230t = ef5Var;
        this.f12225o = yi4Var;
        this.f12226p = yi4Var2;
        this.f12231u = ef5Var2;
        this.f12232v = ef5Var3;
        this.f12227q = ef5Var4;
        this.f12228r = e53Var;
        this.f12229s = ef5Var5;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12223m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((h60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((h60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((h60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((h60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((h60) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
            default:
                return ((h60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12223m;
        Object obj2 = this.f12232v;
        Object obj3 = this.f12231u;
        switch (b) {
            case 0:
                return new h60((v78) this.f12225o, (fb4) this.f12226p, this.f12227q, (y73) this.f12228r, (ef5) this.f12230t, (y73) this.f12229s, (ef5) obj3, (ef5) obj2, nn1Var);
            case 1:
                return new h60((List) obj3, (oa1) obj2, nn1Var);
            case 2:
                return new h60((m83) this.f12225o, (String) this.f12226p, (qe8) this.f12227q, (kz2) this.f12228r, (w73) this.f12229s, (w73) obj2, (ef5) this.f12230t, (ef5) obj3, nn1Var);
            case 3:
                return new h60((ef5) this.f12230t, (yi4) this.f12225o, (yi4) this.f12226p, (ef5) obj3, (ef5) obj2, (ef5) this.f12227q, (e53) this.f12228r, (ef5) this.f12229s, nn1Var);
            case 4:
                h60 h60Var = new h60((List) this.f12226p, (bl9) this.f12228r, (Context) this.f12229s, (ff7) this.f12230t, (e42) obj3, (ce4) obj2, nn1Var);
                h60Var.f12227q = obj;
                return h60Var;
            default:
                return new h60((xi5) this.f12226p, (id0) this.f12227q, (uz4) this.f12228r, (ae6) this.f12229s, (ef5) this.f12230t, (ef5) obj3, (ef5) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:114:0x0309  */
    /* JADX WARN: Code duplicated, block: B:116:0x0331  */
    /* JADX WARN: Code duplicated, block: B:119:0x033e A[Catch: all -> 0x0386, TryCatch #3 {all -> 0x0386, blocks: (B:117:0x0332, B:119:0x033e, B:124:0x0361, B:126:0x036c, B:120:0x0345, B:122:0x0351), top: B:187:0x0332 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0345 A[Catch: all -> 0x0386, TryCatch #3 {all -> 0x0386, blocks: (B:117:0x0332, B:119:0x033e, B:124:0x0361, B:126:0x036c, B:120:0x0345, B:122:0x0351), top: B:187:0x0332 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0351 A[Catch: all -> 0x0386, TryCatch #3 {all -> 0x0386, blocks: (B:117:0x0332, B:119:0x033e, B:124:0x0361, B:126:0x036c, B:120:0x0345, B:122:0x0351), top: B:187:0x0332 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0360  */
    /* JADX WARN: Code duplicated, block: B:126:0x036c A[Catch: all -> 0x0386, TRY_LEAVE, TryCatch #3 {all -> 0x0386, blocks: (B:117:0x0332, B:119:0x033e, B:124:0x0361, B:126:0x036c, B:120:0x0345, B:122:0x0351), top: B:187:0x0332 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0381  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0331 -> B:187:0x0332). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.h60.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(m83 m83Var, String str, qe8 qe8Var, kz2 kz2Var, w73 w73Var, w73 w73Var2, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12225o = m83Var;
        this.f12226p = str;
        this.f12227q = qe8Var;
        this.f12228r = kz2Var;
        this.f12229s = w73Var;
        this.f12232v = w73Var2;
        this.f12230t = ef5Var;
        this.f12231u = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(xi5 xi5Var, id0 id0Var, uz4 uz4Var, ae6 ae6Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12226p = xi5Var;
        this.f12227q = id0Var;
        this.f12228r = uz4Var;
        this.f12229s = ae6Var;
        this.f12230t = ef5Var;
        this.f12231u = ef5Var2;
        this.f12232v = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(v78 v78Var, fb4 fb4Var, Object obj, y73 y73Var, ef5 ef5Var, y73 y73Var2, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12225o = v78Var;
        this.f12226p = fb4Var;
        this.f12227q = obj;
        this.f12228r = y73Var;
        this.f12230t = ef5Var;
        this.f12229s = y73Var2;
        this.f12231u = ef5Var2;
        this.f12232v = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(List list, oa1 oa1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12231u = list;
        this.f12232v = oa1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(List list, bl9 bl9Var, Context context, ff7 ff7Var, e42 e42Var, ce4 ce4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12226p = list;
        this.f12228r = bl9Var;
        this.f12229s = context;
        this.f12230t = ff7Var;
        this.f12231u = e42Var;
        this.f12232v = ce4Var;
    }
}
