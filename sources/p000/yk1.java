package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yk1 implements ku7, vf5 {

    /* JADX INFO: renamed from: i */
    public final ku7 f41979i;

    /* JADX INFO: renamed from: j */
    public final vf5 f41980j;

    /* JADX INFO: renamed from: k */
    public qo1 f41981k;

    /* JADX INFO: renamed from: l */
    public Throwable f41982l;

    /* JADX INFO: renamed from: m */
    public final xk1 f41983m;

    public yk1(ku7 ku7Var) {
        xf5 xf5Var = new xf5();
        ku7Var.getClass();
        this.f41979i = ku7Var;
        this.f41980j = xf5Var;
        this.f41983m = new xk1(this);
    }

    @Override // p000.ku7
    /* JADX INFO: renamed from: M */
    public final boolean mo2193M() {
        return this.f41979i.mo2193M();
    }

    @Override // p000.ku7
    /* JADX INFO: renamed from: W */
    public final qu7 mo2194W(String str) {
        str.getClass();
        xk1 xk1Var = this.f41983m;
        if (xk1Var == null) {
            return this.f41979i.mo2194W(str);
        }
        Object objM3681c = xk1Var.m3681c(str);
        objM3681c.getClass();
        return new wk1((qu7) objM3681c);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        xk1 xk1Var = this.f41983m;
        if (xk1Var != null) {
            xk1Var.m3684f(-1);
        }
        this.f41979i.close();
    }

    @Override // p000.vf5
    /* JADX INFO: renamed from: f */
    public final Object mo11012f(nn1 nn1Var) {
        return this.f41980j.mo11012f(nn1Var);
    }

    @Override // p000.vf5
    /* JADX INFO: renamed from: g */
    public final void mo11013g(Object obj) {
        this.f41980j.mo11013g(null);
    }

    /* JADX INFO: renamed from: i */
    public final void m12658i(StringBuilder sb) {
        int i;
        if (this.f41981k == null && this.f41982l == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            qo1 qo1Var = this.f41981k;
            if (qo1Var != null) {
                sb.append("\t\tCoroutine: " + qo1Var);
                sb.append('\n');
            }
            Throwable th = this.f41982l;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = xb1.m12053d0(nl8.m7658t0(kf2.m6217B(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.f41983m != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            xk1 xk1Var = this.f41983m;
            synchronized (xk1Var.f10065c) {
                i = xk1Var.f10066d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    public final String toString() {
        return this.f41979i.toString();
    }
}
