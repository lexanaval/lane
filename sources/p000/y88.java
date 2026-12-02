package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y88 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ c98 f41529i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ v88 f41530j;

    public y88(c98 c98Var, v88 v88Var) {
        this.f41529i = c98Var;
        this.f41530j = v88Var;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        if (i != 1) {
            return 0L;
        }
        C0723tg c0723tg = this.f41529i.f3937e;
        float fM10300d = c0723tg.m10300d(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        float fM10301e = fM10300d - c0723tg.m10301e();
        c0723tg.f33912j.m9784a(fM10300d, 0.0f);
        return m12504a(fM10301e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.yj5
    /* JADX INFO: renamed from: J */
    public final Object mo4127J(long j, long j2, nn1 nn1Var) {
        w88 w88Var;
        if (nn1Var instanceof w88) {
            w88Var = (w88) nn1Var;
            int i = w88Var.f38372o;
            if ((i & Integer.MIN_VALUE) != 0) {
                w88Var.f38372o = i - Integer.MIN_VALUE;
            } else {
                w88Var = new w88(this, (pn1) nn1Var);
            }
        } else {
            w88Var = new w88(this, (pn1) nn1Var);
        }
        Object objM1633a = w88Var.f38370m;
        int i2 = w88Var.f38372o;
        if (i2 == 0) {
            yy4.m12769w(objM1633a);
            float fM11536c = wi9.m11536c(j2);
            w88Var.f38369l = j;
            w88Var.f38372o = 1;
            objM1633a = this.f41529i.m1633a(this.f41530j, fM11536c, w88Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM1633a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = w88Var.f38369l;
            yy4.m12769w(objM1633a);
        }
        return new wi9(cp4.m2029l(wi9.m11535b(j), ((Number) objM1633a).floatValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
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
    @Override // p000.yj5
    /* JADX INFO: renamed from: J0 */
    public final Object mo4003J0(long j, nn1 nn1Var) {
        x88 x88Var;
        c98 c98Var = this.f41529i;
        C0723tg c0723tg = c98Var.f3937e;
        if (nn1Var instanceof x88) {
            x88Var = (x88) nn1Var;
            int i = x88Var.f39969o;
            if ((i & Integer.MIN_VALUE) != 0) {
                x88Var.f39969o = i - Integer.MIN_VALUE;
            } else {
                x88Var = new x88(this, (pn1) nn1Var);
            }
        } else {
            x88Var = new x88(this, (pn1) nn1Var);
        }
        Object obj = x88Var.f39967m;
        int i2 = x88Var.f39969o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            float fM11536c = wi9.m11536c(j);
            float fM10301e = c0723tg.m10301e();
            float fM4812e = c0723tg.m10299c().m4812e();
            if (fM11536c >= 0.0f || fM10301e <= fM4812e) {
                j = 0;
            } else {
                x88Var.f39966l = j;
                x88Var.f39969o = 1;
                Object objM1633a = c98Var.m1633a(this.f41530j, fM11536c, x88Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM1633a == ap1Var) {
                    return ap1Var;
                }
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = x88Var.f39966l;
            yy4.m12769w(obj);
        }
        return new wi9(j);
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: W */
    public final long mo4004W(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        C0723tg c0723tg = this.f41529i.f3937e;
        float fM10300d = c0723tg.m10300d(fIntBitsToFloat);
        float fM10301e = fM10300d - c0723tg.m10301e();
        c0723tg.f33912j.m9784a(fM10300d, 0.0f);
        return m12504a(fM10301e);
    }

    /* JADX INFO: renamed from: a */
    public final long m12504a(float f) {
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }
}
