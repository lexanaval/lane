package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rv6 implements wh4 {

    /* JADX INFO: renamed from: a */
    public final int f31200a;

    /* JADX INFO: renamed from: b */
    public final j05 f31201b;

    /* JADX INFO: renamed from: c */
    public final y73 f31202c;

    /* JADX INFO: renamed from: d */
    public nl1 f31203d;

    /* JADX INFO: renamed from: e */
    public um8 f31204e;

    /* JADX INFO: renamed from: f */
    public tm8 f31205f;

    /* JADX INFO: renamed from: g */
    public boolean f31206g;

    /* JADX INFO: renamed from: h */
    public boolean f31207h;

    /* JADX INFO: renamed from: i */
    public boolean f31208i;

    /* JADX INFO: renamed from: j */
    public Object f31209j;

    /* JADX INFO: renamed from: k */
    public boolean f31210k;

    /* JADX INFO: renamed from: l */
    public mh3 f31211l;

    /* JADX INFO: renamed from: m */
    public boolean f31212m;

    /* JADX INFO: renamed from: n */
    public long f31213n;

    /* JADX INFO: renamed from: o */
    public long f31214o;

    /* JADX INFO: renamed from: p */
    public long f31215p = vb5.m10982b();

    /* JADX INFO: renamed from: q */
    public boolean f31216q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ d92 f31217r;

    public rv6(d92 d92Var, int i, j05 j05Var, y73 y73Var) {
        this.f31217r = d92Var;
        this.f31200a = i;
        this.f31201b = j05Var;
        this.f31202c = y73Var;
    }

    @Override // p000.wh4
    /* JADX INFO: renamed from: a */
    public final void mo8701a() {
        this.f31212m = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m9430b() {
        tm8 tm8Var = this.f31205f;
        if (tm8Var != null) {
            tm8Var.cancel();
        }
        this.f31205f = null;
        um8 um8Var = this.f31204e;
        if (um8Var != null) {
            um8Var.mo2891a();
        }
        this.f31204e = null;
        this.f31211l = null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9431c(C0915yn c0915yn) {
        boolean zM9432d;
        if (!this.f31217r.f5693a) {
            return false;
        }
        if (this.f31212m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zM9432d = m9432d(c0915yn);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zM9432d = m9432d(c0915yn);
        }
        dz0.m2653h0(-1L, "compose:lazy:prefetch:execute:item");
        return zM9432d;
    }

    @Override // p000.wh4
    public final void cancel() {
        if (this.f31207h) {
            return;
        }
        this.f31207h = true;
        m9430b();
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01d1  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean, int] */
    /* JADX INFO: renamed from: d */
    public final boolean m9432d(C0915yn c0915yn) {
        ?? r12;
        int i = this.f31200a;
        long j = i;
        dz0.m2653h0(j, "compose:lazy:prefetch:execute:item");
        jh4 jh4Var = (jh4) ((ih4) this.f31217r.f5694b).f14583b.mo240b();
        if (!this.f31207h) {
            int iMo5698a = jh4Var.mo5698a();
            if (i >= 0 && i < iMo5698a) {
                Object objMo5699b = jh4Var.mo5699b(i);
                Object obj = this.f31209j;
                if (obj != null && !objMo5699b.equals(obj)) {
                    m9430b();
                    return false;
                }
                Object objMo5700c = jh4Var.mo5700c(i);
                j05 j05Var = this.f31201b;
                gh0 gh0Var = (gh0) j05Var.f15464l;
                if (j05Var.f15463k != objMo5700c || gh0Var == null) {
                    xe5 xe5Var = (xe5) j05Var.f15462j;
                    Object objM12116g = xe5Var.m12116g(objMo5700c);
                    Object obj2 = objM12116g;
                    if (objM12116g == null) {
                        gh0 gh0Var2 = new gh0();
                        gh0Var2.f11100e = -1;
                        xe5Var.m12122m(objMo5700c, gh0Var2);
                        obj2 = gh0Var2;
                    }
                    gh0Var = (gh0) obj2;
                    j05Var.f15463k = objMo5700c;
                    j05Var.f15464l = gh0Var;
                }
                m9433e();
                long jM12685a = c0915yn.m12685a();
                this.f31213n = jM12685a;
                this.f31215p = vb5.m10982b();
                this.f31214o = 0L;
                dz0.m2653h0(jM12685a, "compose:lazy:prefetch:available_time_nanos");
                if (!m9433e()) {
                    if (m9435g(this.f31213n, gh0Var.f11096a + gh0Var.f11097b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            m9434f(objMo5699b, objMo5700c, gh0Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!m9433e()) {
                        return true;
                    }
                }
                if (this.f31205f != null) {
                    if (!m9435g(this.f31213n, gh0Var.f11098c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        tm8 tm8Var = this.f31205f;
                        if (tm8Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.f31204e = tm8Var.apply();
                        this.f31205f = null;
                        this.f31208i = true;
                        Trace.endSection();
                        m9436h();
                        gh0Var.f11098c = gh0.m4090a(this.f31214o, gh0Var.f11098c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.f31210k) {
                    if (this.f31213n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        um8 um8Var = this.f31204e;
                        if (um8Var == null) {
                            throw ml1.m7215c("Should precompose before resolving nested prefetch states");
                        }
                        ck7 ck7Var = new ck7();
                        um8Var.mo3489b(new C0020aj(ck7Var, (byte) 5));
                        List list = (List) ck7Var.f4584i;
                        this.f31211l = list != null ? new mh3(this, list) : null;
                        this.f31210k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                mh3 mh3Var = this.f31211l;
                if (mh3Var != null) {
                    int i2 = gh0Var.f11100e;
                    boolean z = this.f31212m;
                    List[] listArr = (List[]) mh3Var.f22237e;
                    int i3 = mh3Var.f22233a;
                    List list2 = (List) mh3Var.f22236d;
                    if (i3 < list2.size()) {
                        if (((rv6) mh3Var.f22238f).f31207h) {
                            vy3.m11159c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((xh4) list2.get(i4)).f40301d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (mh3Var.f22233a < list2.size()) {
                                try {
                                    if (listArr[mh3Var.f22233a] == null) {
                                        if (c0915yn.m12685a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = mh3Var.f22233a;
                                        xh4 xh4Var = (xh4) list2.get(i5);
                                        y73 y73Var = xh4Var.f40298a;
                                        vh4 vh4Var = new vh4(xh4Var, xh4Var.f40301d);
                                        y73Var.mo37c(vh4Var);
                                        ArrayList arrayList = vh4Var.f37090b;
                                        xh4Var.f40303f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[mh3Var.f22233a];
                                    list3.getClass();
                                    while (mh3Var.f22234b < list3.size()) {
                                        rv6 rv6Var = (rv6) list3.get(mh3Var.f22234b);
                                        if (z) {
                                            rv6 rv6Var2 = rv6Var != null ? rv6Var : null;
                                            if (rv6Var2 != null) {
                                                r12 = 1;
                                                rv6Var2.f31212m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        mh3Var.f22235c = r12;
                                        if (rv6Var.m9431c(c0915yn)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        mh3Var.f22234b += r12;
                                    }
                                    mh3Var.f22234b = 0;
                                    mh3Var.f22233a++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                mh3 mh3Var2 = this.f31211l;
                if (mh3Var2 != null && mh3Var2.f22235c) {
                    m9436h();
                    dz0.m2653h0(j, "compose:lazy:prefetch:execute:item");
                    mh3 mh3Var3 = this.f31211l;
                    if (mh3Var3 != null) {
                        mh3Var3.f22235c = false;
                    }
                }
                nl1 nl1Var = this.f31203d;
                if (!this.f31206g && nl1Var != null) {
                    if (!m9435g(this.f31213n, gh0Var.f11099d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = nl1Var.f24018a;
                        if (this.f31207h) {
                            vy3.m11157a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.f31206g) {
                            vy3.m11157a("Request was already measured!");
                        }
                        this.f31206g = true;
                        um8 um8Var2 = this.f31204e;
                        if (um8Var2 == null) {
                            throw ml1.m7215c("performComposition() must be called before performMeasure()");
                        }
                        int iMo3491d = um8Var2.mo3491d();
                        for (int i6 = 0; i6 < iMo3491d; i6++) {
                            um8Var2.mo3492e(i6, j2);
                        }
                        Trace.endSection();
                        m9436h();
                        gh0Var.f11099d = gh0.m4090a(this.f31214o, gh0Var.f11099d);
                        y73 y73Var2 = this.f31202c;
                        if (y73Var2 != null) {
                            y73Var2.mo37c(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                mh3 mh3Var4 = this.f31211l;
                if (this.f31206g && this.f31210k && mh3Var4 != null) {
                    List list4 = (List) mh3Var4.f22236d;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((xh4) list4.get(i7)).f40302e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = gh0Var.f11100e;
                    gh0Var.f11100e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((xh4) list4.get(i9)).f40303f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        gh0Var.f11099d = 0L;
                    }
                }
                return false;
            }
        }
        m9430b();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9433e() {
        tm8 tm8Var;
        return this.f31208i || ((tm8Var = this.f31205f) != null && tm8Var.mo2696f());
    }

    /* JADX INFO: renamed from: f */
    public final void m9434f(Object obj, Object obj2, gh0 gh0Var) {
        tm8 dz3Var;
        tm8 tm8Var = this.f31205f;
        if (tm8Var == null) {
            d92 d92Var = this.f31217r;
            m83 m83VarM5103a = ((ih4) d92Var.f5694b).m5103a(this.f31200a, obj, obj2);
            gf4 gf4VarM11090a = ((vm8) d92Var.f5695c).m11090a();
            if (gf4VarM11090a.f11008i.m10213K()) {
                gf4VarM11090a.m4081k(obj, m83VarM5103a, true);
                dz3Var = new dz3(gf4VarM11090a, obj, (byte) 14);
            } else {
                dz3Var = new ep3(gf4VarM11090a, obj, (byte) 14);
            }
            tm8Var = dz3Var;
            this.f31205f = tm8Var;
            this.f31209j = obj;
        }
        this.f31216q = false;
        while (!tm8Var.mo2696f() && !this.f31216q) {
            tm8Var.mo2691a(new rg1(this, gh0Var, (byte) 18));
        }
        m9436h();
        boolean z = this.f31216q;
        long j = this.f31214o;
        if (z) {
            gh0Var.f11097b = gh0.m4090a(j, gh0Var.f11097b);
        } else {
            gh0Var.f11096a = gh0.m4090a(j, gh0Var.f11096a);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9435g(long j, long j2) {
        if (this.f31212m) {
            j2 = 0;
        }
        return j > j2;
    }

    /* JADX INFO: renamed from: h */
    public final void m9436h() {
        long jM10982b = vb5.m10982b();
        long jM12774b = yy8.m12774b(jM10982b, this.f31215p);
        long j = jM12774b >> 1;
        C0769up c0769up = re2.f30351j;
        if ((((int) jM12774b) & 1) != 0) {
            if (j > 9223372036854L) {
                j = Long.MAX_VALUE;
            } else {
                j = j < -9223372036854L ? Long.MIN_VALUE : j * 1000000;
            }
        }
        this.f31214o = j;
        long j2 = this.f31213n - j;
        this.f31213n = j2;
        this.f31215p = jM10982b;
        dz0.m2653h0(j2, "compose:lazy:prefetch:available_time_nanos");
    }

    public final String toString() {
        nl1 nl1Var = this.f31203d;
        boolean zM9433e = m9433e();
        boolean z = this.f31206g;
        boolean z2 = this.f31207h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f31200a);
        sb.append(", constraints = ");
        sb.append(nl1Var);
        sb.append(", isComposed = ");
        tc5.m10157B(sb, zM9433e, ", isMeasured = ", z, ", isCanceled = ");
        return tc5.m10174q(sb, z2, " }");
    }
}
