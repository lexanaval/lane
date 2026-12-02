package p000;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p24 {

    /* JADX INFO: renamed from: a */
    public final cs7 f26678a;

    /* JADX INFO: renamed from: b */
    public final c99 f26679b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f26680c;

    /* JADX INFO: renamed from: d */
    public final ReentrantLock f26681d;

    /* JADX INFO: renamed from: e */
    public final zh3 f26682e;

    /* JADX INFO: renamed from: f */
    public final zh3 f26683f;

    /* JADX INFO: renamed from: g */
    public final Object f26684g;

    public p24(cs7 cs7Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f26678a = cs7Var;
        c99 c99Var = new c99(cs7Var, linkedHashMap, linkedHashMap2, strArr, cs7Var.f5056j, new w52(1, this, p24.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 14));
        this.f26679b = c99Var;
        this.f26680c = new LinkedHashMap();
        this.f26681d = new ReentrantLock();
        new AtomicInteger(0);
        this.f26682e = new zh3(this, (byte) 27);
        this.f26683f = new zh3(this, (byte) 28);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.f26684g = new Object();
        c99Var.f3950j = new xh2(this, (byte) 15);
    }

    /* JADX INFO: renamed from: a */
    public final void m8292a() {
        if (((AtomicBoolean) this.f26678a.f5053g.f25078l).get()) {
            return;
        }
        c99 c99Var = this.f26679b;
        c99Var.getClass();
        this.f26682e.getClass();
        zh3 zh3Var = this.f26683f;
        zh3Var.getClass();
        if (((AtomicBoolean) c99Var.f3949i).compareAndSet(false, true)) {
            q41 q41Var = ((cs7) c99Var.f3942b).f5047a;
            nn1 nn1Var = null;
            if (q41Var != null) {
                e65.m2776G(q41Var, new vo1("Room Invalidation Tracker Refresh"), null, new m98(c99Var, zh3Var, nn1Var, (byte) 15), 2);
            } else {
                z14.m12800N("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m8293b(zo8 zo8Var) throws Throwable {
        if (((AtomicBoolean) this.f26678a.f5053g.f25078l).get()) {
            fr2.m3619r("Database is closed");
            return null;
        }
        Object objM1646g = this.f26679b.m1646g(zo8Var);
        return objM1646g == ap1.f1423i ? objM1646g : dc9.f5870a;
    }
}
