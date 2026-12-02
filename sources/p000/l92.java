package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l92 extends tq8 {

    /* JADX INFO: renamed from: k */
    public int f19413k;

    public l92(int i) {
        super(0L, false);
        this.f19413k = i;
    }

    /* JADX INFO: renamed from: d */
    public abstract nn1 mo5534d();

    /* JADX INFO: renamed from: f */
    public Throwable mo6671f(Object obj) {
        of1 of1Var = obj instanceof of1 ? (of1) obj : null;
        if (of1Var != null) {
            return of1Var.f25289a;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m6673h(Throwable th) {
        l14.m6475w(mo5534d().mo914q(), new dp1("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo5535i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            nn1 nn1VarMo5534d = mo5534d();
            nn1VarMo5534d.getClass();
            j92 j92Var = (j92) nn1VarMo5534d;
            pn1 pn1Var = j92Var.f15915m;
            Object obj = j92Var.f15917o;
            qo1 qo1VarMo914q = pn1Var.mo914q();
            Object objM11781R = x11.m11781R(qo1VarMo914q, obj);
            p34 p34Var = null;
            wb9 wb9VarM11846O = objM11781R != x11.f39568q ? C0860x5.m11846O(pn1Var, qo1VarMo914q, objM11781R) : null;
            try {
                qo1 qo1VarMo914q2 = pn1Var.mo914q();
                Object objMo5535i = mo5535i();
                Throwable thMo6671f = mo6671f(objMo5535i);
                if (thMo6671f == null) {
                    int i = this.f19413k;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        p34Var = (p34) qo1VarMo914q2.mo89O(ko3.f18367w);
                    }
                }
                if (p34Var != null && !p34Var.mo892g()) {
                    CancellationException cancellationExceptionMo907w = p34Var.mo907w();
                    mo6670c(cancellationExceptionMo907w);
                    pn1Var.mo913k(yy4.m12758l(cancellationExceptionMo907w));
                } else if (thMo6671f != null) {
                    pn1Var.mo913k(new oq7(thMo6671f));
                } else {
                    pn1Var.mo913k(mo6672g(objMo5535i));
                }
            } finally {
                if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
                    x11.m11773J(qo1VarMo914q, objM11781R);
                }
            }
        } catch (i92 e) {
            l14.m6475w(mo5534d().mo914q(), e.f14090i);
        } catch (Throwable th) {
            m6673h(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo6670c(CancellationException cancellationException) {
    }

    /* JADX INFO: renamed from: g */
    public Object mo6672g(Object obj) {
        return obj;
    }
}
