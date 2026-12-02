package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u65 implements g75 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f35189a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h75 f35190b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35191c;

    public /* synthetic */ u65(h75 h75Var, int i, byte b) {
        this.f35189a = b;
        this.f35190b = h75Var;
        this.f35191c = i;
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
    @Override // p000.g75
    /* JADX INFO: renamed from: a */
    public final void mo195a(o55 o55Var) {
        byte b = this.f35189a;
        int i = 0;
        z = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.f35191c;
        h75 h75Var = this.f35190b;
        switch (b) {
            case 0:
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                kh6 kh6Var = n65Var.f23357t;
                int i3 = mj4.f22315a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        C0863x8.m11952a0("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                kh6Var.mo1081n0(i);
                break;
            default:
                n65 n65Var2 = h75Var.f12310i;
                n65Var2.m7445x();
                kh6 kh6Var2 = n65Var2.f23357t;
                int i4 = mj4.f22315a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1 || i2 == 2) {
                        z = true;
                    } else {
                        fr2.m3618q(ov6.m8185m(i2, "Unrecognized ShuffleMode: "));
                    }
                }
                kh6Var2.mo1076l(z);
                break;
        }
    }
}
