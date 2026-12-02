package p000;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xb8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40075i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dc8 f40076j;

    public /* synthetic */ xb8(dc8 dc8Var, byte b) {
        this.f40075i = b;
        this.f40076j = dc8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws PendingIntent.CanceledException {
        int i;
        byte b = this.f40075i;
        dc9 dc9Var = dc9.f5870a;
        dc8 dc8Var = this.f40076j;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                y73 y73Var = dc8Var.f5855e;
                if (y73Var != null) {
                    y73Var.mo37c(f);
                } else {
                    dc8Var.m2333b(fFloatValue);
                }
                return dc9Var;
            case 1:
                x04 x04Var = (x04) obj;
                dc8Var.f5861k.m4728i((int) (x04Var.f39501a >> 32));
                dc8Var.f5862l.m4728i((int) (x04Var.f39501a & 4294967295L));
                return dc9Var;
            case 2:
                float fFloatValue2 = ((Float) obj).floatValue();
                fb1 fb1Var = dc8Var.f5853c;
                gy5 gy5Var = dc8Var.f5854d;
                float f2 = fb1Var.f9141a;
                float f3 = fb1Var.f9142b;
                float fM7751j = nv4.m7751j(fFloatValue2, f2, f3);
                byte b2 = dc8Var.f5851a;
                boolean z = false;
                if (b2 > 0 && (i = b2 + 1) >= 0) {
                    float fAbs = fM7751j;
                    float f4 = fAbs;
                    int i2 = 0;
                    while (true) {
                        float fM4843m = i15.m4843m(fb1Var.f9141a, f3, i2 / i);
                        float f5 = fM4843m - fM7751j;
                        if (Math.abs(f5) <= fAbs) {
                            fAbs = Math.abs(f5);
                            f4 = fM4843m;
                        }
                        if (i2 != i) {
                            i2++;
                        } else {
                            fM7751j = f4;
                        }
                    }
                }
                if (fM7751j != gy5Var.m4324h()) {
                    if (fM7751j != gy5Var.m4324h()) {
                        y73 y73Var2 = dc8Var.f5855e;
                        if (y73Var2 != null) {
                            y73Var2.mo37c(Float.valueOf(fM7751j));
                        } else {
                            dc8Var.m2333b(fM7751j);
                        }
                    }
                    w73 w73Var = dc8Var.f5852b;
                    if (w73Var != null) {
                        w73Var.mo240b();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                dc8Var.m2332a(0.0f);
                dc8Var.f5865o.mo240b();
                return dc9Var;
        }
    }
}
