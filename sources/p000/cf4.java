package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cf4 implements t15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f4168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t15 f4169b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gf4 f4170c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f4171d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ t15 f4172e;

    public /* synthetic */ cf4(t15 t15Var, gf4 gf4Var, int i, t15 t15Var2, byte b) {
        this.f4168a = b;
        this.f4170c = gf4Var;
        this.f4171d = i;
        this.f4172e = t15Var2;
        this.f4169b = t15Var;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: a */
    public final int mo276a() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo276a();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: b */
    public final int mo277b() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo277b();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: c */
    public final Map mo278c() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo278c();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[LOOP:0: B:11:0x002f->B:32:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[SYNTHETIC] */
    @Override // p000.t15
    /* JADX INFO: renamed from: d */
    public final void mo279d() {
        byte b = this.f4168a;
        t15 t15Var = this.f4172e;
        int i = this.f4171d;
        gf4 gf4Var = this.f4170c;
        switch (b) {
            case 0:
                gf4Var.f11012m = i;
                t15Var.mo279d();
                kf5 kf5Var = gf4Var.f11020u;
                xe5 xe5Var = gf4Var.f11019t;
                long[] jArr = xe5Var.f40200a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Object obj = xe5Var.f40201b[i6];
                                    um8 um8Var = (um8) xe5Var.f40202c[i6];
                                    int iM6255i = kf5Var.m6255i(obj);
                                    if (iM6255i >= 0) {
                                        if (iM6255i >= gf4Var.f11012m) {
                                            Object obj2 = zl5.f43563x;
                                            Object[] objArr = kf5Var.f17776i;
                                            Object obj3 = objArr[iM6255i];
                                            objArr[iM6255i] = obj2;
                                        } else {
                                            i3 = i3;
                                        }
                                    }
                                    if (gf4Var.f11017r.m12111b(obj)) {
                                        um8Var.mo2891a();
                                    }
                                    xe5Var.m12121l(i6);
                                } else {
                                    i3 = i3;
                                }
                                j >>= i3;
                                i5++;
                                i3 = i3;
                            }
                            if (i4 == i3) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                gf4Var.m4076f(gf4Var.f11011l);
                break;
            default:
                gf4Var.f11011l = i;
                t15Var.mo279d();
                if (gf4Var.f11008i.f33847p == null) {
                    gf4Var.m4076f(gf4Var.f11011l);
                }
                break;
        }
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: e */
    public final y73 mo1698e() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo1698e();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: f */
    public final m83 mo1699f() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo1699f();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: g */
    public final y73 mo280g() {
        switch (this.f4168a) {
            case 0:
                break;
        }
        return this.f4169b.mo280g();
    }
}
