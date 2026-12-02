package p000;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bj4 {

    /* JADX INFO: renamed from: a */
    public final String f2716a;

    /* JADX INFO: renamed from: b */
    public final Object f2717b = new Object();

    /* JADX INFO: renamed from: c */
    public volatile Object f2718c;

    public bj4(Class cls) {
        this.f2716a = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m1188a() {
        Logger logger = (Logger) this.f2718c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f2717b) {
            Logger logger2 = (Logger) this.f2718c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger(this.f2716a);
            this.f2718c = logger3;
            return logger3;
        }
    }

    public bj4(String str, jl9 jl9Var, y73 y73Var, zo1 zo1Var) {
        this.f2716a = str;
    }
}
