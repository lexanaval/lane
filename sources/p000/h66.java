package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h66 implements li9 {

    /* JADX INFO: renamed from: i */
    public long f12246i;

    /* JADX INFO: renamed from: j */
    public long f12247j;

    /* JADX INFO: renamed from: k */
    public final Object f12248k;

    /* JADX INFO: renamed from: l */
    public final Object f12249l;

    public h66(hv4 hv4Var, long j) {
        this.f12249l = hv4Var;
        this.f12248k = new LinkedHashMap(0, 0.75f, true);
        this.f12246i = j;
        if (j > 0) {
            return;
        }
        fr2.m3618q("maxSize <= 0");
        throw null;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: a */
    public final boolean mo1727a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m4388b(Object obj, Object obj2, of7 of7Var) {
        of7 of7Var2 = (of7) obj2;
        ((tf1) ((hv4) this.f12249l).f13376b).m10294y((x85) obj, of7Var2.f25320a, of7Var2.f25321b, of7Var2.f25322c);
    }

    /* JADX INFO: renamed from: c */
    public final long m4389c() {
        long j = this.f12247j;
        if (j != -1) {
            return j;
        }
        long jM4392g = 0;
        for (Map.Entry entry : ((LinkedHashMap) this.f12248k).entrySet()) {
            jM4392g += m4392g(entry.getKey(), entry.getValue());
        }
        this.f12247j = jM4392g;
        return jM4392g;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: d */
    public final long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public final long m4390e(long j) {
        long j2 = j + this.f12247j;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.f12246i;
        long j4 = j2 / j3;
        return (((an7) this.f12249l) == an7.f1112i || j4 % 2 == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0476mt m4391f(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        long j2 = this.f12247j;
        long j3 = j + j2;
        long j4 = this.f12246i;
        return j3 > j4 ? ((ni9) this.f12248k).mo1729h(j4 - j2, abstractC0476mt, abstractC0476mt3, abstractC0476mt2) : abstractC0476mt2;
    }

    /* JADX INFO: renamed from: g */
    public final long m4392g(Object obj, Object obj2) throws Exception {
        try {
            long j = ((of7) obj2).f25322c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.f12247j = -1L;
            throw e;
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((ni9) this.f12248k).mo1729h(m4390e(j), abstractC0476mt, abstractC0476mt2, m4391f(j, abstractC0476mt, abstractC0476mt3, abstractC0476mt2));
    }

    /* JADX INFO: renamed from: i */
    public final void m4393i(long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f12248k;
        while (m4389c() > j) {
            if (linkedHashMap.isEmpty()) {
                if (m4389c() != 0) {
                    fr2.m3619r("sizeOf() is returning inconsistent values");
                    return;
                }
                return;
            } else {
                Map.Entry entry = (Map.Entry) xb1.m12057h0(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.f12247j = m4389c() - m4392g(key, value);
                m4388b(key, value, null);
            }
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((ni9) this.f12248k).mo1730u(m4390e(j), abstractC0476mt, abstractC0476mt2, m4391f(j, abstractC0476mt, abstractC0476mt3, abstractC0476mt2));
    }

    public h66(long j, String str, long j2) {
        str.getClass();
        this.f12248k = str;
        this.f12246i = j;
        this.f12247j = j2;
        this.f12249l = a25.m51e(Boolean.FALSE);
    }

    public h66(ni9 ni9Var, an7 an7Var, long j) {
        this.f12248k = ni9Var;
        this.f12249l = an7Var;
        this.f12246i = ((long) (ni9Var.mo7584t() + ni9Var.mo7583r())) * 1000000;
        this.f12247j = j * 1000000;
    }
}
