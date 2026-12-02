package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nh4 implements u15 {

    /* JADX INFO: renamed from: i */
    public final ih4 f23823i;

    /* JADX INFO: renamed from: j */
    public final wm8 f23824j;

    /* JADX INFO: renamed from: k */
    public final jh4 f23825k;

    /* JADX INFO: renamed from: l */
    public final ce5 f23826l;

    public nh4(ih4 ih4Var, wm8 wm8Var) {
        this.f23823i = ih4Var;
        this.f23824j = wm8Var;
        this.f23825k = (jh4) ih4Var.f14583b.mo240b();
        o04.m7787a();
        this.f23826l = new ce5();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f23824j.mo848G(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f23824j.mo849H0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f23824j.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f23824j.mo851S0(j);
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: T */
    public final t15 mo7507T(int i, int i2, Map map, y73 y73Var) {
        return this.f23824j.mo7507T(i, i2, map, y73Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f23824j.mo852U(f);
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
    /* JADX INFO: renamed from: a */
    public final List m7508a(int i) {
        ce5 ce5Var = this.f23826l;
        List list = (List) ce5Var.m7396b(i);
        if (list != null) {
            return list;
        }
        jh4 jh4Var = this.f23825k;
        Object objMo5699b = jh4Var.mo5699b(i);
        List listMo1150C = this.f23824j.mo1150C(this.f23823i.m5103a(i, objMo5699b, jh4Var.mo5700c(i)), objMo5699b);
        ce5Var.m1685i(i, listMo1150C);
        return listMo1150C;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f23824j.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f23824j.mo854b0(i);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return this.f23824j.mo858e0(f);
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f23824j.getLayoutDirection();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f23824j.mo188k0();
    }

    @Override // p000.t14
    /* JADX INFO: renamed from: o0 */
    public final boolean mo1151o0() {
        return this.f23824j.mo1151o0();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f23824j.mo859r0(f);
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: s0 */
    public final t15 mo1152s0(int i, int i2, Map map, m41 m41Var, y73 y73Var) {
        return this.f23824j.mo1152s0(i, i2, map, m41Var, y73Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f23824j.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f23824j.mo861w(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f23824j.mo862z0(j);
    }
}
