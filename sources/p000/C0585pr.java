package p000;

/* JADX INFO: renamed from: pr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0585pr {

    /* JADX INFO: renamed from: a */
    public final l99 f27700a;

    /* JADX INFO: renamed from: b */
    public final Object f27701b;

    /* JADX INFO: renamed from: c */
    public final C0255gt f27702c;

    /* JADX INFO: renamed from: d */
    public final ky5 f27703d;

    /* JADX INFO: renamed from: e */
    public final ky5 f27704e;

    /* JADX INFO: renamed from: f */
    public final uf5 f27705f;

    /* JADX INFO: renamed from: g */
    public final tf8 f27706g;

    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt f27707h;

    /* JADX INFO: renamed from: i */
    public final AbstractC0476mt f27708i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0476mt f27709j;

    /* JADX INFO: renamed from: k */
    public final AbstractC0476mt f27710k;

    public C0585pr(Object obj, l99 l99Var, Object obj2) {
        this.f27700a = l99Var;
        this.f27701b = obj2;
        C0255gt c0255gt = new C0255gt(l99Var, obj, null, 60);
        this.f27702c = c0255gt;
        this.f27703d = i15.m4847q(Boolean.FALSE);
        this.f27704e = i15.m4847q(obj);
        this.f27705f = new uf5();
        this.f27706g = new tf8(obj2);
        AbstractC0476mt abstractC0476mt = c0255gt.f11764k;
        boolean z = abstractC0476mt instanceof C0292ht;
        AbstractC0476mt abstractC0476mt2 = z ? l14.f18910f : abstractC0476mt instanceof C0365jt ? l14.f18911g : abstractC0476mt instanceof C0402kt ? l14.f18912h : l14.f18913i;
        this.f27707h = abstractC0476mt2;
        AbstractC0476mt abstractC0476mt3 = z ? l14.f18906b : abstractC0476mt instanceof C0365jt ? l14.f18907c : abstractC0476mt instanceof C0402kt ? l14.f18908d : l14.f18909e;
        this.f27708i = abstractC0476mt3;
        this.f27709j = abstractC0476mt2;
        this.f27710k = abstractC0476mt3;
    }

    /* JADX INFO: renamed from: b */
    public static Object m8474b(C0585pr c0585pr, Object obj, InterfaceC0181et interfaceC0181et, Float f, y73 y73Var, nn1 nn1Var, int i) {
        if ((i & 2) != 0) {
            interfaceC0181et = c0585pr.f27706g;
        }
        InterfaceC0181et interfaceC0181et2 = interfaceC0181et;
        Object objMo37c = f;
        if ((i & 4) != 0) {
            objMo37c = c0585pr.f27700a.f19431b.mo37c(c0585pr.f27702c.f11764k);
        }
        Object obj2 = objMo37c;
        if ((i & 8) != 0) {
            y73Var = null;
        }
        return c0585pr.m8475a(obj, interfaceC0181et2, obj2, y73Var, nn1Var);
    }

    /* JADX INFO: renamed from: a */
    public final Object m8475a(Object obj, InterfaceC0181et interfaceC0181et, Object obj2, y73 y73Var, nn1 nn1Var) {
        Object objM8478e = m8478e();
        l99 l99Var = this.f27700a;
        return uf5.m10712a(this.f27705f, new C0474mr(this, obj2, new rq8(interfaceC0181et, l99Var, objM8478e, obj, (AbstractC0476mt) l99Var.f19430a.mo37c(obj2)), this.f27702c.f11765l, y73Var, null), nn1Var);
    }

    /* JADX INFO: renamed from: c */
    public final Object m8476c(Object obj) {
        AbstractC0476mt abstractC0476mt = this.f27707h;
        AbstractC0476mt abstractC0476mt2 = this.f27709j;
        boolean zM12812k = z14.m12812k(abstractC0476mt2, abstractC0476mt);
        AbstractC0476mt abstractC0476mt3 = this.f27710k;
        if (!zM12812k || !z14.m12812k(abstractC0476mt3, this.f27708i)) {
            l99 l99Var = this.f27700a;
            AbstractC0476mt abstractC0476mt4 = (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
            int iMo5842b = abstractC0476mt4.mo5842b();
            boolean z = false;
            for (int i = 0; i < iMo5842b; i++) {
                if (abstractC0476mt4.mo4703a(i) < abstractC0476mt2.mo4703a(i) || abstractC0476mt4.mo4703a(i) > abstractC0476mt3.mo4703a(i)) {
                    abstractC0476mt4.mo4705e(i, nv4.m7751j(abstractC0476mt4.mo4703a(i), abstractC0476mt2.mo4703a(i), abstractC0476mt3.mo4703a(i)));
                    z = true;
                }
            }
            if (z) {
                return l99Var.f19431b.mo37c(abstractC0476mt4);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final void m8477d() {
        C0255gt c0255gt = this.f27702c;
        c0255gt.f11764k.mo4704d();
        c0255gt.f11765l = Long.MIN_VALUE;
        this.f27703d.setValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: e */
    public final Object m8478e() {
        return this.f27702c.f11763j.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8479f() {
        return ((Boolean) this.f27703d.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final Object m8480g(nn1 nn1Var, Object obj) {
        Object objM10712a = uf5.m10712a(this.f27705f, new C0511nr(this, obj, null, (byte) 0), nn1Var);
        return objM10712a == ap1.f1423i ? objM10712a : dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m8481h(zo8 zo8Var) {
        Object objM10712a = uf5.m10712a(this.f27705f, new C0548or(this, null, (byte) 0), zo8Var);
        return objM10712a == ap1.f1423i ? objM10712a : dc9.f5870a;
    }

    public /* synthetic */ C0585pr(Object obj, l99 l99Var, Object obj2, int i) {
        this(obj, l99Var, (i & 4) != 0 ? null : obj2);
    }
}
