package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz1 implements InterfaceC0957zs {

    /* JADX INFO: renamed from: a */
    public final pi9 f17033a;

    /* JADX INFO: renamed from: b */
    public final l99 f17034b;

    /* JADX INFO: renamed from: c */
    public final Object f17035c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0476mt f17036d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0476mt f17037e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0476mt f17038f;

    /* JADX INFO: renamed from: g */
    public final Object f17039g;

    /* JADX INFO: renamed from: h */
    public final long f17040h;

    public jz1(kz1 kz1Var, l99 l99Var, Object obj, AbstractC0476mt abstractC0476mt) {
        pi9 pi9Var = new pi9(kz1Var.f18858a);
        this.f17033a = pi9Var;
        this.f17034b = l99Var;
        this.f17035c = obj;
        AbstractC0476mt abstractC0476mt2 = (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
        this.f17036d = abstractC0476mt2;
        this.f17037e = C0823w5.m11379o(abstractC0476mt);
        y73 y73Var = l99Var.f19431b;
        AbstractC0476mt abstractC0476mtMo5843c = pi9Var.f27358d;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt2.mo5843c();
            pi9Var.f27358d = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt3 = pi9Var.f27358d;
            ww2 ww2Var = pi9Var.f27355a;
            if (i >= iMo5842b) {
                if (abstractC0476mt3 == null) {
                    z14.m12800N("targetVector");
                    throw null;
                }
                this.f17039g = y73Var.mo37c(abstractC0476mt3);
                AbstractC0476mt abstractC0476mtMo5843c2 = pi9Var.f27357c;
                if (abstractC0476mtMo5843c2 == null) {
                    abstractC0476mtMo5843c2 = abstractC0476mt2.mo5843c();
                    pi9Var.f27357c = abstractC0476mtMo5843c2;
                }
                int iMo5842b2 = abstractC0476mtMo5843c2.mo5842b();
                long jMax = 0;
                for (int i2 = 0; i2 < iMo5842b2; i2++) {
                    abstractC0476mt2.getClass();
                    jMax = Math.max(jMax, ww2Var.mo3694k(abstractC0476mt.mo4703a(i2)));
                }
                this.f17040h = jMax;
                AbstractC0476mt abstractC0476mtM11379o = C0823w5.m11379o(this.f17033a.m8435a(jMax, this.f17036d, abstractC0476mt));
                this.f17038f = abstractC0476mtM11379o;
                int iMo5842b3 = abstractC0476mtM11379o.mo5842b();
                for (int i3 = 0; i3 < iMo5842b3; i3++) {
                    AbstractC0476mt abstractC0476mt4 = this.f17038f;
                    float fMo4703a = abstractC0476mt4.mo4703a(i3);
                    float f = this.f17033a.f27359e;
                    abstractC0476mt4.mo4705e(i3, nv4.m7751j(fMo4703a, -f, f));
                }
                return;
            }
            if (abstractC0476mt3 == null) {
                z14.m12800N("targetVector");
                throw null;
            }
            abstractC0476mt3.mo4705e(i, ww2Var.mo3695l(abstractC0476mt2.mo4703a(i), abstractC0476mt.mo4703a(i)));
            i++;
        }
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: a */
    public final boolean mo5901a() {
        return false;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: b */
    public final long mo5902b() {
        return this.f17040h;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: c */
    public final l99 mo5903c() {
        return this.f17034b;
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: d */
    public final AbstractC0476mt mo5904d(long j) {
        if (m13099e(j)) {
            return this.f17038f;
        }
        return this.f17033a.m8435a(j, this.f17036d, this.f17037e);
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: f */
    public final Object mo5905f(long j) {
        if (m13099e(j)) {
            return this.f17039g;
        }
        y73 y73Var = this.f17034b.f19431b;
        pi9 pi9Var = this.f17033a;
        AbstractC0476mt abstractC0476mtMo5843c = pi9Var.f27356b;
        AbstractC0476mt abstractC0476mt = this.f17036d;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt.mo5843c();
            pi9Var.f27356b = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt2 = pi9Var.f27356b;
            if (i >= iMo5842b) {
                if (abstractC0476mt2 != null) {
                    return y73Var.mo37c(abstractC0476mt2);
                }
                z14.m12800N("valueVector");
                throw null;
            }
            if (abstractC0476mt2 == null) {
                z14.m12800N("valueVector");
                throw null;
            }
            abstractC0476mt2.mo4705e(i, pi9Var.f27355a.mo3696m(j, abstractC0476mt.mo4703a(i), this.f17037e.mo4703a(i)));
            i++;
        }
    }

    @Override // p000.InterfaceC0957zs
    /* JADX INFO: renamed from: g */
    public final Object mo5906g() {
        return this.f17039g;
    }
}
