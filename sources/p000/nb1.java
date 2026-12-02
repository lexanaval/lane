package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb1 {

    /* JADX INFO: renamed from: i */
    public int f23494i;

    /* JADX INFO: renamed from: j */
    public Object f23495j;

    public nb1(int i) {
        this.f23494i = i;
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo6683A();

    /* JADX INFO: renamed from: B */
    public abstract long mo6684B();

    /* JADX INFO: renamed from: C */
    public abstract boolean mo6685C(int i);

    /* JADX INFO: renamed from: D */
    public final void m7462D() throws k24 {
        boolean zMo6685C;
        do {
            int iMo6713z = mo6713z();
            if (iMo6713z == 0) {
                return;
            }
            int i = this.f23494i;
            if (i >= 100) {
                throw new k24("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f23494i = i + 1;
            zMo6685C = mo6685C(iMo6713z);
            this.f23494i--;
        } while (zMo6685C);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo6693a(int i);

    /* JADX INFO: renamed from: b */
    public abstract int mo6694b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo6695c();

    /* JADX INFO: renamed from: f */
    public abstract jn9 mo1308f(jn9 jn9Var, List list);

    /* JADX INFO: renamed from: g */
    public abstract gm9 mo1309g(pm9 pm9Var, gm9 gm9Var);

    /* JADX INFO: renamed from: h */
    public abstract void mo6696h(int i);

    /* JADX INFO: renamed from: j */
    public abstract int mo6697j(int i);

    /* JADX INFO: renamed from: k */
    public abstract boolean mo6698k();

    /* JADX INFO: renamed from: l */
    public abstract i41 mo6699l();

    /* JADX INFO: renamed from: m */
    public abstract double mo6700m();

    /* JADX INFO: renamed from: n */
    public abstract int mo6701n();

    /* JADX INFO: renamed from: o */
    public abstract int mo6702o();

    /* JADX INFO: renamed from: p */
    public abstract long mo6703p();

    /* JADX INFO: renamed from: q */
    public abstract float mo6704q();

    /* JADX INFO: renamed from: r */
    public abstract int mo6705r();

    /* JADX INFO: renamed from: s */
    public abstract long mo6706s();

    /* JADX INFO: renamed from: t */
    public abstract int mo6707t();

    /* JADX INFO: renamed from: u */
    public abstract long mo6708u();

    /* JADX INFO: renamed from: v */
    public abstract int mo6709v();

    /* JADX INFO: renamed from: w */
    public abstract long mo6710w();

    /* JADX INFO: renamed from: x */
    public abstract String mo6711x();

    /* JADX INFO: renamed from: y */
    public abstract String mo6712y();

    /* JADX INFO: renamed from: z */
    public abstract int mo6713z();

    public nb1() {
    }

    /* JADX INFO: renamed from: d */
    public void mo7463d(pm9 pm9Var) {
    }

    /* JADX INFO: renamed from: e */
    public void mo7464e(pm9 pm9Var) {
    }
}
