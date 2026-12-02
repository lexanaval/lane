package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x95 implements lx7 {

    /* JADX INFO: renamed from: a */
    public final t93 f39981a;

    /* JADX INFO: renamed from: b */
    public final hc9 f39982b;

    /* JADX INFO: renamed from: c */
    public final qs2 f39983c;

    public x95(hc9 hc9Var, qs2 qs2Var, t93 t93Var) {
        this.f39982b = hc9Var;
        qs2Var.getClass();
        this.f39983c = qs2Var;
        this.f39981a = t93Var;
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: a */
    public final void mo7002a(Object obj, Object obj2) {
        ox7.m8219k(this.f39982b, obj, obj2);
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: b */
    public final void mo7003b(Object obj, rg2 rg2Var) {
        this.f39983c.getClass();
        ml1.m7233u(obj);
        throw null;
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: c */
    public final void mo7004c(Object obj) {
        this.f39982b.getClass();
        gc9 gc9Var = ((t93) obj).unknownFields;
        if (gc9Var.f10878e) {
            gc9Var.f10878e = false;
        }
        this.f39983c.getClass();
        ml1.m7233u(obj);
        throw null;
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: d */
    public final boolean mo7005d(Object obj) {
        this.f39983c.getClass();
        ml1.m7233u(obj);
        throw null;
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: e */
    public final boolean mo7006e(t93 t93Var, t93 t93Var2) {
        this.f39982b.getClass();
        return t93Var.unknownFields.equals(t93Var2.unknownFields);
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: f */
    public final void mo7007f(Object obj, ob1 ob1Var, ps2 ps2Var) {
        this.f39982b.getClass();
        hc9.m4471a(obj);
        this.f39983c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: g */
    public final int mo7008g(t93 t93Var) {
        this.f39982b.getClass();
        return t93Var.unknownFields.hashCode();
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: h */
    public final int mo7009h(t93 t93Var) {
        this.f39982b.getClass();
        gc9 gc9Var = t93Var.unknownFields;
        int i = gc9Var.f10877d;
        if (i != -1) {
            return i;
        }
        int iM8348h = 0;
        for (int i2 = 0; i2 < gc9Var.f10874a; i2++) {
            int i3 = gc9Var.f10875b[i2] >>> 3;
            i41 i41Var = (i41) gc9Var.f10876c[i2];
            int iM8348h2 = pb1.m8348h(i3) + pb1.m8347g(2) + (pb1.m8347g(1) << 1);
            int iM8347g = pb1.m8347g(3);
            int size = i41Var.size();
            iM8348h += pb1.m8348h(size) + size + iM8347g + iM8348h2;
        }
        gc9Var.f10877d = iM8348h;
        return iM8348h;
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: i */
    public final t93 mo7010i() {
        t93 t93Var = this.f39981a;
        return t93Var != null ? t93Var.m10124i() : ((r93) t93Var.mo6406c(5)).m9213b();
    }
}
