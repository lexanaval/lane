package p000;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h12 implements z83, rc5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12036i;

    /* JADX INFO: renamed from: j */
    public boolean f12037j;

    /* JADX INFO: renamed from: k */
    public Object f12038k;

    /* JADX INFO: renamed from: l */
    public Object f12039l;

    public h12(Context context) {
        this.f12036i = (byte) 0;
        this.f12038k = context;
        this.f12039l = new fr2((byte) 23);
        do8 do8Var = i12.f13596g;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: a */
    public final boolean mo3698a(long j) {
        sj4 sj4Var;
        yu8 yu8Var = (yu8) this.f12039l;
        if (!yu8Var.m12729i() || yu8Var.m12732l().f3361a.f32825j.length() == 0 || (sj4Var = yu8Var.f42384d) == null || sj4Var.m9871d() == null) {
            return false;
        }
        m4350k(yu8Var.m12732l(), j, false, fv7.f10094Y);
        return true;
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        fn5 fn5Var = (fn5) this.f12038k;
        if (this.f12037j) {
            return;
        }
        fn5Var.m3590d(bitmap);
        t25 t25Var = (t25) this.f12039l;
        b0a b0aVar = new b0a(fn5Var.m3588a());
        g55 g55Var = (g55) t25Var.f33274j;
        g55Var.f10526e.execute(new c55(g55Var, t25Var.f33275k, (q55) t25Var.f33276l, b0aVar));
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: c */
    public final boolean mo3700c(long j, px7 px7Var, int i) {
        sj4 sj4Var;
        yu8 yu8Var = (yu8) this.f12039l;
        if (!yu8Var.m12729i() || yu8Var.m12732l().f3361a.f32825j.length() == 0 || (sj4Var = yu8Var.f42384d) == null || sj4Var.m9871d() == null) {
            return false;
        }
        qz2 qz2Var = yu8Var.f42391k;
        if (qz2Var != null) {
            qz2.m9038a(qz2Var);
        }
        yu8Var.f42394n = j;
        yu8Var.f42399s = -1;
        yu8Var.m12725e(true);
        long jM4350k = m4350k(yu8Var.m12732l(), yu8Var.f42394n, true, px7Var);
        if (i >= 2) {
            this.f12037j = true;
            this.f12038k = new dx8(jM4350k);
        }
        return true;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: d */
    public final boolean mo3701d(long j, px7 px7Var) {
        sj4 sj4Var;
        yu8 yu8Var = (yu8) this.f12039l;
        if (!yu8Var.m12729i() || yu8Var.m12732l().f3361a.f32825j.length() == 0 || (sj4Var = yu8Var.f42384d) == null || sj4Var.m9871d() == null) {
            return false;
        }
        m4350k(yu8Var.m12732l(), j, false, px7Var);
        return true;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: e */
    public final void mo3702e() {
        if (this.f12037j) {
            ((yu8) this.f12039l).m12734n((dx8) this.f12038k);
        }
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: f */
    public final boolean mo3703f(long j) {
        yu8 yu8Var = (yu8) this.f12039l;
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var == null || sj4Var.m9871d() == null || !yu8Var.m12729i()) {
            return false;
        }
        yu8Var.f42399s = -1;
        qz2 qz2Var = yu8Var.f42391k;
        if (qz2Var != null) {
            qz2.m9038a(qz2Var);
        }
        m4350k(yu8Var.m12732l(), j, false, fv7.f10094Y);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4347g(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((d65) this.f12039l).f5580j;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (mt6.m7329a(((pt6) obj).f27855a, j)) {
                break;
            }
            i++;
        }
        pt6 pt6Var = (pt6) obj;
        if (pt6Var != null) {
            return pt6Var.f27862h;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final dt1 m4348h() {
        ob1 ob1Var = (ob1) this.f12039l;
        int i = ob1Var.f25131b;
        int i2 = ob1Var.f25132c;
        if (i < i2) {
            return dt1.f6666j;
        }
        return i > i2 ? dt1.f6665i : dt1.f6667k;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4349i(h12 h12Var) {
        if (((m28) this.f12038k) == null || h12Var == null || this.f12037j != h12Var.f12037j) {
            return true;
        }
        ob1 ob1Var = (ob1) this.f12039l;
        ob1 ob1Var2 = (ob1) h12Var.f12039l;
        return (ob1Var.f25131b == ob1Var2.f25131b && ob1Var.f25132c == ob1Var2.f25132c) ? false : true;
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        if (this.f12037j) {
            return;
        }
        C0863x8.m11952a0("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
    }

    /* JADX INFO: renamed from: k */
    public final long m4350k(bw8 bw8Var, long j, boolean z, px7 px7Var) {
        yu8 yu8Var = (yu8) this.f12039l;
        long jM12742v = yu8Var.m12742v(bw8Var, j, z, false, px7Var, false, null);
        if (!dx8.m2609b(jM12742v, (dx8) this.f12038k)) {
            this.f12037j = false;
        }
        yu8Var.m12738r(dx8.m2611d(jM12742v) ? ee3.f7586k : ee3.f7585j);
        return jM12742v;
    }

    /* JADX INFO: renamed from: l */
    public final void m4351l(u3a u3aVar) {
        synchronized (this.f12038k) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f12039l;
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.f12039l = arrayDeque;
            }
            arrayDeque.add(u3aVar);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4352m(z3a z3aVar) {
        u3a u3aVar;
        synchronized (this.f12038k) {
            if (((ArrayDeque) this.f12039l) == null || this.f12037j) {
                return;
            }
            this.f12037j = true;
            while (true) {
                synchronized (this.f12038k) {
                    u3aVar = (u3a) ((ArrayDeque) this.f12039l).poll();
                    if (u3aVar == null) {
                        this.f12037j = false;
                        return;
                    }
                }
                u3aVar.mo9567a(z3aVar);
            }
        }
    }

    public final String toString() {
        switch (this.f12036i) {
            case 3:
                return "SingleSelectionLayout(isStartHandle=" + this.f12037j + ", crossed=" + m4348h() + ", info=\n\t" + ((ob1) this.f12039l) + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h12(Object obj, Object obj2, byte b) {
        this.f12036i = b;
        this.f12038k = obj;
        this.f12039l = obj2;
    }

    public h12() {
        this.f12036i = (byte) 5;
        this.f12038k = new Object();
    }

    public h12(boolean z, m28 m28Var, ob1 ob1Var) {
        this.f12036i = (byte) 3;
        this.f12037j = z;
        this.f12038k = m28Var;
        this.f12039l = ob1Var;
    }

    public h12(yu8 yu8Var) {
        this.f12036i = (byte) 4;
        this.f12039l = yu8Var;
        this.f12037j = true;
    }
}
