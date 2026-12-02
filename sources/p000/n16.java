package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n16 extends o16 implements lj1, ij1 {

    /* JADX INFO: renamed from: l */
    public static final n16 f23114l = new n16(s89.f31799e, 0);

    @Override // p000.o16
    /* JADX INFO: renamed from: a */
    public final q16 mo7400a() {
        m16 m16Var = new m16(this);
        m16Var.f20674o = this;
        return m16Var;
    }

    @Override // p000.o16
    /* JADX INFO: renamed from: c */
    public final q16 mo7401c() {
        m16 m16Var = new m16(this);
        m16Var.f20674o = this;
        return m16Var;
    }

    @Override // p000.o16, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof cb7) {
            return super.containsKey((cb7) obj);
        }
        return false;
    }

    @Override // p000.o16, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ai9) {
            return super.containsValue((ai9) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final n16 m7402e(cb7 cb7Var, ai9 ai9Var) {
        xa1 xa1VarM9700u = this.f24675i.m9700u(cb7Var.hashCode(), 0, cb7Var, ai9Var);
        return xa1VarM9700u == null ? this : new n16((s89) xa1VarM9700u.f40004k, this.f24676j + (xa1VarM9700u.f40003j ? 1 : 0));
    }

    @Override // p000.o16, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof cb7) {
            return (ai9) super.get((cb7) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof cb7) ? obj2 : (ai9) super.getOrDefault((cb7) obj, (ai9) obj2);
    }

    @Override // p000.ij1
    /* JADX INFO: renamed from: v0 */
    public final Object mo524v0(cb7 cb7Var) {
        return j15.m5433A(this, cb7Var);
    }
}
