package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q74 implements r74 {

    /* JADX INFO: renamed from: a */
    public final qe8 f28466a;

    /* JADX INFO: renamed from: b */
    public s74 f28467b;

    /* JADX INFO: renamed from: c */
    public kz2 f28468c;

    public q74(qe8 qe8Var) {
        this.f28466a = qe8Var;
    }

    /* JADX INFO: renamed from: a */
    public final s74 m8666a() {
        s74 s74Var = this.f28467b;
        if (s74Var != null) {
            return s74Var;
        }
        z14.m12800N("keyboardActions");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8667b(int i) {
        y73 y73Var;
        qe8 qe8Var;
        if (i == 7) {
            y73Var = m8666a().f31730a;
        } else {
            if (i == 2) {
                m8666a();
            } else if (i == 6) {
                y73Var = m8666a().f31731b;
            } else if (i == 5) {
                m8666a();
            } else if (i == 3) {
                y73Var = m8666a().f31732c;
            } else if (i == 4) {
                m8666a();
            } else if (i != 1 && i != 0) {
                fr2.m3619r("invalid ImeAction");
                return false;
            }
            y73Var = null;
        }
        if (y73Var != null) {
            y73Var.mo37c(this);
            return true;
        }
        if (i == 6) {
            kz2 kz2Var = this.f28468c;
            if (kz2Var != null) {
                ((mz2) kz2Var).m7377h(1, true);
                return true;
            }
            z14.m12800N("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (qe8Var = this.f28466a) == null) {
                return false;
            }
            ((u32) qe8Var).m10600a();
            return true;
        }
        kz2 kz2Var2 = this.f28468c;
        if (kz2Var2 != null) {
            ((mz2) kz2Var2).m7377h(2, true);
            return true;
        }
        z14.m12800N("focusManager");
        throw null;
    }
}
