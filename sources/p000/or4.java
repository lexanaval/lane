package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public bk7 f26120m;

    /* JADX INFO: renamed from: n */
    public byte f26121n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ v80 f26122o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ List f26123p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f26124q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ y80 f26125r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f26126s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f26127t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ jg8 f26128u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or4(v80 v80Var, List list, boolean z, y80 y80Var, boolean z2, boolean z3, jg8 jg8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f26122o = v80Var;
        this.f26123p = list;
        this.f26124q = z;
        this.f26125r = y80Var;
        this.f26126s = z2;
        this.f26127t = z3;
        this.f26128u = jg8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((or4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new or4(this.f26122o, this.f26123p, this.f26124q, this.f26125r, this.f26126s, this.f26127t, this.f26128u, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b3 A[PHI: r3 r11
  0x00b3: PHI (r3v6 bk7) = (r3v7 bk7), (r3v8 bk7) binds: [B:29:0x00b1, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r11v4 java.lang.Object) = (r11v12 java.lang.Object), (r11v0 java.lang.Object) binds: [B:29:0x00b1, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b9 -> B:22:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00bf -> B:22:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00cb -> B:22:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.or4.mo7w(java.lang.Object):java.lang.Object");
    }
}
