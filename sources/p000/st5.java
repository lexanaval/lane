package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final st5 f32850c = new st5(0, 2, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        int i;
        u04 u04Var = (u04) ob1Var.m7934d(0);
        int iM5585c = jc8Var.m5585c((e93) ob1Var.m7934d(1));
        if (jc8Var.f16049t >= iM5585c) {
            xi1.m12177a("Check failed");
        }
        cp4.m2004K(jc8Var, interfaceC0445lz, iM5585c);
        int i2 = jc8Var.f16049t;
        int iM5566D = jc8Var.f16051v;
        while (iM5566D >= 0 && !jc8Var.m5605x(iM5566D)) {
            iM5566D = jc8Var.m5566D(jc8Var.f16031b, iM5566D);
        }
        int iM5601t = iM5566D + 1;
        int iM5573K = 0;
        while (iM5601t < i2) {
            if (jc8Var.m5602u(i2, iM5601t)) {
                if (jc8Var.m5605x(iM5601t)) {
                    iM5573K = 0;
                }
                iM5601t++;
            } else {
                iM5573K += jc8Var.m5605x(iM5601t) ? 1 : jc8Var.f16031b[(jc8Var.m5598q(iM5601t) * 5) + 1] & 67108863;
                iM5601t += jc8Var.m5601t(iM5601t);
            }
        }
        while (true) {
            i = jc8Var.f16049t;
            if (i >= iM5585c) {
                break;
            }
            if (jc8Var.m5602u(iM5585c, i)) {
                int i3 = jc8Var.f16049t;
                if (i3 < jc8Var.f16050u && (jc8Var.f16031b[(jc8Var.m5598q(i3) * 5) + 1] & 1073741824) != 0) {
                    interfaceC0445lz.mo6718k(jc8Var.m5565C(jc8Var.f16049t));
                    iM5573K = 0;
                }
                jc8Var.m5577O();
            } else {
                iM5573K += jc8Var.m5573K();
            }
        }
        if (i != iM5585c) {
            xi1.m12177a("Check failed");
        }
        u04Var.f34938a = iM5573K;
    }
}
