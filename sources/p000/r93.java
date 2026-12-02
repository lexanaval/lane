package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r93 implements Cloneable {

    /* JADX INFO: renamed from: i */
    public final t93 f30168i;

    /* JADX INFO: renamed from: j */
    public t93 f30169j;

    public r93(t93 t93Var) {
        this.f30168i = t93Var;
        if (t93Var.m10122g()) {
            fr2.m3618q("Default instance must be immutable.");
            throw null;
        }
        this.f30169j = t93Var.m10124i();
    }

    /* JADX INFO: renamed from: a */
    public final t93 m9212a() {
        t93 t93VarM9213b = m9213b();
        t93VarM9213b.getClass();
        if (t93.m10120f(t93VarM9213b, true)) {
            return t93VarM9213b;
        }
        throw new zb9();
    }

    /* JADX INFO: renamed from: b */
    public final t93 m9213b() {
        boolean zM10122g = this.f30169j.m10122g();
        t93 t93Var = this.f30169j;
        if (!zM10122g) {
            return t93Var;
        }
        t93Var.getClass();
        xa7 xa7Var = xa7.f40023c;
        xa7Var.getClass();
        xa7Var.m12010a(t93Var.getClass()).mo7004c(t93Var);
        t93Var.m10123h();
        return this.f30169j;
    }

    /* JADX INFO: renamed from: c */
    public final void m9214c() {
        if (this.f30169j.m10122g()) {
            return;
        }
        t93 t93VarM10124i = this.f30168i.m10124i();
        t93 t93Var = this.f30169j;
        xa7 xa7Var = xa7.f40023c;
        xa7Var.getClass();
        xa7Var.m12010a(t93VarM10124i.getClass()).mo7002a(t93VarM10124i, t93Var);
        this.f30169j = t93VarM10124i;
    }

    public final Object clone() {
        r93 r93Var = (r93) this.f30168i.mo6406c(5);
        r93Var.f30169j = m9213b();
        return r93Var;
    }
}
