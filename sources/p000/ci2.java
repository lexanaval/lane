package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 {

    /* JADX INFO: renamed from: g */
    public static final byte f4332g;

    /* JADX INFO: renamed from: a */
    public final jj2 f4333a;

    /* JADX INFO: renamed from: b */
    public final b0a f4334b;

    /* JADX INFO: renamed from: c */
    public final long f4335c;

    /* JADX INFO: renamed from: d */
    public final long f4336d;

    /* JADX INFO: renamed from: e */
    public final g05 f4337e;

    /* JADX INFO: renamed from: f */
    public final List f4338f;

    static {
        int i = jj2.f16291r;
        f4332g = (byte) 8;
    }

    public ci2(jj2 jj2Var) {
        lf1 lf1Var = new lf1(new qf2(jj2Var, xn2.f40641i));
        this.f4333a = jj2Var;
        LinkedHashSet linkedHashSet = jj2Var.f16306o;
        b0a b0aVar = new b0a(linkedHashSet, jj2Var.f16307p.size());
        this.f4334b = b0aVar;
        long jM804k = (long) b0aVar.m804k(lf1Var.f19666d);
        this.f4335c = jM804k;
        long j = jM804k - 5000;
        this.f4336d = j < 0 ? 0L : j;
        g05 g05Var = new g05();
        g05Var.put("Intro", 0L);
        if (linkedHashSet.contains(mf2.f22137j)) {
            g05Var.put("Album", Long.valueOf(m1745a(19000.0f) - 2000));
        }
        if (linkedHashSet.contains(mf2.f22138k)) {
            g05Var.put("Tracks", Long.valueOf(m1745a(30000.0f)));
        }
        ArrayList arrayList = lf1Var.f19665c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uf2 uf2Var = (uf2) obj;
            lf2 lf2Var = uf2Var.f35594a;
            float f = uf2Var.f35595b;
            int iOrdinal = lf2Var.ordinal();
            if (iOrdinal == 0) {
                g05Var.put("Artist", Long.valueOf(m1745a(f) + 100));
            } else if (iOrdinal == 1) {
                g05Var.put("Months", Long.valueOf(m1745a(f)));
            } else if (iOrdinal == 3) {
                g05Var.put("Memory", Long.valueOf(m1745a(f) - 900));
            }
        }
        g05 g05VarM3887c = g05Var.m3887c();
        this.f4337e = g05VarM3887c;
        this.f4338f = xb1.m12040T0(g05VarM3887c.keySet());
    }

    /* JADX INFO: renamed from: a */
    public final long m1745a(float f) {
        return nv4.m7754m((long) this.f4334b.m804k(f), 0L, this.f4335c);
    }
}
