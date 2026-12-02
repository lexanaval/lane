package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zn7 extends AbstractC0708t1 {
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX INFO: renamed from: l */
    public final boolean m13074l(up4 up4Var) {
        C0485n1 c0485n1;
        Object obj = this.f33206i;
        if (obj != null) {
            if (obj instanceof C0448m1) {
                up4Var.cancel(((C0448m1) obj).f20657a);
            }
        } else if (up4Var.isDone()) {
            if (AbstractC0708t1.f33204n.mo5380o(this, null, AbstractC0708t1.m9996g(up4Var))) {
                AbstractC0708t1.m9993d(this);
                return true;
            }
        } else {
            RunnableC0596q1 runnableC0596q1 = new RunnableC0596q1(this, up4Var);
            if (AbstractC0708t1.f33204n.mo5380o(this, null, runnableC0596q1)) {
                try {
                    up4Var.mo2098a(runnableC0596q1, z82.f43004i);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0485n1 = new C0485n1(th);
                    } catch (Throwable unused) {
                        c0485n1 = C0485n1.f23099b;
                    }
                    AbstractC0708t1.f33204n.mo5380o(this, runnableC0596q1, c0485n1);
                    return true;
                }
            }
            obj = this.f33206i;
            if (obj instanceof C0448m1) {
                up4Var.cancel(((C0448m1) obj).f20657a);
            }
        }
        return false;
    }
}
