package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ui8 extends dz0 implements s44 {

    /* JADX INFO: renamed from: r */
    public final e44 f35739r;

    /* JADX INFO: renamed from: s */
    public final nq9 f35740s;

    /* JADX INFO: renamed from: t */
    public final AbstractC0855x0 f35741t;

    /* JADX INFO: renamed from: u */
    public final de7 f35742u;

    /* JADX INFO: renamed from: v */
    public int f35743v;

    /* JADX INFO: renamed from: w */
    public d55 f35744w;

    /* JADX INFO: renamed from: x */
    public final m44 f35745x;

    /* JADX INFO: renamed from: y */
    public final e54 f35746y;

    public ui8(e44 e44Var, nq9 nq9Var, AbstractC0855x0 abstractC0855x0, g48 g48Var, d55 d55Var) {
        g48Var.getClass();
        this.f35739r = e44Var;
        this.f35740s = nq9Var;
        this.f35741t = abstractC0855x0;
        this.f35742u = e44Var.f7102b;
        this.f35743v = -1;
        this.f35744w = d55Var;
        m44 m44Var = e44Var.f7101a;
        this.f35745x = m44Var;
        this.f35746y = m44Var.f20836e ? null : new e54(g48Var);
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: B */
    public final short mo2655B() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        long jM11739k = abstractC0855x0.m11739k();
        short s = (short) jM11739k;
        if (jM11739k == s) {
            return s;
        }
        AbstractC0855x0.m11731s(abstractC0855x0, "Failed to parse short for input '" + jM11739k + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: C */
    public final float mo2656C() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            float f = Float.parseFloat(strM11742n);
            if (this.f35739r.f7101a.f20839h || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            AbstractC0855x0.m11731s(abstractC0855x0, z14.m12796J(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'float' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: E */
    public final double mo2658E() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            double d = Double.parseDouble(strM11742n);
            if (this.f35739r.f7101a.f20839h || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            AbstractC0855x0.m11731s(abstractC0855x0, z14.m12796J(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'double' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dz0, p000.yi1
    /* JADX INFO: renamed from: a */
    public final void mo2660a(g48 g48Var) {
        g48Var.getClass();
        if (g48Var.mo3927f() == 0 && ld0.m6738F(this.f35739r, g48Var)) {
            while (mo3317j(g48Var) != -1) {
            }
        }
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        if (abstractC0855x0.m11733C()) {
            z14.m12794H(abstractC0855x0, "");
            throw null;
        }
        abstractC0855x0.mo383j(this.f35740s.f24249j);
        y3a y3aVar = (y3a) abstractC0855x0.f39489l;
        int i = y3aVar.f41258b;
        int[] iArr = (int[]) y3aVar.f41261e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            y3aVar.f41258b = i;
        }
        if (i != -1) {
            y3aVar.f41258b = i - 1;
        }
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: b */
    public final de7 mo10068b() {
        return this.f35742u;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: c */
    public final yi1 mo2661c(g48 g48Var) {
        g48Var.getClass();
        e44 e44Var = this.f35739r;
        nq9 nq9VarM12520R = y95.m12520R(e44Var, g48Var);
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        y3a y3aVar = (y3a) abstractC0855x0.f39489l;
        int i = y3aVar.f41258b + 1;
        y3aVar.f41258b = i;
        if (i == ((Object[]) y3aVar.f41260d).length) {
            y3aVar.m12432f();
        }
        ((Object[]) y3aVar.f41260d)[i] = g48Var;
        abstractC0855x0.mo383j(nq9VarM12520R.f24248i);
        if (abstractC0855x0.m11747x() == 4) {
            AbstractC0855x0.m11731s(abstractC0855x0, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = nq9VarM12520R.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new ui8(e44Var, nq9VarM12520R, abstractC0855x0, g48Var, this.f35744w);
        }
        return (this.f35740s == nq9VarM12520R && e44Var.f7101a.f20836e) ? this : new ui8(e44Var, nq9VarM12520R, abstractC0855x0, g48Var, this.f35744w);
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: d */
    public final e44 mo9581d() {
        return this.f35739r;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: f */
    public final boolean mo2663f() {
        boolean z;
        boolean z2;
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        int iMo379A = abstractC0855x0.mo379A();
        if (iMo379A == abstractC0855x0.mo384u().length()) {
            AbstractC0855x0.m11731s(abstractC0855x0, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC0855x0.mo384u().charAt(iMo379A) == '\"') {
            iMo379A++;
            z = true;
        } else {
            z = false;
        }
        int iMo386z = abstractC0855x0.mo386z(iMo379A);
        if (iMo386z >= abstractC0855x0.mo384u().length() || iMo386z == -1) {
            AbstractC0855x0.m11731s(abstractC0855x0, "EOF", 0, null, 6);
            throw null;
        }
        int i = iMo386z + 1;
        int iCharAt = abstractC0855x0.mo384u().charAt(iMo386z) | ' ';
        if (iCharAt == 102) {
            abstractC0855x0.m11737f(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                AbstractC0855x0.m11731s(abstractC0855x0, "Expected valid boolean literal prefix, but had '" + abstractC0855x0.m11742n() + '\'', 0, null, 6);
                throw null;
            }
            abstractC0855x0.m11737f(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (abstractC0855x0.f39487j == abstractC0855x0.mo384u().length()) {
            AbstractC0855x0.m11731s(abstractC0855x0, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC0855x0.mo384u().charAt(abstractC0855x0.f39487j) == '\"') {
            abstractC0855x0.f39487j++;
            return z2;
        }
        AbstractC0855x0.m11731s(abstractC0855x0, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: g */
    public final char mo2664g() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        String strM11742n = abstractC0855x0.m11742n();
        if (strM11742n.length() == 1) {
            return strM11742n.charAt(0);
        }
        AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Expected single char, but got '", strM11742n), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0141, please report this as an issue */
    @Override // p000.rz1
    /* JADX INFO: renamed from: h */
    public final Object mo9454h(a74 a74Var) {
        String message;
        String strMo7799a;
        e44 e44Var = this.f35739r;
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        y3a y3aVar = (y3a) abstractC0855x0.f39489l;
        a74Var.getClass();
        try {
            if (!(a74Var instanceof AbstractC0411l1)) {
                return a74Var.mo22c(this);
            }
            String strM9390h = rq4.m9390h(e44Var, ((AbstractC0411l1) a74Var).mo24e());
            String strMo385w = abstractC0855x0.mo385w(strM9390h, this.f35745x.f20834c);
            if (strMo385w != null) {
                try {
                    a74 a74VarM2074j = cr4.m2074j((AbstractC0411l1) a74Var, this, strMo385w);
                    d55 d55Var = new d55();
                    d55Var.f5536i = strM9390h;
                    this.f35744w = d55Var;
                    return a74VarM2074j.mo22c(this);
                } catch (m48 e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strM7662x0 = nl8.m7662x0(nl8.m7634G0(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    int iM7651m0 = nl8.m7651m0(message3, '\n', 0, 6);
                    AbstractC0855x0.m11731s(abstractC0855x0, strM7662x0, 0, iM7651m0 != -1 ? message3.substring(iM7651m0 + 1, message3.length()) : "", 2);
                    throw null;
                }
            }
            String strM9390h2 = rq4.m9390h(e44Var, ((AbstractC0411l1) a74Var).mo24e());
            b54 b54VarMo9582l = mo9582l();
            String strMo3220a = ((AbstractC0411l1) a74Var).mo24e().mo3220a();
            if (!(b54VarMo9582l instanceof u54)) {
                throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(u54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo9582l.getClass()).m8338d() + " as the serialized body of " + strMo3220a, y3aVar.m12431e(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo9582l.toString(), -1).toString() : null));
            }
            u54 u54Var = (u54) b54VarMo9582l;
            b54 b54Var = (b54) u54Var.get(strM9390h2);
            if (b54Var != null) {
                y54 y54VarM1592h = c54.m1592h(b54Var);
                if (y54VarM1592h instanceof r54) {
                    strMo7799a = null;
                } else {
                    strMo7799a = y54VarM1592h.mo7799a();
                }
            } else {
                strMo7799a = null;
            }
            try {
                return s05.m9490E(e44Var, strM9390h2, u54Var, cr4.m2074j((AbstractC0411l1) a74Var, this, strMo7799a));
            } catch (m48 e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw new u44(z14.m12823w(-1, message4, null, null, e44Var.f7101a.f20842k ? z14.m12795I(u54Var.toString(), -1).toString() : null));
            }
            message = e.getMessage();
            message.getClass();
            if (nl8.m7641c0(message, "at path", false)) {
                throw e;
            }
            throw new ya5(e.getMessage() + " at path: " + y3aVar.m12431e(), e, e.f41610i, e.f41611j);
        } catch (ya5 e3) {
            message = e3.getMessage();
            message.getClass();
            if (nl8.m7641c0(message, "at path", false)) {
                throw e3;
            }
            throw new ya5(e3.getMessage() + " at path: " + y3aVar.m12431e(), e3, e3.f41610i, e3.f41611j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        int iM6735B;
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        y3a y3aVar = (y3a) abstractC0855x0.f39489l;
        g48Var.getClass();
        nq9 nq9Var = this.f35740s;
        int iOrdinal = nq9Var.ordinal();
        char c = ':';
        int i = 0;
        zM11733C = false;
        boolean zM11733C = false;
        byte b = 1;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zM11733C2 = abstractC0855x0.m11733C();
            while (true) {
                boolean zMo380e = abstractC0855x0.mo380e();
                e54 e54Var = this.f35746y;
                if (zMo380e) {
                    boolean z = this.f35745x.f20834c;
                    String strM11743o = z ? abstractC0855x0.m11743o() : abstractC0855x0.mo381g();
                    abstractC0855x0.mo383j(c);
                    e44 e44Var = this.f35739r;
                    byte b2 = b;
                    iM6735B = ld0.m6735B(g48Var, e44Var, strM11743o);
                    if (iM6735B == -3) {
                        if (!ld0.m6738F(e44Var, g48Var)) {
                            d55 d55Var = this.f35744w;
                            if (d55Var == null || !z14.m12812k(d55Var.f5536i, strM11743o)) {
                                int i3 = y3aVar.f41258b;
                                int[] iArr = (int[]) y3aVar.f41261e;
                                if (iArr[i3] == -2) {
                                    iArr[i3] = -1;
                                    i3--;
                                    y3aVar.f41258b = i3;
                                }
                                if (i3 != -1) {
                                    y3aVar.f41258b = i3 - 1;
                                }
                                abstractC0855x0.m11745r(nl8.m7656r0(6, abstractC0855x0.mo7997B(0, abstractC0855x0.f39487j), strM11743o), tc5.m10166i('\'', "Encountered an unknown key '", strM11743o), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                                throw null;
                            }
                            d55Var.f5536i = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bM11747x = abstractC0855x0.m11747x();
                        if (bM11747x == 8 || bM11747x == 6) {
                            while (true) {
                                byte bM11747x2 = abstractC0855x0.m11747x();
                                b = b2;
                                if (bM11747x2 != b) {
                                    if (bM11747x2 == 8 || bM11747x2 == 6) {
                                        arrayList.add(Byte.valueOf(bM11747x2));
                                    } else if (bM11747x2 == 9) {
                                        if (((Number) xb1.m12067r0(arrayList)).byteValue() != 8) {
                                            AbstractC0855x0.m11731s(abstractC0855x0, "found ] instead of }", 0, null, 6);
                                            throw null;
                                        }
                                        xb1.m12024D0(arrayList);
                                    } else if (bM11747x2 == 7) {
                                        if (((Number) xb1.m12067r0(arrayList)).byteValue() != 6) {
                                            AbstractC0855x0.m11731s(abstractC0855x0, "found } instead of ]", 0, null, 6);
                                            throw null;
                                        }
                                        xb1.m12024D0(arrayList);
                                    } else if (bM11747x2 == 10) {
                                        AbstractC0855x0.m11731s(abstractC0855x0, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    abstractC0855x0.mo382h();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z) {
                                    abstractC0855x0.m11742n();
                                } else {
                                    abstractC0855x0.mo381g();
                                }
                                b2 = b;
                            }
                        } else {
                            abstractC0855x0.m11742n();
                            b = b2;
                        }
                        zM11733C2 = abstractC0855x0.m11733C();
                        c = ':';
                    } else if (e54Var != null) {
                        om2 om2Var = e54Var.f7145a;
                        if (iM6735B < 64) {
                            om2Var.f25883a |= 1 << iM6735B;
                        } else {
                            int i4 = (iM6735B >>> 6) - 1;
                            long[] jArr = (long[]) om2Var.f25886d;
                            jArr[i4] = jArr[i4] | (1 << (iM6735B & 63));
                        }
                    }
                } else if (!zM11733C2) {
                    if (e54Var == null) {
                        i2 = -1;
                        break;
                    }
                    om2 om2Var2 = e54Var.f7145a;
                    d54 d54Var = (d54) om2Var2.f25885c;
                    g48 g48Var2 = (g48) om2Var2.f25884b;
                    int iMo3927f = g48Var2.mo3927f();
                    while (true) {
                        long j = om2Var2.f25883a;
                        long j2 = -1;
                        if (j == -1) {
                            if (iMo3927f > 64) {
                                long[] jArr2 = (long[]) om2Var2.f25886d;
                                int length = jArr2.length;
                                while (true) {
                                    if (i < length) {
                                        int i5 = i + 1;
                                        int i6 = i5 << 6;
                                        long j3 = jArr2[i];
                                        while (true) {
                                            if (j3 != j2) {
                                                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j3);
                                                j3 |= 1 << iNumberOfTrailingZeros;
                                                iM6735B = iNumberOfTrailingZeros + i6;
                                                if (((Boolean) d54Var.mo5o(g48Var2, Integer.valueOf(iM6735B))).booleanValue()) {
                                                    jArr2[i] = j3;
                                                } else {
                                                    j2 = -1;
                                                }
                                            } else {
                                                jArr2[i] = j3;
                                                i = i5;
                                                j2 = -1;
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = -1;
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        om2Var2.f25883a |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) d54Var.mo5o(g48Var2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i2 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    z14.m12794H(abstractC0855x0, "object");
                    throw null;
                }
                i2 = iM6735B;
                break;
            }
        } else if (iOrdinal != 2) {
            boolean zM11733C3 = abstractC0855x0.m11733C();
            if (abstractC0855x0.mo380e()) {
                int i7 = this.f35743v;
                if (i7 != -1 && !zM11733C3) {
                    AbstractC0855x0.m11731s(abstractC0855x0, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i7 + 1;
                this.f35743v = i2;
            } else if (zM11733C3) {
                z14.m12794H(abstractC0855x0, "array");
                throw null;
            }
        } else {
            int i8 = this.f35743v;
            byte b3 = i8 % 2 != 0;
            if (b3 != true) {
                abstractC0855x0.mo383j(':');
            } else if (i8 != -1) {
                zM11733C = abstractC0855x0.m11733C();
            }
            if (abstractC0855x0.mo380e()) {
                if (b3 != false) {
                    int i9 = this.f35743v;
                    int i10 = abstractC0855x0.f39487j;
                    if (i9 == -1) {
                        if (zM11733C) {
                            AbstractC0855x0.m11731s(abstractC0855x0, "Unexpected leading comma", i10, null, 4);
                            throw null;
                        }
                    } else if (!zM11733C) {
                        AbstractC0855x0.m11731s(abstractC0855x0, "Expected comma after the key-value pair", i10, null, 4);
                        throw null;
                    }
                }
                i2 = this.f35743v + 1;
                this.f35743v = i2;
            } else if (zM11733C) {
                z14.m12794H(abstractC0855x0, "object");
                throw null;
            }
        }
        if (nq9Var != nq9.MAP) {
            ((int[]) y3aVar.f41261e)[y3aVar.f41258b] = i2;
        }
        return i2;
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: l */
    public final b54 mo9582l() {
        m44 m44Var = this.f35739r.f7101a;
        is3 is3Var = new is3();
        is3Var.f15110c = this.f35741t;
        is3Var.f15108a = m44Var.f20834c;
        return is3Var.m5263f();
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: o */
    public final int mo2669o() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        long jM11739k = abstractC0855x0.m11739k();
        int i = (int) jM11739k;
        if (jM11739k == i) {
            return i;
        }
        AbstractC0855x0.m11731s(abstractC0855x0, "Failed to parse int for input '" + jM11739k + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: q */
    public final rz1 mo2671q(g48 g48Var) {
        g48Var.getClass();
        return wi8.m11533a(g48Var) ? new t44(this.f35741t, this.f35739r) : this;
    }

    @Override // p000.dz0, p000.yi1
    /* JADX INFO: renamed from: r */
    public final Object mo2672r(g48 g48Var, int i, a74 a74Var, Object obj) {
        y3a y3aVar = (y3a) this.f35741t.f39489l;
        g48Var.getClass();
        a74Var.getClass();
        boolean z = this.f35740s == nq9.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) y3aVar.f41261e;
            int i2 = y3aVar.f41258b;
            if (iArr[i2] == -2) {
                ((Object[]) y3aVar.f41260d)[i2] = ko3.f18368x;
            }
        }
        Object objMo9454h = mo9454h(a74Var);
        if (z) {
            int[] iArr2 = (int[]) y3aVar.f41261e;
            int i3 = y3aVar.f41258b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                y3aVar.f41258b = i4;
                if (i4 == ((Object[]) y3aVar.f41260d).length) {
                    y3aVar.m12432f();
                }
            }
            Object[] objArr = (Object[]) y3aVar.f41260d;
            int i5 = y3aVar.f41258b;
            objArr[i5] = ((m44) y3aVar.f41259c).f20842k ? objMo9454h : hf3.f12699y;
            ((int[]) y3aVar.f41261e)[i5] = -2;
        }
        return objMo9454h;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: t */
    public final String mo2674t() {
        boolean z = this.f35745x.f20834c;
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        return z ? abstractC0855x0.m11743o() : abstractC0855x0.m11740l();
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: u */
    public final int mo2675u(g48 g48Var) {
        g48Var.getClass();
        return ld0.m6736C(g48Var, this.f35739r, mo2674t(), " at path ".concat(((y3a) this.f35741t.f39489l).m12431e()));
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: v */
    public final long mo2676v() {
        return this.f35741t.m11739k();
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: w */
    public final boolean mo2677w() {
        boolean z;
        e54 e54Var = this.f35746y;
        if (!(e54Var != null ? e54Var.f7146b : false)) {
            AbstractC0855x0 abstractC0855x0 = this.f35741t;
            int iMo386z = abstractC0855x0.mo386z(abstractC0855x0.mo379A());
            int length = abstractC0855x0.mo384u().length() - iMo386z;
            if (length >= 4 && iMo386z != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || C0860x5.m11858l(abstractC0855x0.mo384u().charAt(iMo386z + 4)) != 0) {
                            abstractC0855x0.f39487j = iMo386z + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == abstractC0855x0.mo384u().charAt(iMo386z + i)) {
                        i++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: z */
    public final byte mo2680z() {
        AbstractC0855x0 abstractC0855x0 = this.f35741t;
        long jM11739k = abstractC0855x0.m11739k();
        byte b = (byte) jM11739k;
        if (jM11739k == b) {
            return b;
        }
        AbstractC0855x0.m11731s(abstractC0855x0, "Failed to parse byte for input '" + jM11739k + '\'', 0, null, 6);
        throw null;
    }
}
