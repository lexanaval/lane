package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class el7 extends es3 {

    /* JADX INFO: renamed from: q */
    public static final el7 f7951q = new el7();

    /* JADX INFO: renamed from: l */
    public final transient Object f7952l;

    /* JADX INFO: renamed from: m */
    public final transient Object[] f7953m;

    /* JADX INFO: renamed from: n */
    public final transient boolean f7954n;

    /* JADX INFO: renamed from: o */
    public final transient int f7955o;

    /* JADX INFO: renamed from: p */
    public final transient el7 f7956p;

    public el7(int i, Object[] objArr) {
        this.f7953m = objArr;
        this.f7955o = i;
        this.f7954n = false;
        int iM8490j = i >= 2 ? ps3.m8490j(i) : 0;
        Object objM6327g = kl7.m6327g(objArr, i, iM8490j, 0);
        if (objM6327g instanceof Object[]) {
            throw ((ns3) ((Object[]) objM6327g)[2]).m7702a();
        }
        this.f7952l = objM6327g;
        Object objM6327g2 = kl7.m6327g(objArr, i, iM8490j, 1);
        if (objM6327g2 instanceof Object[]) {
            throw ((ns3) ((Object[]) objM6327g2)[2]).m7702a();
        }
        this.f7956p = new el7(objM6327g2, objArr, i, this);
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: c */
    public final hl7 mo3001c() {
        boolean z = this.f7954n;
        return new hl7(this, this.f7953m, z ? 1 : 0, this.f7955o);
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: d */
    public final il7 mo3002d() {
        boolean z = this.f7954n;
        return new il7(this, new jl7(this.f7953m, z ? 1 : 0, this.f7955o));
    }

    @Override // p000.os3, java.util.Map
    public final Object get(Object obj) {
        Object objM6328h = kl7.m6328h(this.f7952l, this.f7953m, this.f7955o, this.f7954n ? 1 : 0, obj);
        if (objM6328h == null) {
            return null;
        }
        return objM6328h;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f7955o;
    }

    public el7() {
        this.f7952l = null;
        this.f7953m = new Object[0];
        this.f7954n = false;
        this.f7955o = 0;
        this.f7956p = this;
    }

    public el7(Object obj, Object[] objArr, int i, el7 el7Var) {
        this.f7952l = obj;
        this.f7953m = objArr;
        this.f7954n = true;
        this.f7955o = i;
        this.f7956p = el7Var;
    }
}
