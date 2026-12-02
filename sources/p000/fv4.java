package p000;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class fv4 {

    /* JADX INFO: renamed from: a */
    public final int f10063a;

    /* JADX INFO: renamed from: b */
    public final gv4 f10064b;

    /* JADX INFO: renamed from: c */
    public final C0431ll f10065c;

    /* JADX INFO: renamed from: d */
    public int f10066d;

    /* JADX INFO: renamed from: e */
    public int f10067e;

    /* JADX INFO: renamed from: f */
    public int f10068f;

    public fv4(int i) {
        this.f10063a = i;
        if (i <= 0) {
            fr2.m3618q("maxSize <= 0");
            throw null;
        }
        this.f10064b = new gv4();
        this.f10065c = new C0431ll((byte) 21);
    }

    /* JADX INFO: renamed from: a */
    public Object mo3679a(Object obj) {
        obj.getClass();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void mo3680b(Object obj, Object obj2, Object obj3) {
        obj.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final Object m3681c(Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (this.f10065c) {
            Object obj2 = this.f10064b.f11848a.get(obj);
            if (obj2 != null) {
                this.f10067e++;
                return obj2;
            }
            this.f10068f++;
            Object objMo3679a = mo3679a(obj);
            if (objMo3679a == null) {
                return null;
            }
            synchronized (this.f10065c) {
                objPut = this.f10064b.f11848a.put(obj, objMo3679a);
                if (objPut != null) {
                    this.f10064b.f11848a.put(obj, objPut);
                } else {
                    this.f10066d++;
                }
            }
            if (objPut != null) {
                mo3680b(obj, objMo3679a, objPut);
                return objPut;
            }
            m3684f(this.f10063a);
            return objMo3679a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m3682d(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        obj2.getClass();
        synchronized (this.f10065c) {
            this.f10066d++;
            objPut = this.f10064b.f11848a.put(obj, obj2);
            if (objPut != null) {
                this.f10066d--;
            }
        }
        if (objPut != null) {
            mo3680b(obj, objPut, obj2);
        }
        m3684f(this.f10063a);
        return objPut;
    }

    /* JADX INFO: renamed from: e */
    public final Object m3683e(Object obj) {
        Object objRemove;
        synchronized (this.f10065c) {
            objRemove = this.f10064b.f11848a.remove(obj);
            if (objRemove != null) {
                this.f10066d--;
            }
        }
        if (objRemove != null) {
            mo3680b(obj, objRemove, null);
        }
        return objRemove;
    }

    /* JADX INFO: renamed from: f */
    public final void m3684f(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f10065c) {
                if (this.f10066d < 0 || (this.f10064b.f11848a.isEmpty() && this.f10066d != 0)) {
                    break;
                }
                if (this.f10066d <= i || this.f10064b.f11848a.isEmpty()) {
                    return;
                }
                Set setEntrySet = this.f10064b.f11848a.entrySet();
                setEntrySet.getClass();
                Map.Entry entry = (Map.Entry) xb1.m12059j0(setEntrySet);
                if (entry == null) {
                    return;
                }
                key = entry.getKey();
                value = entry.getValue();
                gv4 gv4Var = this.f10064b;
                key.getClass();
                gv4Var.f11848a.remove(key);
                int i2 = this.f10066d;
                value.getClass();
                this.f10066d = i2 - 1;
            }
            mo3680b(key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final String toString() {
        String str;
        synchronized (this.f10065c) {
            int i = this.f10067e;
            int i2 = this.f10068f + i;
            str = "LruCache[maxSize=" + this.f10063a + ",hits=" + this.f10067e + ",misses=" + this.f10068f + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
        }
        return str;
    }
}
