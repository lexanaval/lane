package p000;

import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ly6 {

    /* JADX INFO: renamed from: a */
    public final zo1 f20557a;

    /* JADX INFO: renamed from: b */
    public final se7 f20558b;

    /* JADX INFO: renamed from: c */
    public final kz6 f20559c;

    /* JADX INFO: renamed from: d */
    public final w52 f20560d;

    /* JADX INFO: renamed from: e */
    public final mg8 f20561e;

    /* JADX INFO: renamed from: f */
    public final se7 f20562f;

    /* JADX INFO: renamed from: g */
    public t07 f20563g;

    /* JADX INFO: renamed from: h */
    public boolean f20564h;

    /* JADX INFO: renamed from: i */
    public long f20565i;

    /* JADX INFO: renamed from: j */
    public xf8 f20566j;

    /* JADX INFO: renamed from: k */
    public xf8 f20567k;

    /* JADX INFO: renamed from: l */
    public boolean f20568l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashSet f20569m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashSet f20570n;

    public ly6(zo1 zo1Var, se7 se7Var, kz6 kz6Var, w52 w52Var) {
        this.f20557a = zo1Var;
        this.f20558b = se7Var;
        this.f20559c = kz6Var;
        this.f20560d = w52Var;
        mg8 mg8VarM51e = a25.m51e(new lz6());
        this.f20561e = mg8VarM51e;
        this.f20562f = ni0.m7572t(mg8VarM51e);
        this.f20563g = (t07) se7Var.f32186i.getValue();
        this.f20569m = new LinkedHashSet();
        this.f20570n = new LinkedHashSet();
        e65.m2776G(zo1Var, null, null, new w05(this, null, (byte) 9), 3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7018a(long j, t07 t07Var) {
        return this.f20565i == j && z14.m12812k(this.f20558b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m7019b() {
        String str;
        mg8 mg8Var = this.f20561e;
        lz6 lz6Var = (lz6) mg8Var.getValue();
        if (lz6Var.f20606c) {
            return;
        }
        if (lz6Var.f20605b) {
            mg8Var.m7181m(null, lz6.m7030a(lz6Var, null, false, false, null, null, null, 61));
            return;
        }
        iy6 iy6Var = lz6Var.f20604a;
        if (iy6Var != null && (str = iy6Var.f15372a) != null) {
            this.f20569m.add(str);
        }
        mg8Var.m7181m(null, new lz6());
    }

    /* JADX INFO: renamed from: c */
    public final void m7020c() {
        t07 t07Var = (t07) this.f20558b.f32186i.getValue();
        if (t07Var == null || !this.f20564h) {
            return;
        }
        xf8 xf8Var = this.f20566j;
        if (xf8Var != null && xf8Var.mo892g()) {
            this.f20568l = true;
        } else {
            this.f20566j = e65.m2776G(this.f20557a, null, null, new C0082c5((Object) this, (Object) t07Var, this.f20565i, (nn1) null, (byte) 22), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m7021d(y73 y73Var, pn1 pn1Var) {
        ky6 ky6Var;
        if (pn1Var instanceof ky6) {
            ky6Var = (ky6) pn1Var;
            int i = ky6Var.f18837n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky6Var.f18837n = i - Integer.MIN_VALUE;
            } else {
                ky6Var = new ky6(this, pn1Var);
            }
        } else {
            ky6Var = new ky6(this, pn1Var);
        }
        Object objMo37c = ky6Var.f18835l;
        int i2 = ky6Var.f18837n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                ky6Var.f18837n = 1;
                objMo37c = y73Var.mo37c(ky6Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo37c);
            }
            return (qq7) objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new nq7(qk5.f28926i);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7022e(boolean z) {
        if (this.f20564h == z) {
            return;
        }
        this.f20564h = z;
        if (z) {
            this.f20569m.clear();
            m7020c();
            return;
        }
        xf8 xf8Var = this.f20566j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f20566j = null;
        this.f20568l = false;
    }
}
