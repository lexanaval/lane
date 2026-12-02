package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k47 {

    /* JADX INFO: renamed from: a */
    public final db1 f17293a;

    /* JADX INFO: renamed from: b */
    public final tz6 f17294b;

    /* JADX INFO: renamed from: c */
    public final m47 f17295c;

    /* JADX INFO: renamed from: d */
    public final g84 f17296d;

    /* JADX INFO: renamed from: e */
    public final g84 f17297e;

    /* JADX INFO: renamed from: f */
    public final mg8 f17298f;

    /* JADX INFO: renamed from: g */
    public final se7 f17299g;

    /* JADX INFO: renamed from: h */
    public j47 f17300h;

    /* JADX INFO: renamed from: i */
    public long f17301i;

    /* JADX INFO: renamed from: j */
    public xf8 f17302j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f17303k;

    public k47(db1 db1Var, tz6 tz6Var, m47 m47Var, g84 g84Var, g84 g84Var2) {
        this.f17293a = db1Var;
        this.f17294b = tz6Var;
        this.f17295c = m47Var;
        this.f17296d = g84Var;
        this.f17297e = g84Var2;
        mg8 mg8VarM51e = a25.m51e(new l47(null, null, 31));
        this.f17298f = mg8VarM51e;
        this.f17299g = ni0.m7572t(mg8VarM51e);
        this.f17303k = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6021a(j47 j47Var, long j) {
        if (!z14.m12812k(this.f17300h, j47Var) || this.f17301i != j) {
            return false;
        }
        if (z14.m12812k(m6022b(), j47Var)) {
            return true;
        }
        m6024d();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final j47 m6022b() {
        String strM5004m = this.f17296d.f10697j.m5004m();
        if (strM5004m != null) {
            return new j47(((Number) this.f17297e.mo240b()).longValue(), strM5004m);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m6023c() {
        this.f17301i++;
        xf8 xf8Var = this.f17302j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        LinkedHashMap linkedHashMap = this.f17303k;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashMap.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m6024d() {
        m6023c();
        this.f17300h = null;
        this.f17298f.m7181m(null, new l47(null, jd4.m5641b(mc4.f21425Ob, new Object[0]), 22));
    }
}
