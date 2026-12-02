package p000;

import android.os.Trace;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nw0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24465i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f24466j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f24467k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f24468l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Serializable f24469m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f24470n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f24471o;

    public /* synthetic */ nw0(g55 g55Var, q55 q55Var, fl7 fl7Var, t25 t25Var, boolean z, c61 c61Var) {
        this.f24467k = g55Var;
        this.f24468l = q55Var;
        this.f24469m = fl7Var;
        this.f24470n = t25Var;
        this.f24466j = z;
        this.f24471o = c61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cf5 cf5VarMo1702C;
        byte b = this.f24465i;
        Object obj = this.f24471o;
        Object obj2 = this.f24470n;
        Serializable serializable = this.f24469m;
        Object obj3 = this.f24468l;
        Object obj4 = this.f24467k;
        switch (b) {
            case 0:
                lx8 lx8Var = (lx8) obj4;
                ce4 ce4Var = (ce4) obj3;
                String str = (String) serializable;
                e42 e42Var = (e42) obj2;
                j03 j03Var = (j03) obj;
                boolean z = this.f24466j;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    nd8 nd8VarM9761h = sd8.m9761h();
                    cf5 cf5Var = nd8VarM9761h instanceof cf5 ? (cf5) nd8VarM9761h : null;
                    if (cf5Var == null || (cf5VarMo1702C = cf5Var.mo1702C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        nd8 nd8VarM7469j = cf5VarMo1702C.m7469j();
                        try {
                            lx8 lx8VarM10371F = tt4.m10371F(lx8Var, ce4Var);
                            wn2 wn2Var = wn2.f38991i;
                            C0840wm c0840wm = new C0840wm(str, lx8VarM10371F, wn2Var, wn2Var, j03Var, e42Var, z);
                            c0840wm.f38951q.m4483c();
                            c0840wm.m11588b();
                            nd8.m7467q(nd8VarM7469j);
                            cf5VarMo1702C.mo1716w().mo7988j();
                            cf5VarMo1702C.mo1704c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            nd8.m7467q(nd8VarM7469j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            cf5VarMo1702C.mo1704c();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            default:
                g55 g55Var = (g55) obj4;
                q55 q55Var = (q55) obj3;
                c61 c61Var = (c61) obj;
                try {
                    g55Var.f10526e.execute(new b55(g55Var, q55Var, g55Var.f10530i.m4820a(q55Var, (fl7) serializable, g55Var.f10523b, (t25) obj2), this.f24466j, c61Var));
                    return;
                } catch (RuntimeException e) {
                    c61Var.f3755d = true;
                    e61 e61Var = c61Var.f3753b;
                    if (e61Var == null || !e61Var.f7185j.m10001k(e)) {
                        return;
                    }
                    c61Var.f3752a = null;
                    c61Var.f3753b = null;
                    c61Var.f3754c = null;
                    return;
                }
        }
    }

    public /* synthetic */ nw0(lx8 lx8Var, ce4 ce4Var, String str, e42 e42Var, j03 j03Var, boolean z) {
        this.f24467k = lx8Var;
        this.f24468l = ce4Var;
        this.f24469m = str;
        this.f24470n = e42Var;
        this.f24471o = j03Var;
        this.f24466j = z;
    }
}
