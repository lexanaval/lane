package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class so1 extends AbstractC0152e0 implements oo1 {

    /* JADX INFO: renamed from: j */
    public static final ro1 f32627j = new ro1(fv7.f10078I, new md1((byte) 28));

    public so1() {
        super(fv7.f10078I);
    }

    @Override // p000.AbstractC0152e0, p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        po1Var.getClass();
        if (po1Var instanceof ro1) {
            ro1 ro1Var = (ro1) po1Var;
            po1 po1Var2 = this.f6963i;
            if ((po1Var2 != ro1Var && ro1Var.f30865j != po1Var2) || ((oo1) ro1Var.f30864i.mo37c(this)) == null) {
                return this;
            }
        } else if (fv7.f10078I != po1Var) {
            return this;
        }
        return tn2.f34412i;
    }

    @Override // p000.AbstractC0152e0, p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        oo1 oo1Var;
        po1Var.getClass();
        if (po1Var instanceof ro1) {
            ro1 ro1Var = (ro1) po1Var;
            po1 po1Var2 = this.f6963i;
            if ((po1Var2 == ro1Var || ro1Var.f30865j == po1Var2) && (oo1Var = (oo1) ro1Var.f30864i.mo37c(this)) != null) {
                return oo1Var;
            }
        } else if (fv7.f10078I == po1Var) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public void mo840Y(qo1 qo1Var, Runnable runnable) {
        b12.f1948l.mo840Y(qo1Var, runnable);
    }

    /* JADX INFO: renamed from: Z */
    public void mo817Z(qo1 qo1Var, Runnable runnable) {
        jo7.m5789L(this, qo1Var, runnable);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo841a0(qo1 qo1Var) {
        return !(this instanceof tb9);
    }

    /* JADX INFO: renamed from: b0 */
    public so1 mo818b0(int i) {
        ds7.m2495n(i);
        return new eo4(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + iz1.m5334B(this);
    }
}
