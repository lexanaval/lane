package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ik2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14701i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f14702j;

    public /* synthetic */ ik2(yi4 yi4Var, byte b) {
        this.f14701i = b;
        this.f14702j = yi4Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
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
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        ri4 ri4Var;
        si4 si4Var;
        int i;
        byte b = this.f14701i;
        dc9 dc9Var = dc9.f5870a;
        ri4 ri4Var2 = null;
        Object obj2 = null;
        int i2 = 1;
        float fM12645i = 1.0f;
        float fM7751j = 0.0f;
        yi4 yi4Var = this.f14702j;
        switch (b) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                if (yi4Var.m12644h() <= 0) {
                    fM12645i = yi4Var.m12645i() / fFloatValue;
                }
                break;
            case 1:
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || yi4Var.mo2593d()) && (f <= 0.0f || yi4Var.mo2592c())) {
                    if (Math.abs(yi4Var.f41919h) > 0.5f) {
                        vy3.m11159c("entered drag with non-zero pending scroll");
                    }
                    yi4Var.f41915d = true;
                    float f2 = yi4Var.f41919h + f;
                    yi4Var.f41919h = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = yi4Var.f41919h;
                        int iRound = Math.round(f3);
                        ri4 ri4VarM9292h = ((ri4) yi4Var.f41917f.getValue()).m9292h(iRound, !yi4Var.f41913b);
                        if (ri4VarM9292h == null || (ri4Var = yi4Var.f41914c) == null) {
                            ri4Var2 = ri4VarM9292h;
                        } else {
                            ri4 ri4VarM9292h2 = ri4Var.m9292h(iRound, true);
                            if (ri4VarM9292h2 != null) {
                                yi4Var.f41914c = ri4VarM9292h2;
                                ri4Var2 = ri4VarM9292h;
                            }
                        }
                        if (ri4Var2 != null) {
                            yi4Var.m12643g(ri4Var2, yi4Var.f41913b, true);
                            yi4Var.f41934w.setValue(dc9Var);
                            yi4Var.m12647k(f3 - yi4Var.f41919h, ri4Var2);
                        } else {
                            te4 te4Var = yi4Var.f41923l;
                            if (te4Var != null) {
                                te4Var.m10242k();
                            }
                            yi4Var.m12647k(f3 - yi4Var.f41919h, yi4Var.m12646j());
                        }
                    }
                    if (Math.abs(yi4Var.f41919h) > 0.5f) {
                        f -= yi4Var.f41919h;
                        yi4Var.f41919h = 0.0f;
                    }
                    fM7751j = f;
                }
                return Float.valueOf(-fM7751j);
            case 2:
                float fFloatValue2 = ((Float) obj).floatValue();
                ri4 ri4VarM12646j = yi4Var.m12646j();
                si4 si4Var2 = (si4) xb1.m12060k0(ri4VarM12646j.f30566l);
                if (si4Var2 != null && si4Var2.f32344a == 0) {
                    float fMin = Math.min(fFloatValue2, si4Var2.f32359p + (-ri4VarM12646j.f30567m));
                    float f4 = -si4Var2.f32358o;
                    if (fMin < 1.0f) {
                        fMin = 1.0f;
                    }
                    fM12645i = nv4.m7751j(f4 / fMin, 0.0f, 1.0f);
                } else if (yi4Var.m12644h() <= 0) {
                    float fM12645i2 = yi4Var.m12645i();
                    if (fFloatValue2 < 1.0f) {
                        fFloatValue2 = 1.0f;
                    }
                    fM12645i = nv4.m7751j(fM12645i2 / fFloatValue2, 0.0f, 1.0f);
                }
                break;
            default:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                for (Object obj3 : yi4Var.m12646j().f30566l) {
                    if (((si4) obj3).f32354k.equals("intro")) {
                        obj2 = obj3;
                        si4Var = (si4) obj2;
                        if (yi4Var.m12644h() == 0) {
                            float fM12645i3 = yi4Var.m12645i();
                            if (si4Var != null && (i = si4Var.f32359p) >= 1) {
                                i2 = i;
                            }
                            fM7751j = nv4.m7751j(1.0f - (fM12645i3 / i2), 0.0f, 1.0f);
                        }
                        ar7Var.m562c(fM7751j);
                        return dc9Var;
                    }
                }
                si4Var = (si4) obj2;
                if (yi4Var.m12644h() == 0) {
                    float fM12645i4 = yi4Var.m12645i();
                    if (si4Var != null) {
                        i2 = i;
                    }
                    fM7751j = nv4.m7751j(1.0f - (fM12645i4 / i2), 0.0f, 1.0f);
                }
                ar7Var.m562c(fM7751j);
                return dc9Var;
        }
        return Float.valueOf(fM12645i);
    }
}
