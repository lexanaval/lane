package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5245i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5246j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5247k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5248l;

    public /* synthetic */ cx6(int i, ef5 ef5Var, ef5 ef5Var2) {
        this.f5245i = (byte) 1;
        this.f5246j = i;
        this.f5247k = ef5Var;
        this.f5248l = ef5Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        bj1 bj1Var;
        bj1 bj1Var2;
        int i;
        boolean z;
        int i2;
        int i3;
        byte b = this.f5245i;
        int i4 = 0;
        Object obj2 = this.f5247k;
        Object obj3 = this.f5248l;
        int i5 = this.f5246j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ef5 ef5Var = (ef5) obj2;
                ((String) obj).getClass();
                if (((hy5) obj3).m4727h() == i5) {
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
            case 1:
                Integer numValueOf = Integer.valueOf(i5);
                List list = x57.f39772d;
                ((ef5) obj2).setValue(numValueOf);
                ((ef5) obj3).setValue(new nq5(0L));
                break;
            case 2:
                hj7 hj7Var = (hj7) obj3;
                le5 le5Var = (le5) obj2;
                bj1 bj1Var3 = (bj1) obj;
                if (hj7Var.f12921e == i5 && z14.m12812k(le5Var, hj7Var.f12922f) && (bj1Var3 instanceof hj1)) {
                    long[] jArr = le5Var.f19639a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = i4;
                                while (i9 < i8) {
                                    if ((255 & j) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        Object obj4 = le5Var.f19640b[i10];
                                        boolean z2 = le5Var.f19641c[i10] != i5;
                                        if (z2) {
                                            i = i7;
                                            hj1 hj1Var = (hj1) bj1Var3;
                                            bj1Var2 = bj1Var3;
                                            xe5 xe5Var = hj1Var.f12879o;
                                            i15.m4852v(xe5Var, obj4, hj7Var);
                                            z = z2;
                                            if (obj4 instanceof q42) {
                                                q42 q42Var = (q42) obj4;
                                                if (!xe5Var.m12112c(q42Var)) {
                                                    i15.m4853w(hj1Var.f12882r, q42Var);
                                                }
                                                xe5 xe5Var2 = hj7Var.f12923g;
                                                if (xe5Var2 != null) {
                                                    xe5Var2.m12120k(obj4);
                                                }
                                            }
                                        } else {
                                            bj1Var2 = bj1Var3;
                                            z = z2;
                                            i = i7;
                                        }
                                        if (z) {
                                            le5Var.m6782g(i10);
                                        }
                                    } else {
                                        bj1Var2 = bj1Var3;
                                        i = i7;
                                    }
                                    j >>= i;
                                    i9++;
                                    i7 = i;
                                    bj1Var3 = bj1Var2;
                                }
                                bj1Var = bj1Var3;
                                if (i8 != i7) {
                                    break;
                                }
                            } else {
                                bj1Var = bj1Var3;
                            }
                            if (i6 != length) {
                                i6++;
                                bj1Var3 = bj1Var;
                                i4 = 0;
                            }
                        }
                    }
                }
                break;
            case 3:
                gy7 gy7Var = (gy7) obj3;
                l36 l36Var = (l36) obj2;
                k36 k36Var = (k36) obj;
                int iM4727h = gy7Var.f11943w.f17010a.m4727h();
                if (iM4727h < 0) {
                    iM4727h = 0;
                }
                if (iM4727h <= i5) {
                    i5 = iM4727h;
                }
                int i11 = -i5;
                if (gy7Var.f11944x) {
                    i3 = i11;
                    i2 = 0;
                } else {
                    i2 = i11;
                    i3 = 0;
                }
                k36Var.f17233i = true;
                k36.m5999k(k36Var, l36Var, i2, i3, null, 12);
                k36Var.f17233i = false;
                break;
            case 4:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m573r((((Number) ((C0255gt) obj2).f11763j.getValue()).floatValue() * (((((((float) Math.sin((i5 * 1.7f) + ((Number) ((C0585pr) obj3).m8478e()).floatValue())) + 1.0f) * 0.75f) / 2.0f) + 0.25f) - 0.2f)) + 0.2f);
                ar7Var.m577z(yy4.m12756i(0.5f, 1.0f));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                mj9 mj9Var = (mj9) obj3;
                l36 l36Var2 = (l36) obj2;
                k36 k36Var2 = (k36) obj;
                int i12 = mj9Var.f22338j;
                ru8 ru8Var = mj9Var.f22337i;
                m79 m79Var = mj9Var.f22339k;
                tw8 tw8Var = (tw8) mj9Var.f22340l.mo240b();
                ru8Var.m9420a(bv5.f3294i, m15.m7058s(k36Var2, i12, m79Var, tw8Var != null ? tw8Var.f34799a : null, false, l36Var2.f19043i), i5, l36Var2.f19044j);
                k36.m5998j(k36Var2, l36Var2, 0, Math.round(-ru8Var.f31163a.m4324h()));
                break;
            default:
                String str = (String) obj3;
                String str2 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/listening-history");
                k15.m5961r(ho3Var, "limit", String.valueOf(i5));
                if (str != null) {
                    k15.m5961r(ho3Var, "cursor", str);
                }
                cf3 cf3Var = ho3Var.f13110c;
                cf3Var.m5282S0("Authorization", str2);
                cf3Var.m5282S0("Cache-Control", "no-store");
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ cx6(int i, hy5 hy5Var, ef5 ef5Var) {
        this.f5245i = (byte) 0;
        this.f5246j = i;
        this.f5248l = hy5Var;
        this.f5247k = ef5Var;
    }

    public /* synthetic */ cx6(mj9 mj9Var, l36 l36Var, int i) {
        this.f5245i = (byte) 5;
        this.f5248l = mj9Var;
        this.f5247k = l36Var;
        this.f5246j = i;
    }

    public /* synthetic */ cx6(tx9 tx9Var, int i, String str, String str2) {
        this.f5245i = (byte) 6;
        this.f5246j = i;
        this.f5248l = str;
        this.f5247k = str2;
    }

    public /* synthetic */ cx6(Object obj, int i, Object obj2, byte b) {
        this.f5245i = b;
        this.f5248l = obj;
        this.f5246j = i;
        this.f5247k = obj2;
    }
}
