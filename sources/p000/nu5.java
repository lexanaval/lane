package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nu5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final nu5 f24387c = new nu5(1, 0, 2);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        int iM7933c = ob1Var.m7933c(0);
        int i = jc8Var.f16051v;
        int iM5575M = jc8Var.m5575M(jc8Var.f16031b, jc8Var.m5598q(i));
        int iM5588f = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(i + 1));
        for (int iMax = Math.max(iM5575M, iM5588f - iM7933c); iMax < iM5588f; iMax++) {
            Object obj = jc8Var.f16032c[jc8Var.m5589g(iMax)];
            if (obj instanceof o93) {
                xl7Var.m12237e((o93) obj);
            } else if (obj instanceof hj7) {
                ((hj7) obj).m4576c();
            }
        }
        if (iM7933c <= 0) {
            xi1.m12177a("Check failed");
        }
        int i2 = jc8Var.f16051v;
        int iM5575M2 = jc8Var.m5575M(jc8Var.f16031b, jc8Var.m5598q(i2));
        int iM5588f2 = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(i2 + 1)) - iM7933c;
        if (iM5588f2 < iM5575M2) {
            xi1.m12177a("Check failed");
        }
        jc8Var.m5571I(iM5588f2, iM7933c, i2);
        int i3 = jc8Var.f16038i;
        if (i3 >= iM5575M2) {
            jc8Var.f16038i = i3 - iM7933c;
        }
    }
}
