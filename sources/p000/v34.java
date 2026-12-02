package p000;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v34 implements yw3 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f36497j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ long f36498k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ long f36499l;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* JADX INFO: renamed from: i */
    public final km5 f36500i;

    static {
        Unsafe unsafe = t00.f33165a;
        f36498k = unsafe.objectFieldOffset(v34.class.getDeclaredField("_isCompleting$volatile"));
        f36499l = unsafe.objectFieldOffset(v34.class.getDeclaredField("_rootCause$volatile"));
        f36497j = unsafe.objectFieldOffset(v34.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public v34(km5 km5Var, Throwable th) {
        this.f36500i = km5Var;
        this._rootCause$volatile = th;
    }

    /* JADX INFO: renamed from: a */
    public final void m10938a(Throwable th) {
        Throwable thM10939b = m10939b();
        if (thM10939b == null) {
            t00.f33165a.putObjectVolatile(this, f36499l, th);
            return;
        }
        if (th != thM10939b) {
            Unsafe unsafe = t00.f33165a;
            long j = f36497j;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, th);
                return;
            }
            if (!(objectVolatile instanceof Throwable)) {
                if (objectVolatile instanceof ArrayList) {
                    ((ArrayList) objectVolatile).add(th);
                    return;
                } else {
                    fr2.m3619r(ov6.m8186n(objectVolatile, "State is "));
                    return;
                }
            }
            if (th == objectVolatile) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(objectVolatile);
            arrayList.add(th);
            unsafe.putObjectVolatile(this, j, arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Throwable m10939b() {
        return (Throwable) t00.f33165a.getObjectVolatile(this, f36499l);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10940c() {
        return m10939b() != null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10941d() {
        return t00.f33165a.getIntVolatile(this, f36498k) == 1;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m10942e(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = t00.f33165a;
        long j = f36497j;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                fr2.m3619r(ov6.m8186n(objectVolatile, "State is "));
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thM10939b = m10939b();
        if (thM10939b != null) {
            arrayList.add(0, thM10939b);
        }
        if (th != null && !th.equals(thM10939b)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, AbstractC0021ak.f946x);
        return arrayList;
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: g */
    public final boolean mo6333g() {
        return m10939b() == null;
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: h */
    public final km5 mo6334h() {
        return this.f36500i;
    }

    public final String toString() {
        return "Finishing[cancelling=" + m10940c() + ", completing=" + m10941d() + ", rootCause=" + m10939b() + ", exceptions=" + t00.f33165a.getObjectVolatile(this, f36497j) + ", list=" + this.f36500i + ']';
    }
}
