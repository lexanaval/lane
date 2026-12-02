package p000;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h43 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12138i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f12139j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f12140k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f12141l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f12142m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f12143n;

    public /* synthetic */ h43(xj7 xj7Var, xj7 xj7Var2, ii5 ii5Var, boolean z, g00 g00Var) {
        this.f12138i = (byte) 2;
        this.f12140k = xj7Var;
        this.f12141l = xj7Var2;
        this.f12142m = ii5Var;
        this.f12139j = z;
        this.f12143n = g00Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12138i;
        boolean z = this.f12139j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f12143n;
        Object obj3 = this.f12142m;
        Object obj4 = this.f12141l;
        Object obj5 = this.f12140k;
        switch (b) {
            case 0:
                List list = (List) obj5;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.m7191T(list.size(), new C0236ga(new iq2((byte) 19), list, (byte) 25), new C0791va(list, (byte) 14), new bh1(802480018, true, new p43(list, (Map) obj4, this.f12139j, (Set) obj3, (y73) obj2)));
                break;
            case 1:
                ky5 ky5Var = ((jf5) obj5).f16160k;
                ef5 ef5Var = (ef5) obj4;
                y79 y79Var = (y79) obj3;
                y79 y79Var2 = (y79) obj2;
                ar7 ar7Var = (ar7) obj;
                float fFloatValue = 0.8f;
                float fFloatValue2 = 1.0f;
                ar7Var.m572q(z ? ((Boolean) ky5Var.getValue()).booleanValue() ? 1.0f : 0.8f : ((Number) y79Var.f41490r.getValue()).floatValue());
                if (!z) {
                    fFloatValue = ((Number) y79Var.f41490r.getValue()).floatValue();
                } else if (((Boolean) ky5Var.getValue()).booleanValue()) {
                    fFloatValue = 1.0f;
                }
                ar7Var.m573r(fFloatValue);
                if (!z) {
                    fFloatValue2 = ((Number) y79Var2.f41490r.getValue()).floatValue();
                } else if (!((Boolean) ky5Var.getValue()).booleanValue()) {
                    fFloatValue2 = 0.0f;
                }
                ar7Var.m562c(fFloatValue2);
                ar7Var.m577z(((j79) ef5Var.getValue()).f15877a);
                break;
            case 2:
                bi5 bi5Var = (bi5) obj;
                bi5Var.getClass();
                ((xj7) obj5).f40405i = true;
                ((xj7) obj4).f40405i = true;
                ((ii5) obj3).m5123p(bi5Var, z, (g00) obj2);
                break;
            case 3:
                sj4 sj4Var = (sj4) obj5;
                qz2 qz2Var = (qz2) obj4;
                yu8 yu8Var = (yu8) obj3;
                wq5 wq5Var = (wq5) obj2;
                nq5 nq5Var = (nq5) obj;
                if (sj4Var.m9869b()) {
                    qe8 qe8Var = sj4Var.f32449c;
                    if (qe8Var != null) {
                        ((u32) qe8Var).m10601b();
                    }
                } else {
                    qz2.m9038a(qz2Var);
                }
                if (sj4Var.m9869b() && z) {
                    if (sj4Var.m9868a() == ee3.f7585j) {
                        yu8Var.m12724d(nq5Var);
                    } else {
                        tw8 tw8VarM9871d = sj4Var.m9871d();
                        if (tw8VarM9871d != null) {
                            long j = nq5Var.f24231a;
                            ep3 ep3Var = sj4Var.f32450d;
                            yn1 yn1Var = sj4Var.f32468v;
                            int iMo10782c = wq5Var.mo10782c(tw8VarM9871d.m10424b(j, true));
                            yn1Var.mo37c(bw8.m1360a((bw8) ep3Var.f8166j, null, qr4.m8900c(iMo10782c, iMo10782c), 5));
                            if (sj4Var.f32447a.f26185a.f32825j.length() > 0) {
                                sj4Var.f32457k.setValue(ee3.f7586k);
                            }
                        }
                    }
                }
                break;
            default:
                pv8 pv8Var = (pv8) obj4;
                long jM11316a = w28.m11316a(pv8Var.m8550o(z));
                ((bk7) obj5).f2804i = jM11316a;
                pv8Var.m8536A((ce3) obj3, jM11316a);
                ((bk7) obj2).f2804i = 0L;
                pv8Var.f27987w = -1;
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ h43(byte b, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f12138i = b;
        this.f12140k = obj;
        this.f12141l = obj2;
        this.f12139j = z;
        this.f12142m = obj3;
        this.f12143n = obj4;
    }

    public /* synthetic */ h43(boolean z, jf5 jf5Var, ef5 ef5Var, y79 y79Var, y79 y79Var2) {
        this.f12138i = (byte) 1;
        this.f12139j = z;
        this.f12140k = jf5Var;
        this.f12141l = ef5Var;
        this.f12142m = y79Var;
        this.f12143n = y79Var2;
    }
}
