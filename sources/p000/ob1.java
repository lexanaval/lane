package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ob1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f25130a;

    /* JADX INFO: renamed from: b */
    public int f25131b;

    /* JADX INFO: renamed from: c */
    public int f25132c;

    /* JADX INFO: renamed from: d */
    public int f25133d;

    /* JADX INFO: renamed from: e */
    public Object f25134e;

    public ob1(int i, int i2, int i3, int[] iArr) {
        this.f25130a = (byte) 3;
        this.f25134e = iArr;
        this.f25131b = i;
        this.f25132c = i2;
        this.f25133d = i3;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m7930A() {
        int i;
        nb1 nb1Var = (nb1) this.f25134e;
        if (nb1Var.mo6695c() || (i = this.f25131b) == this.f25132c) {
            return false;
        }
        return nb1Var.mo6685C(i);
    }

    /* JADX INFO: renamed from: a */
    public final l28 m7931a(int i) {
        return new l28(i, rq4.m9400r((sw8) this.f25134e, i));
    }

    /* JADX INFO: renamed from: b */
    public final int m7932b() {
        int iMo6713z = this.f25133d;
        if (iMo6713z != 0) {
            this.f25131b = iMo6713z;
            this.f25133d = 0;
        } else {
            iMo6713z = ((nb1) this.f25134e).mo6713z();
            this.f25131b = iMo6713z;
        }
        if (iMo6713z == 0 || iMo6713z == this.f25132c) {
            return Integer.MAX_VALUE;
        }
        return iMo6713z >>> 3;
    }

    /* JADX INFO: renamed from: c */
    public final int m7933c(int i) {
        return ((uu5) this.f25134e).f36146g[this.f25132c + i];
    }

    /* JADX INFO: renamed from: d */
    public final Object m7934d(int i) {
        return ((uu5) this.f25134e).f36148i[this.f25133d + i];
    }

    /* JADX INFO: renamed from: e */
    public final void m7935e(Object obj, lx7 lx7Var, ps2 ps2Var) {
        int i = this.f25132c;
        this.f25132c = ((this.f25131b >>> 3) << 3) | 4;
        try {
            lx7Var.mo7007f(obj, this, ps2Var);
            if (this.f25131b != this.f25132c) {
                throw new k24("Failed to parse the message.");
            }
            this.f25132c = i;
        } catch (Throwable th) {
            this.f25132c = i;
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7936f(Object obj, lx7 lx7Var, ps2 ps2Var) throws k24 {
        nb1 nb1Var = (nb1) this.f25134e;
        int iMo6683A = nb1Var.mo6683A();
        if (nb1Var.f23494i >= 100) {
            throw new k24("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo6697j = nb1Var.mo6697j(iMo6683A);
        nb1Var.f23494i++;
        lx7Var.mo7007f(obj, this, ps2Var);
        nb1Var.mo6693a(0);
        nb1Var.f23494i--;
        nb1Var.mo6696h(iMo6697j);
    }

    /* JADX INFO: renamed from: g */
    public final void m7937g(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Boolean.valueOf(nb1Var.mo6698k()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Boolean.valueOf(nb1Var.mo6698k()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: h */
    public final i41 m7938h() throws j24 {
        m7956z(2);
        return ((nb1) this.f25134e).mo6699l();
    }

    /* JADX INFO: renamed from: i */
    public final void m7939i(h14 h14Var) throws j24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        if ((this.f25131b & 7) != 2) {
            throw k24.m5976b();
        }
        do {
            ((ya7) h14Var).add(m7938h());
            if (nb1Var.mo6695c()) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == this.f25131b);
        this.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: j */
    public final void m7940j(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 1) {
            do {
                ((ya7) h14Var).add(Double.valueOf(nb1Var.mo6700m()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6683A = nb1Var.mo6683A();
        if ((iMo6683A & 7) != 0) {
            throw new k24("Failed to parse the message.");
        }
        int iMo6694b = nb1Var.mo6694b() + iMo6683A;
        do {
            ((ya7) h14Var).add(Double.valueOf(nb1Var.mo6700m()));
        } while (nb1Var.mo6694b() < iMo6694b);
    }

    /* JADX INFO: renamed from: k */
    public final void m7941k(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6701n()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6701n()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: l */
    public final Object m7942l(tp9 tp9Var, Class cls, ps2 ps2Var) throws k24 {
        nb1 nb1Var = (nb1) this.f25134e;
        switch (tp9Var.ordinal()) {
            case 0:
                m7956z(1);
                return Double.valueOf(nb1Var.mo6700m());
            case 1:
                m7956z(5);
                return Float.valueOf(nb1Var.mo6704q());
            case 2:
                m7956z(0);
                return Long.valueOf(nb1Var.mo6706s());
            case 3:
                m7956z(0);
                return Long.valueOf(nb1Var.mo6684B());
            case 4:
                m7956z(0);
                return Integer.valueOf(nb1Var.mo6705r());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                m7956z(1);
                return Long.valueOf(nb1Var.mo6703p());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                m7956z(5);
                return Integer.valueOf(nb1Var.mo6702o());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                m7956z(0);
                return Boolean.valueOf(nb1Var.mo6698k());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                m7956z(2);
                return nb1Var.mo6712y();
            case 9:
            default:
                fr2.m3618q("unsupported field type.");
                return null;
            case 10:
                m7956z(2);
                lx7 lx7VarM12010a = xa7.f40023c.m12010a(cls);
                t93 t93VarMo7010i = lx7VarM12010a.mo7010i();
                m7936f(t93VarMo7010i, lx7VarM12010a, ps2Var);
                lx7VarM12010a.mo7004c(t93VarMo7010i);
                return t93VarMo7010i;
            case 11:
                return m7938h();
            case 12:
                m7956z(0);
                return Integer.valueOf(nb1Var.mo6683A());
            case 13:
                m7956z(0);
                return Integer.valueOf(nb1Var.mo6701n());
            case 14:
                m7956z(5);
                return Integer.valueOf(nb1Var.mo6707t());
            case 15:
                m7956z(1);
                return Long.valueOf(nb1Var.mo6708u());
            case 16:
                m7956z(0);
                return Integer.valueOf(nb1Var.mo6709v());
            case 17:
                m7956z(0);
                return Long.valueOf(nb1Var.mo6710w());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7943m(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 2) {
            int iMo6683A = nb1Var.mo6683A();
            if ((iMo6683A & 3) != 0) {
                throw new k24("Failed to parse the message.");
            }
            int iMo6694b = nb1Var.mo6694b() + iMo6683A;
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6702o()));
            } while (nb1Var.mo6694b() < iMo6694b);
            return;
        }
        if (i != 5) {
            throw k24.m5976b();
        }
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6702o()));
            if (nb1Var.mo6695c()) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == this.f25131b);
        this.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: n */
    public final void m7944n(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 1) {
            do {
                ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6703p()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6683A = nb1Var.mo6683A();
        if ((iMo6683A & 7) != 0) {
            throw new k24("Failed to parse the message.");
        }
        int iMo6694b = nb1Var.mo6694b() + iMo6683A;
        do {
            ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6703p()));
        } while (nb1Var.mo6694b() < iMo6694b);
    }

    /* JADX INFO: renamed from: o */
    public final void m7945o(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 2) {
            int iMo6683A = nb1Var.mo6683A();
            if ((iMo6683A & 3) != 0) {
                throw new k24("Failed to parse the message.");
            }
            int iMo6694b = nb1Var.mo6694b() + iMo6683A;
            do {
                ((ya7) h14Var).add(Float.valueOf(nb1Var.mo6704q()));
            } while (nb1Var.mo6694b() < iMo6694b);
            return;
        }
        if (i != 5) {
            throw k24.m5976b();
        }
        do {
            ((ya7) h14Var).add(Float.valueOf(nb1Var.mo6704q()));
            if (nb1Var.mo6695c()) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == this.f25131b);
        this.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: p */
    public final void m7946p(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6705r()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6705r()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: q */
    public final void m7947q(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6706s()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6706s()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: r */
    public final void m7948r(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 2) {
            int iMo6683A = nb1Var.mo6683A();
            if ((iMo6683A & 3) != 0) {
                throw new k24("Failed to parse the message.");
            }
            int iMo6694b = nb1Var.mo6694b() + iMo6683A;
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6707t()));
            } while (nb1Var.mo6694b() < iMo6694b);
            return;
        }
        if (i != 5) {
            throw k24.m5976b();
        }
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6707t()));
            if (nb1Var.mo6695c()) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == this.f25131b);
        this.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: s */
    public final void m7949s(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 1) {
            do {
                ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6708u()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6683A = nb1Var.mo6683A();
        if ((iMo6683A & 7) != 0) {
            throw new k24("Failed to parse the message.");
        }
        int iMo6694b = nb1Var.mo6694b() + iMo6683A;
        do {
            ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6708u()));
        } while (nb1Var.mo6694b() < iMo6694b);
    }

    /* JADX INFO: renamed from: t */
    public final void m7950t(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6709v()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6709v()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    public final String toString() {
        switch (this.f25130a) {
            case 4:
                int i = this.f25131b;
                sw8 sw8Var = (sw8) this.f25134e;
                co7 co7VarM9400r = rq4.m9400r(sw8Var, i);
                int i2 = this.f25132c;
                co7 co7VarM9400r2 = rq4.m9400r(sw8Var, i2);
                int i3 = this.f25133d;
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                sb.append(i);
                sb.append("-");
                sb.append(co7VarM9400r);
                sb.append(",");
                sb.append(i2);
                sb.append("-");
                sb.append(co7VarM9400r2);
                sb.append("), prevOffset=");
                return tc5.m10171n(sb, i3, ")");
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m7951u(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6710w()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6710w()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: v */
    public final void m7952v(h14 h14Var, boolean z) throws j24 {
        String strMo6711x;
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        if ((this.f25131b & 7) != 2) {
            throw k24.m5976b();
        }
        do {
            if (z) {
                m7956z(2);
                strMo6711x = nb1Var.mo6712y();
            } else {
                m7956z(2);
                strMo6711x = nb1Var.mo6711x();
            }
            ((ya7) h14Var).add(strMo6711x);
            if (nb1Var.mo6695c()) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == this.f25131b);
        this.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: w */
    public final void m7953w(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6683A()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Integer.valueOf(nb1Var.mo6683A()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: x */
    public final void m7954x(h14 h14Var) throws k24 {
        int iMo6713z;
        nb1 nb1Var = (nb1) this.f25134e;
        int i = this.f25131b & 7;
        if (i == 0) {
            do {
                ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6684B()));
                if (nb1Var.mo6695c()) {
                    return;
                } else {
                    iMo6713z = nb1Var.mo6713z();
                }
            } while (iMo6713z == this.f25131b);
            this.f25133d = iMo6713z;
            return;
        }
        if (i != 2) {
            throw k24.m5976b();
        }
        int iMo6694b = nb1Var.mo6694b() + nb1Var.mo6683A();
        do {
            ((ya7) h14Var).add(Long.valueOf(nb1Var.mo6684B()));
        } while (nb1Var.mo6694b() < iMo6694b);
        m7955y(iMo6694b);
    }

    /* JADX INFO: renamed from: y */
    public final void m7955y(int i) throws k24 {
        if (((nb1) this.f25134e).mo6694b() != i) {
            throw k24.m5979e();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7956z(int i) throws j24 {
        if ((this.f25131b & 7) != i) {
            throw k24.m5976b();
        }
    }

    public ob1(nb1 nb1Var) {
        this.f25130a = (byte) 0;
        this.f25133d = 0;
        Charset charset = i14.f13605a;
        this.f25134e = nb1Var;
        nb1Var.f23495j = this;
    }

    public ob1(int i) {
        this.f25130a = (byte) 1;
        this.f25131b = i;
    }

    public ob1(uu5 uu5Var) {
        this.f25130a = (byte) 2;
        this.f25134e = uu5Var;
    }

    public ob1(int i, int i2, int i3, sw8 sw8Var) {
        this.f25130a = (byte) 4;
        this.f25131b = i;
        this.f25132c = i2;
        this.f25133d = i3;
        this.f25134e = sw8Var;
    }
}
