package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class si8 extends rn7 {

    /* JADX INFO: renamed from: b */
    public final Long f32379b;

    /* JADX INFO: renamed from: c */
    public final w73 f32380c;

    public si8(qo1 qo1Var, Long l, w73 w73Var) {
        qo1Var.getClass();
        this.f32379b = l;
        this.f32380c = w73Var;
    }

    @Override // p000.rn7
    /* JADX INFO: renamed from: a */
    public final long mo8808a() {
        Long l = this.f32379b;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // p000.rn7
    /* JADX INFO: renamed from: c */
    public final boolean mo9359c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // p000.rn7
    /* JADX INFO: renamed from: d */
    public final void mo8810d(te7 te7Var) throws IOException {
        ?? r5;
        try {
            n31 n31Var = (n31) this.f32380c.mo240b();
            n31Var.getClass();
            jz3 jz3VarM7036A = m15.m7036A(new fy0(n31Var, (byte) 0));
            Long th = null;
            try {
                Long lValueOf = Long.valueOf(te7Var.m10270j(jz3VarM7036A));
                try {
                    jz3VarM7036A.close();
                } catch (Throwable th2) {
                    th = th2;
                }
                Long l = th;
                th = lValueOf;
                r5 = l;
            } catch (Throwable th3) {
                try {
                    jz3VarM7036A.close();
                    r5 = th3;
                } catch (Throwable th4) {
                    kf2.m6228h(th3, th4);
                    r5 = th3;
                }
            }
            if (r5 != 0) {
                throw r5;
            }
            th.getClass();
        } catch (IOException e) {
            throw e;
        } catch (Throwable th5) {
            throw new qi8(th5);
        }
    }
}
