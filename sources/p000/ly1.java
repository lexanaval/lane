package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = oy1.class)
public abstract class ly1 {
    public static final ky1 Companion = new ky1();

    /* JADX INFO: renamed from: a */
    public abstract int mo2157a();

    /* JADX INFO: renamed from: b */
    public int mo2158b() {
        return (int) (mo7017g() / 3600000000000L);
    }

    /* JADX INFO: renamed from: c */
    public int mo2159c() {
        return (int) ((mo7017g() % 3600000000000L) / 60000000000L);
    }

    /* JADX INFO: renamed from: d */
    public int mo2160d() {
        return (int) (mo7017g() % 1000000000);
    }

    /* JADX INFO: renamed from: e */
    public int mo2161e() {
        return (int) ((mo7017g() % 60000000000L) / 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly1)) {
            return false;
        }
        ly1 ly1Var = (ly1) obj;
        return mo2162f() == ly1Var.mo2162f() && mo2157a() == ly1Var.mo2157a() && mo7017g() == ly1Var.mo7017g();
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo2162f();

    /* JADX INFO: renamed from: g */
    public long mo7017g() {
        return 0L;
    }

    public final int hashCode() {
        return Long.hashCode(mo7017g()) + ((mo2157a() + (Long.hashCode(mo2162f()) * 31)) * 31);
    }

    public final String toString() {
        int i;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (mo2162f() > 0 || mo2157a() > 0 || mo7017g() > 0 || ((mo2162f() | mo7017g()) == 0 && mo2157a() == 0)) {
            i = 1;
        } else {
            sb.append('-');
            i = -1;
        }
        sb.append('P');
        if (((int) (mo2162f() / 12)) != 0) {
            sb.append(((int) (mo2162f() / 12)) * i);
            sb.append('Y');
        }
        if (((int) (mo2162f() % 12)) != 0) {
            sb.append(((int) (mo2162f() % 12)) * i);
            sb.append('M');
        }
        if (mo2157a() != 0) {
            sb.append(mo2157a() * i);
            sb.append('D');
        }
        String str = "";
        String str2 = "T";
        if (mo2158b() != 0) {
            sb.append("T");
            sb.append(mo2158b() * i);
            sb.append('H');
            str2 = "";
        }
        if (mo2159c() != 0) {
            sb.append(str2);
            sb.append(mo2159c() * i);
            sb.append('M');
        } else {
            str = str2;
        }
        if ((mo2161e() | mo2160d()) != 0) {
            sb.append(str);
            if (mo2161e() != 0) {
                objValueOf = Integer.valueOf(mo2161e() * i);
            } else {
                objValueOf = mo2160d() * i < 0 ? "-0" : "0";
            }
            sb.append(objValueOf);
            if (mo2160d() != 0) {
                sb.append('.');
                sb.append(nl8.m7659u0(9, String.valueOf(Math.abs(mo2160d()))));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        return sb.toString();
    }
}
