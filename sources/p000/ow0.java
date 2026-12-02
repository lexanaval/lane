package p000;

import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ow0 {

    /* JADX INFO: renamed from: a */
    public static final we2 f26370a = new we2(new gp0(11), (byte) 1);

    /* JADX INFO: renamed from: b */
    public static Boolean f26371b;

    /* JADX INFO: renamed from: a */
    public static final void m8200a(final C0699st c0699st, final lx8 lx8Var, final j03 j03Var, final List list, final boolean z, k93 k93Var) {
        Executor executor = (Executor) k93Var.m6078j(f26370a);
        if (executor == null || !m8201b(c0699st.f32825j.length())) {
            k93Var.m6065c0(317137883);
            k93Var.m6090p(false);
            return;
        }
        k93Var.m6065c0(315439796);
        final ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
        final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        try {
            executor.execute(new Runnable() { // from class: mw0
                @Override // java.lang.Runnable
                public final void run() {
                    cf5 cf5VarMo1702C;
                    lx8 lx8Var2 = lx8Var;
                    ce4 ce4Var2 = ce4Var;
                    C0699st c0699st2 = c0699st;
                    e42 e42Var2 = e42Var;
                    j03 j03Var2 = j03Var;
                    boolean z2 = z;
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
                                lx8 lx8VarM10371F = tt4.m10371F(lx8Var2, ce4Var2);
                                List list2 = list;
                                if (list2 == null) {
                                    list2 = wn2.f38991i;
                                }
                                dc1 dc1Var = new dc1(c0699st2, lx8VarM10371F, list2, e42Var2, j03Var2, z2);
                                dc1Var.m2321r();
                                dc1Var.m2322s();
                                nd8.m7467q(nd8VarM7469j);
                                cf5VarMo1702C.mo1716w().mo7988j();
                                cf5VarMo1702C.mo1704c();
                                Trace.endSection();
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
                }
            });
        } catch (RejectedExecutionException unused) {
        }
        k93Var.m6090p(false);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8201b(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            Boolean boolValueOf = f26371b;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                f26371b = boolValueOf;
            }
            if (boolValueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
