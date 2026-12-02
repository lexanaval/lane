package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lh0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public kh0 f19754i;

    /* JADX INFO: renamed from: j */
    public ff1 f19755j;

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new kh0(this);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public final Object m6815f(nn1 nn1Var) throws Throwable {
        ff1 ff1VarM11369d = this.f19755j;
        if (ff1VarM11369d == null) {
            ff1VarM11369d = C0823w5.m11369d();
            this.f19755j = ff1VarM11369d;
            kh0 kh0Var = this.f19754i;
            if (kh0Var != null && kh0Var.f23514v) {
                C0483n c0483n = new C0483n(kh0Var, kh0Var.f17895x, (byte) 9);
                te4 te4VarM11355R = C0823w5.m11355R(kh0Var);
                int i = te4VarM11355R.f33841j;
                vj7 rectManager = we4.m11489a(te4VarM11355R).getRectManager();
                hy8 hy8Var = rectManager.f37184d;
                hy8Var.getClass();
                ce5 ce5Var = hy8Var.f13499a;
                gy8 gy8Var = new gy8(hy8Var, i, kh0Var, c0483n);
                Object objM7396b = ce5Var.m7396b(i);
                if (objM7396b == null) {
                    ce5Var.m1685i(i, gy8Var);
                    objM7396b = gy8Var;
                }
                gy8 gy8Var2 = (gy8) objM7396b;
                if (gy8Var2 != gy8Var) {
                    while (true) {
                        gy8 gy8Var3 = gy8Var2.f11948d;
                        if (gy8Var3 == null) {
                            break;
                        }
                        gy8Var2 = gy8Var3;
                    }
                    gy8Var2.f11948d = gy8Var;
                }
                te4 te4VarM11355R2 = C0823w5.m11355R(kh0Var.f23501i);
                if (te4VarM11355R2.f33846o != -4) {
                    C0950zl c0950zl = rectManager.f37183c;
                    int iM11039d = rectManager.m11039d(te4VarM11355R2);
                    long[] jArr = (long[]) c0950zl.f43517k;
                    int i2 = iM11039d + 2;
                    jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
                }
                rectManager.f37186f = true;
                rectManager.m11043j();
                kh0Var.f17894w = gy8Var;
            }
        }
        Object objM866C = ff1VarM11369d.m866C(nn1Var);
        return objM866C == ap1.f1423i ? objM866C : dc9.f5870a;
    }

    public final int hashCode() {
        return 234;
    }
}
