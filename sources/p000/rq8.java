package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rq8 implements InterfaceC0957zs {

    /* JADX INFO: renamed from: a */
    public final li9 f31015a;

    /* JADX INFO: renamed from: b */
    public final l99 f31016b;

    /* JADX INFO: renamed from: c */
    public Object f31017c;

    /* JADX INFO: renamed from: d */
    public Object f31018d;

    /* JADX INFO: renamed from: e */
    public AbstractC0476mt f31019e;

    /* JADX INFO: renamed from: f */
    public AbstractC0476mt f31020f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0476mt f31021g;

    /* JADX INFO: renamed from: h */
    public long f31022h;

    /* JADX INFO: renamed from: i */
    public AbstractC0476mt f31023i;

    public rq8(InterfaceC0181et interfaceC0181et, l99 l99Var, Object obj, Object obj2, AbstractC0476mt abstractC0476mt) {
        this.f31015a = interfaceC0181et.mo704a(l99Var);
        this.f31016b = l99Var;
        this.f31017c = obj2;
        this.f31018d = obj;
        this.f31019e = (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
        y73 y73Var = l99Var.f19430a;
        this.f31020f = (AbstractC0476mt) y73Var.mo37c(obj2);
        this.f31021g = abstractC0476mt != null ? C0823w5.m11379o(abstractC0476mt) : ((AbstractC0476mt) y73Var.mo37c(obj)).mo5843c();
        this.f31022h = -1L;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: a */
    public final boolean mo5901a() {
        return this.f31015a.mo1727a();
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: b */
    public final long mo5902b() {
        long j = this.f31022h;
        if (j >= 0) {
            return j;
        }
        long jMo1728d = this.f31015a.mo1728d(this.f31019e, this.f31020f, this.f31021g);
        this.f31022h = jMo1728d;
        return jMo1728d;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: c */
    public final l99 mo5903c() {
        return this.f31016b;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: d */
    public final AbstractC0476mt mo5904d(long j) {
        if (!m13099e(j)) {
            return this.f31015a.mo1729h(j, this.f31019e, this.f31020f, this.f31021g);
        }
        AbstractC0476mt abstractC0476mt = this.f31023i;
        if (abstractC0476mt != null) {
            return abstractC0476mt;
        }
        AbstractC0476mt abstractC0476mtMo6825v = this.f31015a.mo6825v(this.f31019e, this.f31020f, this.f31021g);
        this.f31023i = abstractC0476mtMo6825v;
        return abstractC0476mtMo6825v;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: f */
    public final Object mo5905f(long j) {
        if (m13099e(j)) {
            return this.f31017c;
        }
        AbstractC0476mt abstractC0476mtMo1730u = this.f31015a.mo1730u(j, this.f31019e, this.f31020f, this.f31021g);
        int iMo5842b = abstractC0476mtMo1730u.mo5842b();
        for (int i = 0; i < iMo5842b; i++) {
            if (Float.isNaN(abstractC0476mtMo1730u.mo4703a(i))) {
                av6.m646b("AnimationVector cannot contain a NaN. " + abstractC0476mtMo1730u + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.f31016b.f19431b.mo37c(abstractC0476mtMo1730u);
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: g */
    public final Object mo5906g() {
        return this.f31017c;
    }

    /* JADX INFO: renamed from: h */
    public final void m9411h(Object obj) {
        if (z14.m12812k(obj, this.f31018d)) {
            return;
        }
        this.f31018d = obj;
        this.f31019e = (AbstractC0476mt) this.f31016b.f19430a.mo37c(obj);
        this.f31023i = null;
        this.f31022h = -1L;
    }

    /* JADX INFO: renamed from: i */
    public final void m9412i(Object obj) {
        if (z14.m12812k(this.f31017c, obj)) {
            return;
        }
        this.f31017c = obj;
        this.f31020f = (AbstractC0476mt) this.f31016b.f19430a.mo37c(obj);
        this.f31023i = null;
        this.f31022h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f31018d + " -> " + this.f31017c + ",initial velocity: " + this.f31021g + ", duration: " + (mo5902b() / 1000000) + " ms,animationSpec: " + this.f31015a;
    }
}
