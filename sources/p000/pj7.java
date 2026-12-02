package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pj7 implements InterfaceC0445lz {

    /* JADX INFO: renamed from: i */
    public final be5 f27392i = new be5();

    /* JADX INFO: renamed from: j */
    public final pe5 f27393j = new pe5();

    /* JADX INFO: renamed from: k */
    public final Object f27394k;

    public pj7(Object obj) {
        this.f27394k = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m8439a(lb9 lb9Var, xl7 xl7Var) {
        Exception exc;
        be5 be5Var = this.f27392i;
        int i = be5Var.f2555b;
        pe5 pe5Var = new pe5();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            pe5 pe5Var2 = this.f27393j;
            if (i2 >= i) {
                if (i3 != pe5Var2.f27194b) {
                    xi1.m12177a("Applier operation size mismatch");
                }
                pe5Var2.m8396d();
                be5Var.f2555b = 0;
                lb9Var.mo6724q();
                return;
            }
            int i4 = i2 + 1;
            try {
                try {
                    switch (be5Var.m1124c(i2)) {
                        case 0:
                            lb9Var.mo6722o();
                            i2 = i4;
                            break;
                        case 1:
                            int i5 = i3 + 1;
                            lb9Var.mo6718k(pe5Var2.m8399g(i3));
                            i3 = i5;
                            i2 = i4;
                            break;
                        case 2:
                            int i6 = i2 + 2;
                            i2 += 3;
                            lb9Var.mo6721n(be5Var.m1124c(i4), be5Var.m1124c(i6));
                            break;
                        case 3:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    lb9Var.mo6720m(be5Var.m1124c(i4), be5Var.m1124c(i7), be5Var.m1124c(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                            }
                            break;
                        case 4:
                            lb9Var.m6715a();
                            i2 = i4;
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            i2 += 2;
                            int i9 = i3 + 1;
                            lb9Var.mo6717j(be5Var.m1124c(i4), pe5Var2.m8399g(i3));
                            i3 = i9;
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            i2 += 2;
                            try {
                                be5Var.m1124c(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc = e3;
                            }
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            int i11 = i3 + 1;
                            Object objM8399g = pe5Var2.m8399g(i3);
                            objM8399g.getClass();
                            o99.m7877w(2, objM8399g);
                            i3 += 2;
                            lb9Var.mo7028s((m83) objM8399g, pe5Var2.m8399g(i11));
                            i2 = i4;
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            Object obj = lb9Var.f19512k;
                            if (obj instanceof bi1) {
                                bi1 bi1Var = (bi1) obj;
                                if (xl7Var.f40562f.m6256j(bi1Var)) {
                                    bi1Var.mo1174c();
                                }
                            }
                            pe5Var.m8393a(obj);
                            lb9Var.mo6719l();
                            i2 = i4;
                            break;
                        default:
                            i2 = i4;
                            break;
                    }
                } catch (Throwable th) {
                    lb9Var.mo6724q();
                    throw th;
                }
            } catch (Exception e4) {
                exc = e4;
                i2 = i4;
            }
            exc = e3;
            throw new di1(pe5Var2, pe5Var, be5Var, i2 - 1, exc);
        }
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: i */
    public final Object mo6716i() {
        return this.f27394k;
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: j */
    public final void mo6717j(int i, Object obj) {
        be5 be5Var = this.f27392i;
        be5Var.m1122a(5);
        be5Var.m1122a(i);
        this.f27393j.m8393a(obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: k */
    public final void mo6718k(Object obj) {
        this.f27392i.m1122a(1);
        this.f27393j.m8393a(obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: l */
    public final void mo6719l() {
        this.f27392i.m1122a(8);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: m */
    public final void mo6720m(int i, int i2, int i3) {
        be5 be5Var = this.f27392i;
        be5Var.m1122a(3);
        be5Var.m1122a(i);
        be5Var.m1122a(i2);
        be5Var.m1122a(i3);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: n */
    public final void mo6721n(int i, int i2) {
        be5 be5Var = this.f27392i;
        be5Var.m1122a(2);
        be5Var.m1122a(i);
        be5Var.m1122a(i2);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: o */
    public final void mo6722o() {
        this.f27392i.m1122a(0);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: p */
    public final void mo6723p(int i, Object obj) {
        be5 be5Var = this.f27392i;
        be5Var.m1122a(6);
        be5Var.m1122a(i);
        this.f27393j.m8393a(obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: s */
    public final void mo7028s(m83 m83Var, Object obj) {
        this.f27392i.m1122a(7);
        pe5 pe5Var = this.f27393j;
        pe5Var.m8393a(m83Var);
        pe5Var.m8393a(obj);
    }
}
