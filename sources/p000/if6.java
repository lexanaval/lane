package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class if6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f14481m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ pe6 f14482n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f14483o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ yi4 f14484p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f14485q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f14486r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f14487s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f14488t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f14489u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ jg8 f14490v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f14491w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f14492x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ef5 f14493y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ef5 f14494z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if6(pe6 pe6Var, int i, yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, jg8 jg8Var, ef5 ef5Var6, ef5 ef5Var7, ef5 ef5Var8, ef5 ef5Var9, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14482n = pe6Var;
        this.f14483o = i;
        this.f14484p = yi4Var;
        this.f14485q = ef5Var;
        this.f14486r = ef5Var2;
        this.f14487s = ef5Var3;
        this.f14488t = ef5Var4;
        this.f14489u = ef5Var5;
        this.f14490v = jg8Var;
        this.f14491w = ef5Var6;
        this.f14492x = ef5Var7;
        this.f14493y = ef5Var8;
        this.f14494z = ef5Var9;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((if6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new if6(this.f14482n, this.f14483o, this.f14484p, this.f14485q, this.f14486r, this.f14487s, this.f14488t, this.f14489u, this.f14490v, this.f14491w, this.f14492x, this.f14493y, this.f14494z, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i;
        boolean z;
        int i2;
        boolean z2 = this.f14481m;
        ef5 ef5Var = this.f14486r;
        dc9 dc9Var = dc9.f5870a;
        boolean z3 = true;
        try {
            if (!z2) {
                yy4.m12769w(obj);
                if (!((Boolean) this.f14487s.getValue()).booleanValue()) {
                    pe6 pe6Var = this.f14482n;
                    boolean z4 = pe6Var.f27197b;
                    ArrayList arrayList = pe6Var.f27196a;
                    if (z4 && (i = this.f14483o) >= 0) {
                        ef5 ef5Var2 = this.f14488t;
                        boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
                        yi4 yi4Var = this.f14484p;
                        jg8 jg8Var = this.f14490v;
                        if (zBooleanValue) {
                            ue6 ue6Var = (ue6) xb1.m12061l0(((Number) jg8Var.getValue()).intValue(), arrayList);
                            Long l = ue6Var != null ? ue6Var.f35563b : null;
                            ue6 ue6Var2 = (ue6) xb1.m12061l0(((Number) jg8Var.getValue()).intValue() - 1, arrayList);
                            Long l2 = ue6Var2 != null ? ue6Var2.f35563b : null;
                            Long l3 = (Long) this.f14485q.getValue();
                            boolean zBooleanValue2 = ((Boolean) this.f14491w.getValue()).booleanValue();
                            ef5 ef5Var3 = this.f14493y;
                            ef5 ef5Var4 = this.f14492x;
                            if (!zBooleanValue2 || ((Boolean) ef5Var4.getValue()).booleanValue() || ((Number) jg8Var.getValue()).intValue() != ((Number) ef5Var3.getValue()).intValue() + 1 || l == null || l3 == null) {
                                z = false;
                            } else {
                                long jLongValue = l.longValue();
                                long jLongValue2 = l.longValue() + 300;
                                long jLongValue3 = l3.longValue();
                                if (jLongValue > jLongValue3 || jLongValue3 > jLongValue2) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            }
                            Long l4 = (!z || l == 0 || l2 == null) ? null : new Long(l.longValue() - l2.longValue());
                            ef5Var4.setValue(Boolean.FALSE);
                            ef5Var3.setValue(Integer.valueOf(((Number) jg8Var.getValue()).intValue()));
                            ef5 ef5Var5 = this.f14494z;
                            boolean z5 = !((Boolean) ef5Var5.getValue()).booleanValue() || Math.abs(yi4Var.m12644h() - i) > 6;
                            ef5Var5.setValue(Boolean.TRUE);
                            v26 v26Var = new v26(ef5Var, (byte) 6);
                            this.f14481m = true;
                            Object objM9525x = s05.m9525x(yi4Var, this.f14483o, l4, z, z5, v26Var, this);
                            ap1 ap1Var = ap1.f1423i;
                            if (objM9525x == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            ri4 ri4VarM12646j = yi4Var.m12646j();
                            List list = ri4VarM12646j.f30566l;
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    si4 si4Var = (si4) it.next();
                                    if (si4Var.f32344a == i && (i2 = si4Var.f32358o) < ri4VarM12646j.f30568n && i2 + si4Var.f32359p > ri4VarM12646j.f30567m) {
                                        break;
                                    }
                                }
                            } else {
                                z3 = false;
                                break;
                            }
                            if (((Boolean) this.f14489u.getValue()).booleanValue() && ((Number) jg8Var.getValue()).intValue() >= 0 && z3) {
                                ef5Var2.setValue(Boolean.TRUE);
                                return dc9Var;
                            }
                        }
                    }
                }
                return dc9Var;
            }
            if (!z2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            ef5Var.setValue(null);
            return dc9Var;
        } catch (Throwable th) {
            ef5Var.setValue(null);
            throw th;
        }
    }
}
