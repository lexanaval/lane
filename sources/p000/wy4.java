package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wy4 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y79 f39446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y79 f39447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f39448c;

    public wy4(y79 y79Var, y79 y79Var2, int i) {
        this.f39446a = y79Var;
        this.f39447b = y79Var2;
        this.f39448c = i;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        Object next;
        Object next2;
        list.getClass();
        long jM7596a = nl1.m7596a(j, 0, 0, 0, 0, 11);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (C0860x5.m11872z((o15) next) != c76.f3815i);
        o15 o15Var = (o15) next;
        final l36 l36VarMo30s = o15Var != null ? o15Var.mo30s(jM7596a) : null;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (C0860x5.m11872z((o15) next2) != c76.f3816j);
        o15 o15Var2 = (o15) next2;
        final l36 l36VarMo30s2 = o15Var2 != null ? o15Var2.mo30s(jM7596a) : null;
        float fM7751j = nv4.m7751j(((Number) this.f39446a.f41490r.getValue()).floatValue(), 0.0f, 1.0f);
        final float fM7751j2 = nv4.m7751j(((Number) this.f39447b.f41490r.getValue()).floatValue(), 0.0f, 1.0f);
        int i = this.f39448c;
        final int i2 = l36VarMo30s2 != null ? l36VarMo30s2.f19044j : i;
        final float f = ((i2 - i) * fM7751j2) + i;
        final float f2 = (l36VarMo30s != null ? l36VarMo30s.f19044j : 0) * fM7751j;
        final int iM8076f = ol1.m8076f(j15.m5435C(f + f2), j);
        int iM8077g = ol1.m8077g(Math.max(l36VarMo30s != null ? l36VarMo30s.f19043i : 0, l36VarMo30s2 != null ? l36VarMo30s2.f19043i : 0), j);
        final y79 y79Var = this.f39446a;
        final y79 y79Var2 = this.f39447b;
        return u15Var.mo7507T(iM8077g, iM8076f, xn2.f40641i, new y73() { // from class: vy4
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                l36 l36Var = l36VarMo30s;
                int i3 = iM8076f;
                if (l36Var != null) {
                    k36.m5999k(k36Var, l36Var, 0, j15.m5435C((i3 - f) - f2), new pk4(y79Var, (byte) 3), 4);
                }
                l36 l36Var2 = l36VarMo30s2;
                if (l36Var2 != null) {
                    k36.m5999k(k36Var, l36Var2, 0, j15.m5435C(i3 - (i2 * fM7751j2)), new pk4(y79Var2, (byte) 4), 4);
                }
                return dc9.f5870a;
            }
        });
    }
}
