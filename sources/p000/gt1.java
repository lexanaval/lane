package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gt1 extends qa4 implements m83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ b89 f11779j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ev2 f11780k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f11781l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ bh1 f11782m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(b89 b89Var, ev2 ev2Var, Object obj, bh1 bh1Var) {
        super(2);
        this.f11779j = b89Var;
        this.f11780k = ev2Var;
        this.f11781l = obj;
        this.f11782m = bh1Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object objM7218f;
        k93 k93Var = (k93) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
            l99 l99Var = kg3.f17821B;
            b89 b89Var = this.f11779j;
            boolean zM963h = b89Var.m963h();
            iv0 iv0Var = b89Var.f2274a;
            C0769up c0769up = ti1.f33974a;
            if (zM963h) {
                objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean zM6070f = k93Var.m6070f(b89Var);
                objM7218f = k93Var.m6051Q();
                if (zM6070f || objM7218f == c0769up) {
                    nd8 nd8VarM4155c = gm7.m4155c();
                    y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                    nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                    try {
                        Object objMo5295h1 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        k93Var.m6083l0(objMo5295h1);
                        objM7218f = objMo5295h1;
                    } catch (Throwable th) {
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        throw th;
                    }
                }
                k93Var.m6090p(false);
            }
            k93Var.m6065c0(1378811975);
            Object obj3 = this.f11781l;
            float f = z14.m12812k(objM7218f, obj3) ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf = Float.valueOf(f);
            boolean zM6070f2 = k93Var.m6070f(b89Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q == c0769up) {
                objM6051Q = ae8.m271b(new d91(b89Var, (byte) 4));
                k93Var.m6083l0(objM6051Q);
            }
            Object value = ((jg8) objM6051Q).getValue();
            k93Var.m6065c0(1378811975);
            float f2 = z14.m12812k(value, obj3) ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf2 = Float.valueOf(f2);
            boolean zM6070f3 = k93Var.m6070f(b89Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q2 == c0769up) {
                objM6051Q2 = ae8.m271b(new d91(b89Var, (byte) 5));
                k93Var.m6083l0(objM6051Q2);
            }
            k93Var.m6065c0(955869654);
            k93Var.m6090p(false);
            y79 y79VarM6468p = l14.m6468p(b89Var, fValueOf, fValueOf2, this.f11780k, l99Var, k93Var, 0);
            boolean zM6070f4 = k93Var.m6070f(y79VarM6468p);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0808vr(y79VarM6468p, (byte) 4);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM12788B = z14.m12788B(lb5.f19503i, (y73) objM6051Q3);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM12788B);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10366A(k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            this.f11782m.mo25g(obj3, k93Var, 0);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
