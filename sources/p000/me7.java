package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class me7 implements n31 {

    /* JADX INFO: renamed from: b */
    public final kz3 f22120b;

    /* JADX INFO: renamed from: c */
    public bb1 f22121c;

    /* JADX INFO: renamed from: d */
    public final t01 f22122d = new t01();

    /* JADX INFO: renamed from: e */
    public final r34 f22123e;

    /* JADX INFO: renamed from: f */
    public final qo1 f22124f;

    public me7(kz3 kz3Var, qo1 qo1Var) {
        this.f22120b = kz3Var;
        r34 r34Var = new r34((p34) qo1Var.mo89O(ko3.f18367w));
        this.f22123e = r34Var;
        this.f22124f = qo1Var.mo88J(r34Var).mo88J(new vo1("RawSourceChannel"));
        r34Var.mo900l(true, true, new j17(this, (byte) 7));
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: a */
    public final void mo1156a(Throwable th) throws IOException {
        if (this.f22121c == null) {
            CancellationException cancellationExceptionM2807a = null;
            if (th != null) {
                cancellationExceptionM2807a = th instanceof CancellationException ? (CancellationException) th : null;
                if (cancellationExceptionM2807a == null) {
                    String message = th.getMessage();
                    if (message == null) {
                        message = "Channel was cancelled";
                    }
                    cancellationExceptionM2807a = e72.m2807a(message, th);
                }
            }
            this.f22123e.mo895i(cancellationExceptionM2807a);
            if (this.f22121c != null) {
                return;
            }
            this.f22121c = new bb1(cancellationExceptionM2807a);
            this.f22120b.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n31
    /* JADX INFO: renamed from: b */
    public final Throwable mo1157b() {
        Throwable th;
        bb1 bb1Var = this.f22121c;
        if (bb1Var == null || (th = bb1Var.f2403a) == 0) {
            return null;
        }
        if (th instanceof un1) {
            return ((un1) th).mo7678a();
        }
        return th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), th) : new eb1(th);
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: f */
    public final t01 mo1158f() {
        return this.f22122d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.n31
    /* JADX INFO: renamed from: g */
    public final Object mo1159g(int i, nn1 nn1Var) throws Throwable {
        le7 le7Var;
        if (nn1Var instanceof le7) {
            le7Var = (le7) nn1Var;
            int i2 = le7Var.f19651o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                le7Var.f19651o = i2 - Integer.MIN_VALUE;
            } else {
                le7Var = new le7(this, nn1Var);
            }
        } else {
            le7Var = new le7(this, nn1Var);
        }
        Object obj = le7Var.f19649m;
        int i3 = le7Var.f19651o;
        nn1 nn1Var2 = null;
        t01 t01Var = this.f22122d;
        if (i3 == 0) {
            yy4.m12769w(obj);
            if (this.f22121c != null) {
                Throwable thMo1157b = mo1157b();
                if (thMo1157b == null) {
                    return Boolean.valueOf(t01Var.f33168k >= ((long) i));
                }
                throw thMo1157b;
            }
            lg4 lg4Var = new lg4(this, i, nn1Var2, (byte) 2);
            le7Var.f19648l = i;
            le7Var.f19651o = 1;
            Object objM2782O = e65.m2782O(this.f22124f, lg4Var, le7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = le7Var.f19648l;
            yy4.m12769w(obj);
        }
        return Boolean.valueOf(t01Var.f33168k >= ((long) i));
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: h */
    public final boolean mo1160h() {
        return this.f22121c != null && this.f22122d.mo287r();
    }
}
