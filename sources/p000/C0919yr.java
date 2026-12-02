package p000;

/* JADX INFO: renamed from: yr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0919yr extends qa4 implements n83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f42259j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ de8 f42260k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0401ks f42261l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ bh1 f42262m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0919yr(Object obj, de8 de8Var, C0401ks c0401ks, bh1 bh1Var) {
        super(3);
        this.f42259j = obj;
        this.f42260k = de8Var;
        this.f42261l = c0401ks;
        this.f42262m = bh1Var;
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
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        InterfaceC0883xs interfaceC0883xs = (InterfaceC0883xs) obj;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Number) obj3).intValue();
        byte b = 2;
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? k93Var.m6070f(interfaceC0883xs) : k93Var.m6074h(interfaceC0883xs) ? 4 : 2;
        }
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
            de8 de8Var = this.f42260k;
            boolean zM6070f = k93Var.m6070f(de8Var);
            Object obj4 = this.f42259j;
            boolean zM6074h = zM6070f | k93Var.m6074h(obj4);
            C0401ks c0401ks = this.f42261l;
            boolean zM6074h2 = zM6074h | k93Var.m6074h(c0401ks);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h2 || objM6051Q == c0769up) {
                objM6051Q = new jp2(de8Var, obj4, c0401ks, b);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7547f(interfaceC0883xs, obj4, (y73) objM6051Q, k93Var);
            xe5 xe5Var = c0401ks.f18525d;
            interfaceC0883xs.getClass();
            xe5Var.m12122m(obj4, ((C0920ys) interfaceC0883xs).f42286b);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new C0143ds(interfaceC0883xs);
                k93Var.m6083l0(objM6051Q2);
            }
            this.f42262m.mo272m((C0143ds) objM6051Q2, obj4, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
