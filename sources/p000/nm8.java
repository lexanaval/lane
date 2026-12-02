package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nm8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final kb2 f24075i;

    public nm8(kb2 kb2Var) {
        this.f24075i = kb2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new om8(dz0.f6929o, this.f24075i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        om8 om8Var = (om8) nb5Var;
        C0470mn c0470mn = dz0.f6929o;
        if (!z14.m12812k(om8Var.f30677x, c0470mn)) {
            om8Var.f30677x = c0470mn;
            if (om8Var.f30678y) {
                om8Var.m9308p1();
            }
        }
        om8Var.f30676w = this.f24075i;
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm8)) {
            return false;
        }
        nm8 nm8Var = (nm8) obj;
        C0470mn c0470mn = dz0.f6929o;
        return c0470mn.equals(c0470mn) && z14.m12812k(this.f24075i, nm8Var.f24075i);
    }

    public final int hashCode() {
        return (((1022 * 31) + 1237) * 31) + (this.f24075i == null ? 0 : 905970895);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + dz0.f6929o + ", overrideDescendants=false, touchBoundsExpansion=" + this.f24075i + ")";
    }
}
