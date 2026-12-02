package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ri4 implements t15 {

    /* JADX INFO: renamed from: a */
    public final si4 f30555a;

    /* JADX INFO: renamed from: b */
    public final int f30556b;

    /* JADX INFO: renamed from: c */
    public final boolean f30557c;

    /* JADX INFO: renamed from: d */
    public final float f30558d;

    /* JADX INFO: renamed from: e */
    public final t15 f30559e;

    /* JADX INFO: renamed from: f */
    public final float f30560f;

    /* JADX INFO: renamed from: g */
    public final boolean f30561g;

    /* JADX INFO: renamed from: h */
    public final zo1 f30562h;

    /* JADX INFO: renamed from: i */
    public final e42 f30563i;

    /* JADX INFO: renamed from: j */
    public final long f30564j;

    /* JADX INFO: renamed from: k */
    public final int f30565k;

    /* JADX INFO: renamed from: l */
    public final List f30566l;

    /* JADX INFO: renamed from: m */
    public final int f30567m;

    /* JADX INFO: renamed from: n */
    public final int f30568n;

    /* JADX INFO: renamed from: o */
    public final int f30569o;

    /* JADX INFO: renamed from: p */
    public final bv5 f30570p;

    /* JADX INFO: renamed from: q */
    public final int f30571q;

    /* JADX INFO: renamed from: r */
    public final int f30572r;

    public ri4(si4 si4Var, int i, boolean z, float f, t15 t15Var, float f2, boolean z2, zo1 zo1Var, e42 e42Var, long j, int i2, List list, int i3, int i4, int i5, bv5 bv5Var, int i6, int i7) {
        this.f30555a = si4Var;
        this.f30556b = i;
        this.f30557c = z;
        this.f30558d = f;
        this.f30559e = t15Var;
        this.f30560f = f2;
        this.f30561g = z2;
        this.f30562h = zo1Var;
        this.f30563i = e42Var;
        this.f30564j = j;
        this.f30565k = i2;
        this.f30566l = list;
        this.f30567m = i3;
        this.f30568n = i4;
        this.f30569o = i5;
        this.f30570p = bv5Var;
        this.f30571q = i6;
        this.f30572r = i7;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: a */
    public final int mo276a() {
        return this.f30559e.mo276a();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: b */
    public final int mo277b() {
        return this.f30559e.mo277b();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: c */
    public final Map mo278c() {
        return this.f30559e.mo278c();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: d */
    public final void mo279d() {
        this.f30559e.mo279d();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: e */
    public final y73 mo1698e() {
        return this.f30559e.mo1698e();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: f */
    public final m83 mo1699f() {
        return this.f30559e.mo1699f();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: g */
    public final y73 mo280g() {
        return this.f30559e.mo280g();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX INFO: renamed from: h */
    public final ri4 m9292h(int i, boolean z) {
        si4 si4Var;
        int i2;
        if (this.f30561g) {
            return null;
        }
        List list = this.f30566l;
        if (list.isEmpty() || (si4Var = this.f30555a) == null) {
            return null;
        }
        int iM9829m = si4Var.m9829m();
        int i3 = this.f30556b - i;
        if (i3 < 0 || i3 >= iM9829m) {
            return null;
        }
        si4 si4Var2 = (si4) xb1.m12058i0(list);
        si4 si4Var3 = (si4) xb1.m12067r0(list);
        if (si4Var2.f32365v || si4Var3.f32365v) {
            return null;
        }
        int i4 = si4Var2.f32358o;
        int i5 = this.f30568n;
        int i6 = this.f30567m;
        if (i < 0) {
            if (Math.min((si4Var2.m9829m() + i4) - i6, (si4Var3.m9829m() + si4Var3.f32358o) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - i4, i5 - si4Var3.f32358o) <= i) {
            return null;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            si4 si4Var4 = (si4) list.get(i7);
            boolean z2 = si4Var4.f32346c;
            int[] iArr = si4Var4.f32369z;
            if (!si4Var4.f32365v) {
                si4Var4.f32358o += i;
                int length = iArr.length;
                for (int i8 = 0; i8 < length; i8++) {
                    int i9 = i8 & 1;
                    if (z2) {
                        if (i9 != 0) {
                            iArr[i8] = iArr[i8] + i;
                        }
                    } else if (i9 == 0) {
                        iArr[i8] = iArr[i8] + i;
                    }
                }
                if (z) {
                    int size2 = si4Var4.f32345b.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        ch4 ch4VarM4093a = si4Var4.f32356m.m4093a(i10, si4Var4.f32354k);
                        if (ch4VarM4093a != null) {
                            long j = ch4VarM4093a.f4303l;
                            int i11 = (int) (j >> 32);
                            if (z2) {
                                i2 = ((int) (j & 4294967295L)) + i;
                            } else {
                                i11 += i;
                                i2 = (int) (j & 4294967295L);
                            }
                            ch4VarM4093a.f4303l = (((long) i11) << 32) | (((long) i2) & 4294967295L);
                        }
                        i10++;
                        i3 = i3;
                    }
                }
            }
            i7++;
            i3 = i3;
        }
        return new ri4(this.f30555a, i3, this.f30557c || i > 0, i, this.f30559e, this.f30560f, this.f30561g, this.f30562h, this.f30563i, this.f30564j, this.f30565k, list, this.f30567m, this.f30568n, this.f30569o, this.f30570p, this.f30571q, this.f30572r);
    }

    /* JADX INFO: renamed from: i */
    public final long m9293i() {
        t15 t15Var = this.f30559e;
        return (((long) t15Var.mo277b()) << 32) | (((long) t15Var.mo276a()) & 4294967295L);
    }
}
