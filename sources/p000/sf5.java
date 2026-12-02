package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sf5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32204m;

    /* JADX INFO: renamed from: n */
    public byte f32205n;

    /* JADX INFO: renamed from: o */
    public Object f32206o;

    /* JADX INFO: renamed from: p */
    public Object f32207p;

    /* JADX INFO: renamed from: q */
    public Object f32208q;

    /* JADX INFO: renamed from: r */
    public Object f32209r;

    /* JADX INFO: renamed from: s */
    public Object f32210s;

    /* JADX INFO: renamed from: t */
    public Object f32211t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f32212u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f32213v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f32214w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32204m = b;
        this.f32207p = obj;
        this.f32206o = obj2;
        this.f32208q = obj3;
        this.f32209r = obj4;
        this.f32210s = obj5;
        this.f32211t = obj6;
        this.f32212u = obj7;
        this.f32213v = ef5Var;
        this.f32214w = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32204m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((sf5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((sf5) mo6u((nn1) obj2, (oq9) obj)).mo7w(dc9Var);
            case 2:
                return ((sf5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((sf5) mo6u((nn1) obj2, (qz6) obj)).mo7w(dc9Var);
            case 4:
                return ((sf5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((sf5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32204m;
        Object obj2 = this.f32214w;
        Object obj3 = this.f32213v;
        Object obj4 = this.f32212u;
        switch (b) {
            case 0:
                sf5 sf5Var = new sf5((nf5) obj3, (tf5) obj4, (m83) obj2, this.f32210s, nn1Var);
                sf5Var.f32209r = obj;
                return sf5Var;
            case 1:
                sf5 sf5Var2 = new sf5((j11) obj4, (qo1) obj3, (xg1) obj2, nn1Var);
                sf5Var2.f32206o = obj;
                return sf5Var2;
            case 2:
                sf5 sf5Var3 = new sf5((Map) this.f32210s, (w73) this.f32211t, (sp7) obj4, (Map) obj3, (my6) obj2, nn1Var);
                sf5Var3.f32206o = obj;
                return sf5Var3;
            case 3:
                return new sf5((id0) this.f32206o, (t07) this.f32208q, (String) this.f32209r, (qz6) this.f32210s, (h07) this.f32211t, (String) obj4, (p12) obj3, (ig9) obj2, nn1Var);
            case 4:
                return new sf5((id0) this.f32207p, (t07) this.f32206o, (p12) this.f32208q, (h07) this.f32209r, (String) this.f32210s, (ig9) this.f32211t, (ef5) obj4, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 4);
            default:
                return new sf5((pd4) this.f32207p, (va1) this.f32206o, (ef5) this.f32208q, (ef5) this.f32209r, (ef5) this.f32210s, (qe8) this.f32211t, (bz0) obj4, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 5);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0368 -> B:152:0x036c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sf5.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(j11 j11Var, qo1 qo1Var, xg1 xg1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32204m = (byte) 1;
        this.f32212u = j11Var;
        this.f32213v = qo1Var;
        this.f32214w = xg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(nf5 nf5Var, tf5 tf5Var, m83 m83Var, Object obj, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32204m = (byte) 0;
        this.f32213v = nf5Var;
        this.f32212u = tf5Var;
        this.f32214w = m83Var;
        this.f32210s = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(id0 id0Var, t07 t07Var, String str, qz6 qz6Var, h07 h07Var, String str2, p12 p12Var, ig9 ig9Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32204m = (byte) 3;
        this.f32206o = id0Var;
        this.f32208q = t07Var;
        this.f32209r = str;
        this.f32210s = qz6Var;
        this.f32211t = h07Var;
        this.f32212u = str2;
        this.f32213v = p12Var;
        this.f32214w = ig9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(Map map, w73 w73Var, sp7 sp7Var, Map map2, my6 my6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32204m = (byte) 2;
        this.f32210s = map;
        this.f32211t = w73Var;
        this.f32212u = sp7Var;
        this.f32213v = map2;
        this.f32214w = my6Var;
    }
}
