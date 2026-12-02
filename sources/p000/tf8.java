package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf8 implements ev2 {

    /* JADX INFO: renamed from: a */
    public final float f33897a;

    /* JADX INFO: renamed from: b */
    public final float f33898b;

    /* JADX INFO: renamed from: c */
    public final Object f33899c;

    public tf8(float f, float f2, Object obj) {
        this.f33897a = f;
        this.f33898b = f2;
        this.f33899c = obj;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final li9 mo704a(l99 l99Var) {
        InterfaceC0513nt jl9Var;
        Object obj = this.f33899c;
        AbstractC0476mt abstractC0476mt = obj == null ? null : (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
        int[] iArr = mi9.f22297a;
        float f = this.f33897a;
        float f2 = this.f33898b;
        if (abstractC0476mt == null && f == 1.0f && f2 == 1500.0f) {
            jl9Var = m22.f20711i;
        } else if (abstractC0476mt != null) {
            jl9Var = new jl9(abstractC0476mt, f, f2);
        } else {
            b0a b0aVar = new b0a();
            b0aVar.f1944i = new bx2(f, f2);
            jl9Var = b0aVar;
        }
        vk1 vk1Var = new vk1();
        vk1Var.f37208i = new s58(jl9Var);
        return vk1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tf8) {
            tf8 tf8Var = (tf8) obj;
            if (tf8Var.f33897a == this.f33897a && tf8Var.f33898b == this.f33898b && z14.m12812k(tf8Var.f33899c, this.f33899c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f33899c;
        return Float.hashCode(this.f33898b) + ml1.m7213a(this.f33897a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ tf8(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
