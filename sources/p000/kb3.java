package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kb3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17559i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f17560j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f17561k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f17562l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f17563m;

    public /* synthetic */ kb3(w73 w73Var, float f, w73 w73Var2, oo4 oo4Var) {
        this.f17559i = (byte) 1;
        this.f17561k = w73Var;
        this.f17560j = f;
        this.f17562l = w73Var2;
        this.f17563m = oo4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f17559i;
        float fMo4360a = 0.0f;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f17563m;
        Object obj3 = this.f17562l;
        Object obj4 = this.f17561k;
        float f = this.f17560j;
        switch (b) {
            case 0:
                bk7 bk7Var = (bk7) obj4;
                cb3 cb3Var = (cb3) obj3;
                gy5 gy5Var = (gy5) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = bk7Var.f2804i;
                if (j != 0) {
                    long j2 = jLongValue - j;
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    cb3Var.m1657a((long) (j2 / f));
                }
                bk7Var.f2804i = jLongValue;
                long j3 = cb3Var.f4028a - 1600000000;
                gy5Var.m4325i((float) ((j3 >= 0 ? j3 : 0L) / 9.0E8d));
                return dc9Var;
            case 1:
                oo4 oo4Var = (oo4) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                a71 a71Var = ve4Var.f36969i;
                ve4Var.m11009a();
                float fFloatValue = ((Number) ((w73) obj4).mo240b()).floatValue();
                float fFloatValue2 = f - ((Number) ((w73) obj3).mo240b()).floatValue();
                if (fFloatValue2 < 0.0f) {
                    fFloatValue2 = 0.0f;
                }
                if (f > 0.0f && fFloatValue2 > 0.0f && fFloatValue > 0.0f) {
                    float f2 = fFloatValue2 / f;
                    oa1 oa1Var = a71Var.f301j;
                    long jM7889E = oa1Var.m7889E();
                    oa1Var.m7923v().mo9341i();
                    try {
                        ((ct7) oa1Var.f25076j).m2128u(0L, 1.0f, f2);
                        md2.m7144Q0(ve4Var, oo4Var, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), fFloatValue, null, null, 0, 114);
                    } finally {
                        ov6.m8194v(oa1Var, jM7889E);
                    }
                }
                return dc9Var;
            case 2:
                zj7 zj7Var = (zj7) obj4;
                iy7 iy7Var = (iy7) obj3;
                ed8 ed8Var = (ed8) obj2;
                C0144dt c0144dt = (C0144dt) obj;
                float fAbs = Math.abs(((Number) c0144dt.f6650e.getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                ky5 ky5Var = c0144dt.f6650e;
                if (fAbs >= fAbs2) {
                    float fM9753z = sd5.m9753z(((Number) ky5Var.getValue()).floatValue(), f);
                    sd5.m9747t(c0144dt, iy7Var, ed8Var, fM9753z - zj7Var.f43474i);
                    c0144dt.m2508a();
                    zj7Var.f43474i = fM9753z;
                } else {
                    sd5.m9747t(c0144dt, iy7Var, ed8Var, ((Number) ky5Var.getValue()).floatValue() - zj7Var.f43474i);
                    zj7Var.f43474i = ((Number) ky5Var.getValue()).floatValue();
                }
                return dc9Var;
            default:
                zj7 zj7Var2 = (zj7) obj4;
                iy7 iy7Var2 = (iy7) obj3;
                y73 y73Var = (y73) obj2;
                C0144dt c0144dt2 = (C0144dt) obj;
                float fM9753z2 = sd5.m9753z(((Number) c0144dt2.f6650e.getValue()).floatValue(), f);
                float f3 = fM9753z2 - zj7Var2.f43474i;
                try {
                    fMo4360a = iy7Var2.mo4360a(f3);
                    break;
                } catch (CancellationException unused) {
                    c0144dt2.m2508a();
                }
                y73Var.mo37c(Float.valueOf(fMo4360a));
                if (Math.abs(f3 - fMo4360a) > 0.5f || fM9753z2 != ((Number) c0144dt2.f6650e.getValue()).floatValue()) {
                    c0144dt2.m2508a();
                }
                zj7Var2.f43474i += fMo4360a;
                return dc9Var;
        }
    }

    public /* synthetic */ kb3(float f, zj7 zj7Var, iy7 iy7Var, y73 y73Var, byte b) {
        this.f17559i = b;
        this.f17560j = f;
        this.f17561k = zj7Var;
        this.f17562l = iy7Var;
        this.f17563m = y73Var;
    }

    public /* synthetic */ kb3(bk7 bk7Var, cb3 cb3Var, float f, gy5 gy5Var) {
        this.f17559i = (byte) 0;
        this.f17561k = bk7Var;
        this.f17562l = cb3Var;
        this.f17560j = f;
        this.f17563m = gy5Var;
    }
}
