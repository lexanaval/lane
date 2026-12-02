package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v93 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36787i;

    /* JADX INFO: renamed from: j */
    public int f36788j;

    /* JADX INFO: renamed from: k */
    public Object f36789k;

    /* JADX INFO: renamed from: l */
    public final Object f36790l;

    public v93(af5 af5Var) {
        this.f36787i = (byte) 2;
        this.f36790l = af5Var;
        this.f36788j = -1;
        this.f36789k = fy4.m3764m0(new ze5(af5Var, this, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m10978a() {
        Object objMo37c;
        int i = this.f36788j;
        c42 c42Var = (c42) this.f36790l;
        if (i == -2) {
            objMo37c = ((w73) c42Var.f3684b).mo240b();
        } else {
            y73 y73Var = (y73) c42Var.f3685c;
            Object obj = this.f36789k;
            obj.getClass();
            objMo37c = y73Var.mo37c(obj);
        }
        this.f36789k = objMo37c;
        this.f36788j = objMo37c == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f36787i;
        Object obj = this.f36790l;
        switch (b) {
            case 0:
                if (this.f36788j < 0) {
                    m10978a();
                }
                return this.f36788j == 1;
            case 1:
                return ((b48) this.f36789k).hasNext();
            case 2:
                return ((b48) this.f36789k).hasNext();
            case 3:
                return this.f36788j < ((Map) obj).size();
            default:
                rm8 rm8Var = (rm8) obj;
                Iterator it = (Iterator) this.f36789k;
                while (this.f36788j < rm8Var.f30767b && it.hasNext()) {
                    it.next();
                    this.f36788j++;
                }
                return this.f36788j < rm8Var.f30768c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f36787i;
        Object obj = this.f36790l;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (this.f36788j < 0) {
                    m10978a();
                }
                if (this.f36788j == 0) {
                    bf2.m1136e();
                    return null;
                }
                Object obj3 = this.f36789k;
                obj3.getClass();
                this.f36788j = -1;
                return obj3;
            case 1:
                return ((b48) this.f36789k).next();
            case 2:
                return ((b48) this.f36789k).next();
            case 3:
                if (hasNext()) {
                    obj2 = this.f36789k;
                    this.f36788j++;
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj4 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
                    }
                    this.f36789k = ((yo4) obj4).f42160b;
                } else {
                    bf2.m1136e();
                }
                return obj2;
            default:
                rm8 rm8Var = (rm8) obj;
                Iterator it = (Iterator) this.f36789k;
                while (this.f36788j < rm8Var.f30767b && it.hasNext()) {
                    it.next();
                    this.f36788j++;
                }
                int i = this.f36788j;
                if (i < rm8Var.f30768c) {
                    this.f36788j = i + 1;
                    return it.next();
                }
                bf2.m1136e();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.f36787i;
        Object obj = this.f36790l;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.f36788j;
                if (i != -1) {
                    ((se5) obj).f32180j.m8709h(i);
                    this.f36788j = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.f36788j;
                if (i2 != -1) {
                    ((af5) obj).f701j.m12622m(i2);
                    this.f36788j = -1;
                    return;
                }
                return;
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v93(rm8 rm8Var) {
        this.f36787i = (byte) 4;
        this.f36790l = rm8Var;
        this.f36789k = rm8Var.f30766a.iterator();
    }

    public v93(c42 c42Var) {
        this.f36787i = (byte) 0;
        this.f36790l = c42Var;
        this.f36788j = -2;
    }

    public v93(Object obj, Map map) {
        this.f36787i = (byte) 3;
        this.f36789k = obj;
        this.f36790l = map;
    }

    public v93(se5 se5Var) {
        this.f36787i = (byte) 1;
        this.f36790l = se5Var;
        this.f36788j = -1;
        this.f36789k = fy4.m3764m0(new re5(se5Var, this, null));
    }
}
