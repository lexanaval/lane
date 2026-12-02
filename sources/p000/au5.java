package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class au5 extends su5 {

    /* JADX INFO: renamed from: d */
    public static final au5 f1689d;

    /* JADX INFO: renamed from: e */
    public static final au5 f1690e;

    /* JADX INFO: renamed from: f */
    public static final au5 f1691f;

    /* JADX INFO: renamed from: g */
    public static final au5 f1692g;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte f1693c;

    static {
        int i = 1;
        f1689d = new au5(i, 2, (byte) 0);
        int i2 = 1;
        f1690e = new au5(i2, i2, (byte) 1);
        f1691f = new au5(i, 2, (byte) 2);
        int i3 = 1;
        f1692g = new au5(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au5(int i, int i2, byte b) {
        super(i, i2);
        this.f1693c = b;
    }

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        switch (this.f1693c) {
            case 0:
                Object objMo240b = ((w73) ob1Var.m7934d(0)).mo240b();
                e93 e93Var = (e93) ob1Var.m7934d(1);
                int iM7933c = ob1Var.m7933c(0);
                e93Var.getClass();
                jc8Var.m5582T(jc8Var.m5585c(e93Var), objMo240b);
                interfaceC0445lz.mo6723p(iM7933c, objMo240b);
                interfaceC0445lz.mo6718k(objMo240b);
                break;
            case 1:
                e93 e93Var2 = (e93) ob1Var.m7934d(0);
                int iM7933c2 = ob1Var.m7933c(0);
                interfaceC0445lz.mo6722o();
                e93Var2.getClass();
                interfaceC0445lz.mo6717j(iM7933c2, jc8Var.m5565C(jc8Var.m5585c(e93Var2)));
                break;
            case 2:
                Object objM7934d = ob1Var.m7934d(0);
                e93 e93Var3 = (e93) ob1Var.m7934d(1);
                int iM7933c3 = ob1Var.m7933c(0);
                if (objM7934d instanceof o93) {
                    o93 o93Var = (o93) objM7934d;
                    xl7Var.f40561e.m6248b(o93Var);
                    xl7Var.f40560d.m12610a(o93Var);
                }
                Object objM5572J = jc8Var.m5572J(jc8Var.m5585c(e93Var3), iM7933c3, objM7934d);
                if (objM5572J instanceof o93) {
                    xl7Var.m12237e((o93) objM5572J);
                } else if (objM5572J instanceof hj7) {
                    ((hj7) objM5572J).m4576c();
                }
                break;
            default:
                Object objM7934d2 = ob1Var.m7934d(0);
                int iM7933c4 = ob1Var.m7933c(0);
                if (objM7934d2 instanceof o93) {
                    o93 o93Var2 = (o93) objM7934d2;
                    xl7Var.f40561e.m6248b(o93Var2);
                    xl7Var.f40560d.m12610a(o93Var2);
                }
                Object objM5572J2 = jc8Var.m5572J(jc8Var.f16049t, iM7933c4, objM7934d2);
                if (objM5572J2 instanceof o93) {
                    xl7Var.m12237e((o93) objM5572J2);
                } else if (objM5572J2 instanceof hj7) {
                    ((hj7) objM5572J2).m4576c();
                }
                break;
        }
    }

    @Override // p000.su5
    /* JADX INFO: renamed from: b */
    public final e93 mo627b(ob1 ob1Var) {
        switch (this.f1693c) {
            case 0:
                return (e93) ob1Var.m7934d(1);
            case 1:
                return (e93) ob1Var.m7934d(0);
            default:
                return super.mo627b(ob1Var);
        }
    }
}
