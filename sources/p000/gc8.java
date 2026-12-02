package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc8 implements ej1, Iterable, s64 {

    /* JADX INFO: renamed from: j */
    public int f10863j;

    /* JADX INFO: renamed from: l */
    public int f10865l;

    /* JADX INFO: renamed from: m */
    public int f10866m;

    /* JADX INFO: renamed from: o */
    public boolean f10868o;

    /* JADX INFO: renamed from: p */
    public int f10869p;

    /* JADX INFO: renamed from: r */
    public HashMap f10871r;

    /* JADX INFO: renamed from: s */
    public ce5 f10872s;

    /* JADX INFO: renamed from: i */
    public int[] f10862i = new int[0];

    /* JADX INFO: renamed from: k */
    public Object[] f10864k = new Object[0];

    /* JADX INFO: renamed from: n */
    public final Object f10867n = new Object();

    /* JADX INFO: renamed from: q */
    public ArrayList f10870q = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final int m4012a(e93 e93Var) {
        if (this.f10868o) {
            xi1.m12177a("Use active SlotWriter to determine anchor location instead");
        }
        if (!e93Var.m2867a()) {
            yu6.m12719a("Anchor refers to a group that was removed");
        }
        return e93Var.f7356a;
    }

    /* JADX INFO: renamed from: c */
    public final void m4013c() {
        this.f10871r = new HashMap();
    }

    /* JADX INFO: renamed from: f */
    public final fc8 m4014f() {
        if (this.f10868o) {
            fr2.m3619r("Cannot read while a writer is pending");
            return null;
        }
        this.f10866m++;
        return new fc8(this);
    }

    /* JADX INFO: renamed from: g */
    public final jc8 m4015g() {
        if (this.f10868o) {
            xi1.m12177a("Cannot start a writer when another writer is pending");
        }
        if (this.f10866m > 0) {
            xi1.m12177a("Cannot start a writer when a reader is pending");
        }
        this.f10868o = true;
        this.f10869p++;
        return new jc8(this);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4016h(e93 e93Var) {
        int iM4971c;
        return e93Var.m2867a() && (iM4971c = ic8.m4971c(this.f10870q, e93Var.f7356a, this.f10863j)) >= 0 && z14.m12812k(this.f10870q.get(iM4971c), e93Var);
    }

    /* JADX INFO: renamed from: i */
    public final m93 m4017i(int i) {
        int i2;
        ArrayList arrayList;
        int iM4971c;
        HashMap map = this.f10871r;
        if (map != null) {
            if (this.f10868o) {
                xi1.m12177a("use active SlotWriter to crate an anchor for location instead");
            }
            e93 e93Var = (i < 0 || i >= (i2 = this.f10863j) || (iM4971c = ic8.m4971c((arrayList = this.f10870q), i, i2)) < 0) ? null : (e93) arrayList.get(iM4971c);
            if (e93Var != null) {
                return (m93) map.get(e93Var);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new td3(this, 0, this.f10863j);
    }
}
