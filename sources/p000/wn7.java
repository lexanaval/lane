package p000;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wn7 {

    /* JADX INFO: renamed from: a */
    public final gh9 f39002a;

    /* JADX INFO: renamed from: b */
    public long f39003b;

    /* JADX INFO: renamed from: c */
    public int f39004c;

    public wn7() {
        de7 de7Var = de7.f6018j;
        if (de7Var == null) {
            Pattern pattern = gh9.f11125b;
            de7Var = new de7((byte) 7);
            de7.f6018j = de7Var;
        }
        gh9 gh9Var = gh9.f11126c;
        if (gh9Var == null) {
            gh9Var = new gh9(de7Var);
            gh9.f11126c = gh9Var;
        }
        this.f39002a = gh9Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m11592a() {
        boolean z;
        if (this.f39004c != 0) {
            this.f39002a.f11127a.getClass();
            if (System.currentTimeMillis() <= this.f39003b) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m11593b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                try {
                    this.f39004c = 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        this.f39004c++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                try {
                    jMin = (long) Math.min(Math.pow(2.0d, this.f39004c) + ((long) (Math.random() * 1000.0d)), 1800000.0d);
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                jMin = 86400000;
            }
            this.f39002a.f11127a.getClass();
            this.f39003b = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }
}
